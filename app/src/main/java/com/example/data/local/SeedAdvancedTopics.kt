package com.example.data.local

object SeedAdvancedTopics {

    fun extraStateAndRpscNotes(): List<StateExamNoteEntity> = listOf(
        StateExamNoteEntity(
            id = "adv_rpsc_python",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "Python Basics, Data Types & Exam Traps",
            quickFacts = "Interpreted · Dynamically Typed · Guido van Rossum (1991)",
            keyPoints = "Immutable types: int, float, str, tuple, frozenset, bytes.\nMutable types: list, dict, set, bytearray.\nSlicing a[start:stop:step] excludes stop; a[::-1] reverses.\nInteger division // floors toward −∞ (−7 // 2 == −4).\nShallow copy (copy.copy) shares nested objects; deep copy clones recursively.\nDecorators wrap functions; generators use yield for lazy evaluation.\nLEGB scope order: Local → Enclosing → Global → Built-in.",
            schemesAndRivers = "Worked Q: What is [1,2,3][1:3] + [4]? → [2, 3, 4]. 'is' checks identity (id()), '==' checks value."
        ),
        StateExamNoteEntity(
            id = "adv_rpsc_se",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "Software Engineering: SDLC, Testing & Cohesion",
            quickFacts = "Ideal Design: High Cohesion · Low Coupling",
            keyPoints = "Models: Waterfall (fixed req), Spiral (risk-driven, Boehm), Agile/Scrum (sprints), V-Model (test mapped to phase).\nCohesion best→worst: Functional > Sequential > Communicational > Procedural > Temporal > Logical > Coincidental.\nCoupling best→worst: Data > Stamp > Control > External > Common > Content.\nWhite-box testing: path, branch, loop (Cyclomatic Complexity V(G) = E − N + 2P).\nBlack-box testing: Equivalence Partitioning, Boundary Value Analysis.\nVerification ('building right?') vs Validation ('right product?').",
            schemesAndRivers = "COCOMO Effort = a × (KLOC)^b. Alpha testing = dev site; Beta testing = customer site."
        ),
        StateExamNoteEntity(
            id = "adv_rpsc_web",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "Web Tech: HTML5, CSS Box Model, JS & XML",
            quickFacts = "DOM · Stateless HTTP · REST/JSON · XML Strict",
            keyPoints = "CSS Box Model (inside→out): Content → Padding → Border → Margin.\nSpecificity order: !important > inline style > #id > .class/attr/pseudo > element.\nJS Equality: '==' coerces types ('5' == 5 true), '===' is strict (false).\nHTML5 semantic tags: <header>, <nav>, <main>, <article>, <section>, <footer>.\nXML vs HTML: XML is case-sensitive, strict closing tags, user-defined tags for data transport.\nHTTP status: 200 OK, 301 Moved, 400 Bad Req, 401 Unauth, 403 Forbidden, 404 Not Found, 500 Server Error.",
            schemesAndRivers = "LocalStorage (~5 MB, persists) vs SessionStorage (tab-scoped) vs Cookie (4 KB, sent with HTTP)."
        ),
        StateExamNoteEntity(
            id = "adv_rpsc_cyber",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "Cyber Security, Cryptography & IT Act 2000",
            quickFacts = "CIA Triad: Confidentiality · Integrity · Availability",
            keyPoints = "Symmetric (same key): AES (128/192/256-bit), DES (56-bit), 3DES — fast bulk encryption.\nAsymmetric (public/private pair): RSA, ECC, Diffie-Hellman (key exchange).\nHashing (one-way): SHA-256, SHA-3 (MD5 & SHA-1 deprecated due to collisions).\nDigital Signature = Encrypt hash with sender's PRIVATE key; verify with sender's PUBLIC key.\nIT Act 2000 (amended 2008): Sec 43 (damage/compensation), Sec 66 (hacking), Sec 66C (identity theft), Sec 66D (phishing/cheating), Sec 66F (cyber terrorism).\nAttacks: SQLi (use prepared statements), XSS (escape output), CSRF (anti-CSRF token), DDoS.",
            schemesAndRivers = "CERT-In is India's nodal cyber incident response agency under MeitY."
        ),
        StateExamNoteEntity(
            id = "adv_rpsc_compiler",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "Compiler Design: 6 Phases & Parsing Tables",
            quickFacts = "Front-end (Analysis) → IR → Back-end (Synthesis)",
            keyPoints = "1. Lexical Analysis (Scanner): converts chars → tokens using Regex/DFA.\n2. Syntax Analysis (Parser): checks CFG, builds Parse Tree.\n3. Semantic Analysis: type checking & scope resolution.\n4. Intermediate Code Gen: Three-Address Code (TAC).\n5. Code Optimization: dead-code elimination, constant folding, loop unrolling.\n6. Code Generation: target assembly/machine instructions.\nParsers: Top-down (LL(1) — no left recursion) vs Bottom-up (LR(0), SLR(1), LALR(1), CLR(1)).",
            schemesAndRivers = "Power order: CLR(1) > LALR(1) > SLR(1) > LR(0). Symbol table & error handler span all phases."
        ),
        StateExamNoteEntity(
            id = "adv_rpsc_cloud_ai",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "Cloud Models, Big Data & AI Foundations",
            quickFacts = "IaaS · PaaS · SaaS · 5 Vs of Big Data",
            keyPoints = "IaaS (VMs, storage: EC2), PaaS (runtime/platform: App Engine), SaaS (ready apps: Gmail/M365).\nBig Data 5 Vs: Volume, Velocity, Variety, Veracity, Value.\nHadoop: HDFS (storage, 128 MB block, 3× replication) + MapReduce / YARN.\nAI Search: BFS (optimal unweighted, queue), DFS (stack, low memory), A* (f(n) = g(n) + h(n), admissible heuristic).\nML types: Supervised (regression/classification), Unsupervised (clustering/k-means), Reinforcement (reward).",
            schemesAndRivers = "ACID (RDBMS) vs BASE (NoSQL: Basically Available, Soft state, Eventual consistency)."
        ),
        StateExamNoteEntity(
            id = "adv_raj_dams",
            stateName = "Rajasthan",
            examBody = "Rajasthan Static GK",
            title = "Major Dams, IGNP & Irrigation Projects",
            quickFacts = "Lifeline: Indira Gandhi Nahar Pariyojana (IGNP)",
            keyPoints = "IGNP (formerly Rajasthan Canal): originates from Harike Barrage (Sutlej + Beas, Punjab); total 649 km; Chief Architect Kanwar Sain.\nBisalpur Dam (Tonk, Banas river): drinking water lifeline for Jaipur, Ajmer & Tonk.\nMahi Bajaj Sagar Dam (Banswara, Mahi river): longest dam of Rajasthan (3109 m).\nChambal Valley Project (RJ + MP 50:50): Gandhi Sagar (MP), Rana Pratap Sagar (Rawatbhata), Jawahar Sagar & Kota Barrage.\nJakham Dam (Pratapgarh): highest dam of Rajasthan (81 m).",
            schemesAndRivers = "Tip: Chambal cuts across Kota–Bundi–Sawai Madhopur–Karauli–Dholpur forming badland ravines."
        ),
        StateExamNoteEntity(
            id = "adv_raj_tribes",
            stateName = "Rajasthan",
            examBody = "Rajasthan Static GK",
            title = "Tribes, Social Reformers & Praja Mandals",
            quickFacts = "Bhil · Meena · Garasia · Sahariya · Damor",
            keyPoints = "Meena: largest tribe of Rajasthan (Jaipur–Dausa belt).\nBhil: oldest tribe (Udaipur–Banswara–Dungarpur); Ghoomar & Gavri dance.\nSahariya: only PVTG in Rajasthan (Baran district — Shahabad & Kishanganj).\nGarasia: Sirohi–Abu Road belt; Valar dance (without instruments).\nGovind Giri: founded Samp Sabha (1883); Mangarh Dham tragedy (1913).\nMotilal Tejawat: Eki Movement (1921) for tribal land rights.\nVijay Singh Pathik: led Bijolia Peasant Movement (longest non-violent movement, 1897–1941).",
            schemesAndRivers = "Beni-eshwar Fair (Dungarpur, Som-Mahi-Jakham sangam) is called 'Kumbh of Tribals'."
        ),
        StateExamNoteEntity(
            id = "adv_raj_minerals",
            stateName = "Rajasthan",
            examBody = "Rajasthan Static GK",
            title = "Rajasthan Economy, Minerals & Energy Hubs",
            quickFacts = "'Museum of Minerals' · #1 in India for Solar Capacity",
            keyPoints = "Monopoly/Near-monopoly: Lead-Zinc (Zawar, Rampura-Agucha), Wollastonite, Jasper, Rock Phosphate (Jhamarkotra).\nCopper: Khetri–Singhana (Jhunjhunu). Gypsum: Jamser (Bikaner).\nMarble: Makrana (Didwana-Kuchaman — used in Taj Mahal). Sandstone: Jodhpur/Karauli.\nPetroleum: Barmer–Sanchore basin (Mangala, Bhagyam, Aishwarya fields).\nSolar: Bhadla Solar Park (Phalodi — one of the world's largest solar parks).\nNuclear: Rawatbhata (RAPS, Chittorgarh — Canada-assisted).",
            schemesAndRivers = "Panchpadra Refinery (Balotra) is a joint venture of HPCL (74%) & Rajasthan Govt (26%)."
        ),
        StateExamNoteEntity(
            id = "adv_hin_ras",
            stateName = "Rajasthan",
            examBody = "Hindi Grammar",
            title = "रस, स्थायी भाव एवं वाक्य भेद (अर्थ के आधार पर)",
            quickFacts = "भरतमुनि: 'विभावानुभावव्यभिचारि संयोगाद्रस निष्पत्तिः'",
            keyPoints = "प्रमुख रस व स्थायी भाव: श्रृंगार (रति), हास्य (हास), करुण (शोक), रौद्र (क्रोध), वीर (उत्साह), भयानक (भय), वीभत्स (जुगुप्सा), अद्भुत (विस्मय), शांत (निर्वेद), वात्सल्य (वात्सल्य रति)।\nश्रृंगार को 'रसराज' कहा जाता है।\nरचना के आधार पर वाक्य (3 भेद): सरल, संयुक्त (और/किंतु/परंतु/या), मिश्र (कि/जो/जब-तब/क्योंकि)।\nअर्थ के आधार पर वाक्य (8 भेद): विधानवाचक, निषेधवाचक, प्रश्नवाचक, विस्मयादिवाचक, आज्ञावाचक, इच्छावाचक, संदेहवाचक, संकेतवाचक।",
            schemesAndRivers = "उदाहरण: 'मेरा भाई आया और मैं बाज़ार गया' = संयुक्त वाक्य; 'जो परिश्रम करेगा, वह सफल होगा' = मिश्र वाक्य।"
        ),
        StateExamNoteEntity(
            id = "adv_eng_modals",
            stateName = "Rajasthan",
            examBody = "English Grammar",
            title = "Modals, One-Word Substitutions & Phrasal Verbs",
            quickFacts = "Modal + Base Verb (V1) · Never use 'to' after pure modals",
            keyPoints = "Modals: Can (ability/informal), Could (past ability/polite), May (permission/possibility), Must (strong obligation), Ought to (moral duty), Should (advice).\nOne-word high-yield: Omnipotent (all-powerful), Omniscient (all-knowing), Ambiguous (unclear/double meaning), Altruist (selfless helper), Ephemeral (short-lived), Panacea (cure for all).\nPhrasal verbs: Call off (cancel), Put off (postpone), Look up to (respect), Look into (investigate), Give up (quit), Run out of (exhaust supply), Break down (stop working / cry).",
            schemesAndRivers = "Exam Trap: 'Used to + V1' = past habit; 'Be used to + V-ing' = accustomed to."
        )
    )

