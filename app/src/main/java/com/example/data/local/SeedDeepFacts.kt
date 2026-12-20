package com.example.data.local

object SeedDeepFacts {

    fun rpscCiDeepFacts(): List<StateExamNoteEntity> = listOf(
        StateExamNoteEntity(
            id = "rpsc_ci_15",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "15. Architecture, Pipelining & Cache Facts",
            quickFacts = "Paper-II COA · RISC vs CISC · Hazards · EMAT Formula · Flynn's Taxonomy",
            keyPoints = "RISC (fixed instruction length, load/store, hardwired CU, pipelined — ARM/MIPS) vs CISC (variable length, microprogrammed CU — x86)\n" +
                "3 Pipeline Hazards: Structural (hardware conflict), Data (RAW/WAR/WAW dependencies), Control (branch stalls)\n" +
                "EMAT Example (Hit ratio h=0.9, Cache=10 ns, RAM=100 ns): EMAT = 0.9×10 + 0.1×(10+100) = 9 + 11 = 20 ns\n" +
                "Cache Mapping: Direct (1 fixed slot, tag+index+offset), Fully Associative (any slot, tag+offset), Set-Associative (k-way balanced)\n" +
                "Endianness: Big-Endian stores MSB at lowest address (network byte order); Little-Endian stores LSB at lowest address (x86)\n" +
                "Flynn's Classification: SISD (classic CPU), SIMD (GPUs/vector), MISD (rare/fault-tolerant), MIMD (multi-core servers)",
            schemesAndRivers = "Fact: Speedup of ideal k-stage pipeline ≈ k; Branch Target Buffer (BTB) and forwarding reduce control and RAW stalls."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_16",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "16. Compiler Design & Parsing Fact Points",
            quickFacts = "Paper-II Compilers · 6 Phases · LL(1) vs LR(1) · Lexical & Syntax Analysis",
            keyPoints = "6 Compiler Phases: Lexical → Syntax → Semantic → Intermediate Code (3-address) → Optimization → Target Code Gen\n" +
                "Lexical Analyzer (Scanner): Converts source chars → Tokens using Regular Expressions & DFA; removes whitespace/comments\n" +
                "Syntax Analyzer (Parser): Checks grammar structure using Context-Free Grammar (CFG) → outputs Parse Tree / AST\n" +
                "Parsers: Top-Down LL(1) (no left recursion, predictive table) vs Bottom-Up LR (SLR < LALR < CLR — strongest)\n" +
                "Semantic Analysis: Type checking, scope resolution, declared-before-use checks using Symbol Table\n" +
                "Compiler (translates whole program once — C/C++) vs Interpreter (line-by-line — Python); Linker merges object files, Loader loads into RAM",
            schemesAndRivers = "Exam Fact: Ambiguous grammar has ≥ 2 distinct parse trees for a single string (e.g., dangling else problem) — never LL(1) or LR."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_17",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "17. OS Memory, Disk Scheduling & RAID Facts",
            quickFacts = "Paper-II OS · EAT · SCAN/C-SCAN · Semaphores · Linux chmod · RAID Levels",
            keyPoints = "Paging EAT Example (Page fault rate p=0.001, RAM=100 ns, Fault=10 ms): EAT = (1−p)×100 ns + p×10,000,000 ns ≈ 10,100 ns\n" +
                "Disk Scheduling: FCFS (fair, slow), SSTF (shortest seek, starvation risk), SCAN ('elevator'), C-SCAN (uniform wait), LOOK (stops at last req)\n" +
                "Synchronization: Binary Semaphore/Mutex (0/1 lock), Counting Semaphore (resource pool); Must satisfy Mutual Exclusion, Progress & Bounded Waiting\n" +
                "Linux Permissions (r=4, w=2, x=1): chmod 755 file = Owner rwx (7), Group r-x (5), Others r-x (5); chmod 644 = rw-r--r--\n" +
                "RAID Levels: RAID 0 (striping, no fault tolerance), RAID 1 (mirroring, 50% space), RAID 5 (single parity, min 3 disks), RAID 6 (double parity, min 4)\n" +
                "Process States: New → Ready → Running → Waiting/Blocked → Terminated; PCB stores PID, PC, registers & open file table",
            schemesAndRivers = "Fact: Context switch overhead saves/restores CPU state from the Process Control Block (PCB) — zero useful work during switch."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_18",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "18. Error Control, Switching & IEEE Standards",
            quickFacts = "Paper-II Networks · Go-Back-N · CSMA/CD · Hamming Code · Wi-Fi Standards",
            keyPoints = "Flow Control Windows: Stop-and-Wait (1 frame), Go-Back-N (sender N, receiver 1), Selective Repeat (sender N, receiver N)\n" +
                "Efficiency Example: Stop-and-Wait η = 1 / (1 + 2a), where a = Propagation Delay / Transmission Delay (Tp / Tt)\n" +
                "MAC Protocols: Ethernet uses CSMA/CD (Collision Detection); Wi-Fi uses CSMA/CA (Collision Avoidance + RTS/CTS)\n" +
                "Hamming Distance (d): To detect s errors → d ≥ s + 1; To correct t errors → d ≥ 2t + 1 (e.g., 1-bit correction needs d ≥ 3)\n" +
                "Switching: Circuit (dedicated path, PSTN), Packet (Datagram or Virtual Circuit — Internet), Message (store-and-forward)\n" +
                "IEEE Standards: 802.3 Ethernet · 802.11 Wi-Fi (a/b/g/n/ac/ax) · 802.15 Bluetooth/WPAN · 802.1Q VLAN Tagging",
            schemesAndRivers = "Fact: CRC (Cyclic Redundancy Check) uses polynomial binary division (modulo-2 XOR) — best for burst-error detection."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_19",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "19. DBMS Indexing, Isolation Levels & NoSQL",
            quickFacts = "Paper-II DBMS · B+ Tree · CAP Theorem · Anomalies · Distributed DB",
            keyPoints = "Index Types: Dense Index (entry per record) vs Sparse Index (entry per block — needs sorted file, smaller size)\n" +
                "B-Tree vs B+ Tree: B-Tree keeps data pointers on internal + leaf nodes; B+ Tree keeps all data pointers in linked leaves (faster range scans)\n" +
                "Transaction Anomalies: Dirty Read (uncommitted read), Non-Repeatable Read (row updated), Phantom Read (new row inserted)\n" +
                "SQL Isolation Levels (Weak → Strong): Read Uncommitted → Read Committed → Repeatable Read → Serializable\n" +
                "CAP Theorem (Distributed Systems): Can guarantee at most 2 of Consistency, Availability, and Partition Tolerance simultaneously\n" +
                "NoSQL Families: Key-Value (Redis), Document (MongoDB), Wide-Column (Cassandra), Graph (Neo4j)",
            schemesAndRivers = "Fact: Serializable prevents ALL three anomalies (Dirty, Non-Repeatable, Phantom) but gives the lowest concurrency."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_20",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "20. HTTP Codes, IT Act 2000 & Rajasthan e-Gov",
            quickFacts = "Paper-II Web & Cyber Law · REST · Status Codes · IT Act Sections · e-Mitra",
            keyPoints = "HTTP Status Codes: 200 OK · 201 Created · 301 Moved Permanently · 400 Bad Request · 401 Unauthorized · 403 Forbidden · 404 Not Found · 500 Server Error\n" +
                "REST Methods: GET (safe, idempotent), PUT (replace, idempotent), DELETE (idempotent), POST (create, NOT idempotent), PATCH (partial)\n" +
                "JSON (lightweight key-value, native JS, no comments/attributes) vs XML (verbose tags, schemas/XSD, supports attributes & namespaces)\n" +
                "IT Act 2000 (amended 2008): Sec 43 (damage/compensation), Sec 66C (identity theft), Sec 66D (cheating by personation), Sec 66F (cyber terrorism)\n" +
                "Rajasthan e-Governance Fact Points: e-Mitra (citizen service kiosk network), Rajasthan SSO (Single Sign-On), Jan Aadhaar (single family ID), RajNET (statewide connectivity)\n" +
                "Digital India Pillars: Jan Dhan–Aadhaar–Mobile (JAM), DigiLocker (paperless docs), UPI (NPCI), UMANG",
            schemesAndRivers = "Fact: Section 66A of the IT Act 2000 was struck down by the Supreme Court in Shreya Singhal v. Union of India (2015)."
        )
    )

