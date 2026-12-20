package com.example.data.local

object SeedMathsAndPapers {
    fun mathFormulas(): List<MathFormulaEntity> = listOf(
        MathFormulaEntity(
            id = "math_ari_1",
            topic = "Arithmetic",
            title = "Compound Interest & Difference (CI − SI)",
            formula = "A = P(1 + R/100)ⁿ\nCI − SI (2 yrs) = P(R/100)²",
            variables = "P = Principal, R = Annual rate %, n = Time (years), A = Amount",
            exampleQuestion = "Find the difference between CI and SI on ₹5,000 at 8% p.a. for 2 years.",
            exampleSteps = "Step 1: Identify P = 5000, R = 8%, n = 2\n" +
                "Step 2: Apply CI − SI = P × (R/100)²\n" +
                "Step 3: = 5000 × (8/100)² = 5000 × 64 / 10000\n" +
                "Step 4: = ₹32",
            shortcutTip = "For 2 years, CI − SI is simply R% of the first year's SI (8% of ₹400 = ₹32)."
        ),
        MathFormulaEntity(
            id = "math_ari_2",
            topic = "Arithmetic",
            title = "Successive Percentage Change",
            formula = "Net % = x + y + (x × y) / 100",
            variables = "x, y = percentage changes (+ for increase, − for discount/decrease)",
            exampleQuestion = "A shopkeeper gives two successive discounts of 20% and 10%. Find the single equivalent discount.",
            exampleSteps = "Step 1: Let x = −20, y = −10\n" +
                "Step 2: Net % = −20 + (−10) + ((−20)(−10))/100\n" +
                "Step 3: = −30 + 200/100 = −30 + 2 = −28%\n" +
                "Step 4: Equivalent single discount = 28%",
            shortcutTip = "With 100 as base: 100 → 80 → 72, so total drop is 28%."
        ),
        MathFormulaEntity(
            id = "math_ari_3",
            topic = "Arithmetic",
            title = "Time, Speed & Average Speed",
            formula = "Avg Speed (equal dist.) = 2xy / (x + y)\nkm/h → m/s: × 5/18",
            variables = "x = onward speed, y = return speed over equal distance",
            exampleQuestion = "A train travels from A to B at 60 km/h and returns at 40 km/h. What is its average speed?",
            exampleSteps = "Step 1: Distance is equal both ways → harmonic mean\n" +
                "Step 2: Avg Speed = (2 × 60 × 40) / (60 + 40)\n" +
                "Step 3: = 4800 / 100 = 48 km/h",
            shortcutTip = "Average speed is always strictly less than the arithmetic mean (50 km/h)."
        ),
        MathFormulaEntity(
            id = "math_alg_1",
            topic = "Algebra",
            title = "Reciprocal & Quadratic Identities",
            formula = "If x + 1/x = k:\n  x² + 1/x² = k² − 2\n  x³ + 1/x³ = k³ − 3k",
            variables = "x ≠ 0, k = any real number",
            exampleQuestion = "If x + 1/x = 5, find the value of x³ + 1/x³.",
            exampleSteps = "Step 1: Given k = 5\n" +
                "Step 2: x³ + 1/x³ = k³ − 3k\n" +
                "Step 3: = 5³ − 3(5) = 125 − 15 = 110",
            shortcutTip = "For negative form (x − 1/x = k), flip the signs: k² + 2 and k³ + 3k."
        ),
        MathFormulaEntity(
            id = "math_men_1",
            topic = "Mensuration",
            title = "Cylinder, Cone & Sphere Volumes",
            formula = "Cylinder: πr²h | Cone: ⅓πr²h\nSphere: ⁴⁄₃πr³ | Surface Area: 4πr²",
            variables = "r = radius, h = height, π ≈ 22/7",
            exampleQuestion = "How many cones of radius 3 cm and height 4 cm can be made by melting a cylinder of the same radius and height 12 cm?",
            exampleSteps = "Step 1: Volume ratio = (πr²H) / (⅓πr²h)\n" +
                "Step 2: Same radius cancels πr² → 3 × (H / h)\n" +
                "Step 3: = 3 × (12 / 4) = 3 × 3 = 9 cones",
            shortcutTip = "1 cylinder = 3 cones of the exact same radius and height."
        ),
        MathFormulaEntity(
            id = "math_tri_1",
            topic = "Trigonometry",
            title = "Pythagorean & Angle Identities",
            formula = "sin²θ + cos²θ = 1\n1 + tan²θ = sec²θ\n1 + cot²θ = cosec²θ",
            variables = "θ = acute angle in a right-angled triangle",
            exampleQuestion = "If sec θ + tan θ = 4, find the value of sec θ − tan θ.",
            exampleSteps = "Step 1: Recall sec²θ − tan²θ = 1\n" +
                "Step 2: Factor: (sec θ + tan θ)(sec θ − tan θ) = 1\n" +
                "Step 3: 4 × (sec θ − tan θ) = 1 ⇒ sec θ − tan θ = 1/4 = 0.25",
            shortcutTip = "(sec θ + tan θ) and (sec θ − tan θ) are always reciprocals of each other!"
        ),
        MathFormulaEntity(
            id = "math_geo_1",
            topic = "Geometry",
            title = "Polygon Angles & Diagonals",
            formula = "Interior Sum = (n − 2) × 180°\nEach Exterior = 360° / n\nDiagonals = n(n − 3) / 2",
            variables = "n = number of sides of a regular polygon",
            exampleQuestion = "How many diagonals does a regular octagon (8 sides) have?",
            exampleSteps = "Step 1: Here n = 8\n" +
                "Step 2: Diagonals = 8 × (8 − 3) / 2\n" +
                "Step 3: = (8 × 5) / 2 = 20 diagonals",
            shortcutTip = "Sum of all exterior angles of ANY convex polygon is always 360°."
        ),
        MathFormulaEntity(
            id = "math_pro_1",
            topic = "Probability",
            title = "Permutations & Combinations",
            formula = "nPr = n! / (n − r)!\nnCr = n! / [r!(n − r)!]\nP(E) = Favourable / Total",
            variables = "n = total distinct items, r = items chosen",
            exampleQuestion = "In how many ways can 3 students be selected from a group of 8?",
            exampleSteps = "Step 1: Selection ignores order → use combination 8C3\n" +
                "Step 2: = (8 × 7 × 6) / (3 × 2 × 1)\n" +
                "Step 3: = 336 / 6 = 56 ways",
            shortcutTip = "Use Permutation (P) when arranging in order; Combination (C) when forming a group."
        )
    )

