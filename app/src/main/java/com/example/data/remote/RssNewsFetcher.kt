package com.example.data.remote

import android.util.Xml
import com.example.data.local.CurrentAffairEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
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
    val defaultCategory: String,
    val region: String = "India"
)

data class FeedSyncResult(
    val fetchedItems: List<CurrentAffairEntity>,
    val successfulFeeds: Int,
    val totalFeeds: Int,
    val duplicatesRemoved: Int,
    val errorMessage: String? = null
)

class RssNewsFetcher {
    private val client = OkHttpClient.Builder()
        .connectTimeout(6, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .followRedirects(true)
        .followSslRedirects(true)
        .build()

    /** 54 curated public HTTPS RSS/Atom feeds (EN + HI) covering National, Polity, Economy, Sci-Tech, Defence, Environment, Awards, Sports, Exams & World. */
    val sources: List<FeedSource> = listOf(
        // National & Governance (12)
        FeedSource("The Hindu National", "https://www.thehindu.com/news/national/feeder/default.rss", "National", "India"),
        FeedSource("Indian Express India", "https://indianexpress.com/section/india/feed/", "National", "India"),
        FeedSource("Times of India", "https://timesofindia.indiatimes.com/rssfeeds/-2128936835.cms", "National", "India"),
        FeedSource("NDTV India", "https://feeds.feedburner.com/ndtvnews-india-news", "National", "India"),
        FeedSource("Hindustan Times", "https://www.hindustantimes.com/feeds/rss/india-news/rssfeed.xml", "National", "India"),
        FeedSource("Deccan Herald", "https://www.deccanherald.com/india.rss", "National", "India"),
        FeedSource("India Today National", "https://www.indiatoday.in/rss/1206578", "National", "India"),
        FeedSource("Scroll India", "https://scroll.in/feeds/feed.rss", "National", "India"),
        FeedSource("LiveMint News", "https://www.livemint.com/rss/news", "National", "India"),
        FeedSource("PIB / Govt India News", "https://news.google.com/rss/search?q=site:pib.gov.in&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("Supreme Court & Polity", "https://news.google.com/rss/search?q=Supreme+Court+of+India+OR+Constitution+Bench+OR+Parliament+Bill&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("Govt Schemes & Yojanas", "https://news.google.com/rss/search?q=PM+Yojana+OR+Union+Cabinet+approved+scheme+India&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),

        // Exams, Jobs & Education (5)
        FeedSource("India Education & Exams", "https://news.google.com/rss/search?q=UPSC+OR+SSC+OR+RPSC+OR+NCERT+exam+India&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("Indian Express Education", "https://indianexpress.com/section/education/feed/", "National", "India"),
        FeedSource("NDTV Education", "https://feeds.feedburner.com/ndtvnews-latest", "National", "India"),
        FeedSource("Govt Job Alerts", "https://news.google.com/rss/search?q=SSC+OR+UPSC+OR+IBPS+OR+RRB+recruitment+notification+2026&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("State PSC & Teaching", "https://news.google.com/rss/search?q=RPSC+OR+UPPSC+OR+BPSC+OR+CTET+OR+REET+notification&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),

        // Economy, Banking & Business (9)
        FeedSource("BBC Business", "https://feeds.bbci.co.uk/news/business/rss.xml", "Economy", "Global"),
        FeedSource("The Hindu Business", "https://www.thehindu.com/business/Economy/feeder/default.rss", "Economy", "India"),
        FeedSource("Economic Times", "https://economictimes.indiatimes.com/news/economy/rssfeeds/1373380680.cms", "Economy", "India"),
        FeedSource("LiveMint Economy", "https://www.livemint.com/rss/economy", "Economy", "India"),
        FeedSource("Business Standard", "https://www.business-standard.com/rss/economy-policy-102.rss", "Economy", "India"),
        FeedSource("Financial Express", "https://www.financialexpress.com/economy/feed/", "Economy", "India"),
        FeedSource("Moneycontrol Economy", "https://www.moneycontrol.com/rss/economy.xml", "Economy", "India"),
        FeedSource("RBI & Banking Updates", "https://news.google.com/rss/search?q=RBI+monetary+policy+OR+India+GDP+inflation&hl=en-IN&gl=IN&ceid=IN:en", "Economy", "India"),
        FeedSource("SEBI & GST Policy", "https://news.google.com/rss/search?q=SEBI+OR+GST+Council+OR+Union+Budget+India&hl=en-IN&gl=IN&ceid=IN:en", "Economy", "India"),

        // Science, Space, Health & Tech (10)
        FeedSource("BBC Science", "https://feeds.bbci.co.uk/news/science_and_environment/rss.xml", "Science & Tech", "Global"),
        FeedSource("The Hindu Sci-Tech", "https://www.thehindu.com/sci-tech/science/feeder/default.rss", "Science & Tech", "India"),
        FeedSource("NASA Breaking News", "https://www.nasa.gov/rss/dyn/breaking_news.rss", "Science & Tech", "Global"),
        FeedSource("ScienceDaily", "https://www.sciencedaily.com/rss/top/science.xml", "Science & Tech", "Global"),
        FeedSource("Phys.org", "https://phys.org/rss-feed/", "Science & Tech", "Global"),
        FeedSource("Ars Technica Science", "https://feeds.arstechnica.com/arstechnica/science", "Science & Tech", "Global"),
        FeedSource("BBC Technology", "https://feeds.bbci.co.uk/news/technology/rss.xml", "Science & Tech", "Global"),
        FeedSource("ISRO & Space Updates", "https://news.google.com/rss/search?q=ISRO+satellite+OR+mission+India&hl=en-IN&gl=IN&ceid=IN:en", "Science & Tech", "India"),
        FeedSource("AI & Semiconductor India", "https://news.google.com/rss/search?q=India+semiconductor+OR+quantum+mission+OR+AI+mission&hl=en-IN&gl=IN&ceid=IN:en", "Science & Tech", "India"),
        FeedSource("WHO & Public Health", "https://news.google.com/rss/search?q=WHO+OR+ICMR+vaccine+OR+health+report+India&hl=en-IN&gl=IN&ceid=IN:en", "Science & Tech", "Global"),

        // World & International Diplomacy (7)
        FeedSource("BBC World", "https://feeds.bbci.co.uk/news/world/rss.xml", "International", "Global"),
        FeedSource("Al Jazeera", "https://www.aljazeera.com/xml/rss/all.xml", "International", "Global"),
        FeedSource("UN News Global", "https://news.un.org/feed/subscribe/en/news/all/rss.xml", "International", "Global"),
        FeedSource("NPR World", "https://feeds.npr.org/1004/rss.xml", "International", "Global"),
        FeedSource("DW World", "https://rss.dw.com/rdf/rss-en-world", "International", "Global"),
        FeedSource("The Guardian World", "https://www.theguardian.com/world/rss", "International", "Global"),
        FeedSource("India Foreign Policy", "https://news.google.com/rss/search?q=MEA+India+bilateral+summit+BRICS+G20+QUAD&hl=en-IN&gl=IN&ceid=IN:en", "International", "India"),

        // Environment, Defence, Awards & Sports (7)
        FeedSource("Guardian Environment", "https://www.theguardian.com/environment/rss", "Environment", "Global"),
        FeedSource("Climate & Energy India", "https://news.google.com/rss/search?q=Ramsar+OR+tiger+reserve+OR+solar+renewable+India&hl=en-IN&gl=IN&ceid=IN:en", "Environment", "India"),
        FeedSource("Indian Defence Brief", "https://news.google.com/rss/search?q=DRDO+OR+Indian+Navy+OR+Indian+Air+Force+exercise&hl=en-IN&gl=IN&ceid=IN:en", "Defence", "India"),
        FeedSource("BBC Sport", "https://feeds.bbci.co.uk/sport/rss.xml", "Sports", "Global"),
        FeedSource("Indian Sports & Medals", "https://news.google.com/rss/search?q=India+gold+medal+OR+world+championship+OR+chess+cricket&hl=en-IN&gl=IN&ceid=IN:en", "Sports", "India"),
        FeedSource("Awards & Honours", "https://news.google.com/rss/search?q=Padma+OR+Bharat+Ratna+OR+Nobel+Prize+OR+Booker+award&hl=en-IN&gl=IN&ceid=IN:en", "Awards", "Global"),
        FeedSource("Heritage & UNESCO", "https://news.google.com/rss/search?q=UNESCO+heritage+site+OR+GI+tag+India&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),

        // Hindi Current Affairs Feeds (4)
        FeedSource("BBC Hindi", "https://feeds.bbci.co.uk/hindi/rss.xml", "National", "India-HI"),
        FeedSource("Amar Ujala National", "https://www.amarujala.com/rss/india-news.xml", "National", "India-HI"),
        FeedSource(
            "PIB Hindi Updates",
            "https://news.google.com/rss/search?q=PIB+India+%E0%A4%AF%E0%A5%8B%E0%A4%9C%E0%A4%A8%E0%A4%BE+OR+%E0%A4%AE%E0%A4%82%E0%A4%A4%E0%A5%8D%E0%A4%B0%E0%A4%BF%E0%A4%AE%E0%A4%82%E0%A4%A1%E0%A4%B2&hl=hi&gl=IN&ceid=IN:hi",
            "National",
            "India-HI"
        ),
        FeedSource(
            "Hindi Exam & GK News",
            "https://news.google.com/rss/search?q=UPSC+OR+SSC+OR+RPSC+%E0%A4%95%E0%A4%B0%E0%A5%87%E0%A4%82%E0%A4%9F+%E0%A4%85%E0%A4%AB%E0%A5%87%E0%A4%AF%E0%A4%B0%E0%A5%8D%E0%A4%B8&hl=hi&gl=IN&ceid=IN:hi",
            "National",
            "India-HI"
        ),
        // Extra National, State PSC & Legal Feeds (8)
        FeedSource("Dainik Jagran National", "https://news.google.com/rss/search?q=site:jagran.com+India+news&hl=hi&gl=IN&ceid=IN:hi", "National", "India-HI"),
        FeedSource("Navbharat Times India", "https://navbharattimes.indiatimes.com/india/rssfeedsection/1564454.cms", "National", "India-HI"),
        FeedSource("Rajasthan GK & RPSC News", "https://news.google.com/rss/search?q=Rajasthan+RPSC+OR+RSMSSB+OR+Jaipur+cabinet+scheme&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("UP & Bihar Govt News", "https://news.google.com/rss/search?q=UPPSC+OR+BPSC+OR+Uttar+Pradesh+OR+Bihar+govt+scheme&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("MP, MH & South State PSC", "https://news.google.com/rss/search?q=MPPSC+OR+MPSC+OR+TNPSC+OR+KPSC+exam+policy&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("PRS Legislative & Bills", "https://news.google.com/rss/search?q=site:prsindia.org+OR+Lok+Sabha+Bill+passed+India&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("LiveLaw Supreme Court", "https://www.livelaw.in/google_feeds.xml", "National", "India"),
        FeedSource("Bar & Bench Legal", "https://www.barandbench.com/feed", "National", "India"),
        // Extra Economy, Agriculture & Policy (6)
        FeedSource("Economic Times Markets", "https://economictimes.indiatimes.com/markets/rssfeeds/1977021501.cms", "Economy", "India"),
        FeedSource("Down To Earth Environment", "https://www.downtoearth.org.in/rss", "Environment", "India"),
        FeedSource("Agriculture & Rural India", "https://news.google.com/rss/search?q=MSP+crops+OR+PM+Kisan+OR+ICAR+agriculture+India&hl=en-IN&gl=IN&ceid=IN:en", "Economy", "India"),
        FeedSource("NITI Aayog & Reports", "https://news.google.com/rss/search?q=NITI+Aayog+index+OR+Economic+Survey+OR+IMF+World+Bank+India&hl=en-IN&gl=IN&ceid=IN:en", "Economy", "India"),
        FeedSource("Railways & Infra India", "https://news.google.com/rss/search?q=Indian+Railways+Vande+Bharat+OR+NHAI+expressway+India&hl=en-IN&gl=IN&ceid=IN:en", "National", "India"),
        FeedSource("DPI & Digital India", "https://news.google.com/rss/search?q=UPI+NPCI+OR+ONDC+OR+Digital+India+RBI+CBDC&hl=en-IN&gl=IN&ceid=IN:en", "Economy", "India"),
        // Extra Science, Space, Defence & Cyber (6)
        FeedSource("MIT Tech Review", "https://www.technologyreview.com/feed/", "Science & Tech", "Global"),
        FeedSource("Space.com News", "https://www.space.com/feeds/all", "Science & Tech", "Global"),
        FeedSource("CERT-In & Cybersecurity", "https://news.google.com/rss/search?q=CERT-In+OR+cybersecurity+OR+5G+6G+India&hl=en-IN&gl=IN&ceid=IN:en", "Science & Tech", "India"),
        FeedSource("CSIR & Biotech India", "https://news.google.com/rss/search?q=CSIR+OR+DBT+biotech+OR+green+hydrogen+India&hl=en-IN&gl=IN&ceid=IN:en", "Science & Tech", "India"),
        FeedSource("Indian Army & Air Force", "https://news.google.com/rss/search?q=Indian+Army+Tejas+OR+Agni+OR+BrahMos+HAL+defence&hl=en-IN&gl=IN&ceid=IN:en", "Defence", "India"),
        FeedSource("Defence Research & Maritime", "https://news.google.com/rss/search?q=INS+Vikrant+OR+submarine+OR+coast+guard+exercise+India&hl=en-IN&gl=IN&ceid=IN:en", "Defence", "India"),
        // Extra World, Sports, Awards & Hindi Jobs (8)
        FeedSource("Reuters World via Google", "https://news.google.com/rss/search?q=site:reuters.com+world+economy+summit&hl=en-IN&gl=IN&ceid=IN:en", "International", "Global"),
        FeedSource("France 24 English", "https://www.france24.com/en/rss", "International", "Global"),
        FeedSource("UN Climate & COP", "https://news.google.com/rss/search?q=UNFCCC+OR+COP+climate+OR+IPCC+report&hl=en-IN&gl=IN&ceid=IN:en", "Environment", "Global"),
        FeedSource("The Hindu Sport", "https://www.thehindu.com/sport/feeder/default.rss", "Sports", "India"),
        FeedSource("Olympics & Athletics India", "https://news.google.com/rss/search?q=Olympic+OR+Asian+Games+OR+Commonwealth+India+athlete&hl=en-IN&gl=IN&ceid=IN:en", "Sports", "India"),
        FeedSource("Literature & Cinema Awards", "https://news.google.com/rss/search?q=Jnanpith+OR+Sahitya+Akademi+OR+National+Film+Awards+India&hl=en-IN&gl=IN&ceid=IN:en", "Awards", "India"),
        FeedSource("Hindi Vigyan & Economy", "https://news.google.com/rss/search?q=ISRO+OR+RBI+%E0%A4%AD%E0%A4%BE%E0%A4%B0%E0%A4%A4+%E0%A4%B5%E0%A4%BF%E0%A4%9C%E0%A5%8D%E0%A4%9E%E0%A4%BE%E0%A4%A8+%E0%A4%85%E0%A4%B0%E0%A5%8D%E0%A4%A5%E0%A4%B5%E0%A5%8D%E0%A4%AF%E0%A4%B5%E0%A4%B8%E0%A5%8D%E0%A4%A5%E0%A4%BE&hl=hi&gl=IN&ceid=IN:hi", "Science & Tech", "India-HI"),
        FeedSource("Hindi Sarkari Naukri Alerts", "https://news.google.com/rss/search?q=%E0%A4%B8%E0%A4%B0%E0%A4%95%E0%A4%BE%E0%A4%B0%E0%A5%80+%E0%A4%A8%E0%A5%8C%E0%A4%95%E0%A4%B0%E0%A5%80+%E0%A4%AD%E0%A4%B0%E0%A5%8D%E0%A4%A4%E0%A5%80+2026+2027&hl=hi&gl=IN&ceid=IN:hi", "National", "India-HI")
    )

    suspend fun fetchDailyOneLiners(existingTitles: Set<String> = emptySet()): FeedSyncResult = withContext(Dispatchers.IO) {
        val semaphore = Semaphore(8)
        val perSourceResults = coroutineScope {
            sources.map { source ->
                async {
                    semaphore.withPermit { fetchSingleSource(source) }
                }
            }.awaitAll()
        }

        val succeeded = perSourceResults.count { it.items.isNotEmpty() }
        val lastError = perSourceResults.firstOrNull { it.error != null }?.error
        val allRaw = perSourceResults.flatMap { it.items }
            .sortedByDescending { it.createdAtMillis }

        val (deduped, duplicatesRemoved) = deduplicateItems(allRaw, existingTitles)

        FeedSyncResult(
            fetchedItems = deduped,
            successfulFeeds = succeeded,
            totalFeeds = sources.size,
            duplicatesRemoved = duplicatesRemoved,
            errorMessage = if (succeeded == 0) (lastError ?: "Could not reach news feeds") else null
        )
    }

    private data class SingleFetch(
        val source: FeedSource,
        val items: List<CurrentAffairEntity>,
        val error: String? = null
    )

    private fun fetchSingleSource(source: FeedSource): SingleFetch {
        if (!source.url.startsWith("https://")) {
            return SingleFetch(source, emptyList(), "Skipped insecure feed URL")
        }
        return try {
            val request = Request.Builder()
                .url(source.url)
                .header("User-Agent", "DailyPulseExamPrep/2.1 (+https://github.com/amit503591-ui/exam-prep)")
                .build()
            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@use SingleFetch(source, emptyList(), "${source.name} returned HTTP ${response.code}")
                }
                val xml = response.body?.string().orEmpty()
                if (xml.isBlank()) {
                    return@use SingleFetch(source, emptyList(), "${source.name} returned empty feed")
                }
                val parsed = parseRssOrAtom(xml, source).take(10)
                SingleFetch(source, parsed)
            }
        } catch (e: Exception) {
            SingleFetch(source, emptyList(), e.localizedMessage ?: "Network unavailable")
        }
    }

    /** Multi-layer deduplication: exact ID, canonical URL, normalized title, and Jaccard token similarity. */
    private fun deduplicateItems(
        candidates: List<CurrentAffairEntity>,
        existingTitles: Set<String>
    ): Pair<List<CurrentAffairEntity>, Int> {
        val seenIds = mutableSetOf<String>()
        val seenUrls = mutableSetOf<String>()
        val seenNormalizedTitles = mutableSetOf<String>()
        val seenTokenSets = mutableListOf<Set<String>>()

        // Seed duplicate detector with existing cached database titles
        for (raw in existingTitles) {
            val norm = normalizeTitle(raw)
            if (norm.length >= 10) {
                seenNormalizedTitles.add(norm)
                val tokens = significantTokens(norm)
                if (tokens.size >= 3) seenTokenSets.add(tokens)
            }
        }

        val accepted = mutableListOf<CurrentAffairEntity>()
        var dupCount = 0

        for (item in candidates) {
            val normTitle = normalizeTitle(item.title)
            val canonUrl = canonicalizeUrl(item.sourceUrl)
            val tokens = significantTokens(normTitle)

            val isExactDup = item.id in seenIds ||
                (canonUrl.isNotBlank() && canonUrl in seenUrls) ||
                normTitle in seenNormalizedTitles

            val isNearDup = !isExactDup && tokens.size >= 4 && seenTokenSets.any { existing ->
                jaccard(tokens, existing) >= 0.72
            }

            if (isExactDup || isNearDup) {
                dupCount++
                continue
            }

            seenIds.add(item.id)
            if (canonUrl.isNotBlank()) seenUrls.add(canonUrl)
            seenNormalizedTitles.add(normTitle)
            if (tokens.size >= 3) seenTokenSets.add(tokens)
            accepted.add(item)
        }
        return accepted to dupCount
    }

    private fun parseRssOrAtom(xml: String, source: FeedSource): List<CurrentAffairEntity> {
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
                    if (currentTag == "item" || currentTag == "entry") {
                        insideItem = true
                        title = ""
                        description = ""
                        link = ""
                        pubDate = ""
                    } else if (insideItem && currentTag == "link") {
                        val href = parser.getAttributeValue(null, "href")
                        if (!href.isNullOrBlank()) {
                            link = href
                        }
                    }
                }
                XmlPullParser.TEXT -> {
                    if (insideItem) {
                        val txt = parser.text ?: ""
                        when (currentTag) {
                            "title" -> title += txt
                            "description", "summary", "content" -> if (description.length < 1200) description += txt
                            "link" -> if (link.isBlank()) link += txt
                            "pubdate", "updated", "published", "dc:date" -> if (pubDate.isBlank()) pubDate += txt
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    val tag = parser.name.lowercase(Locale.US)
                    if ((tag == "item" || tag == "entry") && insideItem) {
                        insideItem = false
                        val cleanTitle = stripPublisherSuffix(cleanHtml(title))
                        val cleanDesc = cleanHtml(description)
                        if (cleanTitle.length >= 14) {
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
        val normalized = normalizeTitle(title)
        val id = "live_" + sha256(normalized).take(16)
        val safeLink = if (link.startsWith("https://")) link else ""

        return CurrentAffairEntity(
            id = id,
            title = title,
            oneLiner = oneLiner,
            detail = if (desc.length > oneLiner.length) desc else "$oneLiner\n\nSynced from ${source.name} (${source.region}) and cached offline for revision.",
            dateIso = dateIso,
            weekKey = weekKey,
            weekLabel = weekLabel,
            monthKey = monthKey,
            monthLabel = monthLabel,
            year = year,
            category = category,
            examTags = examTags,
            source = source.name,
            sourceUrl = safeLink,
            isFromLiveFeed = true,
            createdAtMillis = date.time
        )
    }

    private fun stripPublisherSuffix(title: String): String {
        val idxDash = title.lastIndexOf(" - ")
        if (idxDash > 24) return title.substring(0, idxDash).trim()
        val idxPipe = title.lastIndexOf(" | ")
        if (idxPipe > 24) return title.substring(0, idxPipe).trim()
        return title.trim()
    }

    fun normalizeTitle(title: String): String =
        stripPublisherSuffix(title)
            .lowercase(Locale.US)
            .replace(Regex("[^a-z0-9\\u0900-\\u097F\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

    private fun canonicalizeUrl(raw: String): String {
        if (!raw.startsWith("https://")) return ""
        val noQuery = raw.substringBefore('?').substringBefore('#').trimEnd('/')
        return noQuery.lowercase(Locale.US)
    }

    private val stopWords = setOf(
        "the", "and", "for", "with", "that", "this", "from", "are", "was", "were",
        "has", "have", "had", "will", "into", "over", "after", "about", "says", "said",
        "new", "india", "indian", "news", "latest", "report", "today", "amid"
    )

    private fun significantTokens(normalized: String): Set<String> =
        normalized.split(' ')
            .filter { it.length >= 3 && it !in stopWords }
            .toSet()

    private fun jaccard(a: Set<String>, b: Set<String>): Double {
        if (a.isEmpty() || b.isEmpty()) return 0.0
        val intersection = a.count { it in b }
        val union = a.size + b.size - intersection
        return if (union == 0) 0.0 else intersection.toDouble() / union.toDouble()
    }

    private fun classifyCategory(text: String, fallback: String): String {
        val lower = text.lowercase(Locale.US)
        return when {
            listOf("isro", "nasa", "space", "satellite", "quantum", "vaccine", "ai ", "research", "science", "solar", "drdo tech", "semiconductor").any { it in lower } -> "Science & Tech"
            listOf("climate", "emission", "carbon", "wildlife", "forest", "flood", "glacier", "renewable", "environment", "cop", "biodiversity").any { it in lower } -> "Environment"
            listOf("army", "navy", "air force", "missile", "defence", "defense", "military", "submarine", "exercise", "drdo").any { it in lower } -> "Defence"
            listOf("rbi", "gdp", "inflation", "bank", "economy", "market", "tariff", "trade", "budget", "currency", "rate", "sensex", "gst").any { it in lower } -> "Economy"
            listOf("olympic", "cricket", "football", "chess", "tennis", "championship", "medal", "cup", "tournament", "athlete").any { it in lower } -> "Sports"
            listOf("nobel", "award", "prize", "honour", "honor", "winner", "booker", "oscar", "padma", "bharat ratna").any { it in lower } -> "Awards"
            listOf("parliament", "supreme court", "minister", "bill", "cabinet", "constitution", "scheme", "yojana", "election").any { it in lower } -> "National"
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
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            "yyyy-MM-dd'T'HH:mm:ssXXX",
            "yyyy-MM-dd"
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
            .replace(Regex("&#(\\d+);")) { m ->
                val code = m.groupValues[1].toIntOrNull()
                if (code != null && code in 32..126) code.toChar().toString() else " "
            }
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun sha256(value: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(value.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
