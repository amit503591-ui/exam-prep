package com.example.data.local

/**
 * Additional bilingual exam guide blueprints for the 25 expanded government job vacancies
 * (police, defence, state PSC, railways, banking, PSU, teaching, and judiciary clerk exams).
 */
object ExtraExamBlueprints {
    fun buildAll(): Map<String, ExamBlueprint> = listOf(
        ExamBlueprint(
            jobId = "j_ssc_selpost",
            modeEn = "Online CBT + Skill Test (post-wise)",
            modeHi = "ऑनलाइन CBT + स्किल टेस्ट (पद-वार)",
            examPatternEn = "100 Q / 200M / 60 min (GI 25, GA 25, Quant 25, English 25)",
            examPatternHi = "100 प्रश्न / 200 अंक / 60 मिनट (रीज़निंग 25, GA 25, गणित 25, अंग्रेज़ी 25)",
            markingPatternEn = "+2.0 / −0.50 negative marking",
            markingPatternHi = "+2.0 / −0.50 नेगेटिव मार्किंग",
            syllabusEn = listOf("Reasoning, General Awareness, Quantitative Aptitude, English Language (Matric/HS/Grad level)"),
            syllabusHi = listOf("रीज़निंग, सामान्य ज्ञान, गणित, अंग्रेज़ी (10वीं / 12वीं / स्नातक स्तर)"),
            qualificationDetailEn = "10th / 12th / Graduation + post-specific experience or diploma as per post code.",
            qualificationDetailHi = "पद कोड अनुसार 10वीं / 12वीं / स्नातक व संबंधित अनुभव/डिप्लोमा।",
            ageRelaxationEn = "18–25 / 18–27 / 18–30 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
            ageRelaxationHi = "18–25 / 18–27 / 18–30 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("MTS / Attendant", "MTS / परिचारक", "Level 1", "₹18,000", "₹31,000–₹35,000/mo"),
                PostSalaryRow("Clerk / Tech Asst.", "लिपिक / तकनीकी सहायक", "Level 4–6", "₹25,500–₹35,400", "₹44,000–₹62,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_up_police_si",
            modeEn = "Online CBT + DV/PST + Running PET",
            modeHi = "ऑनलाइन CBT + DV/PST + दौड़ PET",
            examPatternEn = "160 Q / 400M / 120 min (Hindi 40, Law/Polity/GK 40, Maths 40, Reasoning 40) · 35% min/section, 50% overall",
            examPatternHi = "160 प्रश्न / 400 अंक / 120 मिनट (हिंदी 40, मूलविधि/संविधान/GK 40, गणित 40, रीज़निंग 40)",
            markingPatternEn = "+2.5 / No negative marking",
            markingPatternHi = "+2.5 / कोई नेगेटिव मार्किंग नहीं",
            syllabusEn = listOf("General Hindi, Constitution & Mool Vidhi, UP GK, Numerical Ability, Mental Aptitude/IQ/Reasoning"),
            syllabusHi = listOf("सामान्य हिंदी, संविधान व मूलविधि, UP GK, संख्यात्मक योग्यता, मानसिक अभिरुचि व रीज़निंग"),
            qualificationDetailEn = "Bachelor's degree from a UGC-recognized university.",
            qualificationDetailHi = "मान्यता प्राप्त विश्वविद्यालय से स्नातक।",
            ageRelaxationEn = "21–28 yrs · UP OBC/SC/ST +5 yrs.",
            ageRelaxationHi = "21–28 वर्ष · UP OBC/SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Sub-Inspector (Civil)", "उप-निरीक्षक (नागरिक पुलिस)", "Level 6", "₹35,400", "₹54,000–₹62,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_up_police_const",
            modeEn = "Offline OMR Written + DV/PST + PET",
            modeHi = "ऑफ़लाइन OMR लिखित + DV/PST + PET",
            examPatternEn = "150 Q / 300M / 120 min (GK 38, Hindi 37, Maths 38, Reasoning 37)",
            examPatternHi = "150 प्रश्न / 300 अंक / 120 मिनट (GK 38, हिंदी 37, गणित 38, रीज़निंग 37)",
            markingPatternEn = "+2.0 / −0.50 negative marking",
            markingPatternHi = "+2.0 / −0.50 नेगेटिव मार्किंग",
            syllabusEn = listOf("General Knowledge, UP Special, General Hindi, Numerical & Mental Ability, Reasoning"),
            syllabusHi = listOf("सामान्य ज्ञान, UP विशेष, सामान्य हिंदी, गणित व मानसिक क्षमता, रीज़निंग"),
            qualificationDetailEn = "12th Pass (Intermediate) from recognized board.",
            qualificationDetailHi = "मान्यता प्राप्त बोर्ड से 12वीं उत्तीर्ण।",
            ageRelaxationEn = "Male 18–22/25, Female 18–25/28 yrs (+UP OBC/SC/ST +5 yrs).",
            ageRelaxationHi = "पुरुष 18–22/25, महिला 18–25/28 वर्ष (+UP OBC/SC/ST +5 वर्ष)।",
            postSalaries = listOf(
                PostSalaryRow("Constable (UP Police)", "कांस्टेबल (UP पुलिस)", "Level 3", "₹21,700", "₹34,000–₹39,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rj_police_si",
            modeEn = "Offline OMR (Paper-I & II) + PET + Interview",
            modeHi = "ऑफ़लाइन OMR (पेपर-I व II) + PET + साक्षात्कार",
            examPatternEn = "Paper-I Hindi (200M, 2h) + Paper-II GK/GS (200M, 2h) + PET (100M Qual.) + Interview (50M)",
            examPatternHi = "पेपर-I हिंदी (200 अंक) + पेपर-II GK/GS (200 अंक) + PET + साक्षात्कार (50 अंक)",
            markingPatternEn = "+2.0 / −0.66 (1/3rd negative)",
            markingPatternHi = "+2.0 / −0.66 (1/3 नेगेटिव)",
            syllabusEn = listOf("Paper-I: General Hindi Grammar & Vocab · Paper-II: Rajasthan History/Art/Geo, Polity, Economy, Sci-Tech, Reasoning, CA"),
            syllabusHi = listOf("पेपर-I: सामान्य हिंदी · पेपर-II: राजस्थान इतिहास/कला/भूगोल, संविधान, अर्थव्यवस्था, विज्ञान, रीज़निंग, करेंट"),
            qualificationDetailEn = "Graduation + working knowledge of Hindi in Devanagari script & Rajasthani culture.",
            qualificationDetailHi = "स्नातक + देवनागरी हिंदी एवं राजस्थानी संस्कृति का ज्ञान।",
            ageRelaxationEn = "20–25 yrs · RJ OBC/SC/ST/EWS Male +5 yrs, Female +10 yrs.",
            ageRelaxationHi = "20–25 वर्ष · RJ आरक्षित पुरुष +5 वर्ष, महिला +10 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Sub-Inspector (RPSC)", "उप-निरीक्षक (राजस्थान पुलिस)", "Level 11 (RJ)", "₹37,800 (post-probation)", "₹56,000–₹65,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rj_police_const",
            modeEn = "PET/PST + Online CBT / OMR Written",
            modeHi = "PET/PST + ऑनलाइन CBT / OMR लिखित",
            examPatternEn = "150 Q / 150M / 120 min (Reasoning/Comp 60, GK/Sci/CA 45, Rajasthan GK 45)",
            examPatternHi = "150 प्रश्न / 150 अंक / 120 मिनट (रीज़निंग/कंप्यूटर 60, सामान्य ज्ञान 45, राजस्थान GK 45)",
            markingPatternEn = "+1.0 / −0.25 negative marking",
            markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग",
            syllabusEn = listOf("Reasoning, Basic Computer, General Science, Current Affairs, Women/Child Rights, Rajasthan GK"),
            syllabusHi = listOf("रीज़निंग, बेसिक कंप्यूटर, सामान्य विज्ञान, समसामयिकी, महिला/बाल अपराध, राजस्थान GK"),
            qualificationDetailEn = "12th Pass (District/IB) or 10th/8th (RAC/MBC) + CET (12th Level) qualified.",
            qualificationDetailHi = "12वीं उत्तीर्ण + राजस्थान CET (12वीं स्तर) उत्तीर्ण।",
            ageRelaxationEn = "18–23/26 yrs · RJ OBC/SC/ST/EWS +5 yrs (Female +10 yrs).",
            ageRelaxationHi = "18–23/26 वर्ष · RJ आरक्षित +5 वर्ष (महिला +10 वर्ष)।",
            postSalaries = listOf(
                PostSalaryRow("Constable (RJ Police)", "कांस्टेबल (राजस्थान पुलिस)", "Level 5 (RJ)", "₹20,800 (post-probation)", "₹32,000–₹37,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_delhi_police",
            modeEn = "Online CBT + Physical Endurance & Measurement Test",
            modeHi = "ऑनलाइन CBT + शारीरिक दक्षता व माप परीक्षा",
            examPatternEn = "100 Q / 100M / 90 min (GK/CA 50, Reasoning 25, Numerical 15, Computer 10)",
            examPatternHi = "100 प्रश्न / 100 अंक / 90 मिनट (GK/CA 50, रीज़निंग 25, गणित 15, कंप्यूटर 10)",
            markingPatternEn = "+1.0 / −0.25 negative marking",
            markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग",
            syllabusEn = listOf("GK & Current Affairs, Reasoning, Arithmetic, MS Excel/Word/Internet/Communication"),
            syllabusHi = listOf("सामान्य ज्ञान व करेंट, रीज़निंग, अंकगणित, MS Word/Excel/इंटरनेट"),
            qualificationDetailEn = "12th Pass + Valid LMV Driving Licence (Male candidates only).",
            qualificationDetailHi = "12वीं उत्तीर्ण + वैध LMV ड्राइविंग लाइसेंस (केवल पुरुष)।",
            ageRelaxationEn = "18–25 yrs · OBC +3, SC/ST +5, Sports +5 yrs.",
            ageRelaxationHi = "18–25 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Constable (Executive)", "कांस्टेबल (एग्जीक्यूटिव)", "Level 3", "₹21,700", "₹40,000–₹46,000/mo (X city)")
            )
        ),
        ExamBlueprint(
            jobId = "j_dsssb",
            modeEn = "Online CBT (+Typing/Skill Test for LDC/Steno)",
            modeHi = "ऑनलाइन CBT (+LDC/स्टेनोग्राफर हेतु स्किल टेस्ट)",
            examPatternEn = "200 Q / 200M / 120 min (Sec-A: GA/Reas/Maths/Hi/En 100 + Sec-B: Post/Pedagogy 100) · PGT: 300M",
            examPatternHi = "200 प्रश्न / 200 अंक / 120 मिनट (भाग-A सामान्य 100 + भाग-B विषय/पेडागॉजी 100)",
            markingPatternEn = "+1.0 / −0.25 negative marking",
            markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग",
            syllabusEn = listOf("GA, Reasoning, Quant, Hindi, English, Subject-specific pedagogy / domain knowledge"),
            syllabusHi = listOf("सामान्य जागरूकता, रीज़निंग, गणित, हिंदी, अंग्रेज़ी व विषय/शिक्षणशास्त्र"),
            qualificationDetailEn = "12th+D.El.Ed/CTET (PRT), Grad+B.Ed+CTET (TGT), PG+B.Ed (PGT), 12th+Typing (LDC).",
            qualificationDetailHi = "पद अनुसार D.El.Ed/B.Ed + CTET या 12वीं + टाइपिंग।",
            ageRelaxationEn = "18–27 (LDC) / 30 (PRT) / 32 (TGT) / 36 (PGT) + OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "18–27 / 30 / 32 / 36 वर्ष + OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("PRT / TGT / PGT (Delhi)", "PRT / TGT / PGT शिक्षक", "Level 6–8", "₹35,400–₹47,600", "₹64,000–₹88,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_bssc_inter",
            modeEn = "Offline OMR Prelims + Mains (+Typing/PET)",
            modeHi = "ऑफ़लाइन OMR प्रारंभिक + मुख्य (+टाइपिंग/PET)",
            examPatternEn = "150 Q / 600M / 135 min (GS 50, Sci+Maths 50, Reasoning 50)",
            examPatternHi = "150 प्रश्न / 600 अंक / 135 मिनट (GS 50, विज्ञान+गणित 50, रीज़निंग 50)",
            markingPatternEn = "+4.0 / −1.0 negative marking",
            markingPatternHi = "+4.0 / −1.0 नेगेटिव मार्किंग",
            syllabusEn = listOf("Bihar & India GK, Current Affairs, General Science, Arithmetic, Reasoning, Hindi (Mains)"),
            syllabusHi = listOf("बिहार व भारत GK, समसामयिकी, सामान्य विज्ञान, गणित, रीज़निंग, हिंदी"),
            qualificationDetailEn = "12th Pass (Intermediate) + Typing/Computer cert for clerical posts.",
            qualificationDetailHi = "12वीं उत्तीर्ण + लिपिक पदों हेतु कंप्यूटर/टाइपिंग।",
            ageRelaxationEn = "18–37 yrs Gen Male · Female/OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "18–37 वर्ष सामान्य पुरुष · महिला/OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("LDC / Revenue Staff", "LDC / राजस्व कर्मचारी", "Level 2–4", "₹19,900–₹25,500", "₹33,000–₹44,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_bpsc_tre",
            modeEn = "Offline OMR Written Exam (Single Stage)",
            modeHi = "ऑफ़लाइन OMR लिखित परीक्षा (एकल चरण)",
            examPatternEn = "150 Q / 150M / 150 min (Language 30 Qual., GS 40, Subject 80)",
            examPatternHi = "150 प्रश्न / 150 अंक / 150 मिनट (भाषा 30 क्वाली., GS 40, विषय 80)",
            markingPatternEn = "+1.0 / No negative marking",
            markingPatternHi = "+1.0 / कोई नेगेटिव मार्किंग नहीं",
            syllabusEn = listOf("Language (Eng+Hindi/Urdu/Bangla), Primary Maths/Reasoning/GA/Science/Bihar Movement, Subject Mastery"),
            syllabusHi = listOf("भाषा, गणित/रीज़निंग/सामान्य विज्ञान/बिहार राष्ट्रीय आंदोलन व मुख्य विषय"),
            qualificationDetailEn = "D.El.Ed/B.Ed + CTET / BTET / STET (class-level wise).",
            qualificationDetailHi = "D.El.Ed / B.Ed + CTET / STET (कक्षा स्तर अनुसार)।",
            ageRelaxationEn = "18/21–37 yrs Gen Male · Female/OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "18/21–37 वर्ष सामान्य पुरुष · महिला/OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Primary / Secondary Teacher", "प्राथमिक / माध्यमिक शिक्षक", "Bihar Scale", "₹25,000–₹32,000", "₹40,000–₹53,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_nabard_ga",
            modeEn = "Online CBT (Phase-I & II) + Descriptive + Interview",
            modeHi = "ऑनलाइन CBT (चरण-I व II) + वर्णनात्मक + साक्षात्कार",
            examPatternEn = "Phase-I: 200 Q / 200M / 120m · Phase-II: Paper-I Eng Desc (100M) + Paper-II ESI & ARD (100M) + Int. (50M)",
            examPatternHi = "चरण-I: 200 प्रश्न / 200 अंक · चरण-II: अंग्रेज़ी लेखन (100) + ESI/ARD (100) + साक्षात्कार (50)",
            markingPatternEn = "+1.0 / −0.25 negative marking",
            markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग",
            syllabusEn = listOf("Reasoning, English, Computer, Quant, Decision Making, GA, Economic & Social Issues (ESI), Agriculture & Rural Dev (ARD)"),
            syllabusHi = listOf("रीज़निंग, अंग्रेज़ी, कंप्यूटर, गणित, निर्णय क्षमता, GA, आर्थिक/सामाजिक मुद्दे (ESI), कृषि व ग्रामीण विकास (ARD)"),
            qualificationDetailEn = "Bachelor's degree with 60% marks (55% SC/ST/PwBD).",
            qualificationDetailHi = "स्नातक न्यूनतम 60% अंक (SC/ST/दिव्यांग 55%)।",
            ageRelaxationEn = "21–30 yrs · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "21–30 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Assistant Manager (Grade-A)", "सहायक प्रबंधक (ग्रेड-A)", "Grade A", "₹44,500 Basic", "₹95,000–₹1,05,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_lic_aao",
            modeEn = "Online Prelims + Mains (+Descriptive) + Interview",
            modeHi = "ऑनलाइन प्री + मेन्स (+वर्णनात्मक) + साक्षात्कार",
            examPatternEn = "Prelims: 100 Q / 70M (Eng 30 Qual.) · Mains: 120 Q / 300M + Eng Desc (25M) + Interview (60M)",
            examPatternHi = "प्री: 100 प्रश्न · मेन्स: 120 प्रश्न / 300 अंक + अंग्रेज़ी लेखन (25) + साक्षात्कार (60)",
            markingPatternEn = "No negative marking in LIC AAO Prelims/Mains (verify cycle notice)",
            markingPatternHi = "LIC AAO में सामान्यतः नेगेटिव मार्किंग नहीं (अधिसूचना जाँचें)",
            syllabusEn = listOf("Reasoning, Quant, English, General Knowledge, Current Affairs, Insurance & Financial Market Awareness"),
            syllabusHi = listOf("रीज़निंग, गणित, अंग्रेज़ी, GK, करेंट अफेयर्स, बीमा व वित्तीय बाज़ार जागरूकता"),
            qualificationDetailEn = "Bachelor's degree in any discipline (AAO Generalist).",
            qualificationDetailHi = "किसी भी विषय में स्नातक।",
            ageRelaxationEn = "21–30 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
            ageRelaxationHi = "21–30 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("AAO (Generalist)", "सहायक प्रशासनिक अधिकारी", "Scale-I", "₹53,600 Basic", "₹88,000–₹95,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_epfo_ssa",
            modeEn = "Online CBT (NTA) + Typing Skill Test",
            modeHi = "ऑनलाइन CBT (NTA) + टाइपिंग स्किल टेस्ट",
            examPatternEn = "150 Q / 600M / 150 min (GI 30, GA 30, Quant 30, Eng 50, Computer 10)",
            examPatternHi = "150 प्रश्न / 600 अंक / 150 मिनट (रीज़निंग 30, GA 30, गणित 30, अंग्रेज़ी 50, कंप्यूटर 10)",
            markingPatternEn = "+4.0 / −1.0 negative marking",
            markingPatternHi = "+4.0 / −1.0 नेगेटिव मार्किंग",
            syllabusEn = listOf("General Aptitude, General Awareness, Quantitative Ability, English Comprehension, Computer Literacy"),
            syllabusHi = listOf("तार्किक क्षमता, सामान्य जागरूकता, गणित, अंग्रेज़ी व कंप्यूटर साक्षरता"),
            qualificationDetailEn = "Graduation + 35 WPM English OR 30 WPM Hindi typing speed.",
            qualificationDetailHi = "स्नातक + 35 WPM अंग्रेज़ी या 30 WPM हिंदी टाइपिंग।",
            ageRelaxationEn = "18–27 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
            ageRelaxationHi = "18–27 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Social Security Assistant", "सामाजिक सुरक्षा सहायक", "Level 5", "₹29,200", "₹48,000–₹54,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_ib_acio",
            modeEn = "Online Tier-I CBT + Offline Tier-II Descriptive + Interview",
            modeHi = "ऑनलाइन टियर-I CBT + वर्णनात्मक टियर-II + साक्षात्कार",
            examPatternEn = "Tier-I: 100 Q / 100M / 60m · Tier-II: Essay/Precis/Comp (50M, 60m) + Interview (100M)",
            examPatternHi = "टियर-I: 100 प्रश्न / 100 अंक · टियर-II: निबंध/गद्यांश (50 अंक) + साक्षात्कार (100 अंक)",
            markingPatternEn = "Tier-I: +1.0 / −0.25 negative marking",
            markingPatternHi = "टियर-I: +1.0 / −0.25 नेगेटिव मार्किंग",
            syllabusEn = listOf("Current Affairs, General Studies, Numerical Aptitude, Reasoning, English, Security Essay"),
            syllabusHi = listOf("करेंट अफेयर्स, सामान्य अध्ययन, गणित, रीज़निंग, अंग्रेज़ी व निबंध"),
            qualificationDetailEn = "Graduation from a recognized university + basic computer knowledge.",
            qualificationDetailHi = "मान्यता प्राप्त विश्वविद्यालय से स्नातक + बेसिक कंप्यूटर ज्ञान।",
            ageRelaxationEn = "18–27 yrs · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "18–27 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("ACIO Grade-II / Executive", "ACIO ग्रेड-II / कार्यकारी", "Level 7", "₹44,900 + 20% SSA", "₹84,000–₹95,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_coast_guard",
            modeEn = "Online CBT + PFT + Medical Exam",
            modeHi = "ऑनलाइन CBT + PFT + मेडिकल परीक्षा",
            examPatternEn = "Sec-I (60 Q: Maths/Sci/Eng/Reas/GK) for DB; Sec-I + Sec-II (50 Q: 12th Maths/Physics) for GD",
            examPatternHi = "DB: खंड-I (60 प्रश्न) · GD: खंड-I + खंड-II (50 प्रश्न 12वीं गणित/भौतिकी)",
            markingPatternEn = "+1.0 / No negative marking",
            markingPatternHi = "+1.0 / कोई नेगेटिव मार्किंग नहीं",
            syllabusEn = listOf("Maths, Science, English, Reasoning, GK + Class 12 Physics/Maths for GD"),
            syllabusHi = listOf("गणित, विज्ञान, अंग्रेज़ी, रीज़निंग, GK + GD हेतु कक्षा 12 भौतिकी/गणित"),
            qualificationDetailEn = "10th (Navik DB), 12th PCM (Navik GD), Diploma (Yantrik).",
            qualificationDetailHi = "10वीं (DB), 12वीं PCM (GD), डिप्लोमा (यांत्रिक)।",
            ageRelaxationEn = "18–22 yrs · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "18–22 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Navik (DB / GD)", "नाविक (DB / GD)", "Level 3", "₹21,700 + DA/Ration", "₹38,000–₹45,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_agniveer",
            modeEn = "Online CEE CBT + Recruitment Rally PFT + Medical",
            modeHi = "ऑनलाइन CEE CBT + रैली PFT + मेडिकल",
            examPatternEn = "GD: 50 Q / 100M / 60m (GK 15, Sci 15, Maths 15, Reasoning 5) · 1.6 km run PFT",
            examPatternHi = "GD: 50 प्रश्न / 100 अंक / 60 मिनट + 1.6 किमी दौड़ PFT",
            markingPatternEn = "+2.0 / −0.50 negative marking (Army CEE)",
            markingPatternHi = "+2.0 / −0.50 नेगेटिव मार्किंग",
            syllabusEn = listOf("General Knowledge, General Science, Arithmetic, Reasoning, Trade Basics"),
            syllabusHi = listOf("सामान्य ज्ञान, सामान्य विज्ञान, अंकगणित, रीज़निंग व ट्रेड आधार"),
            qualificationDetailEn = "8th / 10th (45% agg., 33% each) / 12th PCM (Technical/Airforce).",
            qualificationDetailHi = "8वीं / 10वीं (45%) / 12वीं PCM (तकनीकी/वायुसेना)।",
            ageRelaxationEn = "17.5–21 yrs (unmarried eligible candidates).",
            ageRelaxationHi = "17.5–21 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Agniveer (Yr 1 to Yr 4)", "अग्निवीर (वर्ष 1–4)", "Agnipath", "₹30,000–₹40,000/mo", "Seva Nidhi ₹10L+ at 4th yr")
            )
        ),
        ExamBlueprint(
            jobId = "j_aiims_norcet",
            modeEn = "Two-Stage Online CBT (Prelims + Mains)",
            modeHi = "दो-चरणीय ऑनलाइन CBT (प्री + मेन्स)",
            examPatternEn = "Stage-I: 100 Q / 100M / 90m (80 Nursing + 20 GK/Aptitude) · Stage-II: 160 Q / 160M / 180m (Case-based)",
            examPatternHi = "चरण-I: 100 प्रश्न / 90 मिनट · चरण-II: 160 प्रश्न / 180 मिनट (क्लीनिकल केस आधारित)",
            markingPatternEn = "+1.0 / −0.33 (1/3rd negative)",
            markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव)",
            syllabusEn = listOf("Medical-Surgical Nursing, OBG, Pediatrics, Mental Health, Community Health, Pharmacology, GK/Aptitude"),
            syllabusHi = listOf("नर्सिंग विषय (Med-Surg, OBG, बाल रोग, मानसिक स्वास्थ्य, सामुदायिक स्वास्थ्य) व सामान्य ज्ञान"),
            qualificationDetailEn = "B.Sc Nursing OR GNM + 2 yrs 50-bed hospital experience.",
            qualificationDetailHi = "B.Sc नर्सिंग या GNM + 2 वर्ष अस्पताल अनुभव।",
            ageRelaxationEn = "18–30 yrs · OBC +3, SC/ST +5, PwBD +10 yrs.",
            ageRelaxationHi = "18–30 वर्ष · OBC +3, SC/ST +5, दिव्यांग +10 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Nursing Officer", "नर्सिंग अधिकारी", "Level 7", "₹44,900", "₹74,000–₹86,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_fci_ag3",
            modeEn = "Online CBT (Phase-I & Phase-II)",
            modeHi = "ऑनलाइन CBT (चरण-I व चरण-II)",
            examPatternEn = "Phase-I: 100 Q / 100M / 60m (Eng 25, Reas 25, Num 25, GS 25) · Phase-II: 120 Q / 120M / 90m",
            examPatternHi = "चरण-I: 100 प्रश्न / 60 मिनट · चरण-II: 120 प्रश्न / 90 मिनट",
            markingPatternEn = "+1.0 / −0.25 negative marking",
            markingPatternHi = "+1.0 / −0.25 नेगेटिव मार्किंग",
            syllabusEn = listOf("English, Reasoning, Numerical Aptitude, History/Geo/Eco/Science/Current Affairs, Accounts/Agri (stream-wise)"),
            syllabusHi = listOf("अंग्रेज़ी, रीज़निंग, गणित, इतिहास/भूगोल/अर्थव्यवस्था/विज्ञान व करेंट अफेयर्स"),
            qualificationDetailEn = "Graduation in relevant stream (General/Depot/Accounts/Technical).",
            qualificationDetailHi = "संबंधित संकाय में स्नातक (सामान्य/डिपो/लेखा/तकनीकी)।",
            ageRelaxationEn = "Max 27–28 yrs · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "अधिकतम 27–28 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Assistant Grade-III", "सहायक ग्रेड-III", "IDA Scale", "₹28,200–₹79,200", "₹46,000–₹54,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rsmssb_vdo",
            modeEn = "Offline OMR Prelims + Mains",
            modeHi = "ऑफ़लाइन OMR प्रारंभिक + मुख्य परीक्षा",
            examPatternEn = "Mains: 160 Q / 200M / 180m (Language, Maths, GK/Rajasthan, Geo/Agri, Computer)",
            examPatternHi = "मुख्य: 160 प्रश्न / 200 अंक / 180 मिनट (भाषा, गणित, राजस्थान GK, भूगोल/कृषि, कंप्यूटर)",
            markingPatternEn = "Mains: +1.25 / −1/3rd negative",
            markingPatternHi = "मुख्य: −1/3 नेगेटिव मार्किंग",
            syllabusEn = listOf("Current Affairs, Geography & Natural Resources, Agri & Economy, Rajasthan History/Culture, Hindi, English, Maths, Computer"),
            syllabusHi = listOf("समसामयिकी, भूगोल, कृषि व अर्थव्यवस्था, राजस्थान इतिहास/संस्कृति, हिंदी, अंग्रेज़ी, गणित, कंप्यूटर"),
            qualificationDetailEn = "Graduation + RSCIT / O-Level / Computer diploma.",
            qualificationDetailHi = "स्नातक + RSCIT / O-Level / कंप्यूटर डिप्लोमा।",
            ageRelaxationEn = "18–40 yrs · RJ OBC/SC/ST/EWS +5 yrs (Female +10 yrs).",
            ageRelaxationHi = "18–40 वर्ष · RJ आरक्षित +5 वर्ष (महिला +10 वर्ष)।",
            postSalaries = listOf(
                PostSalaryRow("Gram Vikas Adhikari (VDO)", "ग्राम विकास अधिकारी", "Level 6 (RJ)", "₹23,700 (post-probation)", "₹36,000–₹42,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rsmssb_ja",
            modeEn = "Offline OMR (Paper-I & Paper-II)",
            modeHi = "ऑफ़लाइन OMR (पेपर-I व पेपर-II)",
            examPatternEn = "Paper-I (150 Q, 450M, 2.5h: Hi/En/GK/Sci/Maths/Comp) + Paper-II (150 Q, 450M: Bookkeeping/Audit/GFR/RSR)",
            examPatternHi = "पेपर-I (150 प्रश्न, 450 अंक) + पेपर-II (लेखांकन/अंकेक्षण/GFR/RSR, 450 अंक)",
            markingPatternEn = "+3.0 / −1.0 (1/3rd negative)",
            markingPatternHi = "+3.0 / −1.0 (1/3 नेगेटिव)",
            syllabusEn = listOf("Hindi, English, Rajasthan GK, Everyday Science, Maths, Computer, Bookkeeping, Business Methods, Auditing, Indian Economy, RSR, GF&AR"),
            syllabusHi = listOf("हिंदी, अंग्रेज़ी, राजस्थान GK, विज्ञान, गणित, कंप्यूटर, बहीखाता, अंकेक्षण, अर्थशास्त्र, RSR व GF&AR"),
            qualificationDetailEn = "Graduation + RSCIT + CET (Graduation Level) qualified.",
            qualificationDetailHi = "स्नातक + RSCIT + राजस्थान CET (स्नातक) उत्तीर्ण।",
            ageRelaxationEn = "21–40 yrs · RJ reserved +5 yrs (Female +10 yrs).",
            ageRelaxationHi = "21–40 वर्ष · RJ आरक्षित +5 वर्ष (महिला +10 वर्ष)।",
            postSalaries = listOf(
                PostSalaryRow("Junior Accountant / TRA", "कनिष्ठ लेखाकार / TRA", "Level 10 (RJ)", "₹33,800 (post-probation)", "₹51,000–₹59,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rsmssb_fg",
            modeEn = "Offline Written + Physical Walk/PST",
            modeHi = "ऑफ़लाइन लिखित + शारीरिक चाल/PST",
            examPatternEn = "100 Q / 100M / 120 min (Rajasthan GK, Science, Maths, Current Affairs)",
            examPatternHi = "100 प्रश्न / 100 अंक / 120 मिनट (राजस्थान GK, विज्ञान, गणित, करेंट अफेयर्स)",
            markingPatternEn = "+1.0 / −0.33 (1/3rd negative)",
            markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव)",
            syllabusEn = listOf("Rajasthan History, Art & Culture, Geography, Environment & Forestry, General Science, Basic Maths"),
            syllabusHi = listOf("राजस्थान इतिहास, कला व संस्कृति, भूगोल, पर्यावरण व वनिकी, सामान्य विज्ञान, गणित"),
            qualificationDetailEn = "10th Pass (Forest Guard) / 12th Pass (Forester).",
            qualificationDetailHi = "10वीं उत्तीर्ण (वनरक्षक) / 12वीं उत्तीर्ण (वनपाल)।",
            ageRelaxationEn = "18–40 yrs · RJ reserved +5 yrs (Female +10 yrs).",
            ageRelaxationHi = "18–40 वर्ष · RJ आरक्षित +5 वर्ष (महिला +10 वर्ष)।",
            postSalaries = listOf(
                PostSalaryRow("Forest Guard / Forester", "वनरक्षक / वनपाल", "Level 4–8 (RJ)", "₹19,200–₹26,300", "₹30,000–₹42,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rj_hc_ldc",
            modeEn = "Offline Written Exam + Computer Speed & Efficiency Test",
            modeHi = "ऑफ़लाइन लिखित + कंप्यूटर गति व दक्षता परीक्षा",
            examPatternEn = "Written: 150 Q / 300M / 120m (Hindi 50, English 50, GK 50) + Typing/Efficiency (100M)",
            examPatternHi = "लिखित: 150 प्रश्न / 300 अंक (हिंदी 50, अंग्रेज़ी 50, GK 50) + टाइपिंग/दक्षता (100 अंक)",
            markingPatternEn = "+2.0 / No negative marking",
            markingPatternHi = "+2.0 / कोई नेगेटिव मार्किंग नहीं",
            syllabusEn = listOf("Hindi Grammar, English Grammar, Current Affairs, Rajasthan Geography & History, MS Word Formatting"),
            syllabusHi = listOf("हिंदी व्याकरण, अंग्रेज़ी व्याकरण, समसामयिकी, राजस्थान भूगोल व इतिहास, MS Word दक्षता"),
            qualificationDetailEn = "Graduation + Basic knowledge of computer.",
            qualificationDetailHi = "स्नातक + कंप्यूटर का आधारभूत ज्ञान।",
            ageRelaxationEn = "18–40 yrs · RJ reserved +5 yrs.",
            ageRelaxationHi = "18–40 वर्ष · RJ आरक्षित +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Clerk Gr-II / JJA", "लिपिक ग्रेड-II / JJA", "Level 5 (RJ)", "₹20,800 (post-probation)", "₹33,000–₹38,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rrb_je",
            modeEn = "Online CBT-1 + CBT-2 + DV & Medical",
            modeHi = "ऑनलाइन CBT-1 + CBT-2 + DV व मेडिकल",
            examPatternEn = "CBT-1: 100 Q / 90m (Maths 30, Reas 25, GA 15, Sci 30) · CBT-2: 150 Q / 120m (GA/Sci/Comp/Env 50 + Tech 100)",
            examPatternHi = "CBT-1: 100 प्रश्न / 90 मिनट · CBT-2: 150 प्रश्न / 120 मिनट (टेक्निकल 100 + सामान्य 50)",
            markingPatternEn = "+1.0 / −0.33 (1/3rd negative)",
            markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव)",
            syllabusEn = listOf("Maths, Reasoning, General Science, Environment & Pollution, Computer, Engineering Branch Core"),
            syllabusHi = listOf("गणित, रीज़निंग, सामान्य विज्ञान, पर्यावरण व प्रदूषण, कंप्यूटर, कोर इंजीनियरिंग"),
            qualificationDetailEn = "3-year Diploma / B.Tech in Civil, Electrical, Mechanical, Electronics, or CS/IT.",
            qualificationDetailHi = "सिविल/इलेक्ट्रिकल/मैकेनिकल/इलेक्ट्रॉनिक्स/CS में डिप्लोमा या B.Tech।",
            ageRelaxationEn = "18–36 yrs · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "18–36 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Junior Engineer (RRB)", "कनिष्ठ अभियंता (रेलवे)", "Level 6", "₹35,400", "₹58,000–₹68,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_rpf_si",
            modeEn = "Online CBT + PET/PMT + DV",
            modeHi = "ऑनलाइन CBT + PET/PMT + DV",
            examPatternEn = "120 Q / 120M / 90 min (GA 50, Arithmetic 35, Reasoning 35)",
            examPatternHi = "120 प्रश्न / 120 अंक / 90 मिनट (GA 50, अंकगणित 35, रीज़निंग 35)",
            markingPatternEn = "+1.0 / −0.33 (1/3rd negative)",
            markingPatternHi = "+1.0 / −0.33 (1/3 नेगेटिव)",
            syllabusEn = listOf("History, Polity, Geography, Economy, Current Affairs, Arithmetic, Reasoning"),
            syllabusHi = listOf("इतिहास, संविधान, भूगोल, अर्थव्यवस्था, करेंट, अंकगणित व रीज़निंग"),
            qualificationDetailEn = "10th Pass (Constable) · Graduation (SI).",
            qualificationDetailHi = "10वीं उत्तीर्ण (कांस्टेबल) · स्नातक (SI)।",
            ageRelaxationEn = "Constable: 18–28 yrs · SI: 20–28 yrs · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "कांस्टेबल: 18–28 · SI: 20–28 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("RPF Constable", "RPF कांस्टेबल", "Level 3", "₹21,700", "₹36,000–₹42,000/mo"),
                PostSalaryRow("RPF Sub-Inspector", "RPF उप-निरीक्षक", "Level 6", "₹35,400", "₹58,000–₹66,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_ukpsc_hppsc",
            modeEn = "Offline Prelims + Mains Descriptive + Interview",
            modeHi = "ऑफ़लाइन प्रारंभिक + मुख्य वर्णनात्मक + साक्षात्कार",
            examPatternEn = "Prelims: GS + CSAT (Objective) · Mains: Language + GS/State Special Descriptive + Interview",
            examPatternHi = "प्री: GS + CSAT · मेन्स: भाषा + सामान्य अध्ययन/राज्य विशेष + साक्षात्कार",
            markingPatternEn = "Prelims: −0.25 (1/4th negative) · Mains: Descriptive",
            markingPatternHi = "प्री: −1/4 नेगेटिव · मेन्स: वर्णनात्मक",
            syllabusEn = listOf("Indian & Himalayan State History, Geography, Polity, Economy, Environment, Ethics, Current Affairs"),
            syllabusHi = listOf("भारत व राज्य इतिहास, भूगोल, संविधान, अर्थव्यवस्था, पर्यावरण, नीतिशास्त्र व समसामयिकी"),
            qualificationDetailEn = "Graduation in any stream (Science/Engineering for Forest Service).",
            qualificationDetailHi = "किसी भी संकाय में स्नातक (वन सेवा हेतु विज्ञान/इंजीनियरिंग)।",
            ageRelaxationEn = "21–42 yrs · State OBC/SC/ST +5 yrs.",
            ageRelaxationHi = "21–42 वर्ष · राज्य OBC/SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("SDM / DSP (State PCS)", "SDM / DSP (राज्य सेवा)", "Level 10", "₹56,100", "₹84,000–₹96,000/mo")
            )
        ),
        ExamBlueprint(
            jobId = "j_psu_gate",
            modeEn = "GATE Score Shortlist / CBT + GD/GT + Interview",
            modeHi = "GATE स्कोर / CBT + GD/GT + साक्षात्कार",
            examPatternEn = "Technical Core + Engineering Maths + General Aptitude (85% GATE/CBT + 15% GD/Int. typical)",
            examPatternHi = "कोर तकनीकी + इंजीनियरिंग गणित + सामान्य अभिरुचि + GD/साक्षात्कार",
            markingPatternEn = "GATE: 1M (−1/3) / 2M (−2/3); MSQ/NAT no negative",
            markingPatternHi = "GATE: 1 अंक (−1/3) / 2 अंक (−2/3)",
            syllabusEn = listOf("Core CS/EE/ME/CE/EC/CH Engineering Subjects + Engineering Maths + General Aptitude"),
            syllabusHi = listOf("कोर CS/EE/ME/CE/EC/CH विषय + इंजीनियरिंग गणित + सामान्य अभिरुचि"),
            qualificationDetailEn = "B.E./B.Tech in relevant engineering branch with minimum 65% marks (55% SC/ST).",
            qualificationDetailHi = "संबंधित इंजीनियरिंग शाखा में B.Tech/BE न्यूनतम 65% (SC/ST 55%)।",
            ageRelaxationEn = "Max 26–30 yrs (PSU-wise) · OBC +3, SC/ST +5 yrs.",
            ageRelaxationHi = "अधिकतम 26–30 वर्ष · OBC +3, SC/ST +5 वर्ष।",
            postSalaries = listOf(
                PostSalaryRow("Executive Trainee (E-2/E-3)", "एग्जीक्यूटिव ट्रेनी (PSU)", "IDA E-2/E-3", "₹50,000–₹1,60,000", "₹95,000–₹1,35,000/mo (CTC ₹16–22L)")
            )
        )
    ).associateBy { it.jobId }
}