    fun questionPapers(): List<QuestionPaperEntity> = listOf(
        QuestionPaperEntity(
            id = "paper_upsc_2025",
            exam = "UPSC",
            title = "UPSC CSE Prelims GS-I (Past Set)",
            year = 2025,
            durationMinutes = 15,
            totalMarks = 10,
            questionCount = 5,
            isDownloaded = true
        ),
        QuestionPaperEntity(
            id = "paper_ssc_2025",
            exam = "SSC",
            title = "SSC CGL Tier-I Mixed GA & Quant",
            year = 2025,
            durationMinutes = 12,
            totalMarks = 10,
            questionCount = 5,
            isDownloaded = true
        ),
        QuestionPaperEntity(
            id = "paper_ibps_2025",
            exam = "Banking",
            title = "IBPS PO Banking & Economy Set",
            year = 2025,
            durationMinutes = 10,
            totalMarks = 8,
            questionCount = 4,
            isDownloaded = true
        ),
        QuestionPaperEntity(
            id = "paper_rrb_2024",
            exam = "Railways",
            title = "RRB NTPC CBT-1 Science & GK",
            year = 2024,
            durationMinutes = 10,
            totalMarks = 8,
            questionCount = 4,
            isDownloaded = true
        ),
        QuestionPaperEntity(
            id = "paper_nda_2025",
            exam = "Defence",
            title = "NDA / CDS General Knowledge Set",
            year = 2025,
            durationMinutes = 10,
            totalMarks = 8,
            questionCount = 4,
            isDownloaded = false
        ),
        QuestionPaperEntity(
            id = "paper_psc_2024",
            exam = "State PSC",
            title = "State PSC Prelims Core Revision",
            year = 2024,
            durationMinutes = 10,
            totalMarks = 8,
            questionCount = 4,
            isDownloaded = true
        )
    )