    fun staticGkDeepFacts(): List<StaticGkEntity> = listOf(
        StaticGkEntity(
            id = "gk_pol_5",
            section = "Polity",
            title = "President, Parliament & Emergency Articles",
            keyFact = "Core Union Executive and Legislative Articles tested directly in UPSC, SSC, and State PSC Prelims.",
            bulletPoints = "President: Art 52 (office), Art 61 (impeachment), Art 72 (pardoning power), Art 123 (Ordinance power — max 6 mo + 6 wks)\n" +
                "Money Bill (Art 110): Introduced ONLY in Lok Sabha with President's prior recommendation; Speaker certifies; Rajya Sabha max 14 days\n" +
                "Joint Sitting (Art 108): Summoned by President, presided by Lok Sabha Speaker (NOT allowed for Money/Constitutional Amendment bills)\n" +
                "Annual Financial Statement / Budget: Art 112 (word 'Budget' does NOT appear in the Constitution)\n" +
                "Emergency Powers: Art 352 (National — war/external/armed rebellion), Art 356 (President's Rule), Art 360 (Financial — never imposed in India)\n" +
                "Anti-Defection (10th Schedule): Decided by Presiding Officer; Judicial review allowed (Kihoto Hollohan, 1992)",
            examTags = "UPSC,SSC,State PSC,Defence,Railways"
        ),
        StaticGkEntity(
            id = "gk_pol_6",
            section = "Polity",
            title = "Landmark Supreme Court Judgments",
            keyFact = "Chronological summary of defining Indian constitutional rulings and the doctrines they established.",
            bulletPoints = "Kesavananda Bharati (1973): Basic Structure doctrine (13-judge bench, largest ever in India)\n" +
                "Maneka Gandhi (1978): Expanded Art 21 ('procedure established by law' must be fair, just & reasonable — due process)\n" +
                "Minerva Mills (1980): Balanced Fundamental Rights & DPSP; struck down unlimited amending power\n" +
                "S.R. Bommai (1994): Curbed misuse of Art 356 (President's Rule subject to judicial review); Secularism = basic feature\n" +
                "Vishaka (1997): Workplace sexual harassment guidelines (basis for POSH Act, 2013)\n" +
                "K.S. Puttaswamy (2017): Right to Privacy is a Fundamental Right under Art 21 (9-judge unanimous bench)",
            examTags = "UPSC,State PSC,SSC,Banking"
        ),
        StaticGkEntity(
            id = "gk_his_3",
            section = "History",
            title = "Governor-Generals, Viceroys & Reform Movements",
            keyFact = "High-frequency pairs connecting British-era administrators and 19th-century Indian socio-religious reformers.",
            bulletPoints = "Lord William Bentinck: Abolition of Sati (1829), English Education (Macaulay's Minute 1835), first GG of India\n" +
                "Lord Dalhousie: Doctrine of Lapse, Railways (1853 Bombay–Thane), Telegraph, Postal reforms, PWD\n" +
                "Lord Canning: 1857 Revolt, first Viceroy of India | Lord Ripon: 'Father of Local Self-Government', Ilbert Bill\n" +
                "Lord Curzon: Partition of Bengal (1905), Ancient Monuments Act | Lord Mountbatten: Last Viceroy, 1947 Partition Plan\n" +
                "Reformers: Raja Ram Mohan Roy (Brahmo Samaj, 1828), Swami Dayanand (Arya Samaj, 1875 — 'Back to Vedas')\n" +
                "Swami Vivekananda (Ramakrishna Mission, 1897), Sir Syed Ahmad Khan (Aligarh Movement), Atmaram Pandurang (Prarthana Samaj)",
            examTags = "UPSC,SSC,State PSC,Railways,Defence"
        ),
        StaticGkEntity(
            id = "gk_his_4",
            section = "History",
            title = "Freedom Struggle Acts & Pacts (1909–1947)",
            keyFact = "Year-by-year constitutional acts and political pacts leading up to Indian Independence.",
            bulletPoints = "1909 Morley-Minto Reforms: Introduced separate electorates for Muslims\n" +
                "1916 Lucknow Pact: Congress & Muslim League unity; Extremists rejoined Moderates\n" +
                "1919 Montagu-Chelmsford Act: Dyarchy in provinces, bicameral legislature at Centre\n" +
                "1928 Nehru Report (first Indian draft constitution) vs Simon Commission ('Go Back' protest)\n" +
                "1931 Gandhi-Irwin Pact (ended Civil Disobedience phase 1) | 1932 Poona Pact (Gandhi & Ambedkar — reserved seats)\n" +
                "1935 GoI Act: Provincial autonomy, Federal Court, RBI blueprint | 1946 Cabinet Mission → Constituent Assembly",
            examTags = "UPSC,SSC,State PSC,Defence"
        ),
        StaticGkEntity(
            id = "gk_geo_4",
            section = "Geography",
            title = "World Deserts, Grasslands, Straits & Currents",
            keyFact = "Rapid world-geography cheat sheet heavily repeated in SSC CGL, CDS, NDA, and State PSC papers.",
            bulletPoints = "Deserts: Sahara (largest hot, Africa), Atacama (driest, Chile), Gobi (cold, Mongolia/China), Thar (India), Kalahari (Botswana)\n" +
                "Temperate Grasslands: Prairies (N. America), Pampas (Argentina), Steppes (Eurasia), Veld (S. Africa), Downs (Australia)\n" +
                "Key Straits: Malacca (Andaman–S. China Sea), Hormuz (Persian Gulf–Oman), Gibraltar (Atlantic–Med.), Bering (Asia–N. America)\n" +
                "Warm Ocean Currents: Gulf Stream, Kuroshio, Brazil, Agulhas (raise coastal temp & rainfall)\n" +
                "Cold Ocean Currents: Humboldt/Peru, Labrador, Benguela, Oyashio, Canary (often form coastal deserts)\n" +
                "Major Plateaus: Tibetan ('Roof of the World'), Deccan (volcanic basalt), Kimberley, Patagonian",
            examTags = "UPSC,Defence,SSC,Railways,State PSC"
        ),
        StaticGkEntity(
            id = "gk_eco_3",
            section = "Economy",
            title = "Five-Year Plans, Committees & Banking Facts",
            keyFact = "Classic Indian economic planning history and landmark policy committees asked across exams.",
            bulletPoints = "1st FYP (1951–56): Harrod-Domar model (Agriculture, Bhakra/Hirakud) | 2nd FYP (1956–61): Mahalanobis model (Heavy Industry, Steel plants)\n" +
                "5th FYP (1974–78): 'Garibi Hatao' | 12th FYP (2012–17): Last FYP ('Faster, More Inclusive & Sustainable Growth')\n" +
                "Key Committees: Narasimham (Banking reforms), Kelkar (GST/Tax), Sarkaria (Centre-State), Swaran Singh (Fundamental Duties)\n" +
                "Rangarajan & Tendulkar (Poverty line), Urjit Patel (Monetary Policy / Inflation targeting 4±2%), K. Kasturirangan (NEP 2020)\n" +
                "Banking Facts: Imperial Bank → SBI (1955); 14 banks nationalized (1969), 6 more (1980); NPCI runs UPI, IMPS, RuPay, FASTag\n" +
                "NPA Rule: A loan overdue for more than 90 days is classified as a Non-Performing Asset (NPA)",
            examTags = "Banking,UPSC,SSC,State PSC"
        ),
        StaticGkEntity(
            id = "gk_org_3",
            section = "Organisations",
            title = "Highest Awards, Gallantry Order & Nobel Facts",
            keyFact = "Indian civilian/military honour hierarchy and landmark global prize facts.",
            bulletPoints = "Civilian Honours Order: Bharat Ratna → Padma Vibhushan → Padma Bhushan → Padma Shri (instituted 1954)\n" +
                "First Bharat Ratna (1954): C. Rajagopalachari, S. Radhakrishnan, C.V. Raman; First foreigner: Khan Abdul Ghaffar Khan (1987)\n" +
                "Wartime Gallantry: Param Vir Chakra (PVC) → Maha Vir Chakra (MVC) → Vir Chakra (VrC)\n" +
                "Peacetime Gallantry: Ashoka Chakra (AC) → Kirti Chakra (KC) → Shaurya Chakra (SC)\n" +
                "Indian Nobel Laureates: Rabindranath Tagore (1913 Lit), C.V. Raman (1930 Phy), Mother Teresa (1979 Peace), Amartya Sen (1998 Eco), Kailash Satyarthi (2014)\n" +
                "Literary & Cinema: Jnanpith (literature), Saraswati Samman, Dadasaheb Phalke (highest Indian cinema award — Devika Rani 1st)",
            examTags = "SSC,Railways,Defence,Banking,State PSC"
        ),
        StaticGkEntity(
            id = "gk_cul_3",
            section = "Culture",
            title = "Temple Styles, Folk Paintings & Folk Dances",
            keyFact = "Visual heritage cheat sheet spanning North, South, East, and West Indian regional arts.",
            bulletPoints = "Temple Architecture: Nagara (North — curved Shikhara, Khajuraho/Konark), Dravida (South — Gopuram/Vimana, Brihadeeswarar), Vesara (Deccan hybrid)\n" +
                "Folk Paintings: Madhubani (Bihar), Warli (Maharashtra), Pattachitra (Odisha/WB), Kalamkari (Andhra), Phad (Rajasthan), Tanjore (TN), Gond (MP)\n" +
                "Folk Dances: Garba/Dandiya (Gujarat), Bhangra/Giddha (Punjab), Bihu (Assam), Lavani (MH), Ghoomar/Kalbeliya (Rajasthan)\n" +
                "Chhau (Odisha/Jharkhand/WB — UNESCO), Yakshagana (Karnataka), Rouf (J&K), Hornbill Festival (Nagaland)\n" +
                "Rock-Cut Marvels: Ajanta (Buddhist frescoes), Ellora (Hindu/Buddhist/Jain — Kailasa Temple), Elephanta (Trimurti Shiva)\n" +
                "Sun Temples: Konark ('Black Pagoda', Odisha), Modhera (Gujarat), Martand (J&K)",
            examTags = "UPSC,SSC,State PSC,Railways"
        )
    )

