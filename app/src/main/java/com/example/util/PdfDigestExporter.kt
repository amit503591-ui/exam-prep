package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.data.local.CurrentAffairEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object PdfDigestExporter {
    suspend fun exportAndShare(
        context: Context,
        title: String,
        subtitle: String,
        items: List<CurrentAffairEntity>
    ): Result<File> = withContext(Dispatchers.IO) {
        try {
            val pageWidth = 595 // A4 width at 72 dpi
            val pageHeight = 842 // A4 height at 72 dpi
            val margin = 42f
            val contentWidth = (pageWidth - margin * 2).toInt()

            val pdf = PdfDocument()
            var pageNumber = 1
            var page = pdf.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
            var canvas = page.canvas
            var y = margin

            val headerBgPaint = Paint().apply { color = Color.rgb(22, 42, 76) }
            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                textSize = 18f
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            val subPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(240, 198, 130)
                textSize = 10.5f
            }
            val sectionPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(217, 98, 43)
                textSize = 10f
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            }
            val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(24, 30, 42)
                textSize = 11f
            }
            val metaPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(100, 110, 125)
                textSize = 9f
            }
            val linePaint = Paint().apply {
                color = Color.rgb(225, 220, 208)
                strokeWidth = 1f
            }

            // Cover Header Block
            canvas.drawRoundRect(margin, y, pageWidth - margin, y + 72f, 12f, 12f, headerBgPaint)
            canvas.drawText(title, margin + 18f, y + 32f, titlePaint)
            canvas.drawText(subtitle, margin + 18f, y + 52f, subPaint)
            y += 94f

            items.forEachIndexed { idx, item ->
                val textLayout = StaticLayout.Builder
                    .obtain("${idx + 1}. ${item.oneLiner}", 0, "${idx + 1}. ${item.oneLiner}".length, bodyPaint, contentWidth)
                    .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                    .setLineSpacing(2f, 1.1f)
                    .build()

                val neededHeight = 16f + textLayout.height + 24f
                if (y + neededHeight > pageHeight - margin - 20f) {
                    canvas.drawText("DailyPulse Offline Digest · Page $pageNumber", margin, pageHeight - 20f, metaPaint)
                    pdf.finishPage(page)
                    pageNumber++
                    page = pdf.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
                    canvas = page.canvas
                    y = margin
                }

                canvas.drawText("${item.dateIso}  ·  ${item.category.uppercase()}", margin, y, sectionPaint)
                y += 8f
                canvas.save()
                canvas.translate(margin, y)
                textLayout.draw(canvas)
                canvas.restore()
                y += textLayout.height + 12f

                canvas.drawText("Exams: ${item.examTags.replace(",", " · ")}  |  Source: ${item.source}", margin, y, metaPaint)
                y += 8f
                canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
                y += 16f
            }

            canvas.drawText("DailyPulse Offline Digest · Page $pageNumber", margin, pageHeight - 20f, metaPaint)
            pdf.finishPage(page)

            val dir = File(context.cacheDir, "digests").apply { mkdirs() }
            val safeName = title.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
            val outFile = File(dir, "${safeName}.pdf")
            FileOutputStream(outFile).use { pdf.writeTo(it) }
            pdf.close()

            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, title)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            val chooser = Intent.createChooser(shareIntent, "Share PDF Digest").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
            Result.success(outFile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
