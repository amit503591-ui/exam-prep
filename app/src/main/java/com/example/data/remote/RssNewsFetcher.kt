package com.example.data.remote

import android.util.Xml
import com.example.data.local.CurrentAffairEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.xmlpull.v1.XmlPullParser
import java.io.StringReader
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

data class FeedSource(
    val name: String,
    val url: String,
    val defaultCategory: String
)

data class FeedSyncResult(
    val fetchedItems: List<CurrentAffairEntity>,
    val successfulFeeds: Int,
    val errorMessage: String? = null
)

class RssNewsFetcher {
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(12, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    private val sources = listOf(
        FeedSource("BBC World", "https://feeds.bbci.co.uk/news/world/rss.xml", "International"),
        FeedSource("BBC Science", "https://feeds.bbci.co.uk/news/science_and_environment/rss.xml", "Science & Tech"),
        FeedSource("BBC Business", "https://feeds.bbci.co.uk/news/business/rss.xml", "Economy"),
        FeedSource("The Hindu", "https://www.thehindu.com/news/national/feeder/default.rss", "National")
    )

    suspend fun fetchDailyOneLiners(): FeedSyncResult = withContext(Dispatchers.IO) {
        val collected = mutableListOf<CurrentAffairEntity>()
        var succeeded = 0
        var lastError: String? = null

        for (source in sources) {
            try {
                val request = Request.Builder()
                    .url(source.url)
                    .header("User-Agent", "DailyPulseExamPrep/1.0")
                    .build()

                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        lastError = "${source.name} returned HTTP ${response.code}"
                        return@use
                    }
                    val xml = response.body?.string().orEmpty()
                    if (xml.isNotBlank()) {
                        val parsed = parseRss(xml, source).take(6)
                        if (parsed.isNotEmpty()) {
                            succeeded++
                            collected.addAll(parsed)
                        }
                    }
                }
            } catch (e: Exception) {
                lastError = e.localizedMessage ?: "Network unavailable"
            }
        }