    fun extraStaticGk(): List<StaticGkEntity> = listOf(
        StaticGkEntity(
            id = "adv_gk_amend",
            section = "Polity",
            title = "Must-Know Constitutional Amendments",
            keyFact = "Art 368 defines amendment procedure (Simple / Special / Special + 50% States).",
            bulletPoints = "42nd (1976): 'Mini Constitution'; added Socialist, Secular, Integrity & Fundamental Duties (Part IV-A).\n44th (1978): Right to Property shifted to Art 300A; 'Armed Rebellion' replaced 'Internal Disturbance'.\n52nd (1985): Anti-Defection Law (10th Schedule).\n61st (1989): Voting age lowered 21 → 18.\n73rd & 74th (1992): Panchayati Raj (11th) & Municipalities (12th).\n86th (2002): Right to Education Art 21A (6–14 yrs).\n101st (2016): GST. 106th (2023): Nari Shakti Vandan Adhiniyam (33% women quota).",
            examTags = "UPSC,SSC,State PSC,RPSC"
        ),
        StaticGkEntity(
            id = "adv_gk_un",
            section = "Organisations",
            title = "UN Agencies, Financial Bodies & Headquarters",
            keyFact = "Trick: Most technical/health/labour bodies are in Geneva; finance in Washington D.C.",
            bulletPoints = "UN HQ: New York (1945, 193 members) · ICJ: The Hague (Netherlands).\nGeneva (Switzerland): WHO, ILO, WTO, WIPO, ITU, WMO, UNHCR.\nWashington D.C.: World Bank, IMF · Paris: UNESCO, OECD.\nVienna (Austria): IAEA, OPEC, UNIDO · Rome: FAO, WFP.\nBRICS Bank (NDB): Shanghai · ADB: Manila · AIIB: Beijing.",
            examTags = "UPSC,SSC,Banking,Railways"
        ),
        StaticGkEntity(
            id = "adv_gk_books",
            section = "Culture",
            title = "Classic Indian & Modern Books & Authors",
            keyFact = "Frequently tested direct 1-mark matching question across SSC & State PSC.",
            bulletPoints = "Arthashastra: Kautilya · Ashtadhyayi: Panini · Indica: Megasthenes.\nHarshacharita / Kadambari: Banabhatta · Rajatarangini: Kalhana (Kashmir).\nDiscovery of India / Glimpses: Jawaharlal Nehru · Hind Swaraj: M.K. Gandhi.\nWings of Fire / Ignited Minds: A.P.J. Abdul Kalam · Annihilation of Caste: B.R. Ambedkar.\nGitanjali: Rabindranath Tagore (1913 Nobel) · Godaan: Munshi Premchand.",
            examTags = "SSC,Railways,State PSC"
        ),
        StaticGkEntity(
            id = "adv_gk_plans",
            section = "Economy",
            title = "Five-Year Plans & NITI Aayog Timeline",
            keyFact = "NITI Aayog replaced Planning Commission on 1 Jan 2015 (Chair: PM).",
            bulletPoints = "1st FYP (1951–56): Harrod-Domar model — agriculture & irrigation.\n2nd FYP (1956–61): Mahalanobis model — heavy industries (Bhilai, Durgapur, Rourkela).\n5th FYP (1974–78): 'Garibi Hatao' slogan.\n1991 LPG Reforms: Manmohan Singh (FM) & P.V. Narasimha Rao (PM).\n12th FYP (2012–17): last plan — 'Faster, More Inclusive & Sustainable Growth'.",
            examTags = "UPSC,SSC,Banking"
        )
    )