    fun scienceDeepFacts(): List<ScienceNoteEntity> = listOf(
        ScienceNoteEntity(
                id = "sci_phy_5",
                branch = "Physics",
                topic = "Instruments & Measurements",
                title = "Scientific Instruments & Exact Uses",
                summary = "One-line match-the-following reference for laboratory, weather, navigation, and medical devices.",
                keyFacts = "Barometer: Atmospheric pressure | Hygrometer: Relative humidity | Anemometer: Wind speed\n" +
                    "Lactometer: Purity/density of milk | Hydrometer: Specific gravity of liquids\n" +
                    "Seismograph (Richter scale): Earthquake magnitude | Pyrometer: Very high temperatures (furnaces/stars)\n" +
                    "Galvanometer: Detects tiny electric current | Ammeter: Measures current (A) | Voltmeter: Measures voltage (V)\n" +
                    "Sphygmomanometer: Blood pressure | Stethoscope: Heart/lung sounds | Odometer: Distance | Tachometer: RPM speed\n" +
                    "SONAR (Sound Navigation & Ranging): Measures ocean depth via ultrasonic wave echo",
                memoryTip = "Hygro = Humidity (G for Gas/moisture); Hydro = Liquid density (D for Density)."
            ),
            ScienceNoteEntity(
                id = "sci_phy_6",
                branch = "Physics",
                topic = "Gravitation & Space",
                title = "Gravitation, Escape Velocity & Satellites",
                summary = "Orbital mechanics, Kepler's laws, and fundamental forces ranked from strongest to weakest.",
                keyFacts = "4 Fundamental Forces (Strongest → Weakest): Strong Nuclear > Electromagnetic > Weak Nuclear > Gravitational\n" +
                    "Escape Velocity: v = √(2gR) → Earth ≈ 11.2 km/s | Moon ≈ 2.38 km/s (too low to hold atmosphere!)\n" +
                    "Geostationary Orbit: Altitude ≈ 35,786 km, orbital period = 24 hrs (matches Earth's rotation — telecom/weather sats)\n" +
                    "Kepler's Laws: 1) Elliptical orbits (Sun at focus), 2) Equal areas in equal times, 3) T² ∝ r³\n" +
                    "Variation of 'g': Maximum at Poles, minimum at Equator (rotational + bulge effect); g = 0 at Earth's centre\n" +
                    "Weight (W = mg) changes with gravity (1/6 on Moon); Mass (m) remains constant everywhere in the universe",
                memoryTip = "Value of g on Earth = 9.8 m/s²; G (universal constant) = 6.67 × 10⁻¹¹ N·m²/kg²."
            ),
            ScienceNoteEntity(
                id = "sci_che_5",
                branch = "Chemistry",
                topic = "Gases, Laws & Processes",
                title = "Gas Laws, Water Hardness & Industrial Processes",
                summary = "Essential physical chemistry principles and named chemical manufacturing processes.",
                keyFacts = "Boyle's Law (const T): P ∝ 1/V | Charles' Law (const P): V ∝ T | Avogadro: V ∝ n\n" +
                    "Greenhouse Gases (warming): CO₂, CH₄ (methane), N₂O, H₂O vapour, CFCs (NO₂/O₂/N₂ are NOT GHGs)\n" +
                    "Ozone Layer (O₃): Found in Stratosphere, blocks UV-B rays; thickness measured in Dobson Units (DU)\n" +
                    "Water Hardness: Temporary (Ca/Mg bicarbonates — removed by boiling); Permanent (Ca/Mg sulphates/chlorides — washing soda/ion-exchange)\n" +
                    "Industrial Processes: Haber Process (Ammonia NH₃, Fe catalyst), Contact Process (Sulphuric Acid H₂SO₄, V₂O₅), Solvay (Sodium Carbonate)\n" +
                    "Heavy Water (D₂O): Used as neutron moderator & coolant in nuclear reactors",
                memoryTip = "Boyle = Temperature constant ('Boil' = Temp); Charles = Pressure constant."
            ),
            ScienceNoteEntity(
                id = "sci_che_6",
                branch = "Chemistry",
                topic = "Carbon, Metals & Indicators",
                title = "Carbon Allotropes, Acid-Base Indicators & Aqua Regia",
                summary = "Rapid facts about allotropes, colour changes of pH indicators, and metal reactivity series.",
                keyFacts = "Carbon Allotropes: Diamond (hardest, insulator, sp³), Graphite (soft, conductor, sp²), Fullerene (C₆₀ buckyball), Graphene (2D sheet)\n" +
                    "Indicators: Litmus (Acid→Red, Base→Blue), Phenolphthalein (Acid→Colourless, Base→Pink), Methyl Orange (Acid→Red, Base→Yellow)\n" +
                    "Turmeric (natural indicator): Yellow in acid/neutral → Reddish-brown in base (soap stain!)\n" +
                    "Aqua Regia ('Royal Water'): Fresh 3:1 mixture of conc. HCl : conc. HNO₃ — dissolves Gold & Platinum\n" +
                    "Reactivity Series (high → low): K > Na > Ca > Mg > Al > Zn > Fe > Pb > H > Cu > Hg > Ag > Au\n" +
                    "Thermite Reaction (welding railway tracks): Fe₂O₃ + 2Al → 2Fe + Al₂O₃ + intense heat",
                memoryTip = "Sodium (Na) & Potassium (K) are stored under Kerosene because they react violently with air & water."
            ),
            ScienceNoteEntity(
                id = "sci_bio_5",
                branch = "Biology",
                topic = "Human Systems",
                title = "Heart, Brain, Kidney & Endocrine Glands",
                summary = "High-yield anatomy facts linking organs, functional units, and key secreted hormones.",
                keyFacts = "Human Heart: 4 chambers (2 atria, 2 ventricles); SA Node = natural pacemaker; Aorta = largest artery; Vena Cava = largest vein\n" +
                    "Human Brain: Cerebrum (memory, reasoning, voluntary), Cerebellum (balance & posture), Medulla Oblongata (involuntary breathing/heartbeat)\n" +
                    "Kidney: Functional unit = Nephron (~1 million/kidney); filters urea via glomerulus | Liver: Largest internal gland (produces Bile)\n" +
                    "Pituitary Gland ('Master Gland'): Located in brain, secretes Growth Hormone (GH), TSH, Oxytocin\n" +
                    "Thyroid: Thyroxine (needs Iodine — deficiency causes Goitre) | Adrenal: Adrenaline ('fight or flight' hormone)\n" +
                    "Pancreas (mixed gland): Alpha cells → Glucagon (raises sugar); Beta cells → Insulin (lowers sugar)",
                memoryTip = "Normal human body temp = 37°C = 98.6°F = 310 K; Adult skeleton has 206 bones (longest: Femur; smallest: Stapes)."
            ),
            ScienceNoteEntity(
                id = "sci_bio_6",
                branch = "Biology",
                topic = "Discoveries & Ecology",
                title = "Nobel Discoveries, Vaccines & Ecology Laws",
                summary = "Landmark biomedical pioneers and environmental ecology definitions for Prelims GS.",
                keyFacts = "Pioneers: Edward Jenner (Smallpox vaccine, 1st vaccine), Alexander Fleming (Penicillin), Louis Pasteur (Pasteurization & Rabies)\n" +
                    "Karl Landsteiner (ABO Blood Groups), Ronald Ross (Malaria–Anopheles link), Robert Koch (TB & Cholera bacteria)\n" +
                    "Lindeman's 10% Law: Only ~10% of energy transfers from one trophic level to the next (rest lost as heat)\n" +
                    "Biomagnification: Progressive concentration of non-biodegradable toxins (DDT, Mercury) up the food chain\n" +
                    "Eutrophication: Excess nutrients (N/P) cause algal blooms → oxygen depletion → aquatic life death\n" +
                    "Blood Components: Plasma (~55%), RBC (O₂ via Haemoglobin), WBC (immunity), Platelets (clotting via Fibrin + Vit K)",
            memoryTip = "Universal Recipient = AB⁺ (no antibodies); Universal Donor = O⁻ (no antigens)."
        )
    )

