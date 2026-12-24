package com.example.util

import com.example.data.local.CurrentAffairEntity
import com.example.data.local.MistakeQuestionEntity
import com.example.data.local.PaperQuestionEntity
import com.example.data.local.QuestionPaperEntity
import com.example.data.local.QuestionTelemetryEntity
import java.util.Locale

data class ExpectedQuestionItem(
    val question: PaperQuestionEntity,
    val sourcePaperTitle: String,
    val sourceExam: String,
    val isFromPyq: Boolean,
    val expectedScore: Int,         // 42..98
    val pyqScore: Int,              // 0..35
    val crossExamScore: Int,        // 0..25
    val newsScore: Int,             // 0..25
    val personalScore: Int,         // 0..15
    val similarQuestionCount: Int,
    val matchedExams: List<String>,
    val linkedAffairTitle: String?,
    val linkedAffairCategory: String?,
    val reasons: List<String>,
    val trickCategory: String
)

data class SubjectComparisonRow(
    val subject: String,
    val pyqCount: Int,
    val mockCount: Int,
    val newsLinkCount: Int,
    val userAccuracyPct: Int?,      // null if never attempted
    val expectedWeightPct: Int      // relative priority 0..100
)

data class ExamPredictionReport(
    val selectedExam: String,
    val totalQuestionsAnalyzed: Int,
    val totalPapersCompared: Int,
    val pyqPapersCount: Int,
    val mockPapersCount: Int,
    val totalAffairsCompared: Int,
    val newsLinkedQuestionCount: Int,
    val expectedQuestions: List<ExpectedQuestionItem>,
    val subjectComparisons: List<SubjectComparisonRow>
)

object ExamQuestionPredictor {

    private val stopWords = setOf(
        "the", "and", "for", "with", "that", "this", "from", "are", "was", "were",
        "has", "have", "had", "will", "into", "over", "after", "about", "which",
        "what", "when", "where", "who", "whom", "whose", "does", "done", "many",
        "much", "following", "correct", "incorrect", "statement", "statements",
        "option", "options", "among", "below", "above", "used", "known", "called",
        "under", "between", "through", "during", "india", "indian", "not", "only",
        "both", "none", "all", "can", "most", "more", "than", "also", "been",
        "being", "its", "their", "there", "then", "given", "find", "value", "number"
    )

    val examFilters = listOf(
        "All", "UPSC", "SSC", "Banking", "Railways", "Defence", "State PSC", "RPSC CI", "Teaching"
    )