    fun extraScience(): List<ScienceNoteEntity> = listOf(
        ScienceNoteEntity(
            id = "adv_sci_optics",
            branch = "Physics",
            topic = "Optics & Lenses",
            title = "Mirror/Lens Formulas & Eye Defects",
            summary = "Concave mirror = shaving/headlights; Convex mirror = rear-view; Convex lens = hypermetropia.",
            keyFacts = "Mirror formula: 1/v + 1/u = 1/f · Lens formula: 1/v − 1/u = 1/f.\nPower of lens: P = 1 / f(m) in Dioptres (D). f = +50 cm → P = +2 D.\nMyopia (nearsighted): image in front of retina → Concave lens.\nHypermetropia (farsighted): image behind retina → Convex lens.\nPresbyopia: Bifocal lens · Astigmatism: Cylindrical lens.\nTotal Internal Reflection (TIR): mirage, diamond sparkle, optical fibre.",
            memoryTip = "MC / HC = Myopia→Concave, Hypermetropia→Convex. Example: f = −25 cm → P = 100/−25 = −4 D (concave)."
        ),
        ScienceNoteEntity(
            id = "adv_sci_ph",
            branch = "Chemistry",
            topic = "Acids, Bases & Salts",
            title = "pH Scale, Common Acids & Everyday Salts",
            summary = "pH < 7 acidic · pH = 7 neutral · pH > 7 basic; each 1-unit drop = 10× more H⁺.",
            keyFacts = "Gastric juice ~1.2 · Lemon ~2.2 · Vinegar ~3 · Rain ~5.6 (acid rain < 5.6).\nPure water 7.0 · Human blood 7.35–7.45 · Milk of Magnesia ~10.5 · NaOH ~14.\nNatural acids: Ant sting (Methanoic/Formic), Vinegar (Acetic), Tamarind (Tartaric), Curd (Lactic), Tomato (Oxalic).\nPlaster of Paris: CaSO₄·½H₂O · Gypsum: CaSO₄·2H₂O · Baking Soda: NaHCO₃ · Washing Soda: Na₂CO₃·10H₂O.",
            memoryTip = "Bleaching powder: CaOCl₂. Blue litmus → Red in Acid (ABR)."
        ),
        ScienceNoteEntity(
            id = "adv_sci_vitamins",
            branch = "Biology",
            topic = "Nutrition & Diseases",
            title = "Vitamins, Chemical Names & Deficiency Diseases",
            summary = "Fat-soluble: A, D, E, K (stored in liver). Water-soluble: B-complex, C (excreted daily).",
            keyFacts = "A (Retinol): Night blindness / Xerophthalmia.\nB1 (Thiamine): Beri-beri · B3 (Niacin): Pellagra · B12 (Cyanocobalamin): Pernicious anaemia (has Cobalt).\nC (Ascorbic acid): Scurvy (bleeding gums).\nD (Calciferol): Rickets (kids) / Osteomalacia (adults).\nE (Tocopherol): Fertility / antioxidant · K (Phylloquinone): Blood clotting failure.",
            memoryTip = "K-E-D-A are fat-soluble. Mnemonic: 'Rath Ek Tofee' for A, B, C, D, E, K."
        )
    )