    fun paperQuestions(): List<PaperQuestionEntity> = listOf(
        // UPSC CSE Prelims GS-I
        PaperQuestionEntity(
            id = "q_upsc_1", paperId = "paper_upsc_2025", questionNumber = 1, subject = "Polity",
            questionText = "Which Constitutional Amendment Act introduced the concept of 'Cooperative Societies' as a Fundamental Right under Article 19(1)(c)?",
            optionA = "86th Amendment Act", optionB = "91st Amendment Act",
            optionC = "97th Amendment Act", optionD = "101st Amendment Act",
            correctIndex = 2,
            explanation = "The 97th Constitutional Amendment Act, 2011 granted constitutional status to cooperative societies and added Article 19(1)(c), Article 43B, and Part IXB."
        ),
        PaperQuestionEntity(
            id = "q_upsc_2", paperId = "paper_upsc_2025", questionNumber = 2, subject = "Geography",
            questionText = "Which of the following rivers flows through a rift valley between the Vindhya and Satpura ranges?",
            optionA = "Godavari", optionB = "Narmada", optionC = "Mahanadi", optionD = "Kaveri",
            correctIndex = 1,
            explanation = "The Narmada River flows westward through a structural rift valley bounded by the Vindhya Range to the north and the Satpura Range to the south."
        ),
        PaperQuestionEntity(
            id = "q_upsc_3", paperId = "paper_upsc_2025", questionNumber = 3, subject = "Environment",
            questionText = "Which wetland in Manipur is famous for 'phumdis' and houses the world's only floating national park?",
            optionA = "Chilika Lake", optionB = "Loktak Lake", optionC = "Wular Lake", optionD = "Pulicat Lake",
            correctIndex = 1,
            explanation = "Loktak Lake hosts Keibul Lamjao National Park, the natural habitat of the endangered brow-antlered Sangai deer."
        ),
        PaperQuestionEntity(
            id = "q_upsc_4", paperId = "paper_upsc_2025", questionNumber = 4, subject = "Economy",
            questionText = "Who chairs the Monetary Policy Committee (MPC) of India?",
            optionA = "Union Finance Minister", optionB = "Chief Economic Adviser",
            optionC = "Governor of the RBI", optionD = "Secretary, Department of Revenue",
            correctIndex = 2,
            explanation = "Under Section 45ZB of the RBI Act, the RBI Governor serves as ex-officio Chairperson of the 6-member Monetary Policy Committee."
        ),
        PaperQuestionEntity(
            id = "q_upsc_5", paperId = "paper_upsc_2025", questionNumber = 5, subject = "Science & Tech",
            questionText = "The Lagrange Point L1 chosen for ISRO's Aditya-L1 mission is located approximately how far from Earth?",
            optionA = "384,000 km", optionB = "1.5 million km", optionC = "5 million km", optionD = "150 million km",
            correctIndex = 1,
            explanation = "Sun-Earth L1 lies roughly 1.5 million km from Earth (~1% of the Earth-Sun distance), offering an uninterrupted view of the Sun."
        ),
        // SSC CGL
        PaperQuestionEntity(
            id = "q_ssc_1", paperId = "paper_ssc_2025", questionNumber = 1, subject = "Static GK",
            questionText = "Sattriya classical dance form originated in which Indian state?",
            optionA = "Odisha", optionB = "Manipur", optionC = "Assam", optionD = "Kerala",
            correctIndex = 2,
            explanation = "Sattriya originated in the Vaishnava monasteries (Sattras) of Assam and was introduced by saint-scholar Srimanta Sankardev."
        ),
        PaperQuestionEntity(
            id = "q_ssc_2", paperId = "paper_ssc_2025", questionNumber = 2, subject = "Chemistry",
            questionText = "What is the chemical formula of Baking Soda?",
            optionA = "Na₂CO₃", optionB = "NaHCO₃", optionC = "CaOCl₂", optionD = "CaSO₄·½H₂O",
            correctIndex = 1,
            explanation = "Sodium bicarbonate (NaHCO₃) is baking soda; sodium carbonate (Na₂CO₃·10H₂O) is washing soda."
        ),
        PaperQuestionEntity(
            id = "q_ssc_3", paperId = "paper_ssc_2025", questionNumber = 3, subject = "Quant",
            questionText = "If x + 1/x = 4, what is the value of x² + 1/x²?",
            optionA = "12", optionB = "14", optionC = "16", optionD = "18",
            correctIndex = 1,
            explanation = "Using x² + 1/x² = (x + 1/x)² − 2 = 4² − 2 = 16 − 2 = 14."
        ),
        PaperQuestionEntity(
            id = "q_ssc_4", paperId = "paper_ssc_2025", questionNumber = 4, subject = "History",
            questionText = "In which year was the Indian National Congress founded in Bombay?",
            optionA = "1875", optionB = "1885", optionC = "1905", optionD = "1911",
            correctIndex = 1,
            explanation = "The Indian National Congress was founded on 28 December 1885 with W.C. Bonnerjee as its first President."
        ),
        PaperQuestionEntity(
            id = "q_ssc_5", paperId = "paper_ssc_2025", questionNumber = 5, subject = "Quant",
            questionText = "A sum receives two successive discounts of 20% and 10%. What is the single equivalent discount?",
            optionA = "30%", optionB = "28%", optionC = "26%", optionD = "25%",
            correctIndex = 1,
            explanation = "Net discount = 20 + 10 − (20 × 10)/100 = 30 − 2 = 28%."
        ),
        // IBPS PO Banking
        PaperQuestionEntity(
            id = "q_ibps_1", paperId = "paper_ibps_2025", questionNumber = 1, subject = "Banking",
            questionText = "Where is the headquarters of the Asian Development Bank (ADB) located?",
            optionA = "Jakarta, Indonesia", optionB = "Shanghai, China",
            optionC = "Manila, Philippines", optionD = "Bangkok, Thailand",
            correctIndex = 2,
            explanation = "ADB is headquartered in Mandaluyong, Metro Manila, Philippines and was established in 1966."
        ),
        PaperQuestionEntity(
            id = "q_ibps_2", paperId = "paper_ibps_2025", questionNumber = 2, subject = "Banking",
            questionText = "Which reserve ratio is maintained by commercial banks with the RBI in cash form without earning interest?",
            optionA = "SLR", optionB = "CRR", optionC = "Repo Rate", optionD = "SDF",
            correctIndex = 1,
            explanation = "Cash Reserve Ratio (CRR) must be parked directly with the RBI as cash; banks earn no interest on CRR balances."
        ),
        PaperQuestionEntity(
            id = "q_ibps_3", paperId = "paper_ibps_2025", questionNumber = 3, subject = "Quant",
            questionText = "Difference between CI and SI on ₹5,000 at 8% p.a. for 2 years is:",
            optionA = "₹28", optionB = "₹32", optionC = "₹40", optionD = "₹64",
            correctIndex = 1,
            explanation = "CI − SI = P(R/100)² = 5000 × 64 / 10000 = ₹32."
        ),
        PaperQuestionEntity(
            id = "q_ibps_4", paperId = "paper_ibps_2025", questionNumber = 4, subject = "Economy",
            questionText = "Which organisation publishes the 'World Economic Outlook' report?",
            optionA = "World Bank", optionB = "WTO", optionC = "IMF", optionD = "UNCTAD",
            correctIndex = 2,
            explanation = "The International Monetary Fund (IMF) publishes the flagship World Economic Outlook twice a year."
        ),
        // RRB NTPC
        PaperQuestionEntity(
            id = "q_rrb_1", paperId = "paper_rrb_2024", questionNumber = 1, subject = "Biology",
            questionText = "Deficiency of Vitamin C causes which disease?",
            optionA = "Rickets", optionB = "Beriberi", optionC = "Scurvy", optionD = "Night Blindness",
            correctIndex = 2,
            explanation = "Vitamin C (ascorbic acid) deficiency causes scurvy, characterized by bleeding gums and slow wound healing."
        ),
        PaperQuestionEntity(
            id = "q_rrb_2", paperId = "paper_rrb_2024", questionNumber = 2, subject = "Physics",
            questionText = "Which lens is prescribed to correct Myopia (near-sightedness)?",
            optionA = "Convex lens", optionB = "Concave lens", optionC = "Cylindrical lens", optionD = "Plano mirror",
            correctIndex = 1,
            explanation = "In myopia the image forms before the retina; a diverging (concave) lens pushes the focal point back onto the retina."
        ),
        PaperQuestionEntity(
            id = "q_rrb_3", paperId = "paper_rrb_2024", questionNumber = 3, subject = "Static GK",
            questionText = "Which is the oldest National Park in India?",
            optionA = "Kaziranga", optionB = "Jim Corbett", optionC = "Gir", optionD = "Bandipur",
            correctIndex = 1,
            explanation = "Jim Corbett National Park in Uttarakhand was established in 1936 as Hailey National Park."
        ),
        PaperQuestionEntity(
            id = "q_rrb_4", paperId = "paper_rrb_2024", questionNumber = 4, subject = "Quant",
            questionText = "A car travels A to B at 60 km/h and returns at 40 km/h. Average speed for the round trip is:",
            optionA = "48 km/h", optionB = "50 km/h", optionC = "52 km/h", optionD = "45 km/h",
            correctIndex = 0,
            explanation = "For equal distances, Avg Speed = 2xy/(x+y) = (2×60×40)/100 = 48 km/h."
        ),
        // NDA / CDS
        PaperQuestionEntity(
            id = "q_nda_1", paperId = "paper_nda_2025", questionNumber = 1, subject = "Defence",
            questionText = "Indian Navy Day is celebrated every year on December 4 to commemorate:",
            optionA = "Operation Vijay", optionB = "Operation Trident",
            optionC = "Operation Meghdoot", optionD = "Operation Cactus",
            correctIndex = 1,
            explanation = "Operation Trident was the daring 1971 missile-boat strike on Karachi harbour during the Indo-Pak War."
        ),
        PaperQuestionEntity(
            id = "q_nda_2", paperId = "paper_nda_2025", questionNumber = 2, subject = "Polity",
            questionText = "Which Article of the Constitution did Dr. B. R. Ambedkar describe as its 'heart and soul'?",
            optionA = "Article 14", optionB = "Article 19", optionC = "Article 21", optionD = "Article 32",
            correctIndex = 3,
            explanation = "Article 32 empowers citizens to move the Supreme Court directly for enforcement of Fundamental Rights through writs."
        ),
        PaperQuestionEntity(
            id = "q_nda_3", paperId = "paper_nda_2025", questionNumber = 3, subject = "Physics",
            questionText = "What is the SI unit of electrical resistance?",
            optionA = "Volt", optionB = "Ampere", optionC = "Ohm", optionD = "Watt",
            correctIndex = 2,
            explanation = "Resistance R = V/I has the SI unit Ohm (Ω)."
        ),
        PaperQuestionEntity(
            id = "q_nda_4", paperId = "paper_nda_2025", questionNumber = 4, subject = "Maths",
            questionText = "If sec θ + tan θ = 4, then sec θ − tan θ equals:",
            optionA = "4", optionB = "1/4", optionC = "√15", optionD = "1/2",
            correctIndex = 1,
            explanation = "Because sec²θ − tan²θ = 1, (sec θ + tan θ)(sec θ − tan θ) = 1 ⇒ 1/4."
        ),
        // State PSC
        PaperQuestionEntity(
            id = "q_psc_1", paperId = "paper_psc_2024", questionNumber = 1, subject = "History",
            questionText = "Goa Liberation Day (19 December) commemorates which military operation?",
            optionA = "Operation Polo", optionB = "Operation Vijay",
            optionC = "Operation Blue Star", optionD = "Operation Riddle",
            correctIndex = 1,
            explanation = "Operation Vijay (December 1961) integrated Goa, Daman, and Diu into the Indian Union."
        ),
        PaperQuestionEntity(
            id = "q_psc_2", paperId = "paper_psc_2024", questionNumber = 2, subject = "Polity",
            questionText = "Fundamental Duties (Article 51A) were added by which Constitutional Amendment?",
            optionA = "42nd Amendment", optionB = "44th Amendment",
            optionC = "61st Amendment", optionD = "73rd Amendment",
            correctIndex = 0,
            explanation = "Added on the recommendation of the Swaran Singh Committee via the 42nd Amendment Act, 1976."
        ),
        PaperQuestionEntity(
            id = "q_psc_3", paperId = "paper_psc_2024", questionNumber = 3, subject = "Biology",
            questionText = "Which blood group is known as the universal donor?",
            optionA = "AB⁺", optionB = "AB⁻", optionC = "O⁺", optionD = "O⁻",
            correctIndex = 3,
            explanation = "O negative lacks A, B, and Rh antigens on red blood cells, making it safe for emergency transfusion."
        ),
        PaperQuestionEntity(
            id = "q_psc_4", paperId = "paper_psc_2024", questionNumber = 4, subject = "Static GK",
            questionText = "Where is the International Court of Justice (ICJ) headquartered?",
            optionA = "Geneva", optionB = "Vienna", optionC = "The Hague", optionD = "New York",
            correctIndex = 2,
            explanation = "The ICJ sits at the Peace Palace in The Hague, Netherlands."
        )
    )
}