    fun analyze(
        papers: List<QuestionPaperEntity>,
        allQuestions: List<PaperQuestionEntity>,
        currentAffairs: List<CurrentAffairEntity>,
        mistakes: List<MistakeQuestionEntity>,
        telemetry: List<QuestionTelemetryEntity>,
        selectedExam: String = "All"
    ): ExamPredictionReport {
        if (allQuestions.isEmpty()) {
            return ExamPredictionReport(
                selectedExam = selectedExam,
                totalQuestionsAnalyzed = 0,
                totalPapersCompared = papers.size,
                pyqPapersCount = papers.count { !it.isMockTest },
                mockPapersCount = papers.count { it.isMockTest },
                totalAffairsCompared = currentAffairs.size,
                newsLinkedQuestionCount = 0,
                expectedQuestions = emptyList(),
                subjectComparisons = emptyList()
            )
        }

        val paperMap = papers.associateBy { it.id }

        // Index tokens for every question & recent current affairs headline (cap affairs to latest 220 for speed)
        val recentAffairs = currentAffairs.take(220)
        val affairTokenList = recentAffairs.map { affair ->
            affair to tokenize("${affair.title} ${affair.oneLiner} ${affair.category}")
        }

        val mistakeIds = mistakes.map { it.id }.toSet()
        val mistakeSubjects = mistakes.groupingBy { normalizeSubject(it.subject) }.eachCount()

        val telemetryBySubj = telemetry.groupBy { normalizeSubject(it.subject) }
            .mapValues { (_, list) ->
                val correct = list.count { it.isCorrect }
                if (list.isEmpty()) 0 else ((correct * 100.0) / list.size).toInt()
            }

        // Tokenize all questions once for fast cross-exam & PYQ comparison
        val questionTokens = allQuestions.map { q ->
            q to tokenize("${q.subject} ${q.questionText} ${q.optionA} ${q.optionB} ${q.optionC} ${q.optionD}")
        }

        // Subject distribution across PYQs vs Mock Tests
        val pyqBySubj = mutableMapOf<String, Int>()
        val mockBySubj = mutableMapOf<String, Int>()
        val newsBySubj = mutableMapOf<String, Int>()
        val tokenDocFreq = mutableMapOf<String, Int>()

        for ((q, toks) in questionTokens) {
            val paper = paperMap[q.paperId]
            val normSubj = normalizeSubject(q.subject)
            if (paper?.isMockTest == false) {
                pyqBySubj[normSubj] = (pyqBySubj[normSubj] ?: 0) + 1
            } else {
                mockBySubj[normSubj] = (mockBySubj[normSubj] ?: 0) + 1
            }
            for (t in toks) {
                tokenDocFreq[t] = (tokenDocFreq[t] ?: 0) + 1
            }
        }

        val maxPyqSubj = (pyqBySubj.values.maxOrNull() ?: 1).coerceAtLeast(1)

        // Filter candidate questions by exam if requested
        val candidates = if (selectedExam == "All") {
            questionTokens
        } else {
            questionTokens.filter { (q, _) ->
                val paper = paperMap[q.paperId]
                val examText = "${paper?.exam.orEmpty()} ${paper?.title.orEmpty()} ${q.subject}"
                matchesExamFilter(examText, selectedExam)
            }.ifEmpty { questionTokens }
        }

        // Deduplicate by normalized question stem so we never repeat the same question
        val seenStems = mutableSetOf<String>()
        val scoredItems = mutableListOf<ExpectedQuestionItem>()

        // Build inverted index from rare-ish tokens to question indices for O(N * k) comparison
        val invertedIndex = mutableMapOf<String, MutableList<Int>>()
        questionTokens.forEachIndexed { idx, (_, toks) ->
            toks.filter { (tokenDocFreq[it] ?: 0) in 2..45 }.forEach { tok ->
                invertedIndex.getOrPut(tok) { mutableListOf() }.add(idx)
            }
        }

        for ((q, toks) in candidates) {
            val stem = normalizeStem(q.questionText)
            if (stem.length < 10 || !seenStems.add(stem)) continue

            val paper = paperMap[q.paperId]
            val isPyq = paper?.isMockTest == false
            val examLabel = paper?.exam ?: "General"
            val normSubj = normalizeSubject(q.subject)

            // 1. Cross-question & cross-exam similarity via inverted index
            val matchedExams = mutableSetOf(examLabel)
            var similarCount = 0
            var pyqMatchCount = if (isPyq) 1 else 0
            val candidateNeighborCounts = mutableMapOf<Int, Int>()

            for (tok in toks) {
                if ((tokenDocFreq[tok] ?: 0) > 45) continue
                val postings = invertedIndex[tok] ?: continue
                for (neighborIdx in postings) {
                    candidateNeighborCounts[neighborIdx] = (candidateNeighborCounts[neighborIdx] ?: 0) + 1
                }
            }

            for ((neighborIdx, sharedCount) in candidateNeighborCounts) {
                if (sharedCount < 2) continue
                val (otherQ, otherToks) = questionTokens[neighborIdx]
                if (otherQ.id == q.id) continue
                val minSize = minOf(toks.size, otherToks.size).coerceAtLeast(1)
                val overlap = sharedCount.toDouble() / minSize.toDouble()
                if (overlap >= 0.34 || sharedCount >= 3) {
                    similarCount++
                    val otherPaper = paperMap[otherQ.paperId]
                    otherPaper?.exam?.let { matchedExams.add(it) }
                    if (otherPaper?.isMockTest == false) pyqMatchCount++
                }
            }

            // 2. Match against latest Current Affairs (live RSS + seeded)
            var bestAffair: CurrentAffairEntity? = null
            var bestAffairHits = 0
            for ((affair, affairToks) in affairTokenList) {
                if (affairToks.isEmpty()) continue
                val hits = toks.count { it in affairToks && it.length >= 4 }
                if (hits > bestAffairHits) {
                    bestAffairHits = hits
                    bestAffair = affair
                }
            }
            val hasNewsLink = bestAffairHits >= 2
            if (hasNewsLink) {
                newsBySubj[normSubj] = (newsBySubj[normSubj] ?: 0) + 1
            }

            // 3. Score components (transparent, capped 0..100 total)
            val subjPyqShare = (pyqBySubj[normSubj] ?: 0).toDouble() / maxPyqSubj.toDouble()
            val pyqScore = (
                (if (isPyq) 10 else 4) +
                    (pyqMatchCount.coerceAtMost(4) * 4) +
                    (subjPyqShare * 9).toInt()
                ).coerceIn(0, 35)

            val crossExamScore = (
                ((matchedExams.size - 1).coerceAtLeast(0) * 8) +
                    (similarCount.coerceAtMost(5) * 2) +
                    (if ((mockBySubj[normSubj] ?: 0) >= 4) 5 else 2)
                ).coerceIn(0, 25)

            val newsScore = when {
                bestAffairHits >= 4 -> 25
                bestAffairHits == 3 -> 20
                bestAffairHits == 2 -> 14
                bestAffairHits == 1 && isCurrentAffairFriendly(normSubj) -> 6
                else -> 0
            }

            val accuracy = telemetryBySubj[normSubj]
            val wasMistake = q.id in mistakeIds
            val subjMistakes = mistakeSubjects[normSubj] ?: 0
            val personalScore = (
                (if (wasMistake) 10 else 0) +
                    (if (subjMistakes >= 2) 5 else if (subjMistakes == 1) 3 else 0) +
                    (if (accuracy != null && accuracy < 60) 4 else 0)
                ).coerceIn(0, 15)

            val rawTotal = pyqScore + crossExamScore + newsScore + personalScore
            val expectedScore = rawTotal.coerceIn(42, 98)

            // Explainable reason badges
            val reasons = buildList {
                if (pyqMatchCount >= 2) add("PYQ ${pyqMatchCount}×")
                else if (isPyq) add("PYQ Asked")
                if (matchedExams.size >= 2) add("${matchedExams.size} Exams")
                if (hasNewsLink) add("News Linked")
                if (wasMistake) add("Prev Mistake")
                else if (accuracy != null && accuracy < 60) add("Weak Topic")
                if (isEmpty()) add("High Weightage")
            }

            scoredItems.add(
                ExpectedQuestionItem(
                    question = q,
                    sourcePaperTitle = paper?.title ?: examLabel,
                    sourceExam = examLabel,
                    isFromPyq = isPyq,
                    expectedScore = expectedScore,
                    pyqScore = pyqScore,
                    crossExamScore = crossExamScore,
                    newsScore = newsScore,
                    personalScore = personalScore,
                    similarQuestionCount = similarCount,
                    matchedExams = matchedExams.toList(),
                    linkedAffairTitle = if (hasNewsLink) bestAffair?.title else null,
                    linkedAffairCategory = if (hasNewsLink) bestAffair?.category else null,
                    reasons = reasons,
                    trickCategory = mapSubjectToTrickCategory(normSubj)
                )
            )
        }

        // Balance diversity so top list isn't all one single subject
        val sorted = scoredItems.sortedWith(
            compareByDescending<ExpectedQuestionItem> { it.expectedScore }
                .thenByDescending { it.newsScore }
                .thenByDescending { it.similarQuestionCount }
        )

        val subjectSet = (pyqBySubj.keys + mockBySubj.keys).distinct()
        val comparisons = subjectSet.map { subj ->
            val pCnt = pyqBySubj[subj] ?: 0
            val mCnt = mockBySubj[subj] ?: 0
            val nCnt = newsBySubj[subj] ?: 0
            val acc = telemetryBySubj[subj]
            val weight = (pCnt * 3 + mCnt + nCnt * 4 + (mistakeSubjects[subj] ?: 0) * 5)
            SubjectComparisonRow(
                subject = subj,
                pyqCount = pCnt,
                mockCount = mCnt,
                newsLinkCount = nCnt,
                userAccuracyPct = acc,
                expectedWeightPct = weight
            )
        }.sortedByDescending { it.expectedWeightPct }.take(12).let { rows ->
            val maxW = (rows.maxOfOrNull { it.expectedWeightPct } ?: 1).coerceAtLeast(1)
            rows.map { it.copy(expectedWeightPct = ((it.expectedWeightPct * 100.0) / maxW).toInt().coerceIn(8, 100)) }
        }

        val newsLinkedCount = scoredItems.count { it.linkedAffairTitle != null }

        return ExamPredictionReport(
            selectedExam = selectedExam,
            totalQuestionsAnalyzed = allQuestions.size,
            totalPapersCompared = papers.size,
            pyqPapersCount = papers.count { !it.isMockTest },
            mockPapersCount = papers.count { it.isMockTest },
            totalAffairsCompared = recentAffairs.size,
            newsLinkedQuestionCount = newsLinkedCount,
            expectedQuestions = sorted.take(60),
            subjectComparisons = comparisons
        )
    }