        FeedSyncResult(
            fetchedItems = collected.distinctBy { it.id },
            successfulFeeds = succeeded,
            errorMessage = if (succeeded == 0) (lastError ?: "Could not reach news feeds") else null
        )
    }

    private fun parseRss(xml: String, source: FeedSource): List<CurrentAffairEntity> {
        val results = mutableListOf<CurrentAffairEntity>()
        val parser = Xml.newPullParser()
        parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, false)
        parser.setInput(StringReader(xml))

        var insideItem = false
        var currentTag = ""
        var title = ""
        var description = ""
        var link = ""
        var pubDate = ""

        var event = parser.eventType
        while (event != XmlPullParser.END_DOCUMENT) {
            when (event) {
                XmlPullParser.START_TAG -> {
                    currentTag = parser.name.lowercase(Locale.US)
                    if (currentTag == "item") {
                        insideItem = true
                        title = ""
                        description = ""
                        link = ""
                        pubDate = ""
                    }
                }
                XmlPullParser.TEXT -> {
                    if (insideItem) {
                        val txt = parser.text ?: ""
                        when (currentTag) {
                            "title" -> title += txt
                            "description" -> description += txt
                            "link" -> link += txt
                            "pubdate" -> pubDate += txt
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    val tag = parser.name.lowercase(Locale.US)
                    if (tag == "item" && insideItem) {
                        insideItem = false
                        val cleanTitle = cleanHtml(title)
                        val cleanDesc = cleanHtml(description)
                        if (cleanTitle.length >= 12) {
                            val date = parsePubDate(pubDate.trim()) ?: Date()
                            results.add(buildEntity(cleanTitle, cleanDesc, link.trim(), date, source))
                        }
                    }
                    currentTag = ""
                }
            }
            event = parser.next()
        }
        return results
    }

    private fun buildEntity(
        title: String,
        desc: String,
        link: String,
        date: Date,
        source: FeedSource
    ): CurrentAffairEntity {
        val cal = Calendar.getInstance().apply { time = date }
        val dateIso = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(date)
        val monthKey = SimpleDateFormat("yyyy-MM", Locale.US).format(date)
        val monthLabel = SimpleDateFormat("MMMM yyyy", Locale.US).format(date)
        val year = cal.get(Calendar.YEAR)
        val weekOfYear = cal.get(Calendar.WEEK_OF_YEAR)
        val weekKey = String.format(Locale.US, "%d-W%02d", year, weekOfYear)

        val startCal = cal.clone() as Calendar
        startCal.set(Calendar.DAY_OF_WEEK, startCal.firstDayOfWeek)
        val endCal = startCal.clone() as Calendar
        endCal.add(Calendar.DAY_OF_YEAR, 6)
        val dayFmt = SimpleDateFormat("MMM d", Locale.US)
        val weekLabel = "Week $weekOfYear · ${dayFmt.format(startCal.time)}–${dayFmt.format(endCal.time)}, $year"

        val oneLiner = if (desc.isNotBlank() && desc.length <= 210) {
            desc
        } else if (desc.length > 210) {
            desc.take(205).substringBeforeLast(' ') + "…"
        } else {
            title
        }

        val category = classifyCategory("$title $desc", source.defaultCategory)
        val examTags = deriveExamTags(category)
        val id = "live_" + sha256("$dateIso|$title").take(14)

        return CurrentAffairEntity(
            id = id,
            title = title,
            oneLiner = oneLiner,
            detail = if (desc.length > oneLiner.length) desc else "$oneLiner\n\nSynced live from ${source.name} and cached offline for exam revision.",
            dateIso = dateIso,
            weekKey = weekKey,
            weekLabel = weekLabel,
            monthKey = monthKey,
            monthLabel = monthLabel,
            year = year,
            category = category,
            examTags = examTags,
            source = source.name,
            sourceUrl = link,
            isFromLiveFeed = true,
            createdAtMillis = date.time
        )
    }

    private fun classifyCategory(text: String, fallback: String): String {
        val lower = text.lowercase(Locale.US)
        return when {
            listOf("isro", "nasa", "space", "satellite", "quantum", "vaccine", "ai ", "research", "science", "solar").any { it in lower } -> "Science & Tech"
            listOf("climate", "emission", "carbon", "wildlife", "forest", "flood", "glacier", "renewable", "environment").any { it in lower } -> "Environment"
            listOf("army", "navy", "air force", "missile", "defence", "defense", "military", "submarine", "exercise").any { it in lower } -> "Defence"
            listOf("rbi", "gdp", "inflation", "bank", "economy", "market", "tariff", "trade", "budget", "currency", "rate").any { it in lower } -> "Economy"
            listOf("olympic", "cricket", "football", "chess", "tennis", "championship", "medal", "cup", "tournament").any { it in lower } -> "Sports"
            listOf("nobel", "award", "prize", "honour", "honor", "winner", "booker", "oscar").any { it in lower } -> "Awards"
            listOf("parliament", "supreme court", "minister", "bill", "cabinet", "constitution", "india").any { it in lower } -> "National"
            else -> fallback
        }
    }

    private fun deriveExamTags(category: String): String = when (category) {
        "Economy" -> "Banking,UPSC,SSC,State PSC"
        "Science & Tech" -> "UPSC,SSC,Railways,Defence"
        "Defence" -> "Defence,UPSC,SSC,Railways"
        "Environment" -> "UPSC,State PSC,SSC"
        "Sports", "Awards" -> "SSC,Railways,Banking,State PSC"
        "National" -> "UPSC,SSC,Railways,State PSC,Defence"
        else -> "UPSC,SSC,Banking,State PSC"
    }

    private fun parsePubDate(raw: String): Date? {
        if (raw.isBlank()) return null
        val patterns = listOf(
            "EEE, dd MMM yyyy HH:mm:ss Z",
            "EEE, dd MMM yyyy HH:mm:ss zzz",
            "yyyy-MM-dd'T'HH:mm:ss'Z'"
        )
        for (p in patterns) {
            try {
                val fmt = SimpleDateFormat(p, Locale.US)
                fmt.timeZone = TimeZone.getTimeZone("UTC")
                return fmt.parse(raw)
            } catch (_: Exception) {
            }
        }
        return null
    }

    private fun cleanHtml(input: String): String {
        return input
            .replace(Regex("<!\\[CDATA\\[(.*?)\\]\\]>", RegexOption.DOT_MATCHES_ALL), "$1")
            .replace(Regex("<[^>]*>"), " ")
            .replace("&amp;", "&")
            .replace("&quot;", "\"")
            .replace("&#39;", "'")
            .replace("&apos;", "'")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&nbsp;", " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun sha256(value: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(value.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
