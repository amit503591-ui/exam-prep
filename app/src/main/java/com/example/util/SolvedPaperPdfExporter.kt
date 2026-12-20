package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.example.ui.state.ActivePaperSession
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object SolvedPaperPdfExporter {

    fun exportAndShare(context: Context, session: ActivePaperSession): Result<File> = runCatching {
        val doc = PdfDocument()
        val pageWidth = 595
        val pageHeight = 842
        val margin = 40f
        val maxWidth = pageWidth - margin * 2

        val titlePaint = Paint().apply {
            color = Color.parseColor("#162A4C")
            textSize = 18f
            isFakeBoldText = true
        }
        val subtitlePaint = Paint().apply {
            color = Color.parseColor("#5B616D")
            textSize = 10.5f
        }
        val headingPaint = Paint().apply {
            color = Color.parseColor("#17191E")
            textSize = 11f
            isFakeBoldText = true
        }
        val bodyPaint = Paint().apply {
            color = Color.parseColor("#1F2937")
            textSize = 9.5f
        }
        val correctPaint = Paint().apply {
            color = Color.parseColor("#1A6B5C")
            textSize = 9.5f
            isFakeBoldText = true
        }
        val wrongPaint = Paint().apply {
            color = Color.parseColor("#B3261E")
            textSize = 9.5f
            isFakeBoldText = true
        }
        val rulePaint = Paint().apply {
            color = Color.parseColor("#D6CFC2")
            strokeWidth = 0.8f
        }

        var pageNum = 1
        var page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
        var canvas = page.canvas
        var y = 46f

        fun newPage() {
            doc.finishPage(page)
            pageNum++
            page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
            canvas = page.canvas
            y = 44f
        }

        fun ensureSpace(needed: Float) {
            if (y + needed > pageHeight - 44f) newPage()
        }

        fun drawWrapped(text: String, paint: Paint, lineHeight: Float = 13f) {
            val words = text.replace("\n", " \n ").split(" ")
            var line = ""
            for (word in words) {
                if (word == "\n") {
                    ensureSpace(lineHeight)
                    canvas.drawText(line, margin, y, paint)
                    y += lineHeight
                    line = ""
                    continue
                }
                val candidate = if (line.isEmpty()) word else "$line $word"
                if (paint.measureText(candidate) > maxWidth) {
                    ensureSpace(lineHeight)
                    canvas.drawText(line, margin, y, paint)
                    y += lineHeight
                    line = word
                } else {
                    line = candidate
                }
            }
            if (line.isNotEmpty()) {
                ensureSpace(lineHeight)
                canvas.drawText(line, margin, y, paint)
                y += lineHeight
            }
        }

        val maxMarks = session.questions.size * session.paper.marksPerCorrect
        val dateStr = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(Date())
        canvas.drawText("DailyPulse · Solved Paper & Answer Key", margin, y, titlePaint)
        y += 18f
        drawWrapped("${session.paper.title} (${session.paper.exam})", headingPaint, 14f)
        drawWrapped(
            "Score: ${String.format(Locale.US, "%.2f", session.finalScore)} / ${String.format(Locale.US, "%.0f", maxMarks)}  ·  Correct: ${session.correctCount}  ·  Wrong: ${session.wrongCount}  ·  Skipped: ${session.unattemptedCount}  ·  $dateStr",
            subtitlePaint,
            13f
        )
        y += 6f
        canvas.drawLine(margin, y, pageWidth - margin, y, rulePaint)
        y += 14f

        val letters = listOf("A", "B", "C", "D")
        session.questions.forEachIndexed { idx, q ->
            ensureSpace(88f)
            val chosen = session.selectedAnswers[q.id]
            val spentSec = session.questionTimeSeconds[q.id] ?: 0
            drawWrapped("Q${idx + 1}. [${q.subject} · ${spentSec}s] ${q.questionText}", headingPaint, 13.5f)

            val options = listOf(q.optionA, q.optionB, q.optionC, q.optionD)
            options.forEachIndexed { oIdx, opt ->
                val p = when {
                    oIdx == q.correctIndex -> correctPaint
                    oIdx == chosen && chosen != q.correctIndex -> wrongPaint
                    else -> bodyPaint
                }
                val marker = when {
                    oIdx == q.correctIndex -> "✓"
                    oIdx == chosen && chosen != q.correctIndex -> "✗"
                    else -> " "
                }
                drawWrapped("  $marker ${letters[oIdx]}) $opt", p, 12.5f)
            }

            val status = when {
                chosen == null -> "Skipped · Correct: ${letters[q.correctIndex]}"
                chosen == q.correctIndex -> "Your Answer: ${letters[chosen]} (Correct)"
                else -> "Your Answer: ${letters[chosen]} (Wrong) · Correct: ${letters[q.correctIndex]}"
            }
            drawWrapped(status, if (chosen == q.correctIndex) correctPaint else if (chosen == null) subtitlePaint else wrongPaint, 12.5f)
            drawWrapped("Explanation: ${q.explanation}", subtitlePaint, 12f)
            y += 6f
            canvas.drawLine(margin, y, pageWidth - margin, y, rulePaint)
            y += 12f
        }

        doc.finishPage(page)

        val outDir = File(context.cacheDir, "digests").apply { mkdirs() }
        val safeName = session.paper.id.replace(Regex("[^a-zA-Z0-9_]"), "_")
        val file = File(outDir, "solved_${safeName}.pdf")
        FileOutputStream(file).use { doc.writeTo(it) }
        doc.close()

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Solved Paper: ${session.paper.title}")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(
            Intent.createChooser(shareIntent, "Share Solved Paper PDF").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
        file
    }
}