    fun currentAffairsFactDigests(): List<CurrentAffairEntity> {
        val base = 1797750000000L
        return listOf(
            CurrentAffairEntity(
                id = "ca_2026_12_20_1",
                title = "Exam Calendar Fact Sheet: Key National & World Days",
                oneLiner = "High-frequency dates: 9 Jan NRI Day · 12 Jan Youth Day · 28 Feb Science Day · 22 Mar Water Day · 22 Apr Earth Day · 5 Jun Environment · 21 Jun Yoga · 29 Aug Sports · 16 Sep Ozone Day.",
                detail = "Additional key dates: 10 Jan World Hindi Day, 25 Jan National Voters' Day, 8 Mar Women's Day, 11 Jul Population Day, 16 Oct World Food Day, 26 Nov Constitution Day, 10 Dec Human Rights Day.",
                dateIso = "2026-12-20",
                weekKey = "2026-W51",
                weekLabel = "Week 51 · Dec 14–20, 2026",
                monthKey = "2026-12",
                monthLabel = "December 2026",
                year = 2026,
                category = "National",
                examTags = "SSC,Railways,Banking,State PSC,Defence,UPSC",
                source = "Curated Fact Compilation",
                createdAtMillis = base + 5000
            ),
            CurrentAffairEntity(
                id = "ca_2026_12_20_2",
                title = "Major Recent Constitutional Amendments (97th to 106th)",
                oneLiner = "97th: Cooperatives · 99th: NJAC (struck down) · 100th: India–Bangladesh LBA · 101st: GST · 102nd: NCBC · 103rd: 10% EWS · 104th: SC/ST ext. · 105th: OBC lists · 106th: Nari Shakti Vandan.",
                detail = "The 106th Amendment Act (2023) reserves 33% of seats for women in the Lok Sabha, State Legislative Assemblies, and Delhi Legislative Assembly.",
                dateIso = "2026-12-20",
                weekKey = "2026-W51",
                weekLabel = "Week 51 · Dec 14–20, 2026",
                monthKey = "2026-12",
                monthLabel = "December 2026",
                year = 2026,
                category = "National",
                examTags = "UPSC,State PSC,SSC,Banking",
                source = "Curated Fact Compilation",
                createdAtMillis = base + 4000
            ),
            CurrentAffairEntity(
                id = "ca_2026_12_20_3",
                title = "India's Bilateral & Multilateral Defence Exercises",
                oneLiner = "Yudh Abhyas & Vajra Prahar (USA) · Dharma Guardian (Japan) · Garuda & Shakti (France) · Surya Kiran (Nepal) · Indra (Russia) · Malabar (Quad: IND-USA-JPN-AUS).",
                detail = "Also tested: Varuna (India–France Navy), Simbex (India–Singapore), Mitrashakti (Sri Lanka), Dustlik (Uzbekistan), Hand-in-Hand (China), Sampriti (Bangladesh).",
                dateIso = "2026-12-20",
                weekKey = "2026-W51",
                weekLabel = "Week 51 · Dec 14–20, 2026",
                monthKey = "2026-12",
                monthLabel = "December 2026",
                year = 2026,
                category = "Defence",
                examTags = "Defence,UPSC,SSC,Railways,State PSC",
                source = "Curated Fact Compilation",
                createdAtMillis = base + 3000
            ),
            CurrentAffairEntity(
                id = "ca_2026_12_20_4",
                title = "Global Indices & Publishing Organisations Cheat Sheet",
                oneLiner = "HDI → UNDP · Global Innovation Index → WIPO · Press Freedom → RSF · Corruption Perception → Transparency Intl · Global Gender Gap → WEF · World Economic Outlook → IMF.",
                detail = "Also asked: Global Hunger Index (Concern Worldwide & Welthungerhilfe), Global Peace Index (IEP), Logistics Performance Index (World Bank), Global Firepower Index.",
                dateIso = "2026-12-20",
                weekKey = "2026-W51",
                weekLabel = "Week 51 · Dec 14–20, 2026",
                monthKey = "2026-12",
                monthLabel = "December 2026",
                year = 2026,
                category = "International",
                examTags = "UPSC,Banking,SSC,State PSC",
                source = "Curated Fact Compilation",
                createdAtMillis = base + 2000
            ),
            CurrentAffairEntity(
                id = "ca_2026_12_20_5",
                title = "ISRO Missions Quick Fact Sheet: Past & Upcoming",
                oneLiner = "Chandrayaan-3 (2023, South Pole) · Aditya-L1 (Sun-Earth L1) · XPoSat (X-ray polarimetry) · NISAR (NASA–ISRO SAR radar) · Gaganyaan (human spaceflight) · Shukrayaan (Venus).",
                detail = "Launch Vehicles: PSLV (workhorse, 4 stages: S-L-S-L), GSLV Mk-II (3 stages with cryogenic), LVM3 (heavy-lift 4t to GTO, CE-20 upper stage), SSLV (small satellites).",
                dateIso = "2026-12-20",
                weekKey = "2026-W51",
                weekLabel = "Week 51 · Dec 14–20, 2026",
                monthKey = "2026-12",
                monthLabel = "December 2026",
                year = 2026,
                category = "Science & Tech",
                examTags = "UPSC,SSC,Railways,Defence,State PSC",
                source = "Curated Fact Compilation",
                createdAtMillis = base + 1000
            )
        )
    }
}
