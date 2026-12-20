package com.example.data.local

object SeedGrammarAndSyllabus {

    fun hindiGrammarQuizPaper(): QuestionPaperEntity = QuestionPaperEntity(
        id = "drill_hindi_grammar",
        exam = "Hindi Grammar",
        title = "Hindi Grammar Mini-Quiz (व्याकरण)",
        year = 2026,
        durationMinutes = 10,
        totalMarks = 10,
        questionCount = 10,
        isMockTest = true,
        marksPerCorrect = 1.0,
        negativeMark = 0.0,
        patternSummary = "+1.0 / 0 · Sandhi, Samas, Muhavare & Shuddh Vartani",
        sectionsSummary = "10 high-yield questions for RPSC, UPPSC, REET & Patwar"
    )

    fun hindiGrammarQuizQuestions(): List<PaperQuestionEntity> = listOf(
        PaperQuestionEntity(
            id = "hq_1", paperId = "drill_hindi_grammar", questionNumber = 1, subject = "संधि",
            questionText = "'सदैव' शब्द में कौन-सी संधि है?",
            optionA = "दीर्घ स्वर संधि", optionB = "गुण स्वर संधि", optionC = "वृद्धि स्वर संधि", optionD = "यण् स्वर संधि",
            correctIndex = 2,
            explanation = "सदा + एव = सदैव (आ + ए = ऐ)। जहाँ अ/आ के बाद ए/ऐ या ओ/औ आने पर ऐ/औ बनता है, वहाँ वृद्धि स्वर संधि होती है।"
        ),
        PaperQuestionEntity(
            id = "hq_2", paperId = "drill_hindi_grammar", questionNumber = 2, subject = "समास",
            questionText = "'यथाशक्ति' शब्द में कौन-सा समास है?",
            optionA = "तत्पुरुष समास", optionB = "अव्ययीभाव समास", optionC = "कर्मधारय समास", optionD = "द्विगु समास",
            correctIndex = 1,
            explanation = "'यथाशक्ति' (शक्ति के अनुसार) में पहला पद 'यथा' अव्यय एवं प्रधान है, इसलिए यह अव्ययीभाव समास है।"
        ),
        PaperQuestionEntity(
            id = "hq_3", paperId = "drill_hindi_grammar", questionNumber = 3, subject = "तत्सम-तद्भव",
            questionText = "निम्न में से कौन-सा शब्द 'तत्सम' है?",
            optionA = "अग्नि", optionB = "आग", optionC = "चाँद", optionD = "हाथ",
            correctIndex = 0,
            explanation = "'अग्नि' संस्कृत का मूल (तत्सम) शब्द है; इसका तद्भव रूप 'आग' है। चाँद (चंद्र) और हाथ (हस्त) तद्भव शब्द हैं।"
        ),
        PaperQuestionEntity(
            id = "hq_4", paperId = "drill_hindi_grammar", questionNumber = 4, subject = "उपसर्ग",
            questionText = "'प्रत्येक' शब्द में कौन-सा उपसर्ग प्रयुक्त हुआ है?",
            optionA = "प्र", optionB = "प्रति", optionC = "प्रत्य", optionD = "एक",
            correctIndex = 1,
            explanation = "प्रति + एक = प्रत्येक (यण् संधि)। इसमें 'प्रति' उपसर्ग है।"
        ),
        PaperQuestionEntity(
            id = "hq_5", paperId = "drill_hindi_grammar", questionNumber = 5, subject = "पर्यायवाची",
            questionText = "इनमें से कौन-सा 'कमल' का पर्यायवाची नहीं है?",
            optionA = "पंकज", optionB = "सरोज", optionC = "नीरज", optionD = "नीरद",
            correctIndex = 3,
            explanation = "'ज' = जन्म (कमल), जबकि 'द' = देने वाला। 'नीरद' का अर्थ 'बादल' होता है (नीर + द)।"
        ),
        PaperQuestionEntity(
            id = "hq_6", paperId = "drill_hindi_grammar", questionNumber = 6, subject = "विलोम",
            questionText = "'अर्वाचीन' शब्द का सही विलोम क्या है?",
            optionA = "नवीन", optionB = "आधुनिक", optionC = "प्राचीन", optionD = "नूतन",
            correctIndex = 2,
            explanation = "'अर्वाचीन' का अर्थ 'नया/आधुनिक' होता है, अतः इसका सही विलोम 'प्राचीन' है।"
        ),
        PaperQuestionEntity(
            id = "hq_7", paperId = "drill_hindi_grammar", questionNumber = 7, subject = "मुहावरा",
            questionText = "'आँखों का तारा होना' मुहावरे का सही अर्थ है:",
            optionA = "बहुत क्रोधित होना", optionB = "बहुत प्रिय होना", optionC = "बहुत दूर होना", optionD = "धोखा देना",
            correctIndex = 1,
            explanation = "'आँखों का तारा होना' एक प्रचलित मुहावरा है जिसका अर्थ 'अत्यंत प्रिय होना' होता है।"
        ),
        PaperQuestionEntity(
            id = "hq_8", paperId = "drill_hindi_grammar", questionNumber = 8, subject = "शुद्ध वर्तनी",
            questionText = "निम्न में से शुद्ध वर्तनी वाला शब्द चुनिए:",
            optionA = "कवयित्री", optionB = "कवियत्री", optionC = "कविइत्री", optionD = "कव्यित्री",
            correctIndex = 0,
            explanation = "'कवि' का शुद्ध स्त्रीलिंग रूप 'कवयित्री' है — परीक्षाओं में यह सर्वाधिक पूछा जाने वाला शब्द है।"
        ),
        PaperQuestionEntity(
            id = "hq_9", paperId = "drill_hindi_grammar", questionNumber = 9, subject = "अलंकार",
            questionText = "'कनक-कनक ते सौ गुनी, मादकता अधिकाय' में कौन-सा अलंकार है?",
            optionA = "अनुप्रास", optionB = "यमक", optionC = "उपमा", optionD = "रूपक",
            correctIndex = 1,
            explanation = "यहाँ 'कनक' शब्द दो बार आया है और दोनों के अर्थ भिन्न हैं (सोना और धतूरा), इसलिए यमक अलंकार है।"
        ),
        PaperQuestionEntity(
            id = "hq_10", paperId = "drill_hindi_grammar", questionNumber = 10, subject = "संधि",
            questionText = "'जगन्नाथ' शब्द का सही संधि-विच्छेद है:",
            optionA = "जग + नाथ", optionB = "जगत + अनाथ", optionC = "जगत् + नाथ", optionD = "जगन + नाथ",
            correctIndex = 2,
            explanation = "जगत् + नाथ = जगन्नाथ (व्यंजन संधि: त् के बाद न होने पर त् → न् हो जाता है)।"
        )
    )

