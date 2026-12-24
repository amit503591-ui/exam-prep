package com.example.data.local

/**
 * Rich, structured competitive-exam blueprint covering Syllabus, Exam Pattern,
 * Marking Pattern, Mode of Exam, Detailed Educational Qualifications,
 * Age Limit & Relaxations, and Post-Wise Expected Salary.
 */
data class PostSalaryRow(
    val postEn: String,
    val postHi: String,
    val level: String,
    val basicPay: String,
    val inHandApprox: String
)

data class ExamBlueprint(
    val jobId: String,
    val modeEn: String,
    val modeHi: String,
    val examPatternEn: String,
    val examPatternHi: String,
    val markingPatternEn: String,
    val markingPatternHi: String,
    val syllabusEn: List<String>,
    val syllabusHi: List<String>,
    val qualificationDetailEn: String,
    val qualificationDetailHi: String,
    val ageRelaxationEn: String,
    val ageRelaxationHi: String,
    val postSalaries: List<PostSalaryRow>,
    val examMediumEn: String = "Bilingual (English & Hindi)",
    val examMediumHi: String = "द्विभाषी (अंग्रेज़ी व हिंदी)",
    val noteEn: String = "Indicative 7th CPC figures (vary by city tier X/Y/Z & DA). Verify final notification.",
    val noteHi: String = "अनुमानित 7वाँ वेतन आयोग मान (शहर श्रेणी X/Y/Z व DA अनुसार बदलता है)। अंतिम अधिसूचना देखें।"
)

object ExamGuideBlueprints {

    private val extraBlueprintMap: Map<String, ExamBlueprint> by lazy {
        ExtraExamBlueprints.buildAll()
    }

    fun forJob(job: JobVacancyEntity): ExamBlueprint {
        return blueprintMap[job.id] ?: extraBlueprintMap[job.id] ?: fallbackBlueprint(job)
    }

    private fun fallbackBlueprint(job: JobVacancyEntity): ExamBlueprint = ExamBlueprint(
        jobId = job.id,
        modeEn = "Online CBT / Written Objective (Verify official notice)",
        modeHi = "ऑनलाइन CBT / लिखित वस्तुनिष्ठ (आधिकारिक सूचना जाँचें)",
        examPatternEn = job.selectionProcess,
        examPatternHi = job.selectionProcess,
        markingPatternEn = "Typically +1 to +2 per correct · −0.25 to −1/3 negative marking",
        markingPatternHi = "सामान्यतः +1 से +2 अंक प्रति सही · −0.25 से −1/3 नेगेटिव मार्किंग",
        syllabusEn = listOf(
            "General Awareness & Current Affairs (National / International)",
            "Quantitative Aptitude / Basic Mathematics & Reasoning",
            "Language Comprehension (English / Hindi as applicable)",
            "Post-specific Technical / Domain Subject"
        ),
        syllabusHi = listOf(
            "सामान्य जागरूकता व समसामयिकी (राष्ट्रीय / अंतर्राष्ट्रीय)",
            "संख्यात्मक योग्यता / गणित व तार्किक क्षमता",
            "भाषा बोध (अंग्रेज़ी / हिंदी लागू अनुसार)",
            "पद-विशेष तकनीकी / विषयगत पाठ्यक्रम"
        ),
        qualificationDetailEn = job.qualification,
        qualificationDetailHi = job.qualification,
        ageRelaxationEn = "${job.ageLimit} · Standard: OBC-NCL +3 yrs, SC/ST +5 yrs, PwBD +10 yrs",
        ageRelaxationHi = "${job.ageLimit} · सामान्य छूट: OBC +3 वर्ष, SC/ST +5 वर्ष, दिव्यांग +10 वर्ष",
        postSalaries = listOf(
            PostSalaryRow(
                postEn = job.title.substringBefore("(").trim(),
                postHi = job.title.substringBefore("(").trim(),
                level = job.salaryScale.substringBefore("(").trim().ifBlank { "Pay Matrix" },
                basicPay = job.salaryScale,
                inHandApprox = "Varies by DA/HRA city class"
            )
        )
    )