    fun extraMathFormulas(): List<MathFormulaEntity> = listOf(
        MathFormulaEntity(
            id = "adv_math_pnc",
            topic = "Probability",
            title = "Permutation & Combination Essentials",
            formula = "nPr = n! / (n − r)!   |   nCr = n! / [r!(n − r)!]",
            variables = "n = total distinct items, r = items chosen. Order matters → P; order ignored → C.",
            exampleQuestion = "How many ways can 3 students be selected from 7 for a committee?",
            exampleSteps = "Order does NOT matter → Combination 7C3\n= (7 × 6 × 5) / (3 × 2 × 1)\n= 210 / 6 = 35 ways.",
            shortcutTip = "nCr = nC(n−r). Always cancel denominator factors early!"
        ),
        MathFormulaEntity(
            id = "adv_math_mix",
            topic = "Arithmetic",
            title = "Alligation & Replacement Formula",
            formula = "Final Pure = Initial × (1 − x / V)^n",
            variables = "V = vessel volume, x = quantity replaced each time, n = repetitions.",
            exampleQuestion = "From 40 L pure milk, 4 L is replaced by water twice. Milk left?",
            exampleSteps = "Final = 40 × (1 − 4/40)²\n= 40 × (9/10)² = 40 × 0.81\n= 32.4 litres.",
            shortcutTip = "Alligation ratio: (Dearer − Mean) : (Mean − Cheaper)."
        )
    )

