package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Matrix
import android.net.Uri
import kotlin.math.roundToInt

enum class BubbleStatus { SINGLE, BLANK, DOUBLE }

data class OmrCropMargins(
    val leftPct: Float = 0.08f,
    val topPct: Float = 0.10f,
    val rightPct: Float = 0.08f,
    val bottomPct: Float = 0.06f
)

data class OmrRowResult(
    val questionNumber: Int,
    val optionFillRatios: List<Float>, // 0=A, 1=B, 2=C, 3=D
    val status: BubbleStatus,
    val selectedOption: Int?, // 0..3 when SINGLE, else null
    val isManualOverride: Boolean = false
)

data class OmrExamPreset(
    val name: String,
    val marksPerCorrect: Double,
    val negativeMark: Double
) {
    companion object {
        val presets = listOf(
            OmrExamPreset("UPSC CSE", 2.0, 0.66),
            OmrExamPreset("SSC CGL", 2.0, 0.5),
            OmrExamPreset("RPSC CI", 1.0, 0.33),
            OmrExamPreset("IBPS / SBI", 1.0, 0.25),
            OmrExamPreset("REET / No Neg", 1.0, 0.0)
        )
    }
}

data class OmrScoreReport(
    val totalQuestions: Int,
    val evaluatedCount: Int,
    val correct: Int,
    val wrong: Int,
    val blank: Int,
    val doubleMarked: Int,
    val missingKey: Int,
    val positiveMarks: Double,
    val negativePenalty: Double,
    val netScore: Double,
    val maxMarks: Double,
    val accuracyPercent: Int,
    val scorePercent: Int
)

object OmrSheetAnalyzer {