    private val blueprintMap: Map<String, ExamBlueprint> by lazy {
        listOf(
            // 1. UPSC CSE
            ExamBlueprint(
                jobId = "j_upsc_cse",
                modeEn = "Offline Pen-Paper OMR (Prelims) + Descriptive Written (Mains) + Personality Test",
                modeHi = "ऑफ़लाइन OMR (प्री) + वर्णनात्मक लिखित (मेन्स) + साक्षात्कार",
                examPatternEn = "Prelims: GS-I (100 Q, 200M, 2h) + CSAT (80 Q, 200M, 2h, 33% qual.) · Mains: 9 Papers (Qualifying Lang 600M + Essay 250M + GS I–IV 1000M + Optional I–II 500M = 1750M) · Interview: 275M (Grand Total: 2025M)",
                examPatternHi = "प्री: GS-I (100 प्रश्न, 200 अंक, 2घं) + CSAT (80 प्रश्न, 200 अंक, 33% उत्तीर्ण) · मेन्स: 9 पेपर (1750 अंक) · साक्षात्कार: 275 अंक (कुल 2025 अंक)",
                markingPatternEn = "Prelims GS: +2.0 / −0.66 (1/3rd) · CSAT: +2.5 / −0.83 (33% qualifying) · Mains: Descriptive (no negative)",
                markingPatternHi = "प्री GS: +2.0 / −0.66 (1/3 नेगेटिव) · CSAT: +2.5 / −0.83 (33% क्वालीफाइंग) · मेन्स: वर्णनात्मक",
                syllabusEn = listOf(
                    "Prelims GS-I: History, Art & Culture, Indian & World Geography, Polity & Governance, Economy, Environment & Ecology, Science & Tech, Current Events",
                    "CSAT (Paper-II): Comprehension, Logical Reasoning, Basic Numeracy (Class 10 level), Data Interpretation",
                    "Mains GS-I: Heritage, Modern History, Society, World Geography",
                    "Mains GS-II: Constitution, Polity, Social Justice, International Relations",
                    "Mains GS-III: Economy, Agriculture, S&T, Environment, Internal Security",
                    "Mains GS-IV: Ethics, Integrity, Aptitude & Case Studies + 1 Optional Subject (2 papers)"
                ),
                syllabusHi = listOf(
                    "प्री GS-I: इतिहास, कला-संस्कृति, भूगोल, राजव्यवस्था, अर्थव्यवस्था, पर्यावरण, विज्ञान-टेक, समसामयिकी",
                    "CSAT (पेपर-II): गद्यांश, तार्किक क्षमता, आधारभूत गणित (कक्षा 10 स्तर), डेटा व्याख्या",
                    "मेन्स GS-I: विरासत, आधुनिक इतिहास, समाज व भूगोल",
                    "मेन्स GS-II: संविधान, राजव्यवस्था, सामाजिक न्याय व अंतर्राष्ट्रीय संबंध",
                    "मेन्स GS-III: अर्थव्यवस्था, कृषि, विज्ञान-टेक, पर्यावरण व आंतरिक सुरक्षा",
                    "मेन्स GS-IV: नीतिशास्त्र, सत्यनिष्ठा, केस स्टडी + 1 वैकल्पिक विषय (2 पेपर)"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline from a recognized university (final-year appearing candidates eligible for Prelims; proof needed by DAF-II).",
                qualificationDetailHi = "मान्यता प्राप्त विश्वविद्यालय से किसी भी विषय में स्नातक (अंतिम वर्ष के छात्र प्रीलिम्स में बैठ सकते हैं)।",
                ageRelaxationEn = "General/EWS: 21–32 yrs (6 attempts) · OBC: 21–35 yrs (9 attempts) · SC/ST: 21–37 yrs (unlimited) · PwBD: +10 yrs (9 attempts)",
                ageRelaxationHi = "सामान्य/EWS: 21–32 वर्ष (6 प्रयास) · OBC: 21–35 वर्ष (9 प्रयास) · SC/ST: 21–37 वर्ष (असीमित) · PwBD: +10 वर्ष",
                postSalaries = listOf(
                    PostSalaryRow("IAS / IPS / IFS (Entry)", "IAS / IPS / IFS (प्रवेश)", "Level 10", "₹56,100", "₹85,000–₹1,05,000/mo + perks"),
                    PostSalaryRow("Senior Time Scale (4 yr)", "वरिष्ठ समय वेतनमान", "Level 11", "₹67,700", "₹1,05,000–₹1,25,000/mo"),
                    PostSalaryRow("Cabinet Secretary (Apex)", "कैबिनेट सचिव (शीर्ष)", "Level 18", "₹2,50,000", "₹2,50,000+ (Fixed apex)")
                ),
                examMediumEn = "English, Hindi & 22 Scheduled Languages (Mains)",
                examMediumHi = "अंग्रेज़ी, हिंदी व 22 अनुसूचित भाषाएँ (मेन्स)"
            ),
            // 2. UPSC NDA
            ExamBlueprint(
                jobId = "j_upsc_nda",
                modeEn = "Offline Pen-Paper OMR + 5-Day SSB Interview + Medical",
                modeHi = "ऑफ़लाइन OMR लिखित + 5-दिवसीय SSB साक्षात्कार + मेडिकल",
                examPatternEn = "Maths (120 Q, 300M, 2.5h) + GAT (150 Q, 600M, 2.5h: English 200M + GK/Science 400M) = 900M Written + 900M SSB (Total 1800M)",
                examPatternHi = "गणित (120 प्रश्न, 300 अंक, 2.5घं) + GAT (150 प्रश्न, 600 अंक, 2.5घं) = 900 अंक + 900 SSB (कुल 1800 अंक)",
                markingPatternEn = "Maths: +2.5 / −0.83 (1/3rd) · GAT: +4.0 / −1.33 (1/3rd)",
                markingPatternHi = "गणित: +2.5 / −0.83 (1/3 नेगेटिव) · GAT: +4.0 / −1.33 (1/3 नेगेटिव)",
                syllabusEn = listOf(
                    "Mathematics (11–12th): Algebra, Matrices, Trigonometry, Analytical Geometry, Calculus, Vectors, Statistics & Probability",
                    "GAT English: Grammar, Vocabulary, Comprehension, Cohesion",
                    "GAT General Knowledge: Physics, Chemistry, General Science, History, Geography, Current Events"
                ),
                syllabusHi = listOf(
                    "गणित (11–12वीं): बीजगणित, आव्यूह, त्रिकोणमिति, निर्देशांक ज्यामिति, कलन, सदिश, सांख्यिकी व प्रायिकता",
                    "GAT अंग्रेज़ी: व्याकरण, शब्दावली, गद्यांश व वाक्य संयोजन",
                    "GAT सामान्य ज्ञान: भौतिकी, रसायन, विज्ञान, इतिहास, भूगोल व समसामयिकी"
                ),
                qualificationDetailEn = "Army Wing: 12th Pass (any stream) · Air Force & Naval Wings: 12th Pass with Physics, Chemistry & Mathematics (unmarried male & female).",
                qualificationDetailHi = "थल सेना: 12वीं उत्तीर्ण (कोई भी संकाय) · वायु/नौ सेना: PCM सहित 12वीं उत्तीर्ण (अविवाहित)।",
                ageRelaxationEn = "16.5 to 19.5 years (No upper-age relaxation for any category).",
                ageRelaxationHi = "16.5 से 19.5 वर्ष (किसी भी वर्ग के लिए आयु छूट नहीं)।",
                postSalaries = listOf(
                    PostSalaryRow("Training Stipend (NDA/IMA)", "प्रशिक्षण वजीफा", "Fixed", "₹56,100", "₹56,100/mo stipend"),
                    PostSalaryRow("Lieutenant / Flying Officer", "लेफ्टिनेंट / फ्लाइंग ऑफिसर", "Level 10", "₹56,100 + ₹15,500 MSP", "₹95,000–₹1,20,000/mo"),
                    PostSalaryRow("Captain / Flt. Lt.", "कैप्टन / फ्लाइट लेफ्टिनेंट", "Level 10B", "₹61,300 + MSP", "₹1,05,000–₹1,35,000/mo")
                )
            ),
            // 3. UPSC CDS
            ExamBlueprint(
                jobId = "j_upsc_cds",
                modeEn = "Offline Pen-Paper OMR + SSB Interview (5 Days)",
                modeHi = "ऑफ़लाइन OMR लिखित + 5-दिवसीय SSB साक्षात्कार",
                examPatternEn = "IMA/INA/AFA: English (120Q, 100M, 2h) + GK (120Q, 100M, 2h) + Maths (100Q, 100M, 2h) = 300M · OTA: English + GK = 200M",
                examPatternHi = "IMA/INA/AFA: अंग्रेज़ी (100M) + GK (100M) + गणित (100M) = 300M · OTA: अंग्रेज़ी + GK = 200M",
                markingPatternEn = "English/GK: +0.83 / −0.27 · Maths: +1.0 / −0.33 (1/3rd negative)",
                markingPatternHi = "अंग्रेज़ी/GK: +0.83 / −0.27 · गणित: +1.0 / −0.33 (1/3 नेगेटिव)",
                syllabusEn = listOf(
                    "English: Spotting Errors, Idioms, Reading Comprehension, Ordering Sentences, Cloze",
                    "GK: Current Affairs, Indian Polity, History, Geography, Everyday Science, Defence",
                    "Elementary Maths (Class 10): Arithmetic, Algebra, Trigonometry, Geometry, Mensuration, Statistics"
                ),
                syllabusHi = listOf(
                    "अंग्रेज़ी: त्रुटि पहचान, मुहावरे, गद्यांश, वाक्य क्रम, क्लोज़ टेस्ट",
                    "सामान्य ज्ञान: समसामयिकी, संविधान, इतिहास, भूगोल, विज्ञान व रक्षा",
                    "प्रारंभिक गणित (10वीं): अंकगणित, बीजगणित, त्रिकोणमिति, ज्यामिति, क्षेत्रमिति"
                ),
                qualificationDetailEn = "IMA/OTA: Bachelor's degree · INA: Engineering Degree · AFA: Degree with Physics & Maths at 10+2 or B.Tech.",
                qualificationDetailHi = "IMA/OTA: स्नातक · INA: इंजीनियरिंग डिग्री · AFA: 12वीं में PCM सहित स्नातक या B.Tech।",
                ageRelaxationEn = "IMA: 19–24 yrs · INA: 19–22 yrs · AFA: 20–24 yrs · OTA: 19–25 yrs (No relaxation).",
                ageRelaxationHi = "IMA: 19–24 वर्ष · INA: 19–22 वर्ष · AFA: 20–24 वर्ष · OTA: 19–25 वर्ष (छूट लागू नहीं)।",
                postSalaries = listOf(
                    PostSalaryRow("Lieutenant (Commissioned)", "लेफ्टिनेंट (कमीशन अधिकारी)", "Level 10", "₹56,100 + ₹15,500 MSP", "₹95,000–₹1,20,000/mo"),
                    PostSalaryRow("Major / Sqn. Leader", "मेजर / स्क्वाड्रन लीडर", "Level 11", "₹69,400 + MSP", "₹1,25,000–₹1,50,000/mo")
                )
            ),
            // 4. UPSC CAPF
            ExamBlueprint(
                jobId = "j_upsc_capf",
                modeEn = "Offline Written (OMR Paper-I + Descriptive Paper-II) + PET/PST + Interview",
                modeHi = "ऑफ़लाइन लिखित (OMR पेपर-I + वर्णनात्मक पेपर-II) + PET/PST + साक्षात्कार",
                examPatternEn = "Paper-I (125 Q, 250M, 2h Objective) + Paper-II (200M, 3h Essay/Precis/Grammar) + Interview (150M) = 600M",
                examPatternHi = "पेपर-I (125 प्रश्न, 250 अंक, 2घं) + पेपर-II (200 अंक, 3घं वर्णनात्मक) + साक्षात्कार (150 अंक) = 600 अंक",
                markingPatternEn = "Paper-I: +2.0 / −0.66 (1/3rd negative) · Paper-II: Descriptive (no negative)",
                markingPatternHi = "पेपर-I: +2.0 / −0.66 (1/3 नेगेटिव) · पेपर-II: वर्णनात्मक",
                syllabusEn = listOf(
                    "Paper-I: General Mental Ability, Science, Current Events, Indian Polity & Economy, History, Geography",
                    "Paper-II: Essays (in Hindi/English), Arguments, Report Writing, Precis & Grammar (English)"
                ),
                syllabusHi = listOf(
                    "पेपर-I: मानसिक क्षमता, विज्ञान, समसामयिकी, संविधान व अर्थव्यवस्था, इतिहास, भूगोल",
                    "पेपर-II: निबंध (हिंदी/अंग्रेज़ी), तर्क, रिपोर्ट लेखन, संक्षेपण व अंग्रेज़ी व्याकरण"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline from a recognized university (both male & female eligible).",
                qualificationDetailHi = "मान्यता प्राप्त विश्वविद्यालय से किसी भी विषय में स्नातक (पुरुष व महिला दोनों पात्र)।",
                ageRelaxationEn = "20–25 yrs · OBC +3 yrs · SC/ST +5 yrs · Central Govt. Servants +5 yrs.",
                ageRelaxationHi = "20–25 वर्ष · OBC +3 वर्ष · SC/ST +5 वर्ष · केंद्रीय कर्मचारी +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Assistant Commandant (CRPF/BSF/CISF)", "सहायक कमांडेंट", "Level 10", "₹56,100–₹1,77,500", "₹85,000–₹1,02,000/mo")
                )
            ),
            // 5. UPSC EPFO
            ExamBlueprint(
                jobId = "j_upsc_epfo",
                modeEn = "Offline Pen-Paper OMR Recruitment Test + Interview",
                modeHi = "ऑफ़लाइन OMR भर्ती परीक्षा + साक्षात्कार",
                examPatternEn = "Recruitment Test (120 Q, 300M, 2h) + Interview (100M) · Weightage Ratio 75:25",
                examPatternHi = "भर्ती परीक्षा (120 प्रश्न, 300 अंक, 2घं) + साक्षात्कार (100 अंक) · अनुपात 75:25",
                markingPatternEn = "+2.5 / −0.83 (1/3rd negative marking)",
                markingPatternHi = "+2.5 / −0.83 (1/3 नेगेटिव मार्किंग)",
                syllabusEn = listOf(
                    "General English, Indian Freedom Struggle, Current Events, Polity & Economy",
                    "General Accounting Principles, Industrial Relations & Labour Laws, Social Security",
                    "General Science, Computer Applications, Mental Ability & Quantitative Aptitude"
                ),
                syllabusHi = listOf(
                    "सामान्य अंग्रेज़ी, स्वतंत्रता संग्राम, समसामयिकी, संविधान व अर्थव्यवस्था",
                    "लेखांकन सिद्धांत, औद्योगिक संबंध व श्रम कानून, सामाजिक सुरक्षा",
                    "सामान्य विज्ञान, कंप्यूटर अनुप्रयोग, गणित व तार्किक क्षमता"
                ),
                qualificationDetailEn = "Bachelor's degree in any subject (EO/AO & APFC). Desirable: Diploma in Law/Public Admin/Management.",
                qualificationDetailHi = "किसी भी विषय में स्नातक (EO/AO एवं APFC हेतु)।",
                ageRelaxationEn = "EO/AO: Max 30 yrs · APFC: Max 35 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "EO/AO: अधिकतम 30 वर्ष · APFC: अधिकतम 35 वर्ष · OBC +3, SC/ST +5, PwBD +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("EO / AO (EPFO)", "प्रवर्तन / लेखा अधिकारी", "Level 8", "₹47,600–₹1,51,100", "₹74,000–₹86,000/mo"),
                    PostSalaryRow("APFC (EPFO)", "सहायक भविष्य निधि आयुक्त", "Level 10", "₹56,100–₹1,77,500", "₹86,000–₹1,02,000/mo")
                )
            ),
            // 6. SSC CGL
            ExamBlueprint(
                jobId = "j_ssc_cgl",
                modeEn = "Online CBT (Tier-I Qualifying + Tier-II Merit) + Typing DEST",
                modeHi = "ऑनलाइन CBT (टियर-I क्वालीफाइंग + टियर-II मेरिट) + टाइपिंग DEST",
                examPatternEn = "Tier-I: 100 Q / 200M / 60 min (Reasoning 25, GA 25, Quant 25, English 25) · Tier-II Paper-I: Sec-I (Maths 30 + Reas 30, 1h), Sec-II (Eng 45 + GA 25, 1h), Sec-III (Computer 20 Q Qual. + 15 min DEST) = 390M Merit",
                examPatternHi = "टियर-I: 100 प्रश्न / 200 अंक / 60 मिनट · टियर-II: गणित 30 + रीज़निंग 30 + अंग्रेज़ी 45 + GA 25 + कंप्यूटर 20 (क्वाली.) + DEST = 390 अंक मेरिट",
                markingPatternEn = "Tier-I: +2.0 / −0.50 · Tier-II: +3.0 / −1.0 (Computer Qual. 30% Gen)",
                markingPatternHi = "टियर-I: +2.0 / −0.50 · टियर-II: +3.0 / −1.0 (कंप्यूटर 30% उत्तीर्ण)",
                syllabusEn = listOf(
                    "Quant: Percentage, Ratio, Profit/Loss, SI/CI, TSD, Time & Work, Algebra, Geometry, Trigonometry, Mensuration, DI",
                    "Reasoning: Analogy, Series, Coding, Syllogism, Blood Relations, Mirror/Paper-Folding, Seating",
                    "English: Grammar, Active/Passive, Narration, Vocab, Idioms, Cloze Test, Comprehension",
                    "GA: History, Polity, Geography, Economy, Static GK, Science, Current Affairs + Basic Computer"
                ),
                syllabusHi = listOf(
                    "गणित: प्रतिशत, अनुपात, लाभ-हानि, ब्याज, चाल-समय-दूरी, कार्य-समय, बीजगणित, ज्यामिति, त्रिकोणमिति, क्षेत्रमिति",
                    "रीज़निंग: सादृश्यता, श्रृंखला, कोडिंग, न्याय निगमन, रक्त संबंध, दर्पण/कागज मोड़",
                    "अंग्रेज़ी: व्याकरण, वॉइस, नरेशन, शब्दावली, मुहावरे, क्लोज़ टेस्ट, गद्यांश",
                    "सामान्य ज्ञान: इतिहास, संविधान, भूगोल, अर्थव्यवस्था, स्टैटिक GK, विज्ञान, करेंट अफेयर्स + कंप्यूटर"
                ),
                qualificationDetailEn = "Bachelor's degree in any stream (JSO needs 60% Maths in 12th or Stats in grad; AAO/Auditor per notice).",
                qualificationDetailHi = "किसी भी संकाय में स्नातक (JSO हेतु 12वीं में 60% गणित या सांख्यिकी विषय)।",
                ageRelaxationEn = "18–27, 18–30 or 18–32 yrs (post-wise) · OBC +3, SC/ST +5, PwBD +10, ESM +3 yrs after service.",
                ageRelaxationHi = "18–27 / 18–30 / 18–32 वर्ष (पद-वार) · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("ASO (CSS / MEA / Railway)", "सहायक अनुभाग अधिकारी (ASO)", "Level 7", "₹44,900", "₹74,000–₹84,000/mo"),
                    PostSalaryRow("Income Tax / Excise Inspector", "इनकम टैक्स / एक्साइज़ इंस्पेक्टर", "Level 7", "₹44,900", "₹74,000–₹83,000/mo"),
                    PostSalaryRow("Auditor / Accountant (CAG/CGDA)", "लेखा परीक्षक / लेखाकार", "Level 5", "₹29,200", "₹49,000–₹56,000/mo"),
                    PostSalaryRow("Tax Assistant / PA / SA", "टैक्स असिस्टेंट / डाक सहायक", "Level 4", "₹25,500", "₹42,000–₹48,000/mo")
                )
            ),
            // 7. SSC CHSL
            ExamBlueprint(
                jobId = "j_ssc_chsl",
                modeEn = "Online CBT (Tier-I & Tier-II) + Typing / Skill Test",
                modeHi = "ऑनलाइन CBT (टियर-I व टियर-II) + टाइपिंग / स्किल टेस्ट",
                examPatternEn = "Tier-I: 100 Q / 200M / 60m (Eng, Reas, Quant, GA — 25 Q each) · Tier-II: Maths 30 + Reas 30 + Eng 40 + GA 20 + Computer 15 (Qual.) + Typing 35 WPM EN / 30 WPM HI",
                examPatternHi = "टियर-I: 100 प्रश्न / 200 अंक / 60 मिनट · टियर-II: गणित 30 + रीज़निंग 30 + अंग्रेज़ी 40 + GA 20 + कंप्यूटर 15 + टाइपिंग टेस्ट",
                markingPatternEn = "Tier-I: +2.0 / −0.50 · Tier-II: +3.0 / −1.0",
                markingPatternHi = "टियर-I: +2.0 / −0.50 · टियर-II: +3.0 / −1.0",
                syllabusEn = listOf(
                    "Quant: Arithmetic, Algebra, Basic Geometry, Trigonometry, Mensuration, Charts",
                    "Reasoning: Verbal & Non-verbal series, Coding, Venn Diagrams, Cubes/Dice",
                    "English: Error Spotting, Synonyms/Antonyms, Sentence Improvement, Comprehension",
                    "GA & Computer: Current Affairs, Indian History/Polity/Geo, MS Office, Networking basics"
                ),
                syllabusHi = listOf(
                    "गणित: अंकगणित, बीजगणित, ज्यामिति, त्रिकोणमिति, क्षेत्रमिति व ग्राफ",
                    "रीज़निंग: श्रृंखला, कोडिंग, वेन आरेख, घन/पासा व तर्क",
                    "अंग्रेज़ी: त्रुटि पहचान, पर्यायवाची/विलोम, वाक्य सुधार व गद्यांश",
                    "GK व कंप्यूटर: करेंट, इतिहास/संविधान/भूगोल, MS Office व नेटवर्किंग"
                ),
                qualificationDetailEn = "12th Pass from recognized board (DEO in C&AG requires Science stream with Mathematics).",
                qualificationDetailHi = "मान्यता प्राप्त बोर्ड से 12वीं उत्तीर्ण (C&AG DEO हेतु गणित सहित विज्ञान)।",
                ageRelaxationEn = "18–27 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "18–27 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("LDC / JSA", "अवर श्रेणी लिपिक (LDC/JSA)", "Level 2", "₹19,900", "₹33,000–₹38,000/mo"),
                    PostSalaryRow("DEO (Data Entry Operator)", "डेटा एंट्री ऑपरेटर (DEO)", "Level 4", "₹25,500", "₹42,000–₹48,000/mo"),
                    PostSalaryRow("DEO Grade 'A'", "डेटा एंट्री ऑपरेटर ग्रेड-A", "Level 5", "₹29,200", "₹48,000–₹55,000/mo")
                )
            ),
            // 8. SSC MTS
            ExamBlueprint(
                jobId = "j_ssc_mts",
                modeEn = "Online CBT (Session-I & Session-II same day) + PET (Havaldar only)",
                modeHi = "ऑनलाइन CBT (सत्र-I व II एक ही दिन) + PET (केवल हवलदार)",
                examPatternEn = "Session-I (Qual., 45m): Maths 20Q + Reas 20Q (120M) · Session-II (Merit, 45m): GA 25Q + English 25Q (150M)",
                examPatternHi = "सत्र-I (क्वाली., 45मि): गणित 20 + रीज़निंग 20 (120M) · सत्र-II (मेरिट, 45मि): GA 25 + अंग्रेज़ी 25 (150M)",
                markingPatternEn = "Session-I: +3 / NO negative marking · Session-II: +3 / −1.0 negative",
                markingPatternHi = "सत्र-I: +3 / कोई नेगेटिव नहीं · सत्र-II: +3 / −1.0 नेगेटिव",
                syllabusEn = listOf(
                    "Session-I: Arithmetic basics, LCM/HCF, Percent, Ratio, Puzzles, Coding, Mirror images",
                    "Session-II: Static GK, History, Polity, Geo, Science, Current Affairs & English Vocab/Grammar"
                ),
                syllabusHi = listOf(
                    "सत्र-I: अंकगणित, ल.स./म.स., प्रतिशत, अनुपात, कोडिंग व दर्पण प्रतिबिंब",
                    "सत्र-II: स्टैटिक GK, इतिहास, संविधान, भूगोल, विज्ञान, करेंट अफेयर्स व अंग्रेज़ी व्याकरण"
                ),
                qualificationDetailEn = "Matriculation (Class 10 Pass) from a recognized board.",
                qualificationDetailHi = "मान्यता प्राप्त बोर्ड से 10वीं (मैट्रिक) उत्तीर्ण।",
                ageRelaxationEn = "18–25 yrs (MTS) / 18–27 yrs (Havaldar) · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "18–25 वर्ष (MTS) / 18–27 वर्ष (हवलदार) · OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("MTS (Multi-Tasking Staff)", "मल्टी-टास्किंग स्टाफ (MTS)", "Level 1", "₹18,000", "₹31,000–₹36,000/mo"),
                    PostSalaryRow("Havaldar (CBIC / CBN)", "हवलदार (CBIC / CBN)", "Level 1", "₹18,000", "₹32,000–₹37,000/mo")
                )
            ),
            // 9. SSC GD
            ExamBlueprint(
                jobId = "j_ssc_gd",
                modeEn = "Online CBT + PET/PST + Medical + DV",
                modeHi = "ऑनलाइन CBT + शारीरिक परीक्षण (PET/PST) + मेडिकल",
                examPatternEn = "80 Q / 160M / 60 min · 4 Sections (20 Q each): Reasoning, GK/GA, Elementary Maths, English/Hindi (optional)",
                examPatternHi = "80 प्रश्न / 160 अंक / 60 मिनट · 4 खंड (20-20 प्रश्न): रीज़निंग, GK, प्रारंभिक गणित, हिंदी/अंग्रेज़ी",
                markingPatternEn = "+2.0 per right · −0.25 per wrong (1/8th negative)",
                markingPatternHi = "+2.0 सही पर · −0.25 गलत पर (1/8 नेगेटिव)",
                syllabusEn = listOf(
                    "Reasoning: Analogies, Coding, Visual Memory, Number Series, Syllogism",
                    "GK/GA: India & Neighbors, Sports, History, Culture, Geography, Economy, Polity",
                    "Maths: Number System, Decimals, Fractions, Ratio, SI/CI, Profit/Loss, Time & Work, Mensuration",
                    "Hindi/English: Grammar, Sandhi/Vilom/Muhavare or Error/Comprehension"
                ),
                syllabusHi = listOf(
                    "रीज़निंग: सादृश्यता, कोडिंग, श्रृंखला, न्याय निगमन व दृश्य स्मृति",
                    "सामान्य ज्ञान: भारत व पड़ोसी देश, खेल, इतिहास, संस्कृति, भूगोल, संविधान",
                    "गणित: संख्या पद्धति, भिन्न, अनुपात, ब्याज, लाभ-हानि, क्षेत्रमिति",
                    "हिंदी/अंग्रेज़ी: व्याकरण, विलोम, पर्यायवाची, मुहावरे या गद्यांश"
                ),
                qualificationDetailEn = "10th Pass (Matriculation). PET: Male 5 km in 24 min · Female 1.6 km in 8.5 min.",
                qualificationDetailHi = "10वीं उत्तीर्ण। PET: पुरुष 5 किमी (24 मि) · महिला 1.6 किमी (8.5 मि)।",
                ageRelaxationEn = "18–23 yrs · OBC +3, SC/ST +5, ESM +3 yrs.",
                ageRelaxationHi = "18–23 वर्ष · OBC +3, SC/ST +5, पूर्व सैनिक +3 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Constable GD (BSF/CRPF/CISF/ITBP/SSB/SSF)", "कांस्टेबल GD (CAPFs)", "Level 3", "₹21,700", "₹36,000–₹44,000/mo + Ration/Risk Allow.")
                ),
                examMediumEn = "English, Hindi + 13 Regional Languages",
                examMediumHi = "अंग्रेज़ी, हिंदी + 13 क्षेत्रीय भाषाएँ"
            ),
            // 10. SSC CPO
            ExamBlueprint(
                jobId = "j_ssc_cpo",
                modeEn = "Online CBT (Paper-I & Paper-II) + PET/PST + Medical",
                modeHi = "ऑनलाइन CBT (पेपर-I व II) + PET/PST + मेडिकल",
                examPatternEn = "Paper-I: 200 Q / 200M / 2h (Reas, GK, Quant, Eng — 50Q each) · Paper-II: English 200 Q / 200M / 2h (Total 400M)",
                examPatternHi = "पेपर-I: 200 प्रश्न / 200 अंक / 2घं · पेपर-II: अंग्रेज़ी 200 प्रश्न / 200 अंक / 2घं (कुल 400 अंक)",
                markingPatternEn = "+1.0 / −0.25 negative marking in both papers",
                markingPatternHi = "दोनों पेपर में +1.0 / −0.25 नेगेटिव मार्किंग",
                syllabusEn = listOf(
                    "Paper-I: Reasoning, General Knowledge, Quantitative Aptitude, English Comprehension",
                    "Paper-II: In-depth English Grammar, Vocab, Active/Passive, Narration, Cloze & Comprehension"
                ),
                syllabusHi = listOf(
                    "पेपर-I: रीज़निंग, सामान्य ज्ञान, गणित व अंग्रेज़ी बोध",
                    "पेपर-II: विस्तृत अंग्रेज़ी व्याकरण, शब्दावली, वॉइस, नरेशन व गद्यांश"
                ),
                qualificationDetailEn = "Bachelor's degree in any stream. Male candidates for Delhi Police SI must hold a valid LMV Driving License.",
                qualificationDetailHi = "किसी भी विषय में स्नातक। दिल्ली पुलिस SI (पुरुष) हेतु वैध ड्राइविंग लाइसेंस आवश्यक।",
                ageRelaxationEn = "20–25 yrs · OBC +3, SC/ST +5, Departmental/ESM rules apply.",
                ageRelaxationHi = "20–25 वर्ष · OBC +3, SC/ST +5 वर्ष छूट।",
                postSalaries = listOf(
                    PostSalaryRow("SI in Delhi Police / CAPFs", "सब-इंस्पेक्टर (दिल्ली पुलिस/CAPF)", "Level 6", "₹35,400–₹1,12,400", "₹58,000–₹70,000/mo")
                )
            ),
            // 11. SSC JE
            ExamBlueprint(
                jobId = "j_ssc_je",
                modeEn = "Online CBT (Paper-I & Paper-II Objective)",
                modeHi = "ऑनलाइन CBT (पेपर-I व II दोनों वस्तुनिष्ठ)",
                examPatternEn = "Paper-I: 200 Q / 200M / 2h (Reas 50 + GA 50 + Engg 100) · Paper-II: 100 Q / 300M / 2h (Core Engineering Branch) = 500M",
                examPatternHi = "पेपर-I: 200 प्रश्न / 200 अंक / 2घं · पेपर-II: 100 प्रश्न / 300 अंक / 2घं (मुख्य इंजीनियरिंग शाखा)",
                markingPatternEn = "Paper-I: +1.0 / −0.25 · Paper-II: +3.0 / −1.0",
                markingPatternHi = "पेपर-I: +1.0 / −0.25 · पेपर-II: +3.0 / −1.0",
                syllabusEn = listOf(
                    "Non-Tech: Reasoning, Current Events, Polity, History, Geo, General Science",
                    "Civil: Surveying, RCC, SOM, Fluid Mech, Soil, Irrigation, Highway, Estimation",
                    "Electrical: Circuits, Machines, Power Systems, Measurements, Basic Electronics",
                    "Mechanical: Thermo, IC Engines, Fluid Mech, Production, Theory of Machines, Strength"
                ),
                syllabusHi = listOf(
                    "नॉन-टेक: रीज़निंग, करेंट अफेयर्स, संविधान, इतिहास, भूगोल व सामान्य विज्ञान",
                    "सिविल / इलेक्ट्रिकल / मैकेनिकल: संबंधित इंजीनियरिंग के सभी कोर विषय"
                ),
                qualificationDetailEn = "3-year Diploma (often +2 yrs exp. in select depts) OR B.E./B.Tech in Civil/Mechanical/Electrical Engineering.",
                qualificationDetailHi = "संबंधित ब्रांच में डिप्लोमा या B.E./B.Tech डिग्री।",
                ageRelaxationEn = "Max 30 yrs (CPWD/MES/BRO 30–32 yrs) · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "अधिकतम 30–32 वर्ष (विभाग-वार) · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Junior Engineer (CPWD/MES/CWC/BRO)", "कनिष्ठ अभियंता (JE)", "Level 6", "₹35,400–₹1,12,400", "₹57,000–₹68,000/mo")
                )
            ),
            // 12. SSC Steno
            ExamBlueprint(
                jobId = "j_ssc_steno",
                modeEn = "Online CBT + Stenography Shorthand Skill Test",
                modeHi = "ऑनलाइन CBT + आशुलिपि (शॉर्टहैंड) कौशल परीक्षा",
                examPatternEn = "200 Q / 200M / 2h (Reasoning 50 + GA 50 + English 100) · Skill Test: Grade-C 100 WPM, Grade-D 80 WPM (10 min dictation)",
                examPatternHi = "200 प्रश्न / 200 अंक / 2घं (रीज़निंग 50 + GA 50 + अंग्रेज़ी 100) · स्किल: ग्रेड-C 100 WPM, ग्रेड-D 80 WPM",
                markingPatternEn = "+1.0 / −0.25 negative marking · Skill Test is qualifying",
                markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग · स्किल टेस्ट क्वालीफाइंग",
                syllabusEn = listOf(
                    "English (50% weightage): Grammar, Comprehension, Vocab, Active/Passive, Direct/Indirect",
                    "Reasoning (25%): Analogy, Coding, Series, Venn, Blood Relation",
                    "GA (25%): Static GK, Polity, Economy, History, Current Affairs"
                ),
                syllabusHi = listOf(
                    "अंग्रेज़ी (50%): व्याकरण, गद्यांश, शब्दावली, वॉइस, नरेशन",
                    "रीज़निंग (25%): सादृश्यता, कोडिंग, श्रृंखला, रक्त संबंध",
                    "GA (25%): स्टैटिक GK, संविधान, अर्थव्यवस्था, इतिहास व समसामयिकी"
                ),
                qualificationDetailEn = "12th Pass from recognized board + proficiency in English or Hindi Stenography.",
                qualificationDetailHi = "12वीं उत्तीर्ण + अंग्रेज़ी या हिंदी शॉर्टहैंड ज्ञान।",
                ageRelaxationEn = "Grade-D: 18–27 yrs · Grade-C: 18–30 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "ग्रेड-D: 18–27 वर्ष · ग्रेड-C: 18–30 वर्ष · OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Stenographer Grade D", "स्टेनोग्राफर ग्रेड-D", "Level 4", "₹25,500", "₹42,000–₹48,000/mo"),
                    PostSalaryRow("Stenographer Grade C", "स्टेनोग्राफर ग्रेड-C", "Level 6", "₹35,400", "₹57,000–₹67,000/mo")
                )
            ),
            // 13. RPSC Computer Instructor
            ExamBlueprint(
                jobId = "j_rpsc_ci",
                modeEn = "Offline OMR Written (Paper-I & Paper-II) — 5-Option Rule (E)",
                modeHi = "ऑफ़लाइन OMR लिखित (पेपर-I व II) — 5-विकल्प नियम (E)",
                examPatternEn = "Paper-I (100 Q, 100M, 2h): RJ GK, Current Affairs, Reasoning & Pedagogy · Paper-II (100 Q, 100M, 2h): CS, IT & Pedagogy (Total 200M · 40% min each paper)",
                examPatternHi = "पेपर-I (100 प्रश्न, 100 अंक, 2घं): राजस्थान GK व तर्कशक्ति · पेपर-II (100 प्रश्न, 100 अंक, 2घं): कंप्यूटर व शिक्षाशास्त्र (दोनों में न्यूनतम 40%)",
                markingPatternEn = "+1.0 / −0.33 (1/3rd negative) · Mandatory 5th bubble rule (blank penalty)",
                markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव) · 5वाँ विकल्प (E) अनिवार्य नियम",
                syllabusEn = listOf(
                    "Paper-I: Rajasthan Art & Culture, History, Geography, Science, Current Affairs, Maths/Reasoning",
                    "Paper-II: Pedagogy, Data Structures & Algorithms, DBMS & SQL, OS, Computer Networks & Subnetting, Digital Logic, COA, OOPs (C++/Java), Software Engg, Web/HTML/JS, Cybersecurity"
                ),
                syllabusHi = listOf(
                    "पेपर-I: राजस्थान कला-संस्कृति, इतिहास, भूगोल, विज्ञान, करेंट अफेयर्स व गणित/रीज़निंग",
                    "पेपर-II: शिक्षाशास्त्र, DSA, DBMS/SQL, OS, नेटवर्क व सबनेटिंग, डिजिटल लॉजिक, COA, OOPs, सॉफ्टवेयर इंजीनियरिंग, वेब टेक व साइबर सुरक्षा"
                ),
                qualificationDetailEn = "Basic CI: Grad + PGDCA/A-Level OR B.E./B.Tech/B.Sc(CS/IT)/BCA · Senior CI: M.E./M.Tech/M.Sc(CS/IT)/MCA.",
                qualificationDetailHi = "बेसिक CI: स्नातक + PGDCA या B.Tech/BCA/B.Sc(CS/IT) · सीनियर CI: MCA/M.Tech/M.Sc(CS/IT)।",
                ageRelaxationEn = "21–40 yrs · RJ OBC/EWS/MBC Male +5, Gen Female +5, SC/ST/Res Female +10 yrs.",
                ageRelaxationHi = "21–40 वर्ष · राजस्थान OBC/EWS पुरुष +5, सामान्य महिला +5, SC/ST/आरक्षित महिला +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Basic Computer Instructor", "बेसिक कंप्यूटर अनुदेशक", "Level 8 (RJ)", "₹26,300 (Prob. ₹18,500)", "₹42,000–₹48,000/mo post-probation"),
                    PostSalaryRow("Senior Computer Instructor", "वरिष्ठ कंप्यूटर अनुदेशक", "Level 10 (RJ)", "₹33,800 (Prob. ₹23,700)", "₹53,000–₹62,000/mo post-probation")
                )
            ),
            // 14. RPSC RAS
            ExamBlueprint(
                jobId = "j_rpsc_ras",
                modeEn = "Offline OMR (Prelims) + Descriptive Written (Mains) + Interview",
                modeHi = "ऑफ़लाइन OMR (प्री) + वर्णनात्मक (मेन्स) + साक्षात्कार",
                examPatternEn = "Prelims: 150 Q / 200M / 3h (Qualifying) · Mains: 4 Papers × 200M = 800M (GS I–III + Gen Hindi/Eng) · Interview: 100M (Total 900M)",
                examPatternHi = "प्री: 150 प्रश्न / 200 अंक / 3घं (क्वाली.) · मेन्स: 4 पेपर × 200 = 800 अंक · साक्षात्कार: 100 अंक (कुल 900 अंक)",
                markingPatternEn = "Prelims: +1.33 / −0.44 (1/3rd negative) · Mains: Descriptive",
                markingPatternHi = "प्री: +1.33 / −0.44 (1/3 नेगेटिव) · मेन्स: वर्णनात्मक",
                syllabusEn = listOf(
                    "Prelims: Rajasthan History/Art/Culture/Geo/Economy/Polity, Indian History/Polity/Economy, S&T, Reasoning, Current Affairs",
                    "Mains GS-I (History/Eco/Socio) · GS-II (Ethics/Sci/Geo) · GS-III (Polity/PubAd/Law/Sports) · Paper-IV (Hindi 120M + English 80M)"
                ),
                syllabusHi = listOf(
                    "प्री: राजस्थान इतिहास/कला-संस्कृति/भूगोल/अर्थव्यवस्था, भारतीय संविधान/इतिहास, विज्ञान, रीज़निंग, करेंट",
                    "मेन्स GS-I (इतिहास/अर्थ/समाज) · GS-II (नीति/विज्ञान/भूगोल) · GS-III (संविधान/लोक प्रशासन) · पेपर-IV (हिंदी 120 + अंग्रेज़ी 80)"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline from a recognized university + working knowledge of Hindi in Devanagari.",
                qualificationDetailHi = "किसी भी विषय में स्नातक + देवनागरी लिपि में हिंदी का कार्यसाधक ज्ञान।",
                ageRelaxationEn = "21–40 yrs (Non-gazetted employee 25–45) · RJ OBC/EWS +5, SC/ST +5/+10 yrs.",
                ageRelaxationHi = "21–40 वर्ष · राजस्थान आरक्षित वर्ग +5 से +10 वर्ष छूट।",
                postSalaries = listOf(
                    PostSalaryRow("RAS (State Admin Service / SDM)", "RAS (उपखंड अधिकारी)", "Level 14 (RJ)", "₹56,100", "₹84,000–₹98,000/mo post-probation"),
                    PostSalaryRow("RPS (Dy. SP)", "RPS (पुलिस उपाधीक्षक)", "Level 14 (RJ)", "₹56,100", "₹84,000–₹98,000/mo"),
                    PostSalaryRow("RTS / Tehsildar", "RTS / तहसीलदार", "Level 11 (RJ)", "₹37,800", "₹58,000–₹68,000/mo")
                )
            ),
            // 15. RPSC 1st & 2nd Grade Teacher
            ExamBlueprint(
                jobId = "j_rpsc_1g",
                modeEn = "Offline OMR (Paper-I GK + Paper-II Subject) — 40% Minimum Each",
                modeHi = "ऑफ़लाइन OMR (पेपर-I GK + पेपर-II विषय) — प्रत्येक में 40% न्यूनतम",
                examPatternEn = "1st Grade: Paper-I (75 Q, 150M, 1.5h) + Paper-II (150 Q, 300M, 3h) = 450M · 2nd Grade: Paper-I (100 Q, 200M, 2h) + Paper-II (150 Q, 300M, 2.5h) = 500M",
                examPatternHi = "1st ग्रेड: 150M + 300M = 450 अंक · 2nd ग्रेड: 200M + 300M = 500 अंक",
                markingPatternEn = "+2.0 / −0.66 (1/3rd negative) · 5-option OMR rule applies",
                markingPatternHi = "+2.0 / −0.66 (1/3 नेगेटिव) · 5वाँ विकल्प नियम लागू",
                syllabusEn = listOf(
                    "Paper-I: Rajasthan & Indian History, School Mgmt (1st Gr.), Current Affairs, Polity, Geography, Maths/Reas",
                    "Paper-II: Senior Secondary + Graduation/PG Subject Depth + Educational Psychology & Pedagogy"
                ),
                syllabusHi = listOf(
                    "पेपर-I: राजस्थान व भारत इतिहास, स्कूल प्रबंधन (1st ग्रेड), समसामयिकी, संविधान, भूगोल",
                    "पेपर-II: उच्च माध्यमिक + स्नातक/PG विषय व शिक्षा मनोविज्ञान/शिक्षाशास्त्र"
                ),
                qualificationDetailEn = "1st Grade: PG in subject + B.Ed · 2nd Grade: Graduation in subject + B.Ed / D.El.Ed per rules.",
                qualificationDetailHi = "1st ग्रेड: विषय में PG + B.Ed · 2nd ग्रेड: विषय में स्नातक + B.Ed।",
                ageRelaxationEn = "21–40 yrs · RJ category relaxations (+5 to +10 yrs).",
                ageRelaxationHi = "21–40 वर्ष · राजस्थान आरक्षित वर्ग (+5 से +10 वर्ष)।",
                postSalaries = listOf(
                    PostSalaryRow("School Lecturer (1st Grade)", "व्याख्याता (1st ग्रेड)", "Level 12 (RJ)", "₹44,300", "₹68,000–₹78,000/mo post-probation"),
                    PostSalaryRow("Senior Teacher (2nd Grade)", "वरिष्ठ अध्यापक (2nd ग्रेड)", "Level 11 (RJ)", "₹37,800", "₹58,000–₹68,000/mo post-probation")
                )
            ),
            // 16. RSMSSB LDC
            ExamBlueprint(
                jobId = "j_rsmssb_ldc",
                modeEn = "Offline OMR / CBT + Hindi & English Typing Test",
                modeHi = "ऑफ़लाइन OMR / CBT + हिंदी व अंग्रेज़ी टाइपिंग परीक्षा",
                examPatternEn = "Paper-I (150 Q, 100M, 3h): GK + Science + Maths · Paper-II (150 Q, 100M, 3h): Hindi 75 + English 75 · Phase-II Typing/Efficiency: 100M (Total 300M)",
                examPatternHi = "पेपर-I (100 अंक, 3घं): GK + विज्ञान + गणित · पेपर-II (100 अंक, 3घं): हिंदी + अंग्रेज़ी · टाइपिंग/दक्षता: 100 अंक",
                markingPatternEn = "+0.67 / −0.22 (1/3rd negative) · 40% qualifying each paper",
                markingPatternHi = "1/3 नेगेटिव मार्किंग · प्रत्येक पेपर में 40% न्यूनतम",
                syllabusEn = listOf(
                    "Paper-I: RJ GK, Current Affairs, Everyday Science, Algebra/Mensuration/Stats/Arithmetic",
                    "Paper-II: Hindi Grammar (Sandhi/Samas/Upsarg/Vilom/Shuddhi) & English Grammar/Translation"
                ),
                syllabusHi = listOf(
                    "पेपर-I: राजस्थान GK, करेंट अफेयर्स, दैनिक विज्ञान व गणित",
                    "पेपर-II: हिंदी व्याकरण (संधि, समास, उपसर्ग, विलोम) व अंग्रेज़ी व्याकरण/अनुवाद"
                ),
                qualificationDetailEn = "12th Pass + RSCIT / O-Level / Computer Diploma + Valid Rajasthan CET (12th Level) score.",
                qualificationDetailHi = "12वीं उत्तीर्ण + RSCIT / कंप्यूटर डिप्लोमा + राजस्थान CET (12वीं) उत्तीर्ण।",
                ageRelaxationEn = "18–40 yrs (+RJ category relaxations).",
                ageRelaxationHi = "18–40 वर्ष (+राजस्थान श्रेणी छूट)।",
                postSalaries = listOf(
                    PostSalaryRow("Clerk Grade-II / Junior Assistant", "लिपिक ग्रेड-II / कनिष्ठ सहायक", "Level 5 (RJ)", "₹20,800 (Prob. ₹14,600)", "₹33,000–₹39,000/mo post-probation")
                )
            ),
            // 17. RSMSSB Patwari
            ExamBlueprint(
                jobId = "j_rsmssb_patwari",
                modeEn = "Offline OMR Written Single Exam (5-Option Rule)",
                modeHi = "ऑफ़लाइन OMR एकल लिखित परीक्षा (5-विकल्प नियम)",
                examPatternEn = "150 Q / 300M / 3h · General Science/History/Polity/India (38 Q), RJ GK (30 Q), Hindi/Eng (22 Q), Reasoning/Maths (45 Q), Computer (15 Q)",
                examPatternHi = "150 प्रश्न / 300 अंक / 3घं · विज्ञान/भारत GK (38), राजस्थान GK (30), हिंदी/अंग्रेज़ी (22), गणित/रीज़निंग (45), कंप्यूटर (15)",
                markingPatternEn = "+2.0 / −0.66 (1/3rd negative marking)",
                markingPatternHi = "+2.0 / −0.66 (1/3 नेगेटिव मार्किंग)",
                syllabusEn = listOf(
                    "India GK & Science, Rajasthan History/Art/Culture/Geography/Polity",
                    "General English & Hindi, Mental Ability, Ratio/Percentage/Mensuration, Basic Computer"
                ),
                syllabusHi = listOf(
                    "भारत GK व विज्ञान, राजस्थान इतिहास/कला-संस्कृति/भूगोल/राजव्यवस्था",
                    "हिंदी व अंग्रेज़ी, रीज़निंग, प्रतिशत/अनुपात/क्षेत्रमिति, बेसिक कंप्यूटर"
                ),
                qualificationDetailEn = "Bachelor's degree + RSCIT / O-Level / Diploma in Computer + Rajasthan CET (Grad) where notified.",
                qualificationDetailHi = "स्नातक + RSCIT / O-Level / कंप्यूटर डिप्लोमा + CET (स्नातक)।",
                ageRelaxationEn = "18–40 yrs (+RJ category relaxations).",
                ageRelaxationHi = "18–40 वर्ष (+राजस्थान श्रेणी छूट)।",
                postSalaries = listOf(
                    PostSalaryRow("Patwari (Revenue Dept RJ)", "पटवारी (राजस्व विभाग)", "Level 5 (RJ)", "₹20,800 (Prob. ₹14,600)", "₹33,000–₹39,000/mo post-probation")
                )
            ),
            // 18. RSMSSB CET
            ExamBlueprint(
                jobId = "j_rsmssb_cet",
                modeEn = "Offline OMR Objective (Single Eligibility Exam)",
                modeHi = "ऑफ़लाइन OMR वस्तुनिष्ठ पात्रता परीक्षा",
                examPatternEn = "150 Q / 300M / 3h · Covers RJ GK, India GK, Science, Maths, Reasoning, Hindi, English & Computer",
                examPatternHi = "150 प्रश्न / 300 अंक / 3घं · राजस्थान व भारत GK, विज्ञान, गणित, रीज़निंग, हिंदी, अंग्रेज़ी व कंप्यूटर",
                markingPatternEn = "+2.0 / NO negative marking (check latest CET notice for updates)",
                markingPatternHi = "+2.0 / कोई नेगेटिव मार्किंग नहीं (नवीनतम सूचना देखें)",
                syllabusEn = listOf(
                    "Rajasthan & Indian History/Geography/Economy/Polity, Current Affairs",
                    "General Science, Arithmetic/Reasoning, Hindi & English Grammar, Computer Fundamentals"
                ),
                syllabusHi = listOf(
                    "राजस्थान व भारत इतिहास/भूगोल/अर्थव्यवस्था/संविधान व करेंट अफेयर्स",
                    "सामान्य विज्ञान, गणित/रीज़निंग, हिंदी व अंग्रेज़ी व्याकरण, बेसिक कंप्यूटर"
                ),
                qualificationDetailEn = "Senior Secondary Level: 12th Pass · Graduation Level: Bachelor's degree in any stream.",
                qualificationDetailHi = "सीनियर सेकेंडरी स्तर: 12वीं · स्नातक स्तर: किसी भी संकाय में स्नातक।",
                ageRelaxationEn = "18–40 yrs (+RJ relaxation up to 5–10 yrs).",
                ageRelaxationHi = "18–40 वर्ष (+राजस्थान श्रेणी छूट)।",
                postSalaries = listOf(
                    PostSalaryRow("Qualifying Score (Valid 1 yr)", "पात्रता परीक्षा (1 वर्ष वैध)", "Eligibility", "Unlocks 15+ posts", "L-4 to L-10 (₹28k–₹60k post-wise)")
                )
            ),
            // 19. REET
            ExamBlueprint(
                jobId = "j_reet",
                modeEn = "Offline OMR Objective (Level-1 Primary / Level-2 Upper Primary)",
                modeHi = "ऑफ़लाइन OMR वस्तुनिष्ठ (लेवल-1 व लेवल-2)",
                examPatternEn = "150 Q / 150M / 2.5h · CDP 30, Lang-I 30, Lang-II 30, Maths/EVS (L1) or Maths-Sci/SST (L2) 60 Q",
                examPatternHi = "150 प्रश्न / 150 अंक / 2.5घं · बाल विकास 30, भाषा-I 30, भाषा-II 30, विषय 60",
                markingPatternEn = "+1.0 / NO negative marking in REET Eligibility (Mains has −1/3 negative)",
                markingPatternHi = "+1.0 / REET पात्रता में कोई नेगेटिव नहीं (मुख्य परीक्षा में −1/3)",
                syllabusEn = listOf(
                    "Child Development & Pedagogy (CDP), Language-I & II (Hindi/English/Sanskrit/Urdu)",
                    "Level-1: Maths & EVS · Level-2: Maths & Science OR Social Studies (RJ context)"
                ),
                syllabusHi = listOf(
                    "बाल विकास व शिक्षाशास्त्र, भाषा-I व II (हिंदी/अंग्रेज़ी/संस्कृत)",
                    "लेवल-1: गणित व पर्यावरण · लेवल-2: गणित-विज्ञान या सामाजिक अध्ययन"
                ),
                qualificationDetailEn = "L1: 12th (50%) + D.El.Ed/BSTC · L2: Graduation + B.Ed / D.El.Ed per NCTE rules.",
                qualificationDetailHi = "L1: 12वीं (50%) + D.El.Ed/BSTC · L2: स्नातक + B.Ed।",
                ageRelaxationEn = "REET Eligibility: No upper age limit · Mains Teacher Recruitment: 18–40 yrs (+relaxation).",
                ageRelaxationHi = "REET पात्रता: कोई ऊपरी आयु सीमा नहीं · मेन्स भर्ती: 18–40 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("3rd Grade Teacher (L1/L2 Mains)", "तृतीय श्रेणी अध्यापक", "Level 10 (RJ)", "₹33,800 (Prob. ₹23,700)", "₹52,000–₹60,000/mo post-probation")
                )
            ),
            // 20. RRB NTPC
            ExamBlueprint(
                jobId = "j_rrb_ntpc",
                modeEn = "Online CBT-1 & CBT-2 + Typing / CBAT (post-wise)",
                modeHi = "ऑनलाइन CBT-1 व CBT-2 + टाइपिंग / CBAT (पद-वार)",
                examPatternEn = "CBT-1: 100 Q / 100M / 90m (GA 40 + Maths 30 + Reas 30) · CBT-2: 120 Q / 120M / 90m (GA 50 + Maths 35 + Reas 35)",
                examPatternHi = "CBT-1: 100 प्रश्न / 100 अंक / 90मि · CBT-2: 120 प्रश्न / 120 अंक / 90मि",
                markingPatternEn = "+1.0 / −0.33 (1/3rd negative marking)",
                markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव मार्किंग)",
                syllabusEn = listOf(
                    "GA: Current Affairs, Static GK, Science, History, Polity, Geography, Computers, Railways",
                    "Maths: Number System, Decimals, Percent, Ratio, SI/CI, Profit/Loss, Time/Work, TSD, Geometry, Stats",
                    "Reasoning: Analogy, Series, Coding, Syllogism, Venn, Puzzles, Data Sufficiency"
                ),
                syllabusHi = listOf(
                    "GA: करेंट अफेयर्स, स्टैटिक GK, विज्ञान, इतिहास, संविधान, भूगोल, कंप्यूटर व रेलवे",
                    "गणित: संख्या पद्धति, प्रतिशत, अनुपात, ब्याज, लाभ-हानि, समय-कार्य, ज्यामिति",
                    "रीज़निंग: सादृश्यता, श्रृंखला, कोडिंग, न्याय निगमन, वेन आरेख व पहेली"
                ),
                qualificationDetailEn = "UG Posts: 12th Pass (50% Gen) · Graduate Posts: Bachelor's degree in any discipline.",
                qualificationDetailHi = "अंडरग्रेजुएट पद: 12वीं (50%) · ग्रेजुएट पद: किसी भी विषय में स्नातक।",
                ageRelaxationEn = "UG: 18–33 yrs · Graduate: 18–36 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "UG: 18–33 वर्ष · ग्रेजुएट: 18–36 वर्ष · OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Commercial cum Ticket Clerk", "कमर्शियल कम टिकट क्लर्क", "Level 3", "₹21,700", "₹38,000–₹44,000/mo"),
                    PostSalaryRow("Goods Train Manager / Sr. Clerk", "गुड्स ट्रेन मैनेजर / वरिष्ठ क्लर्क", "Level 5", "₹29,200", "₹50,000–₹62,000/mo"),
                    PostSalaryRow("Station Master", "स्टेशन मास्टर", "Level 6", "₹35,400", "₹60,000–₹74,000/mo + night/DA")
                ),
                examMediumEn = "English, Hindi & 13 Regional Languages",
                examMediumHi = "अंग्रेज़ी, हिंदी + 13 क्षेत्रीय भाषाएँ"
            ),
            // 21. RRB ALP
            ExamBlueprint(
                jobId = "j_rrb_alp",
                modeEn = "Online CBT-1 → CBT-2 (Part A + B) → CBAT Psycho → Medical (A-1)",
                modeHi = "ऑनलाइन CBT-1 → CBT-2 (भाग A+B) → CBAT साइको → मेडिकल",
                examPatternEn = "CBT-1: 75 Q / 60m · CBT-2 Part A: 100 Q / 90m (Merit) + Part B: 75 Q / 60m Trade (35% qual.) · CBAT: 30% weightage",
                examPatternHi = "CBT-1: 75 प्रश्न / 60मि · CBT-2 भाग-A: 100 प्रश्न / 90मि + भाग-B: 75 प्रश्न / 60मि (ट्रेड) · CBAT",
                markingPatternEn = "+1.0 / −0.33 (1/3rd negative) · No negative in CBAT",
                markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव) · CBAT में नेगेटिव नहीं",
                syllabusEn = listOf(
                    "Maths, General Intelligence & Reasoning, General Science, Basic Science & Engineering (Drawings, Units, Levers, Electricity)",
                    "Part B: ITI Trade Syllabus (Electrician / Fitter / Diesel Mech / Electronics etc.)"
                ),
                syllabusHi = listOf(
                    "गणित, रीज़निंग, सामान्य विज्ञान व बेसिक इंजीनियरिंग (ड्राइंग, इकाई, विद्युत, ऊष्मा)",
                    "भाग B: संबंधित ITI ट्रेड सिलेबस"
                ),
                qualificationDetailEn = "10th + ITI (NCVT/SCVT) in relevant trade OR 3-yr Engineering Diploma / B.Tech.",
                qualificationDetailHi = "10वीं + संबंधित ट्रेड में ITI या इंजीनियरिंग डिप्लोमा/डिग्री।",
                ageRelaxationEn = "18–30 yrs (check latest upper age relaxation circulars) · OBC +3, SC/ST +5 yrs.",
                ageRelaxationHi = "18–30 वर्ष · OBC +3, SC/ST +5 वर्ष छूट।",
                postSalaries = listOf(
                    PostSalaryRow("Assistant Loco Pilot (ALP)", "सहायक लोको पायलट (ALP)", "Level 2", "₹19,900", "₹42,000–₹60,000/mo incl. Running Allow.")
                )
            ),
            // 22. RRB Technician
            ExamBlueprint(
                jobId = "j_rrb_tech",
                modeEn = "Online Single CBT + DV + Medical",
                modeHi = "ऑनलाइन एकल CBT + दस्तावेज़ सत्यापन + मेडिकल",
                examPatternEn = "100 Q / 100M / 90 min (Grade-I Signal: GA 10, Reas 15, Comp 20, Maths 20, Basic Sci & Eng 35 · Grade-III: Maths 25, Reas 25, Sci 40, GA 10)",
                examPatternHi = "100 प्रश्न / 100 अंक / 90 मिनट (ग्रेड-I सिग्नल व ग्रेड-III अलग-अलग वेटेज)",
                markingPatternEn = "+1.0 / −0.33 (1/3rd negative)",
                markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव)",
                syllabusEn = listOf(
                    "General Awareness, Reasoning, Quantitative Aptitude",
                    "Grade-I: Computer Applications, Basic Science & Engineering · Grade-III: 10th-level Physics/Chem/Bio"
                ),
                syllabusHi = listOf(
                    "सामान्य ज्ञान, रीज़निंग, गणित व विज्ञान",
                    "ग्रेड-I: कंप्यूटर अनुप्रयोग व बेसिक साइंस/इंजीनियरिंग"
                ),
                qualificationDetailEn = "Grade-III: 10th + ITI (or 12th PCM for S&T) · Grade-I Signal: B.Sc(Phy/Elec/CS/IT) / Diploma / B.Tech.",
                qualificationDetailHi = "ग्रेड-III: 10वीं + ITI / 12वीं PCM · ग्रेड-I: B.Sc/डिप्लोमा/B.Tech।",
                ageRelaxationEn = "Grade-III: 18–33 yrs · Grade-I: 18–36 yrs · OBC +3, SC/ST +5 yrs.",
                ageRelaxationHi = "ग्रेड-III: 18–33 वर्ष · ग्रेड-I: 18–36 वर्ष · OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Technician Grade-III", "टेक्नीशियन ग्रेड-III", "Level 2", "₹19,900", "₹34,000–₹40,000/mo"),
                    PostSalaryRow("Technician Grade-I Signal", "टेक्नीशियन ग्रेड-I सिग्नल", "Level 5", "₹29,200", "₹49,000–₹57,000/mo")
                )
            ),
            // 23. RRB Group D
            ExamBlueprint(
                jobId = "j_rrb_groupd",
                modeEn = "Online CBT + PET (Running & Weight Lift) + Medical",
                modeHi = "ऑनलाइन CBT + शारीरिक परीक्षण (PET) + मेडिकल",
                examPatternEn = "100 Q / 100M / 90m · General Science 25, Maths 25, Reasoning 30, GA/Current Affairs 20",
                examPatternHi = "100 प्रश्न / 100 अंक / 90मि · विज्ञान 25, गणित 25, रीज़निंग 30, GA/करेंट 20",
                markingPatternEn = "+1.0 / −0.33 (1/3rd negative marking)",
                markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव मार्किंग)",
                syllabusEn = listOf(
                    "NCERT Class 10 Science (Physics/Chem/Life Sci), Arithmetic & Elementary Algebra",
                    "Logical Reasoning, Current Affairs (Sports/S&T/Culture/Polity)"
                ),
                syllabusHi = listOf(
                    "NCERT 10वीं विज्ञान, अंकगणित व प्रारंभिक बीजगणित",
                    "रीज़निंग व समसामयिकी (खेल, विज्ञान, संस्कृति, राजनीति)"
                ),
                qualificationDetailEn = "10th Pass OR ITI (NCVT/SCVT) OR NAC from NCVT.",
                qualificationDetailHi = "10वीं उत्तीर्ण या ITI / NAC प्रमाणपत्र।",
                ageRelaxationEn = "18–33 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "18–33 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Track Maintainer / Pointsman / Helper", "ट्रैक मेंटेनर / पॉइंट्समैन / हेल्पर", "Level 1", "₹18,000", "₹30,000–₹36,000/mo + allowances")
                )
            ),
            // 24. IBPS PO
            ExamBlueprint(
                jobId = "j_ibps_po",
                modeEn = "Online CBT (Prelims + Mains Objective & Descriptive) + Interview",
                modeHi = "ऑनलाइन CBT (प्री + मेन्स वस्तुनिष्ठ व वर्णनात्मक) + साक्षात्कार",
                examPatternEn = "Prelims: 100 Q / 100M / 60m (Eng 30, Quant 35, Reas 35 — sectional 20m each) · Mains: 155 Q / 200M / 3h + Descriptive 2 Q (25M, 30m) · Interview: 100M",
                examPatternHi = "प्री: 100 प्रश्न / 100 अंक / 60मि · मेन्स: 155 प्रश्न / 200 अंक / 3घं + वर्णनात्मक 25 अंक · साक्षात्कार: 100 अंक",
                markingPatternEn = "+1.0 (approx.) / −0.25 negative marking · Sectional cutoffs apply",
                markingPatternHi = "−0.25 नेगेटिव मार्किंग · सेक्शनल कटऑफ लागू",
                syllabusEn = listOf(
                    "Quant & DI: Simplification, Quadratic, Series, Arithmetic, Caselets, Data Interpretation",
                    "Reasoning & Computer: Puzzles, Seating, Syllogism, Inequality, Input-Output, Critical Reasoning",
                    "English & Banking Awareness: RC, Cloze, Error, RBI Policy, Repo/CRR/SLR, Budgets, Financial News"
                ),
                syllabusHi = listOf(
                    "गणित व DI: सरलीकरण, द्विघात, श्रृंखला, अंकगणित व डेटा व्याख्या",
                    "रीज़निंग: पहेली, बैठक व्यवस्था, न्याय निगमन, असमानता, इनपुट-आउटपुट",
                    "अंग्रेज़ी व बैंकिंग जागरूकता: गद्यांश, RBI नीतियाँ, बजट व वित्तीय समाचार"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline from a recognized university + basic computer literacy.",
                qualificationDetailHi = "किसी भी विषय में स्नातक + बेसिक कंप्यूटर कार्यसाधक ज्ञान।",
                ageRelaxationEn = "20–30 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "20–30 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Probationary Officer (Scale-I)", "प्रोबेशनरी ऑफिसर (स्केल-I)", "JMGS-I", "₹48,480", "₹74,000–₹86,000/mo + lease/perks")
                )
            ),
            // 25. IBPS Clerk
            ExamBlueprint(
                jobId = "j_ibps_clerk",
                modeEn = "Online CBT (Prelims + Mains) + Local Language Check",
                modeHi = "ऑनलाइन CBT (प्री + मेन्स) + स्थानीय भाषा परीक्षण",
                examPatternEn = "Prelims: 100 Q / 100M / 60m · Mains: 190 Q / 200M / 160m (GA 50, Eng 40, Reas+Comp 50, Quant 50) — No Interview",
                examPatternHi = "प्री: 100 प्रश्न / 100 अंक / 60मि · मेन्स: 190 प्रश्न / 200 अंक / 160मि — कोई साक्षात्कार नहीं",
                markingPatternEn = "−0.25 negative marking · Sectional timing enforced",
                markingPatternHi = "−0.25 नेगेटिव मार्किंग · सेक्शनल टाइमर लागू",
                syllabusEn = listOf(
                    "Prelims: Numerical Ability, Reasoning Ability, English Language",
                    "Mains: General/Financial Awareness (last 6 months), DI, High-level Puzzles, Computer basics"
                ),
                syllabusHi = listOf(
                    "प्री: संख्यात्मक योग्यता, रीज़निंग व अंग्रेज़ी",
                    "मेन्स: बैंकिंग/वित्तीय जागरूकता, DI, पहेलियाँ व कंप्यूटर ज्ञान"
                ),
                qualificationDetailEn = "Graduation in any discipline + Certificate/Diploma/Degree in Computer + proficiency in state's official language.",
                qualificationDetailHi = "स्नातक + कंप्यूटर प्रमाणपत्र/डिप्लोमा + राज्य की स्थानीय भाषा का ज्ञान।",
                ageRelaxationEn = "20–28 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "20–28 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Customer Service Associate (Clerk)", "ग्राहक सेवा सहयोगी (क्लर्क)", "Clerical", "₹24,050", "₹40,000–₹48,000/mo gross")
                )
            ),
            // 26. IBPS RRB
            ExamBlueprint(
                jobId = "j_ibps_rrb",
                modeEn = "Online CBT (Prelims + Mains) + Interview (PO only)",
                modeHi = "ऑनलाइन CBT (प्री + मेन्स) + साक्षात्कार (केवल PO)",
                examPatternEn = "Prelims: 80 Q / 80M / 45m (Reas 40 + Quant 40 — No English in Pre!) · Mains: 200 Q / 200M / 2h (Choice: English OR Hindi)",
                examPatternHi = "प्री: 80 प्रश्न / 80 अंक / 45मि (केवल रीज़निंग + गणित!) · मेन्स: 200 प्रश्न / 200 अंक / 2घं (हिंदी या अंग्रेज़ी विकल्प)",
                markingPatternEn = "+1.0 / −0.25 negative marking",
                markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग",
                syllabusEn = listOf(
                    "Reasoning, Quantitative Aptitude (DI/Arithmetic/Series)",
                    "Mains additions: Computer Knowledge (40Q), General Awareness (40Q), English OR Hindi Language (40Q)"
                ),
                syllabusHi = listOf(
                    "रीज़निंग, संख्यात्मक योग्यता (DI/अंकगणित/श्रृंखला)",
                    "मेन्स अतिरिक्त: कंप्यूटर ज्ञान, सामान्य जागरूकता, हिंदी या अंग्रेज़ी भाषा"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline + Proficiency in local state language + Computer knowledge.",
                qualificationDetailHi = "स्नातक + संबंधित राज्य की स्थानीय भाषा व कंप्यूटर का ज्ञान।",
                ageRelaxationEn = "Office Asst: 18–28 yrs · Officer Scale-I: 18–30 yrs · OBC +3, SC/ST +5 yrs.",
                ageRelaxationHi = "ऑफिस असिस्टेंट: 18–28 वर्ष · स्केल-I PO: 18–30 वर्ष · OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Office Assistant (Multipurpose)", "ऑफिस असिस्टेंट (क्लर्क)", "RRB Clerk", "₹24,050", "₹38,000–₹44,000/mo"),
                    PostSalaryRow("Officer Scale-I (RRB PO)", "ऑफिसर स्केल-I (PO)", "Scale-I", "₹48,480", "₹68,000–₹78,000/mo")
                )
            ),
            // 27. SBI PO
            ExamBlueprint(
                jobId = "j_sbi_po",
                modeEn = "Online CBT (Pre + Mains + Psychometric) + GD & Interview",
                modeHi = "ऑनलाइन CBT (प्री + मेन्स + साइकोमेट्रिक) + GD व साक्षात्कार",
                examPatternEn = "Prelims: 100 Q / 100M / 60m (Eng 40, Quant 30, Reas 30) · Mains: 170 Q / 200M / 3h + Descriptive 50M · GD/Int: 50M",
                examPatternHi = "प्री: 100 प्रश्न / 100 अंक / 60मि · मेन्स: 200M + वर्णनात्मक 50M · GD/साक्षात्कार: 50M",
                markingPatternEn = "−0.25 negative marking in Prelims & Mains (no sectional cutoff in Prelims)",
                markingPatternHi = "−0.25 नेगेटिव मार्किंग (प्री व मेन्स में)",
                syllabusEn = listOf(
                    "High-level Data Analysis & Interpretation, Critical & Logical Puzzles, English RC/Grammar",
                    "Economy, Banking & RBI Circulars, Financial Awareness, Descriptive Essay/Letter/Email"
                ),
                syllabusHi = listOf(
                    "उच्च-स्तरीय डेटा विश्लेषण व DI, तार्किक पहेलियाँ, अंग्रेज़ी व्याकरण/गद्यांश",
                    "अर्थव्यवस्था, बैंकिंग व RBI परिपत्र, वित्तीय समाचार, वर्णनात्मक लेखन"
                ),
                qualificationDetailEn = "Graduation in any discipline (final-year students may apply provisionally).",
                qualificationDetailHi = "किसी भी संकाय में स्नातक (अंतिम वर्ष के छात्र भी पात्र)।",
                ageRelaxationEn = "21–30 yrs · OBC +3, SC/ST +5, PwBD +10 yrs (Max attempts apply: Gen 4).",
                ageRelaxationHi = "21–30 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष (सामान्य 4 प्रयास सीमा)।",
                postSalaries = listOf(
                    PostSalaryRow("SBI Probationary Officer (with 4 adv. inc.)", "SBI प्रोबेशनरी ऑफिसर (PO)", "JMGS-I", "₹48,480 (+4 inc.)", "₹82,000–₹96,000/mo + leased flat (CTC ₹18L+)")
                )
            ),
            // 28. SBI Clerk
            ExamBlueprint(
                jobId = "j_sbi_clerk",
                modeEn = "Online CBT (Prelims + Mains) + Language Proficiency Test",
                modeHi = "ऑनलाइन CBT (प्री + मेन्स) + स्थानीय भाषा परीक्षा",
                examPatternEn = "Prelims: 100 Q / 100M / 60m · Mains: 190 Q / 200M / 160m (GA 50, Eng 40, Quant 50, Reas+Comp 50) — No Interview",
                examPatternHi = "प्री: 100 प्रश्न / 100 अंक / 60मि · मेन्स: 190 प्रश्न / 200 अंक / 160मि — कोई साक्षात्कार नहीं",
                markingPatternEn = "−0.25 negative marking · Sectional timing applies",
                markingPatternHi = "−0.25 नेगेटिव मार्किंग · सेक्शनल टाइमर लागू",
                syllabusEn = listOf(
                    "Simplification, DI, Arithmetic, Puzzles, Seating, Blood Relation, English Comprehension",
                    "Current Affairs, Banking & Financial Awareness, Basic Computer"
                ),
                syllabusHi = listOf(
                    "सरलीकरण, DI, अंकगणित, पहेली, बैठक व्यवस्था व अंग्रेज़ी गद्यांश",
                    "करेंट अफेयर्स, बैंकिंग व वित्तीय जागरूकता, बेसिक कंप्यूटर"
                ),
                qualificationDetailEn = "Graduation in any stream + proficiency in local language of chosen state/circle.",
                qualificationDetailHi = "किसी भी संकाय में स्नातक + चुने गए राज्य की भाषा का ज्ञान।",
                ageRelaxationEn = "20–28 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "20–28 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Junior Associate (Customer Support & Sales)", "जूनियर एसोसिएट (क्लर्क)", "Clerical", "₹24,050", "₹44,000–₹48,000/mo gross")
                )
            ),
            // 29. RBI Grade B
            ExamBlueprint(
                jobId = "j_rbi_gradeb",
                modeEn = "Online CBT (Phase-I + Phase-II Objective & Descriptive) + Interview",
                modeHi = "ऑनलाइन CBT (फेज़-I + फेज़-II वस्तुनिष्ठ व वर्णनात्मक) + साक्षात्कार",
                examPatternEn = "Phase-I: 200 Q / 200M / 2h (GA 80, Reas 60, Eng 30, Quant 30) · Phase-II: ESI 100M + English Writing 100M + Finance & Mgmt 100M · Interview: 75M",
                examPatternHi = "फेज़-I: 200 प्रश्न / 200 अंक / 2घं · फेज़-II: ESI 100 + अंग्रेज़ी लेखन 100 + वित्त/प्रबंधन 100 · साक्षात्कार: 75 अंक",
                markingPatternEn = "Objective: −0.25 (1/4th negative) · Phase-II carries 50% Descriptive",
                markingPatternHi = "वस्तुनिष्ठ: −0.25 (1/4 नेगेटिव) · फेज़-II में 50% वर्णनात्मक",
                syllabusEn = listOf(
                    "Phase-I: Current/Economic GA, High-level Reasoning, Quant/DI, English",
                    "Phase-II: Economic & Social Issues (ESI), Financial Systems, Risk/Derivatives, Corporate Governance, Management & Ethics, Essay/Precis"
                ),
                syllabusHi = listOf(
                    "फेज़-I: आर्थिक समसामयिकी, रीज़निंग, गणित/DI व अंग्रेज़ी",
                    "फेज़-II: आर्थिक व सामाजिक मुद्दे (ESI), वित्तीय प्रणाली, प्रबंधन, नैतिकता व निबंध लेखन"
                ),
                qualificationDetailEn = "Graduation with 60% marks (50% SC/ST/PwBD) OR PG with 55% marks (pass for SC/ST/PwBD).",
                qualificationDetailHi = "60% अंकों सहित स्नातक (SC/ST/PwBD 50%) या 55% सहित PG।",
                ageRelaxationEn = "21–30 yrs (M.Phil/PhD +2/+4 yrs) · OBC +3, SC/ST +5, PwBD +10 yrs.",
                ageRelaxationHi = "21–30 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("RBI Officer Grade-B (DR)", "RBI ग्रेड-B अधिकारी", "Grade B", "₹55,200", "₹1,16,000–₹1,25,000/mo + housing/perks")
                )
            ),
            // 30. UPPSC PCS
            ExamBlueprint(
                jobId = "j_uppsc_pcs",
                modeEn = "Offline OMR (Prelims) + Descriptive Written (Mains) + Interview",
                modeHi = "ऑफ़लाइन OMR (प्री) + वर्णनात्मक (मेन्स) + साक्षात्कार",
                examPatternEn = "Prelims: GS-I (150 Q, 200M) + CSAT (100 Q, 200M, 33% qual.) · Mains: 8 Papers / 1500M (Hindi, Essay, GS I–IV + UP Special GS V–VI) · Interview: 100M",
                examPatternHi = "प्री: GS-I (200M) + CSAT (200M, 33%) · मेन्स: 8 पेपर / 1500 अंक (UP स्पेशल V–VI सहित) · साक्षात्कार: 100 अंक",
                markingPatternEn = "Prelims: −0.33 (1/3rd negative) · Mains: Descriptive",
                markingPatternHi = "प्री: −0.33 (1/3 नेगेटिव) · मेन्स: वर्णनात्मक",
                syllabusEn = listOf(
                    "Prelims: History, Geography, Polity, Economy, Environment, General Science, UP Current & Static GK",
                    "Mains: General Hindi, Essay, GS I–IV + dedicated UP Special GS-V & GS-VI (optional removed)"
                ),
                syllabusHi = listOf(
                    "प्री: इतिहास, भूगोल, संविधान, अर्थव्यवस्था, पर्यावरण, विज्ञान व UP करेंट",
                    "मेन्स: सामान्य हिंदी, निबंध, GS I–IV + UP स्पेशल GS-V व GS-VI"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline (specific streams for Sub-Registrar/BSA/BEO etc.).",
                qualificationDetailHi = "किसी भी विषय में स्नातक (कुछ विशेष पदों हेतु विशिष्ट योग्यता)।",
                ageRelaxationEn = "21–40 yrs · UP OBC/SC/ST +5 yrs · PwBD +15 yrs.",
                ageRelaxationHi = "21–40 वर्ष · UP OBC/SC/ST +5 वर्ष · दिव्यांग +15 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("SDM / Dy. SP / BDO", "SDM / DSP / BDO", "Level 10", "₹56,100", "₹82,000–₹95,000/mo"),
                    PostSalaryRow("Naib Tehsildar", "नायब तहसीलदार", "Level 7", "₹44,900", "₹65,000–₹74,000/mo")
                )
            ),
            // 31. BPSC CCE
            ExamBlueprint(
                jobId = "j_bpsc_cce",
                modeEn = "Offline OMR (Prelims) + Descriptive (Mains) + Interview",
                modeHi = "ऑफ़लाइन OMR (प्री) + वर्णनात्मक (मेन्स) + साक्षात्कार",
                examPatternEn = "Prelims: 150 Q / 150M / 2h (Qualifying) · Mains: Hindi (Qual 100M) + GS-I 300M + GS-II 300M + Essay 300M + Optional (MCQ Qual) = 900M · Interview: 120M",
                examPatternHi = "प्री: 150 प्रश्न / 150 अंक / 2घं · मेन्स: GS-I 300 + GS-II 300 + निबंध 300 = 900 अंक · साक्षात्कार: 120 अंक",
                markingPatternEn = "Prelims: +1.0 / −0.33 (1/3rd negative) · Mains: Descriptive",
                markingPatternHi = "प्री: +1.0 / −0.33 (1/3 नेगेटिव) · मेन्स: वर्णनात्मक",
                syllabusEn = listOf(
                    "Bihar History (1857, Champaran, Maurya/Gupta), Geography, Polity, Economy, General Science, Current Affairs",
                    "Mains: Modern History + DI Stats (GS-I), Polity/Eco/S&T (GS-II), 3 Essays incl. Bihar cultural theme"
                ),
                syllabusHi = listOf(
                    "बिहार इतिहास, भूगोल, संविधान, अर्थव्यवस्था, विज्ञान व करेंट अफेयर्स",
                    "मेन्स: आधुनिक इतिहास व DI (GS-I), संविधान/अर्थ/S&T (GS-II), निबंध (GS-III)"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline from a recognized university.",
                qualificationDetailHi = "मान्यता प्राप्त विश्वविद्यालय से किसी भी विषय में स्नातक।",
                ageRelaxationEn = "20/21/22 to 37 yrs (Male UR) · Female UR / BC / EBC: 40 yrs · SC/ST: 42 yrs.",
                ageRelaxationHi = "20–37 वर्ष (सामान्य पुरुष) · महिला/BC/EBC: 40 वर्ष · SC/ST: 42 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("SDM / DSP / District Welfare Officer", "SDM / DSP / जिला कल्याण अधिकारी", "Level 9 (BR)", "₹53,100", "₹78,000–₹92,000/mo"),
                    PostSalaryRow("Revenue Officer / BPR Officer", "राजस्व अधिकारी / प्रखंड अधिकारी", "Level 7 (BR)", "₹44,900", "₹65,000–₹74,000/mo")
                )
            ),
            // 32. MPPSC SSE
            ExamBlueprint(
                jobId = "j_mppsc_sse",
                modeEn = "Offline OMR (Prelims) + Descriptive (Mains) + Interview",
                modeHi = "ऑफ़लाइन OMR (प्री) + वर्णनात्मक (मेन्स) + साक्षात्कार",
                examPatternEn = "Prelims: GS 100 Q (200M) + CSAT 100 Q (200M) · Mains: 6 Papers = 1500M · Interview: 185M",
                examPatternHi = "प्री: GS (200M) + CSAT (200M) · मेन्स: 6 पेपर = 1500 अंक · साक्षात्कार: 185 अंक",
                markingPatternEn = "Prelims: +2.0 / NO negative marking",
                markingPatternHi = "प्री: +2.0 / कोई नेगेटिव मार्किंग नहीं",
                syllabusEn = listOf(
                    "Heavy MP Special GK (History/Tribes/Geography/Polity/Economy), ICT/E-Governance, National Commissions, Science"
                ),
                syllabusHi = listOf(
                    "मध्य प्रदेश विशेष GK (इतिहास, जनजातियाँ, भूगोल, संविधान, अर्थव्यवस्था), ICT, आयोग व विज्ञान"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline from a recognized university.",
                qualificationDetailHi = "मान्यता प्राप्त विश्वविद्यालय से स्नातक डिग्री।",
                ageRelaxationEn = "21–40 yrs (33 yrs uniformed posts) · MP Reserved +5 yrs.",
                ageRelaxationHi = "21–40 वर्ष (वर्दीधारी 33 वर्ष) · MP आरक्षित वर्ग +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Deputy Collector / DSP", "डिप्टी कलेक्टर / DSP", "Level 12 (MP)", "₹56,100", "₹82,000–₹94,000/mo"),
                    PostSalaryRow("Naib Tehsildar", "नायब तहसीलदार", "Level 9 (MP)", "₹36,200", "₹54,000–₹62,000/mo")
                )
            ),
            // 33. MPSC State
            ExamBlueprint(
                jobId = "j_mpsc_state",
                modeEn = "Offline OMR (Prelims) + Descriptive Written (Mains) + Interview",
                modeHi = "ऑफ़लाइन OMR (प्री) + वर्णनात्मक (मेन्स) + साक्षात्कार",
                examPatternEn = "Prelims: GS 200M + CSAT 200M (33% qual.) · Mains: 9 Papers (UPSC-aligned descriptive) = 1750M · Interview: 275M",
                examPatternHi = "प्री: GS 200M + CSAT 200M · मेन्स: 9 पेपर = 1750 अंक · साक्षात्कार: 275 अंक",
                markingPatternEn = "Prelims: −0.25 (1/4th negative marking)",
                markingPatternHi = "प्री: −0.25 (1/4 नेगेटिव मार्किंग)",
                syllabusEn = listOf(
                    "Maharashtra History/Geography/Economy, Indian Polity, Environment, Science & Tech, Marathi & English"
                ),
                syllabusHi = listOf(
                    "महाराष्ट्र इतिहास/भूगोल/अर्थव्यवस्था, संविधान, पर्यावरण, विज्ञान, मराठी व अंग्रेज़ी"
                ),
                qualificationDetailEn = "Bachelor's degree in any discipline + working knowledge of Marathi language.",
                qualificationDetailHi = "स्नातक डिग्री + मराठी भाषा का कार्यसाधक ज्ञान।",
                ageRelaxationEn = "19–38 yrs · MH Reserved +5 yrs.",
                ageRelaxationHi = "19–38 वर्ष · महाराष्ट्र आरक्षित वर्ग +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Deputy Collector / Dy. SP", "उप जिलाधिकारी / DSP", "S-20 (MH)", "₹56,100", "₹84,000–₹96,000/mo")
                )
            ),
            // 34. CTET
            ExamBlueprint(
                jobId = "j_ctet",
                modeEn = "Offline Pen-Paper OMR Objective (Paper-I & Paper-II)",
                modeHi = "ऑफ़लाइन OMR वस्तुनिष्ठ (पेपर-I व पेपर-II)",
                examPatternEn = "150 Q / 150M / 2.5h each · Paper-I (Class 1–5): CDP, Lang-I, Lang-II, Maths, EVS (30 each) · Paper-II (Class 6–8): CDP, Lang-I, Lang-II, Maths-Sci/SST (60)",
                examPatternHi = "150 प्रश्न / 150 अंक / 2.5घं · पेपर-I (कक्षा 1–5) व पेपर-II (कक्षा 6–8)",
                markingPatternEn = "+1.0 / NO negative marking · Qualifying: 60% Gen (90/150), 55% Res (82/150)",
                markingPatternHi = "+1.0 / कोई नेगेटिव नहीं · उत्तीर्ण: सामान्य 60% (90), आरक्षित 55% (82)",
                syllabusEn = listOf(
                    "Child Development & Inclusive Education, Pedagogy, Two Languages (Hindi/English/20 options)",
                    "Paper-I: Maths & EVS · Paper-II: NCERT Class 6–8 Maths/Science OR Social Studies"
                ),
                syllabusHi = listOf(
                    "बाल विकास व समावेशी शिक्षा, शिक्षाशास्त्र, दो भाषाएँ",
                    "पेपर-I: गणित व पर्यावरण · पेपर-II: NCERT कक्षा 6–8 गणित-विज्ञान या सामाजिक विज्ञान"
                ),
                qualificationDetailEn = "Paper-I: 12th (50%) + D.El.Ed · Paper-II: Graduation + B.Ed / D.El.Ed (check NCTE updates).",
                qualificationDetailHi = "पेपर-I: 12वीं (50%) + D.El.Ed · पेपर-II: स्नातक + B.Ed।",
                ageRelaxationEn = "No Upper Age Limit · Certificate Validity: Lifetime.",
                ageRelaxationHi = "कोई ऊपरी आयु सीमा नहीं · प्रमाणपत्र आजीवन वैध।",
                postSalaries = listOf(
                    PostSalaryRow("Unlocks KVS / NVS / DSSSB / Army Schools", "KVS / NVS / DSSSB पात्रता", "Eligibility", "Lifetime Cert", "Enables PRT ₹52k+ / TGT ₹68k+")
                )
            ),
            // 35. KVS / NVS
            ExamBlueprint(
                jobId = "j_kvs",
                modeEn = "Online CBT + Demo Teaching & Interview",
                modeHi = "ऑनलाइन CBT + डेमो शिक्षण व साक्षात्कार",
                examPatternEn = "180 Q / 180M / 3h · Languages, GA/CA, Reasoning, Computer, Perspectives on Education & Leadership + Subject (80–100 Q) · Merit 70% CBT : 30% Demo+Int",
                examPatternHi = "180 प्रश्न / 180 अंक / 3घं · भाषा, GK, रीज़निंग, कंप्यूटर, शिक्षाशास्त्र + विषय · अनुपात 70:30",
                markingPatternEn = "+1.0 / NO negative marking (check latest KVS cycle notice)",
                markingPatternHi = "+1.0 / कोई नेगेटिव नहीं (नवीनतम अधिसूचना देखें)",
                syllabusEn = listOf(
                    "General English/Hindi, GA/Current Affairs, Reasoning, Computer Literacy",
                    "NEP 2020, Pedagogy & Inclusive Education + NCERT-based core subject (PRT/TGT/PGT)"
                ),
                syllabusHi = listOf(
                    "सामान्य हिंदी/अंग्रेज़ी, GK/करेंट, रीज़निंग, कंप्यूटर ज्ञान",
                    "NEP 2020, शिक्षाशास्त्र + NCERT आधारित मुख्य विषय"
                ),
                qualificationDetailEn = "PRT: 12th+D.El.Ed+CTET-I · TGT: Grad+B.Ed+CTET-II · PGT: PG (50%)+B.Ed.",
                qualificationDetailHi = "PRT: 12वीं+D.El.Ed+CTET-I · TGT: स्नातक+B.Ed+CTET-II · PGT: PG+B.Ed।",
                ageRelaxationEn = "PRT: 30 yrs · TGT: 35 yrs · PGT: 40 yrs · Women +10 yrs (KVS), OBC +3, SC/ST +5 yrs.",
                ageRelaxationHi = "PRT: 30 वर्ष · TGT: 35 वर्ष · PGT: 40 वर्ष · महिला +10 वर्ष (KVS), OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("PRT (Primary Teacher)", "प्राथमिक शिक्षक (PRT)", "Level 6", "₹35,400", "₹54,000–₹64,000/mo"),
                    PostSalaryRow("TGT (Trained Graduate Teacher)", "प्रशिक्षित स्नातक शिक्षक (TGT)", "Level 7", "₹44,900", "₹68,000–₹79,000/mo"),
                    PostSalaryRow("PGT (Post Graduate Teacher)", "स्नातकोत्तर शिक्षक (PGT)", "Level 8", "₹47,600", "₹74,000–₹86,000/mo")
                )
            ),
            // 36. AFCAT
            ExamBlueprint(
                jobId = "j_afcat",
                modeEn = "Online CBT + 5-Day AFSB Interview + Medical",
                modeHi = "ऑनलाइन CBT + 5-दिवसीय AFSB साक्षात्कार + मेडिकल",
                examPatternEn = "100 Q / 300M / 2h · General Awareness, Verbal Ability in English, Numerical Ability, Reasoning & Military Aptitude",
                examPatternHi = "100 प्रश्न / 300 अंक / 2घं · सामान्य ज्ञान, अंग्रेज़ी, गणित व रीज़निंग/सैन्य योग्यता",
                markingPatternEn = "+3.0 per correct · −1.0 per wrong (1/3rd negative)",
                markingPatternHi = "+3.0 सही पर · −1.0 गलत पर (1/3 नेगेटिव)",
                syllabusEn = listOf(
                    "English Comprehension & Vocab, History/Defence/Sports/Polity/Current Affairs",
                    "Arithmetic (Decimal/Time/Speed/CI/Ratio/Profit), Venn/Series/Spatial Reasoning"
                ),
                syllabusHi = listOf(
                    "अंग्रेज़ी गद्यांश व शब्दावली, इतिहास/रक्षा/खेल/संविधान/करेंट",
                    "अंकगणित व वेन आरेख/श्रृंखला/स्थानिक रीज़निंग"
                ),
                qualificationDetailEn = "Flying/Ground Non-Tech: Grad (60%) + 50% Maths/Phy in 12th (Flying) · Tech: B.Tech (60%).",
                qualificationDetailHi = "फ्लाइंग/नॉन-टेक: स्नातक (60%) · टेक्निकल: B.Tech (60%)।",
                ageRelaxationEn = "Flying: 20–24 yrs (26 w/ CPL) · Ground Duty: 20–26 yrs (no category relaxation).",
                ageRelaxationHi = "फ्लाइंग: 20–24 वर्ष · ग्राउंड ड्यूटी: 20–26 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Flying Officer (IAF)", "फ्लाइंग ऑफिसर (वायुसेना)", "Level 10", "₹56,100 + ₹15,500 MSP", "₹98,000–₹1,25,000/mo (+Flying Allow.)")
                )
            ),
            // 37. ISRO / DRDO
            ExamBlueprint(
                jobId = "j_drdo_isro",
                modeEn = "Online CBT / GATE Score Shortlist + Skill Test / Interview",
                modeHi = "ऑनलाइन CBT / GATE शॉर्टलिस्ट + स्किल टेस्ट / साक्षात्कार",
                examPatternEn = "Scientist-B: 80–100 Technical Q (90–120m) + Interview · Tech-B / STA-B: Tier-I CBT + Skill Test (qualifying)",
                examPatternHi = "वैज्ञानिक-B: 80–100 तकनीकी प्रश्न + साक्षात्कार · टेक्नीशियन/STA-B: CBT + स्किल टेस्ट",
                markingPatternEn = "ISRO ICRB: +1.0 / −0.33 (1/3rd negative) · DRDO CEPTAM: Verify cycle notice",
                markingPatternHi = "ISRO ICRB: +1.0 / −0.33 (1/3 नेगेटिव) · DRDO: अधिसूचना देखें",
                syllabusEn = listOf(
                    "Scientist-B (CS/EC/ME): GATE-level Core Engineering, Maths & Aptitude",
                    "STA-B / Tech-B: Diploma/ITI Core Trade, Reasoning, Quant, English & Science"
                ),
                syllabusHi = listOf(
                    "वैज्ञानिक-B (CS/EC/ME): GATE-स्तरीय कोर इंजीनियरिंग व गणित",
                    "STA-B / Tech-B: डिप्लोमा/ITI ट्रेड, रीज़निंग, गणित, अंग्रेज़ी व विज्ञान"
                ),
                qualificationDetailEn = "Scientist-B: B.E./B.Tech/M.Sc (65% / 6.84 CGPA) · STA-B: Diploma/B.Sc · Tech-B: 10th + ITI.",
                qualificationDetailHi = "वैज्ञानिक-B: B.Tech/M.Sc (65%) · STA-B: डिप्लोमा/B.Sc · Tech-B: 10वीं+ITI।",
                ageRelaxationEn = "Tech/STA: 18–28 yrs · Scientist-B: max 28–35 yrs (post-wise) · OBC +3, SC/ST +5 yrs.",
                ageRelaxationHi = "Tech/STA: 18–28 वर्ष · वैज्ञानिक-B: अधिकतम 28–35 वर्ष · OBC +3, SC/ST +5 वर्ष।",
                postSalaries = listOf(
                    PostSalaryRow("Technician-B", "टेक्नीशियन-B", "Level 3", "₹21,700", "₹36,000–₹42,000/mo"),
                    PostSalaryRow("STA-B / Technical Asst.", "STA-B / तकनीकी सहायक", "Level 6/7", "₹35,400–₹44,900", "₹58,000–₹75,000/mo"),
                    PostSalaryRow("Scientist / Engineer 'SC/B'", "वैज्ञानिक / इंजीनियर 'B/SC'", "Level 10", "₹56,100", "₹88,000–₹1,05,000/mo + PRIS")
                )
            )
        ).associateBy { it.jobId }
    }
}
