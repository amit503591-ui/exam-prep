package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import androidx.core.content.FileProvider
import com.example.ui.state.ActivePaperSession
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object ScorecardSharer {

    fun shareScorecard(context: Context, session: ActivePaperSession): Result<Unit> = runCatching {
        val width = 1080
        val baseHeight = 1120
        val extraRows = session.subjectBreakdown.take(6).size * 68
        val height = baseHeight + extraRows

        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Warm editorial paper background
        canvas.drawColor(Color.parseColor("#F7F4ED"))

        // Top navy hero card
        val heroRect = RectF(48f, 48f, width - 48f, 420f)
        val heroPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 48f, width.toFloat(), 420f,
                Color.parseColor("#162A4C"),
                Color.parseColor("#0D1B34"),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRoundRect(heroRect, 36f, 36f, heroPaint)

        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#F3DEC7")
            textSize = 30f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("DAILYPULSE · SCORECARD", 96f, 118f, labelPaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 44f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val title = session.paper.title.take(36)
        canvas.drawText(title, 96f, 184f, titlePaint)

        val maxMarks = session.questions.size * session.paper.marksPerCorrect
        val scorePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 108f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val scoreStr = String.format(Locale.US, "%.2f", session.finalScore)
        canvas.drawText(scoreStr, 96f, 318f, scorePaint)

        val maxPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#C7D4EC")
            textSize = 40f
        }
        canvas.drawText("/ ${String.format(Locale.US, "%.0f", maxMarks)} marks", 96f + scorePaint.measureText(scoreStr) + 18f, 312f, maxPaint)

        val dateStr = SimpleDateFormat("dd MMM yyyy · hh:mm a", Locale.US).format(Date())
        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#9FB4D6")
            textSize = 28f
        }
        canvas.drawText("${session.paper.exam}  •  $dateStr", 96f, 378f, metaPaint)

        // Stat grid card
        val totalAttempted = session.correctCount + session.wrongCount
        val accuracy = if (totalAttempted > 0) (session.correctCount * 100) / totalAttempted else 0
        val avgSec = if (session.questions.isNotEmpty()) {
            session.questionTimeSeconds.values.sum() / session.questions.size
        } else 0

        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 3f
            color = Color.parseColor("#E5DDD0")
        }

        val stats = listOf(
            Triple("Correct", "${session.correctCount}", "#1A6B5C"),
            Triple("Wrong", "${session.wrongCount}", "#B3261E"),
            Triple("Skipped", "${session.unattemptedCount}", "#5B616D"),
            Triple("Accuracy", "$accuracy%", "#162A4C"),
            Triple("Avg Time", "${avgSec}s/Q", "#D9622B"),
            Triple("Penalty", "-${String.format(Locale.US, "%.2f", session.negativePenalty)}", "#7F3416")
        )

        val boxW = (width - 96f - 48f) / 3f
        val boxH = 156f
        stats.forEachIndexed { idx, (label, value, hex) ->
            val col = idx % 3
            val row = idx / 3
            val left = 48f + col * (boxW + 24f)
            val top = 468f + row * (boxH + 24f)
            val rect = RectF(left, top, left + boxW, top + boxH)
            canvas.drawRoundRect(rect, 24f, 24f, cardPaint)
            canvas.drawRoundRect(rect, 24f, 24f, borderPaint)

            val vPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor(hex)
                textSize = 50f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val lPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#5B616D")
                textSize = 26f
            }
            canvas.drawText(value, left + 28f, top + 78f, vPaint)
            canvas.drawText(label, left + 28f, top + 122f, lPaint)
        }

        // Subject breakdown section
        var y = 860f
        if (session.subjectBreakdown.isNotEmpty()) {
            val secTitle = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#17191E")
                textSize = 36f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            canvas.drawText("Section Breakdown", 56f, y, secTitle)
            y += 32f

            val bgBar = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#E5DDD0") }
            val fgBar = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#1A6B5C") }
            val rowText = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#17191E")
                textSize = 28f
            }

            session.subjectBreakdown.take(6).forEach { s ->
                y += 62f
                val pct = if (s.total > 0) s.correct.toFloat() / s.total else 0f
                canvas.drawText(s.subject.take(22), 56f, y - 16f, rowText)
                val rightStr = "${s.correct}/${s.total}"
                canvas.drawText(rightStr, width - 56f - rowText.measureText(rightStr), y - 16f, rowText)
                canvas.drawRoundRect(RectF(56f, y - 2f, width - 56f, y + 14f), 8f, 8f, bgBar)
                canvas.drawRoundRect(
                    RectF(56f, y - 2f, 56f + (width - 112f) * pct, y + 14f),
                    8f,
                    8f,
                    fgBar
                )
            }
        }

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#6B7280")
            textSize = 26f
        }
        canvas.drawText("Generated offline by DailyPulse · Exam Prep & Mock Test Engine", 56f, height - 48f, footerPaint)

        val outDir = File(context.cacheDir, "digests").apply { mkdirs() }
        val safeName = session.paper.id.replace(Regex("[^a-zA-Z0-9_]"), "_")
        val outFile = File(outDir, "scorecard_$safeName.png")
        FileOutputStream(outFile).use { fos ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 95, fos)
        }
        bitmap.recycle()

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(
                Intent.EXTRA_TEXT,
                "DailyPulse Scorecard: ${session.paper.title} — $scoreStr / ${String.format(Locale.US, "%.0f", maxMarks)} ($accuracy% accuracy)"
            )
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(
            Intent.createChooser(shareIntent, "Share Scorecard Image").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }
}