    fun englishGrammarQuizPaper(): QuestionPaperEntity = QuestionPaperEntity(
        id = "drill_english_grammar",
        exam = "English Grammar",
        title = "English Grammar Mini-Quiz",
        year = 2026,
        durationMinutes = 10,
        totalMarks = 10,
        questionCount = 10,
        isMockTest = true,
        marksPerCorrect = 1.0,
        negativeMark = 0.0,
        patternSummary = "+1.0 / 0 · SVA, Tenses, Prepositions, Voice & Narration",
        sectionsSummary = "10 high-yield MCQs for SSC, Banking, RPSC & State PSC"
    )

    fun englishGrammarQuizQuestions(): List<PaperQuestionEntity> = listOf(
        PaperQuestionEntity(
            id = "eq_1", paperId = "drill_english_grammar", questionNumber = 1, subject = "SVA",
            questionText = "Neither the teacher nor the students ____ present in the hall yesterday.",
            optionA = "was", optionB = "were", optionC = "is", optionD = "has been",
            correctIndex = 1,
            explanation = "With 'neither...nor', the verb agrees with the nearer subject ('students', plural). Past tense 'yesterday' requires 'were'."
        ),
        PaperQuestionEntity(
            id = "eq_2", paperId = "drill_english_grammar", questionNumber = 2, subject = "Articles",
            questionText = "She is ____ honest officer who works at ____ university in Jaipur.",
            optionA = "a, an", optionB = "an, a", optionC = "an, an", optionD = "a, a",
            correctIndex = 1,
            explanation = "'honest' starts with a vowel sound (/ɒ/) so use 'an'; 'university' starts with a consonant sound (/juː/) so use 'a'."
        ),
        PaperQuestionEntity(
            id = "eq_3", paperId = "drill_english_grammar", questionNumber = 3, subject = "Conditionals",
            questionText = "If I ____ a bird, I would fly across the Himalayas.",
            optionA = "am", optionB = "was", optionC = "were", optionD = "had been",
            correctIndex = 2,
            explanation = "Type-2 unreal conditional uses subjunctive 'were' for all subjects in the if-clause: 'If I were..., I would...'."
        ),
        PaperQuestionEntity(
            id = "eq_4", paperId = "drill_english_grammar", questionNumber = 4, subject = "Prepositions",
            questionText = "He is junior ____ me by three years, yet prefers tea ____ coffee.",
            optionA = "than, than", optionB = "to, than", optionC = "to, to", optionD = "from, to",
            correctIndex = 2,
            explanation = "Latin comparatives (senior, junior, superior, inferior, prior) and 'prefer' take 'to', never 'than'."
        ),
        PaperQuestionEntity(
            id = "eq_5", paperId = "drill_english_grammar", questionNumber = 5, subject = "Tenses",
            questionText = "The train ____ before we reached the station.",
            optionA = "left", optionB = "has left", optionC = "had left", optionD = "leaves",
            correctIndex = 2,
            explanation = "When two past actions happen sequentially, the earlier action uses Past Perfect ('had left') and the later uses Simple Past ('reached')."
        ),
        PaperQuestionEntity(
            id = "eq_6", paperId = "drill_english_grammar", questionNumber = 6, subject = "Voice",
            questionText = "Choose the passive voice: 'Open the door.'",
            optionA = "The door is opened.", optionB = "Let the door be opened.", optionC = "Let the door opened.", optionD = "Door should open.",
            correctIndex = 1,
            explanation = "Imperative commands convert to passive using: Let + Object + be + V3 → 'Let the door be opened.'"
        ),
        PaperQuestionEntity(
            id = "eq_7", paperId = "drill_english_grammar", questionNumber = 7, subject = "Narration",
            questionText = "He said to me, \"I am reading a book now.\"",
            optionA = "He told me that he was reading a book then.",
            optionB = "He told me that he is reading a book now.",
            optionC = "He said me that I was reading a book then.",
            optionD = "He asked me if he was reading a book then.",
            correctIndex = 0,
            explanation = "'said to' → 'told', Present Continuous → Past Continuous ('was reading'), pronoun 'I' → 'he', and 'now' → 'then'."
        ),
        PaperQuestionEntity(
            id = "eq_8", paperId = "drill_english_grammar", questionNumber = 8, subject = "Prepositions",
            questionText = "She has been preparing for the exam ____ January.",
            optionA = "for", optionB = "since", optionC = "from", optionD = "at",
            correctIndex = 1,
            explanation = "Use 'since' with a specific point of time (January, Monday, 2024) and 'for' with a duration (3 months, 2 hours)."
        ),
        PaperQuestionEntity(
            id = "eq_9", paperId = "drill_english_grammar", questionNumber = 9, subject = "Idioms",
            questionText = "The phrase 'to hit the nail on the head' means:",
            optionA = "To make a silly mistake", optionB = "To describe exactly what is causing a situation", optionC = "To punish someone harshly", optionD = "To postpone a task",
            correctIndex = 1,
            explanation = "'Hit the nail on the head' means to be completely accurate or spot-on about something."
        ),
        PaperQuestionEntity(
            id = "eq_10", paperId = "drill_english_grammar", questionNumber = 10, subject = "SVA",
            questionText = "The quality of these apples ____ not good.",
            optionA = "are", optionB = "were", optionC = "is", optionD = "have been",
            correctIndex = 2,
            explanation = "The true head subject is singular 'The quality', not 'apples' (object of preposition 'of'). Therefore use 'is'."
        )
    )