    fun grandRevisionPaper(): QuestionPaperEntity = QuestionPaperEntity(
        id = "mock_grand_25",
        exam = "All Exams",
        title = "Grand All-Subject Revision Mock (20 Qs)",
        year = 2026,
        durationMinutes = 20,
        totalMarks = 20,
        questionCount = 20,
        isMockTest = true,
        marksPerCorrect = 1.0,
        negativeMark = 0.25,
        patternSummary = "+1.0 / −0.25 · RPSC CI, Rajasthan, Polity, Science, Maths & Grammar",
        sectionsSummary = "Mixed rapid-fire CBT mock covering newly added syllabus topics"
    )

    fun grandRevisionQuestions(): List<PaperQuestionEntity> = listOf(
        PaperQuestionEntity("gq_1", "mock_grand_25", 1, "Python", "What is the output of -7 // 2 in Python 3?", "-3", "-3.5", "-4", "4", 2, "Floor division // rounds toward negative infinity, so -3.5 floors to -4."),
        PaperQuestionEntity("gq_2", "mock_grand_25", 2, "Software Engg", "Which combination represents the ideal software module design?", "Low cohesion, high coupling", "High cohesion, low coupling", "Low cohesion, low coupling", "High cohesion, high coupling", 1, "Good modular design maximizes cohesion within modules and minimizes coupling between them."),
        PaperQuestionEntity("gq_3", "mock_grand_25", 3, "Cyber Security", "A digital signature is created by encrypting the message hash with the:", "Receiver's public key", "Sender's private key", "Receiver's private key", "Shared AES key", 1, "Signing with the sender's private key proves authenticity and non-repudiation; anyone verifies with the sender's public key."),
        PaperQuestionEntity("gq_4", "mock_grand_25", 4, "Compiler", "Which LR parser is the most powerful?", "LR(0)", "SLR(1)", "LALR(1)", "CLR(1)", 3, "Power hierarchy: CLR(1) > LALR(1) > SLR(1) > LR(0)."),
        PaperQuestionEntity("gq_5", "mock_grand_25", 5, "Web Tech", "Which HTTP status code means 'Forbidden'?", "401", "403", "404", "500", 1, "401 = Unauthorized (not logged in), 403 = Forbidden (no permission), 404 = Not Found."),
        PaperQuestionEntity("gq_6", "mock_grand_25", 6, "Rajasthan GK", "Which dam is the longest in Rajasthan?", "Bisalpur Dam", "Jakham Dam", "Mahi Bajaj Sagar Dam", "Jawai Dam", 2, "Mahi Bajaj Sagar Dam (Banswara) is 3,109 m long — longest in Rajasthan. Jakham is the highest (81 m)."),
        PaperQuestionEntity("gq_7", "mock_grand_25", 7, "Rajasthan GK", "Which tribe is Rajasthan's only PVTG (Particularly Vulnerable Tribal Group)?", "Bhil", "Meena", "Garasia", "Sahariya", 3, "Sahariya (Baran district) is the only PVTG notified in Rajasthan."),
        PaperQuestionEntity("gq_8", "mock_grand_25", 8, "Rajasthan GK", "Bhadla Solar Park is located in which district?", "Jaisalmer", "Phalodi", "Barmer", "Bikaner", 1, "Bhadla Solar Park is situated in Phalodi district of Rajasthan."),
        PaperQuestionEntity("gq_9", "mock_grand_25", 9, "Polity", "Which Constitutional Amendment lowered the voting age from 21 to 18?", "42nd", "52nd", "61st", "73rd", 2, "The 61st Amendment Act (1989) amended Article 326 to lower voting age to 18."),
        PaperQuestionEntity("gq_10", "mock_grand_25", 10, "Polity", "The 101st Constitutional Amendment Act introduced:", "Right to Education", "GST", "Anti-Defection Law", "EWS Quota", 1, "101st (2016) introduced GST; 103rd introduced 10% EWS; 86th added Art 21A."),
        PaperQuestionEntity("gq_11", "mock_grand_25", 11, "Static GK", "Where is the headquarters of the World Trade Organization (WTO)?", "New York", "Paris", "Geneva", "Vienna", 2, "WTO, WHO, ILO, and WIPO are headquartered in Geneva, Switzerland."),
        PaperQuestionEntity("gq_12", "mock_grand_25", 12, "Static GK", "Who authored the Sanskrit chronicle 'Rajatarangini'?", "Banabhatta", "Kalhana", "Panini", "Kautilya", 1, "Kalhana wrote Rajatarangini, documenting the history of Kashmir."),
        PaperQuestionEntity("gq_13", "mock_grand_25", 13, "Physics", "A lens has focal length −25 cm. What is its power?", "+4 D", "−4 D", "+0.25 D", "−2.5 D", 1, "P = 1/f(m) = 1/(−0.25) = −4 Dioptres (concave lens used for myopia)."),
        PaperQuestionEntity("gq_14", "mock_grand_25", 14, "Chemistry", "Which acid is present in an ant sting?", "Acetic acid", "Oxalic acid", "Methanoic (Formic) acid", "Tartaric acid", 2, "Ant/nettle stings inject methanoic (formic) acid, neutralized by baking soda."),
        PaperQuestionEntity("gq_15", "mock_grand_25", 15, "Biology", "Vitamin B12 contains which metal atom?", "Iron", "Zinc", "Cobalt", "Magnesium", 2, "Cyanocobalamin (Vitamin B12) contains cobalt; deficiency causes pernicious anaemia."),
        PaperQuestionEntity("gq_16", "mock_grand_25", 16, "Maths", "In how many ways can a committee of 3 be chosen from 7 people?", "21", "35", "210", "42", 1, "7C3 = (7×6×5)/(3×2×1) = 35."),
        PaperQuestionEntity("gq_17", "mock_grand_25", 17, "Maths", "From 40 L milk, 4 L is replaced with water twice. Remaining milk is:", "32 L", "32.4 L", "33.6 L", "31.5 L", 1, "40 × (1 − 4/40)² = 40 × 0.81 = 32.4 L."),
        PaperQuestionEntity("gq_18", "mock_grand_25", 18, "Hindi Grammar", "'निर्वेद' किस रस का स्थायी भाव है?", "करुण रस", "शांत रस", "वीर रस", "भयानक रस", 1, "शांत रस का स्थायी भाव 'निर्वेद' (वैराग्य) है।"),
        PaperQuestionEntity("gq_19", "mock_grand_25", 19, "English Grammar", "The phrasal verb 'call off' means:", "To shout loudly", "To cancel", "To visit briefly", "To postpone", 1, "'Call off' = cancel; 'put off' = postpone."),
        PaperQuestionEntity("gq_20", "mock_grand_25", 20, "IT Act", "Which section of IT Act 2000 deals with identity theft?", "Section 43", "Section 66C", "Section 66F", "Section 79", 1, "Sec 66C covers identity theft; Sec 66D covers cheating by personation using computer resources.")
    )

    fun extraSyllabusItems(): List<SyllabusItemEntity> = listOf(
        SyllabusItemEntity("syl_rpsc_15", "RPSC CI", "Paper-II · Core CS", "Python Programming & Data Structures", false, 0L),
        SyllabusItemEntity("syl_rpsc_16", "RPSC CI", "Paper-II · Core CS", "Software Engineering (SDLC, Testing, Cohesion)", false, 0L),
        SyllabusItemEntity("syl_rpsc_17", "RPSC CI", "Paper-II · Core CS", "Compiler Design & Parsing Tables (LL/LR)", false, 0L),
        SyllabusItemEntity("syl_rpsc_18", "RPSC CI", "Paper-II · Core CS", "Cloud Computing, Big Data & AI Basics", false, 0L),
        SyllabusItemEntity("syl_raj_09", "Rajasthan GK", "Economy & Energy", "Dams, IGNP, Minerals & Bhadla Solar Park", false, 0L),
        SyllabusItemEntity("syl_raj_10", "Rajasthan GK", "Society", "Tribes, Samp Sabha & Peasant Movements", false, 0L)
    )
}