    fun loadScaledBitmap(context: Context, uri: Uri, maxDim: Int = 1400): Bitmap? {
        return try {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(it, null, bounds)
            }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
            var sampleSize = 1
            while (bounds.outWidth / sampleSize > maxDim || bounds.outHeight / sampleSize > maxDim) {
                sampleSize *= 2
            }
            val opts = BitmapFactory.Options().apply {
                inSampleSize = sampleSize
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            val raw = context.contentResolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(it, null, opts)
            } ?: return null
            raw
        } catch (_: Exception) {
            null
        }
    }

    fun rotateBitmap(bitmap: Bitmap, degrees: Float): Bitmap {
        if (degrees % 360f == 0f) return bitmap
        val matrix = Matrix().apply { postRotate(degrees) }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }

    /**
     * Analyzes darkness fill inside each (row, option) cell inside the cropped OMR grid region.
     * Works best on clear top-down photos or scanned sheets aligned with the overlay grid.
     */
    fun detectBubbles(
        bitmap: Bitmap,
        rows: Int,
        optionsCount: Int = 4,
        margins: OmrCropMargins = OmrCropMargins(),
        fillThreshold: Float = 0.28f
    ): List<OmrRowResult> {
        val safeRows = rows.coerceIn(1, 200)
        val safeOpts = optionsCount.coerceIn(2, 5)
        val w = bitmap.width
        val h = bitmap.height

        val left = (w * margins.leftPct.coerceIn(0f, 0.45f)).toInt()
        val top = (h * margins.topPct.coerceIn(0f, 0.45f)).toInt()
        val right = (w * (1f - margins.rightPct.coerceIn(0f, 0.45f))).toInt().coerceAtLeast(left + safeOpts * 4)
        val bottom = (h * (1f - margins.bottomPct.coerceIn(0f, 0.45f))).toInt().coerceAtLeast(top + safeRows * 4)

        val gridW = (right - left).coerceAtLeast(safeOpts)
        val gridH = (bottom - top).coerceAtLeast(safeRows)
        val cellW = gridW.toFloat() / safeOpts
        val cellH = gridH.toFloat() / safeRows

        // Compute adaptive darkness threshold relative to the grid's average brightness
        var totalLum = 0.0
        var lumSamples = 0
        val stepX = (gridW / 60).coerceAtLeast(1)
        val stepY = (gridH / 60).coerceAtLeast(1)
        var sy = top
        while (sy < bottom.coerceAtMost(h)) {
            var sx = left
            while (sx < right.coerceAtMost(w)) {
                val p = bitmap.getPixel(sx, sy)
                val lum = 0.299 * Color.red(p) + 0.587 * Color.green(p) + 0.114 * Color.blue(p)
                totalLum += lum
                lumSamples++
                sx += stepX
            }
            sy += stepY
        }
        val avgLum = if (lumSamples > 0) (totalLum / lumSamples) else 180.0
        val darkCutoff = (avgLum * 0.72).coerceIn(55.0, 175.0)

        val results = mutableListOf<OmrRowResult>()
        for (r in 0 until safeRows) {
            val ratios = mutableListOf<Float>()
            for (c in 0 until safeOpts) {
                // Sample inner 62% of the cell to avoid printed border rings
                val cx0 = (left + c * cellW + cellW * 0.19f).roundToInt().coerceIn(0, w - 1)
                val cx1 = (left + (c + 1) * cellW - cellW * 0.19f).roundToInt().coerceIn(cx0 + 1, w)
                val cy0 = (top + r * cellH + cellH * 0.19f).roundToInt().coerceIn(0, h - 1)
                val cy1 = (top + (r + 1) * cellH - cellH * 0.19f).roundToInt().coerceIn(cy0 + 1, h)

                val sampleStepX = ((cx1 - cx0) / 14).coerceAtLeast(1)
                val sampleStepY = ((cy1 - cy0) / 14).coerceAtLeast(1)
                var darkCount = 0
                var totalCount = 0
                var py = cy0
                while (py < cy1) {
                    var px = cx0
                    while (px < cx1) {
                        val pixel = bitmap.getPixel(px, py)
                        val lum = 0.299 * Color.red(pixel) + 0.587 * Color.green(pixel) + 0.114 * Color.blue(pixel)
                        if (lum < darkCutoff) darkCount++
                        totalCount++
                        px += sampleStepX
                    }
                    py += sampleStepY
                }
                val ratio = if (totalCount > 0) darkCount.toFloat() / totalCount.toFloat() else 0f
                ratios.add(ratio)
            }

            // Use relative boost when one bubble is noticeably darker than the row's average
            val maxRatio = ratios.maxOrNull() ?: 0f
            val rowAvg = ratios.average().toFloat()
            val markedIndices = ratios.mapIndexedNotNull { idx, value ->
                val stronglyDark = value >= fillThreshold
                val clearlyDarker = maxRatio >= fillThreshold * 0.75f && value >= rowAvg + 0.12f && value >= maxRatio * 0.80f
                if (stronglyDark || clearlyDarker) idx else null
            }

            val (status, selected) = when {
                markedIndices.isEmpty() -> BubbleStatus.BLANK to null
                markedIndices.size == 1 -> BubbleStatus.SINGLE to markedIndices.first()
                else -> BubbleStatus.DOUBLE to null
            }
            results.add(
                OmrRowResult(
                    questionNumber = r + 1,
                    optionFillRatios = ratios,
                    status = status,
                    selectedOption = selected
                )
            )
        }
        return results
    }

    /**
     * Parses pasted answer key strings like:
     * - "ABCDACBD..."
     * - "1:A 2:C 3-B 4.D"
     * - "A, B, C, D"
     */
    fun parseAnswerKeyText(raw: String, maxRows: Int): Map<Int, Int> {
        val result = mutableMapOf<Int, Int>()
        val cleaned = raw.uppercase()

        val pairRegex = Regex("""(\d{1,3})\s*[:.\-=\s]\s*([ABCD])""")
        val pairMatches = pairRegex.findAll(cleaned).toList()
        if (pairMatches.isNotEmpty()) {
            pairMatches.forEach { m ->
                val qNum = m.groupValues[1].toIntOrNull()
                val opt = "ABCD".indexOf(m.groupValues[2].first())
                if (qNum != null && qNum in 1..maxRows && opt in 0..3) {
                    result[qNum] = opt
                }
            }
            if (result.isNotEmpty()) return result
        }

        val lettersOnly = cleaned.filter { it in 'A'..'D' }
        lettersOnly.take(maxRows).forEachIndexed { idx, ch ->
            result[idx + 1] = "ABCD".indexOf(ch)
        }
        return result
    }

    fun scoreOmr(
        rows: List<OmrRowResult>,
        answerKey: Map<Int, Int>,
        marksPerCorrect: Double,
        negativeMark: Double
    ): OmrScoreReport {
        var correct = 0
        var wrong = 0
        var blank = 0
        var doubleMarked = 0
        var missingKey = 0

        rows.forEach { row ->
            val keyOpt = answerKey[row.questionNumber]
            if (keyOpt == null) {
                missingKey++
                return@forEach
            }
            when (row.status) {
                BubbleStatus.BLANK -> blank++
                BubbleStatus.DOUBLE -> {
                    doubleMarked++
                    wrong++ // Double-marked counts as wrong in standard OMR exams
                }
                BubbleStatus.SINGLE -> {
                    if (row.selectedOption == keyOpt) correct++ else wrong++
                }
            }
        }

        val evaluated = rows.size - missingKey
        val positive = correct * marksPerCorrect
        val penalty = wrong * negativeMark
        val net = (positive - penalty).coerceAtLeast(0.0)
        val maxMarks = (evaluated.coerceAtLeast(1)) * marksPerCorrect
        val attempted = correct + wrong
        val acc = if (attempted > 0) ((correct.toDouble() / attempted) * 100).roundToInt() else 0
        val pct = if (maxMarks > 0) ((net / maxMarks) * 100).roundToInt() else 0

        return OmrScoreReport(
            totalQuestions = rows.size,
            evaluatedCount = evaluated,
            correct = correct,
            wrong = wrong,
            blank = blank,
            doubleMarked = doubleMarked,
            missingKey = missingKey,
            positiveMarks = positive,
            negativePenalty = penalty,
            netScore = net,
            maxMarks = maxMarks,
            accuracyPercent = acc,
            scorePercent = pct
        )
    }
}