    private fun tokenize(text: String): Set<String> =
        text.lowercase(Locale.US)
            .replace(Regex("[^a-z0-9\\u0900-\\u097F\\s]"), " ")
            .split(Regex("\\s+"))
            .filter { it.length >= 3 && it !in stopWords && !it.all { ch -> ch.isDigit() } }
            .toSet()

    private fun normalizeStem(text: String): String =
        text.lowercase(Locale.US)
            .replace(Regex("[^a-z0-9\\u0900-\\u097F\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
            .take(80)

    private fun normalizeSubject(raw: String): String {
        val s = raw.lowercase(Locale.US)
        return when {
            "polity" in s || "constitution" in s -> "Polity"
            "history" in s || "culture" in s || "heritage" in s -> "History"
            "geo" in s -> "Geography"
            "econ" in s || "bank" in s || "rbi" in s || "budget" in s -> "Economy"
            "physics" in s -> "Physics"
            "chem" in s -> "Chemistry"
            "bio" in s -> "Biology"
            "science" in s -> "Science"
            "quant" in s || "math" in s || "arith" in s || "alg" in s || "trig" in s -> "Maths"
            "reason" in s || "logic" in s -> "Reasoning"
            "sql" in s || "dbms" in s || "network" in s || "subnet" in s || "os" in s ||
                "operating" in s || "dsa" in s || "oop" in s || "automata" in s || "computer" in s ||
                "ms office" in s -> "Computer & CS"
            "hindi" in s -> "Hindi Grammar"
            "english" in s -> "English Grammar"
            "pedagog" in s || "teach" in s -> "Pedagogy"
            "rajasthan" in s || "rpsc" in s -> "Rajasthan GK"
            "environ" in s || "ecology" in s -> "Environment"
            "current" in s || "affair" in s -> "Current Affairs"
            "sport" in s || "award" in s -> "Sports & Awards"
            "defen" in s -> "Defence"
            else -> raw.ifBlank { "Static GK" }
        }
    }

    fun mapSubjectToTrickCategory(subject: String): String {
        return when (subject) {
            "Science" -> "Physics"
            else -> subject
        }
    }

    private fun isCurrentAffairFriendly(subj: String): Boolean =
        subj in setOf("Economy", "Polity", "Environment", "Defence", "Current Affairs", "Sports & Awards", "Geography")

    private fun matchesExamFilter(examText: String, filter: String): Boolean {
        val t = examText.lowercase(Locale.US)
        return when (filter) {
            "UPSC" -> "upsc" in t || "ias" in t || "cds" in t || "nda" in t
            "SSC" -> "ssc" in t || "cgl" in t || "chsl" in t || "mts" in t
            "Banking" -> "bank" in t || "ibps" in t || "sbi" in t || "rbi" in t
            "Railways" -> "rrb" in t || "rail" in t || "ntpc" in t
            "Defence" -> "defen" in t || "nda" in t || "cds" in t || "afcat" in t || "army" in t
            "State PSC" -> "psc" in t || "up" in t || "bpsc" in t || "mppsc" in t || "mpsc" in t || "ras" in t
            "RPSC CI" -> "computer" in t || "rpsc" in t || "dbms" in t || "sql" in t || "network" in t || "os" in t
            "Teaching" -> "ctet" in t || "reet" in t || "teach" in t || "pedagog" in t
            else -> true
        }
    }
}