    fun syllabusItems(): List<SyllabusItemEntity> = listOf(
        // RPSC Basic Computer Instructor
        SyllabusItemEntity("syl_rpsc_01", "RPSC CI", "Paper-I · GK", "Rajasthan History, Art, Culture & Heritage", false, 0L),
        SyllabusItemEntity("syl_rpsc_02", "RPSC CI", "Paper-I · GK", "Rajasthan Geography, Rivers & Soils", false, 0L),
        SyllabusItemEntity("syl_rpsc_03", "RPSC CI", "Paper-I · Aptitude", "Logical Reasoning, Data Interpretation & Maths", false, 0L),
        SyllabusItemEntity("syl_rpsc_04", "RPSC CI", "Paper-I · Current", "Rajasthan & National Current Affairs", false, 0L),
        SyllabusItemEntity("syl_rpsc_05", "RPSC CI", "Paper-II · Core CS", "Pedagogy & Educational Psychology", false, 0L),
        SyllabusItemEntity("syl_rpsc_06", "RPSC CI", "Paper-II · Core CS", "Fundamentals of Computer & Number Systems", false, 0L),
        SyllabusItemEntity("syl_rpsc_07", "RPSC CI", "Paper-II · Core CS", "Digital Logic, Boolean Algebra & Gates", false, 0L),
        SyllabusItemEntity("syl_rpsc_08", "RPSC CI", "Paper-II · Core CS", "Data Structures & Algorithms (Sorting, Trees, Graphs)", false, 0L),
        SyllabusItemEntity("syl_rpsc_09", "RPSC CI", "Paper-II · Core CS", "C, C++ & OOPs Concepts", false, 0L),
        SyllabusItemEntity("syl_rpsc_10", "RPSC CI", "Paper-II · Core CS", "Operating Systems (CPU Scheduling, Deadlocks, Paging)", false, 0L),
        SyllabusItemEntity("syl_rpsc_11", "RPSC CI", "Paper-II · Core CS", "DBMS, Normalization & SQL Queries", false, 0L),
        SyllabusItemEntity("syl_rpsc_12", "RPSC CI", "Paper-II · Core CS", "Computer Networks, OSI/TCP-IP & Subnetting", false, 0L),
        SyllabusItemEntity("syl_rpsc_13", "RPSC CI", "Paper-II · Core CS", "Network Security, Cryptography & Cyber Laws", false, 0L),
        SyllabusItemEntity("syl_rpsc_14", "RPSC CI", "Paper-II · Core CS", "Web Dev (HTML/CSS/JS/XML) & System Analysis", false, 0L),

        // Rajasthan GK
        SyllabusItemEntity("syl_raj_01", "Rajasthan GK", "History", "Indus Sites (Kalibangan, Ahar) & Rajput Dynasties", false, 0L),
        SyllabusItemEntity("syl_raj_02", "Rajasthan GK", "History", "1857 Revolt, Praja Mandal & Integration of Rajasthan", false, 0L),
        SyllabusItemEntity("syl_raj_03", "Rajasthan GK", "Art & Culture", "Forts, Palaces, Stepwells & Temple Architecture", false, 0L),
        SyllabusItemEntity("syl_raj_04", "Rajasthan GK", "Art & Culture", "Folk Dances, Music, Saints, Fairs & Festivals", false, 0L),
        SyllabusItemEntity("syl_raj_05", "Rajasthan GK", "Geography", "Physiographic Divisions (Thar, Aravalli, Hadoti)", false, 0L),
        SyllabusItemEntity("syl_raj_06", "Rajasthan GK", "Geography", "Drainage, Lakes, National Parks & Wildlife Sanctuaries", false, 0L),
        SyllabusItemEntity("syl_raj_07", "Rajasthan GK", "Polity", "Governor, CM, Vidhan Sabha & Panchayati Raj (Nagaur)", false, 0L),
        SyllabusItemEntity("syl_raj_08", "Rajasthan GK", "Economy", "Minerals, Agriculture, Energy & Flagship Schemes", false, 0L),

        // UPSC Prelims
        SyllabusItemEntity("syl_upsc_01", "UPSC Prelims", "GS Paper-I", "Ancient, Medieval, Modern History & Art/Culture", false, 0L),
        SyllabusItemEntity("syl_upsc_02", "UPSC Prelims", "GS Paper-I", "Indian & World Geography + Mapping", false, 0L),
        SyllabusItemEntity("syl_upsc_03", "UPSC Prelims", "GS Paper-I", "Indian Polity, Constitution & Governance", false, 0L),
        SyllabusItemEntity("syl_upsc_04", "UPSC Prelims", "GS Paper-I", "Economy, Budget, Banking & Social Development", false, 0L),
        SyllabusItemEntity("syl_upsc_05", "UPSC Prelims", "GS Paper-I", "Environment, Ecology, Biodiversity & Climate Change", false, 0L),
        SyllabusItemEntity("syl_upsc_06", "UPSC Prelims", "GS Paper-I", "Science & Technology Developments", false, 0L),
        SyllabusItemEntity("syl_upsc_07", "UPSC Prelims", "GS Paper-I", "Last 12 Months Current Affairs & Indices", false, 0L),
        SyllabusItemEntity("syl_upsc_08", "UPSC Prelims", "CSAT Paper-II", "Comprehension, Quant & Logical Reasoning", false, 0L),

        // SSC CGL
        SyllabusItemEntity("syl_ssc_01", "SSC CGL", "Tier-I & II", "Arithmetic (%, SI/CI, Profit-Loss, TSD, Time & Work)", false, 0L),
        SyllabusItemEntity("syl_ssc_02", "SSC CGL", "Tier-I & II", "Advance Maths (Algebra, Geometry, Trig, Mensuration)", false, 0L),
        SyllabusItemEntity("syl_ssc_03", "SSC CGL", "Tier-I & II", "General Intelligence & Reasoning Drills", false, 0L),
        SyllabusItemEntity("syl_ssc_04", "SSC CGL", "Tier-I & II", "English Grammar, Cloze Test, Voice & Vocab", false, 0L),
        SyllabusItemEntity("syl_ssc_05", "SSC CGL", "Tier-I & II", "Static GK, Polity, History, Geography & Science", false, 0L),
        SyllabusItemEntity("syl_ssc_06", "SSC CGL", "Tier-II", "Computer Knowledge & Typing Speed Practice", false, 0L)
    )
}
