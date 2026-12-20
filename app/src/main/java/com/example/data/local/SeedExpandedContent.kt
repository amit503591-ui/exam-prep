package com.example.data.local

object SeedExpandedContent {

    fun rpscCiExtraNotes(): List<StateExamNoteEntity> = listOf(
        StateExamNoteEntity(
            id = "rpsc_ci_9",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "9. Number Systems & K-Map (With Examples)",
            quickFacts = "Paper-II Digital Logic · Base Conversion · 2's Complement · Karnaugh Map",
            keyPoints = "Example 1 (Dec → Bin/Hex): 45₁₀ = 32+8+4+1 = 101101₂ → pad to 8 bits: 0010 1101₂ = 2D₁₆\n" +
                "Example 2 (2's Complement of −13 in 8-bit): +13 = 00001101 → 1's comp = 11110010 → +1 = 11110011₂\n" +
                "Example 3 (BCD vs Binary): 29₁₀ in Binary = 11101 (5 bits); in BCD = 0010 1001 (8 bits, 4 per digit)\n" +
                "K-Map Grouping Rules: Group powers of 2 (1, 2, 4, 8, 16) adjacent cells; wrap-around allowed; larger group = fewer literals\n" +
                "Minterms (Σm) give SOP form (group 1s); Maxterms (ΠM) give POS form (group 0s) | Don't care (X) helps form bigger groups",
            schemesAndRivers = "Pattern Fact: Gray code changes only 1 bit between consecutive numbers — used in K-Map labeling (00, 01, 11, 10)."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_10",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "10. SQL Queries, Joins & Concurrency (Examples)",
            quickFacts = "Paper-II DBMS · INNER/LEFT JOIN · GROUP BY · HAVING · Schedules",
            keyPoints = "Example 1 (2nd Highest Salary): SELECT MAX(sal) FROM emp WHERE sal < (SELECT MAX(sal) FROM emp);\n" +
                "Example 2 (GROUP BY + HAVING): SELECT dept, COUNT(*) FROM emp WHERE sal > 30000 GROUP BY dept HAVING COUNT(*) >= 3;\n" +
                "Execution Order: FROM → JOIN → WHERE → GROUP BY → HAVING → SELECT → DISTINCT → ORDER BY → LIMIT\n" +
                "Joins: INNER (matching only), LEFT (all left + NULLs), RIGHT (all right + NULLs), CROSS (M × N Cartesian product)\n" +
                "Concurrency: Conflict Serializability checked via Precedence Graph (acyclic = serializable) | Strict 2PL prevents cascading rollbacks",
            schemesAndRivers = "Exam Fact: WHERE filters individual rows before grouping; HAVING filters aggregated groups after GROUP BY."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_11",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "11. IPv4 Subnetting & CIDR (With Examples)",
            quickFacts = "Paper-II Networks · /24 to /30 · Usable Hosts · Private IPs · Routing",
            keyPoints = "Formula: Borrowed bits = s → Subnets = 2ˢ; Host bits = h → Usable hosts per subnet = 2ʰ − 2 (minus Network & Broadcast)\n" +
                "Example (/26 on 192.168.1.0): Mask 255.255.255.192; 2 host bits borrowed → 4 subnets; h=6 → 2⁶−2 = 62 usable hosts each\n" +
                "First /26 Subnet: Net 192.168.1.0 | Usable .1 to .62 | Broadcast 192.168.1.63 | Next starts at .64\n" +
                "Private IP Ranges (RFC 1918): Class A 10.0.0.0/8 · Class B 172.16.0.0/12 · Class C 192.168.0.0/16\n" +
                "Protocols: ARP (IP → MAC), RARP (MAC → IP), DHCP (DORA: Discover-Offer-Request-Ack), ICMP (ping/traceroute)",
            schemesAndRivers = "Shortcut: Block size in last interesting octet = 256 − subnet mask value (e.g., 256 − 192 = 64)."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_12",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "12. Discrete Maths, Graphs & Automata",
            quickFacts = "Paper-II Theory · Handshaking Lemma · DFA/NFA · Chomsky Hierarchy",
            keyPoints = "Handshaking Lemma: Sum of degrees of all vertices = 2 × |E| (number of odd-degree vertices is always even)\n" +
                "Example (Complete Graph K₅): Edges = n(n−1)/2 = 5×4/2 = 10; Planar graph Euler formula: V − E + F = 2\n" +
                "Pigeonhole Principle: Putting n+1 pigeons into n holes guarantees at least one hole holds ≥ 2 pigeons\n" +
                "Automata: DFA (1 transition/symbol, no ε) ≡ NFA (multiple/ε) in language power → both accept Regular Languages\n" +
                "Chomsky Hierarchy: Type-3 Regular (FA) ⊂ Type-2 CFL (PDA) ⊂ Type-1 CSL (LBA) ⊂ Type-0 Recursively Enumerable (TM)",
            schemesAndRivers = "Exam Fact: A tree with n vertices always has exactly (n − 1) edges, is connected, and contains zero cycles."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_13",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "13. MS Office, Multimedia & Emerging Tech",
            quickFacts = "Paper-II Applied IT · Excel Functions · File Formats · Cloud · IoT · AI",
            keyPoints = "Excel Examples: =VLOOKUP(id, A2:D10, 3, FALSE) (exact lookup) | =COUNTIF(B2:B20, \">50\") | =IF(A1>=40, \"Pass\", \"Fail\")\n" +
                "Shortcuts: Ctrl+K (hyperlink), F2 (edit cell), F5 (PowerPoint slideshow), Ctrl+Shift+L (Excel filter), Alt+= (AutoSum)\n" +
                "Multimedia Formats: PNG/GIF (lossless raster), JPEG (lossy photo), SVG (vector), MP3/AAC (audio), MP4/MKV (video)\n" +
                "Cloud Models: IaaS (VMs/AWS EC2), PaaS (App Engine/runtime), SaaS (Gmail/Docs) | Hypervisor: Type-1 bare metal vs Type-2 hosted\n" +
                "AI/ML Basics: Supervised (labeled — Regression/Classification), Unsupervised (unlabeled — K-Means clustering), Reinforcement (rewards)",
            schemesAndRivers = "Remember: '$' locks cell references in Excel (e.g., \$A\$1 is absolute; A\$1 locks row only)."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_14",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "14. RPSC CI Paper-I: Pattern, Rajasthan GK & DI",
            quickFacts = "Paper-I Exam Pattern · 100 Qs · 100 Marks · 2 Hours · −1/3 Negative Marking",
            keyPoints = "Official Pattern: Paper-I (100 marks, 2 hrs) + Paper-II (100 marks, 2 hrs); Min 40% qualifying each paper (35% SC/ST)\n" +
                "Paper-I Syllabus: Rajasthan Art, Culture, History, Geography, Science, Current Affairs, Reasoning, Maths & Data Interpretation\n" +
                "Rajasthan History Fast Facts: 1576 Battle of Haldighati (Maharana Pratap vs Akbar), 1857 Revolt centre at Nasirabad & Auwa\n" +
                "Art & Culture: Hawa Mahal (1799, Sawai Pratap Singh), Meera Bai & Dadu Dayal bhakti saints, Blue Pottery (Jaipur), Thewa Art (Pratapgarh)\n" +
                "Reasoning Shortcut: Clock angle = |30H − 5.5M|° (e.g., at 3:30 → |90 − 165| = 75°); Leap year = divisible by 4 (centuries by 400)",
            schemesAndRivers = "Tip: In Paper-I, Reasoning + DI + Basic Maths often decide selection — practise 15-min timed sets daily."
        )
    )

    fun extraStaticGk(): List<StaticGkEntity> = listOf(
        StaticGkEntity(
            id = "gk_pol_3",
            section = "Polity",
            title = "12 Schedules of the Indian Constitution",
            keyFact = "Originally 8 Schedules in 1950; expanded to 12 via the 1st, 52nd, 73rd, and 74th Amendments.",
            bulletPoints = "1st: States & UTs | 2nd: Emoluments | 3rd: Oaths & Affirmations\n" +
                "4th: Rajya Sabha seats | 5th & 6th: Scheduled & Tribal Areas (AMTM)\n" +
                "7th: Union (97), State (66), Concurrent (47) Lists\n" +
                "8th: 22 Official Languages | 9th: Land Reforms (1st Amend, 1951)\n" +
                "10th: Anti-Defection Law (52nd Amend, 1985)\n" +
                "11th: Panchayats (29 items) | 12th: Municipalities (18 items)",
            examTags = "UPSC,SSC,State PSC,Defence,Railways"
        ),
        StaticGkEntity(
            id = "gk_pol_4",
            section = "Polity",
            title = "Constitutional vs Statutory Bodies & 5 Writs",
            keyFact = "Constitutional bodies draw authority directly from Articles; Statutory bodies are created by Acts of Parliament.",
            bulletPoints = "Constitutional: ECI (Art 324), CAG (Art 148), UPSC (Art 315), Finance Commission (Art 280), AGI (Art 76)\n" +
                "Statutory / Extra-Constitutional: SEBI, NHRC, CVC, RBI (1934 Act), NITI Aayog (Cabinet resolution)\n" +
                "Writs (Art 32 SC / Art 226 HC): Habeas Corpus ('have the body'), Mandamus ('we command')\n" +
                "Prohibition (stop lower court), Certiorari (quash/transfer order), Quo Warranto ('by what authority?')\n" +
                "Example: If a person is detained illegally, the court issues Habeas Corpus",
            examTags = "UPSC,SSC,State PSC,Banking"
        ),
        StaticGkEntity(
            id = "gk_his_2",
            section = "History",
            title = "Ancient & Medieval India Fast-Track Facts",
            keyFact = "Chronological pillars from Indus Valley Civilization through the Mughal Empire asked in every GS paper.",
            bulletPoints = "Indus Valley (2500–1750 BCE): Lothal (dockyard), Kalibangan (ploughed field), Dholavira (water reservoirs)\n" +
                "Mauryas: Chandragupta (Kautilya's Arthashastra), Ashoka (Kalinga War 261 BCE, Dhamma edicts)\n" +
                "Guptas ('Golden Age'): Aryabhata, Kalidasa, Samudragupta ('Napoleon of India'), Nalanda University\n" +
                "Delhi Sultanate (1206–1526): Slave → Khilji → Tughlaq → Sayyid → Lodi\n" +
                "Mughals: Babur (1st Panipat 1526), Akbar (Din-i-Ilahi, Mansabdari), Shah Jahan (Taj Mahal, Red Fort)",
            examTags = "UPSC,SSC,State PSC,Railways,Defence"
        ),
        StaticGkEntity(
            id = "gk_geo_3",
            section = "Geography",
            title = "Major Mountain Passes, Straits & Soils of India",
            keyFact = "High-frequency map questions connecting strategic passes, water channels, and Indian soil types.",
            bulletPoints = "Passes: Zoji La (Srinagar–Leh), Rohtang/Atal Tunnel (HP), Nathu La & Jelep La (Sikkim), Bomdi La (Arunachal)\n" +
                "Channels: 8° (Minicoy–Maldives), 9° (Lakshadweep–Minicoy), 10° (Andaman–Nicobar), Palk Strait (India–Sri Lanka)\n" +
                "Alluvial Soil: Largest share (~43%), ideal for wheat, rice & sugarcane\n" +
                "Black (Regur) Soil: Deccan Trap, self-ploughing, best for Cotton\n" +
                "Laterite Soil: High rainfall leaching, suitable for tea, coffee & cashew",
            examTags = "UPSC,SSC,Defence,Railways,State PSC"
        ),
        StaticGkEntity(
            id = "gk_eco_2",
            section = "Economy",
            title = "Fiscal Policy, Budget Terms & GDP vs GNP",
            keyFact = "Macroeconomics definitions tested repeatedly in Banking, UPSC Prelims, and SSC CGL Tier-II.",
            bulletPoints = "GDP = Domestic territory output | GNP = GDP + NFIA (Net Factor Income from Abroad)\n" +
                "Fiscal Deficit = Total Expenditure − Total Receipts (excluding borrowings)\n" +
                "Primary Deficit = Fiscal Deficit − Interest Payments on previous loans\n" +
                "Direct Taxes: Income Tax, Corporate Tax, Capital Gains | Indirect Taxes: GST, Customs Duty\n" +
                "Example: If GDP is ₹100T and citizens abroad earn ₹2T more than foreigners inside India, GNP = ₹102T",
            examTags = "UPSC,Banking,SSC,State PSC"
        ),
        StaticGkEntity(
            id = "gk_org_2",
            section = "Organisations",
            title = "Indian Space, Defence & Research Institutes",
            keyFact = "Direct match-the-following facts linking headquarters and founding mandates across India.",
            bulletPoints = "ISRO (1969): Bengaluru | SDSC SHAR launchpad: Sriharikota, Andhra Pradesh\n" +
                "DRDO (1958): New Delhi | Motto: 'Balasya Mulam Vigyanam'\n" +
                "BARC (Bhabha Atomic Research Centre): Trombay, Mumbai\n" +
                "CSIR (1942): New Delhi | IISc: Bengaluru | ICMR: New Delhi\n" +
                "SEBI (1988, stat. 1992): Mumbai | NABARD (1982): Mumbai | SIDBI: Lucknow",
            examTags = "SSC,Railways,Banking,Defence,State PSC"
        ),
        StaticGkEntity(
            id = "gk_cul_2",
            section = "Culture",
            title = "Classical Languages & Key UNESCO Sites",
            keyFact = "India recognizes 11 Classical Languages (expanded in 2024) and over 40 UNESCO World Heritage Sites.",
            bulletPoints = "Classical Languages: Tamil (2004), Sanskrit (2005), Kannada, Telugu, Malayalam, Odia\n" +
                "Newly Added (2024): Marathi, Pali, Prakrit, Assamese, Bengali\n" +
                "Mixed UNESCO Site: Khangchendzonga National Park (Sikkim — only mixed site in India)\n" +
                "Recent Additions: Santiniketan (WB), Hoysala Temples (Karnataka), Moidams of Choraideo (Assam)\n" +
                "Major Trophies: Ranji/Irani (Cricket), Durand/Santosh (Football), Thomas/Uber (Badminton)",
            examTags = "UPSC,SSC,State PSC,Railways"
        )
    )

    fun extraScience(): List<ScienceNoteEntity> = listOf(
        ScienceNoteEntity(
            id = "sci_phy_3",
            branch = "Physics",
            topic = "Electricity & Circuits",
            title = "Ohm's Law, Power & Circuits (With Example)",
            summary = "Core electrical relationships frequently converted into quick numericals in RRB, SSC & NDA exams.",
            keyFacts = "Ohm's Law: V = I × R | Power: P = V×I = I²R = V²/R | Energy: E = P × t (1 kWh = 3.6 × 10⁶ J)\n" +
                "Series Resistors: R_eq = R₁ + R₂ (same current) | Parallel: 1/R_eq = 1/R₁ + 1/R₂ (same voltage)\n" +
                "Example: Two 6 Ω resistors in parallel → R_eq = (6×6)/(6+6) = 3 Ω; across 12 V → I = 12/3 = 4 A\n" +
                "Fuse wire: Low melting point & high resistance (tin-lead alloy); Filament: Tungsten (high melting point ~3400°C)\n" +
                "Nichrome is used in heating coils (iron, geyser) for high resistivity and oxidation resistance",
            memoryTip = "Ammeter connects in SERIES (low resistance); Voltmeter connects in PARALLEL (high resistance)."
        ),
        ScienceNoteEntity(
            id = "sci_phy_4",
            branch = "Physics",
            topic = "Sound & Waves",
            title = "Sound Waves, Echo & EM Spectrum",
            summary = "Speed of sound trends, audible frequency ranges, and electromagnetic wave ordering.",
            keyFacts = "Sound is a longitudinal mechanical wave — CANNOT travel in vacuum; fastest in Solids > Liquids > Gases\n" +
                "Human audible range: 20 Hz to 20,000 Hz | Infrasonic (<20 Hz), Ultrasonic (>20 kHz, bats/SONAR)\n" +
                "Minimum distance for clear Echo: 17.2 m (at 344 m/s, persistence of hearing = 0.1 s)\n" +
                "EM Spectrum (long → short λ): Radio → Micro → Infrared → Visible → UV → X-ray → Gamma\n" +
                "Example: Lightning is seen before thunder because light (3×10⁸ m/s) travels ~10⁶× faster than sound (~343 m/s)",
            memoryTip = "Frequency determines Pitch; Amplitude determines Loudness (unit: Decibel, dB)."
        ),
        ScienceNoteEntity(
            id = "sci_che_3",
            branch = "Chemistry",
            topic = "Periodic Table & Alloys",
            title = "Periodic Trends, Important Alloys & Ores",
            summary = "Exam-favorite metallurgy tables linking metals to their industrial alloys and natural ores.",
            keyFacts = "Brass = Cu + Zn | Bronze = Cu + Sn | Solder = Pb + Sn | Stainless Steel = Fe + Cr + Ni + C\n" +
                "Major Ores: Bauxite (Al), Haematite/Magnetite (Fe), Galena (Pb), Cinnabar (Hg), Pitchblende (U)\n" +
                "Lightest metal: Lithium | Densest element: Osmium | Liquid metal: Mercury | Liquid non-metal: Bromine\n" +
                "Across a period (L→R): Atomic radius decreases, electronegativity & ionization energy increase\n" +
                "Most electronegative element: Fluorine (F); Highest electron affinity: Chlorine (Cl)",
            memoryTip = "Brass has 'Z' (Zinc): BraSS ↔ Cu+Zn. Bronze has 'Sn' (Tin)."
        ),
        ScienceNoteEntity(
            id = "sci_che_4",
            branch = "Chemistry",
            topic = "Nuclear & Organic Chem",
            title = "Polymers, Fuels & Isotopes Applications",
            summary = "High-yield modern chemistry applications across energy, medicine, and everyday materials.",
            keyFacts = "LPG: Butane + Propane (smell added via Ethyl Mercaptan) | CNG / Biogas: Mainly Methane (CH₄)\n" +
                "Isotopes (same atomic Z, diff mass A): Cobalt-60 (cancer), Iodine-131 (thyroid), Carbon-14 (dating), U-235 (fission)\n" +
                "Isobars: Same mass A, different Z (e.g., ⁴⁰Ar and ⁴⁰Ca)\n" +
                "Polymers: PVC (pipes), Teflon/PTFE (non-stick), Bakelite (switches, thermosetting), Nylon-6,6 (first synthetic fiber)\n" +
                "Galvanization coats iron with Zinc (Zn) to prevent rusting; Vulcanization heats rubber with Sulphur (S)",
            memoryTip = "Isotope ends in 'p' = same Protons (Z). Isobar = same mass (Bar/weight)."
        ),
        ScienceNoteEntity(
            id = "sci_bio_3",
            branch = "Biology",
            topic = "Human Diseases",
            title = "Bacterial, Viral, Protozoan & Fungal Diseases",
            summary = "Direct classification table frequently asked in SSC, Railways, Defence, and State PSC papers.",
            keyFacts = "Bacterial: Tuberculosis (BCG vaccine), Typhoid (Widal test), Cholera, Tetanus, Diphtheria, Plague\n" +
                "Viral: Dengue (Aedes), Polio, Hepatitis, Rabies, HIV/AIDS (ELISA test), Measles, Influenza\n" +
                "Protozoan: Malaria (Plasmodium, female Anopheles), Kala-azar (Leishmania, sandfly), Sleeping sickness (Tsetse)\n" +
                "Fungal: Ringworm, Athlete's foot, Candidiasis | Genetic: Haemophilia, Colour blindness, Down syndrome\n" +
                "Antibiotics work ONLY against bacteria — never against viral infections",
            memoryTip = "Malaria is caused by a PROTOZOAN (Plasmodium), NOT a mosquito — the mosquito is only the vector."
        ),
        ScienceNoteEntity(
            id = "sci_bio_4",
            branch = "Biology",
            topic = "Botany & Genetics",
            title = "Plant Tissues, Hormones & Genetics",
            summary = "Key plant physiology processes, phytohormones, and Mendelian inheritance facts.",
            keyFacts = "Xylem transports Water & Minerals (unidirectional); Phloem transports Food (bidirectional)\n" +
                "Photosynthesis: 6CO₂ + 6H₂O → C₆H₁₂O₆ + 6O₂ (in Chloroplast using Chlorophyll, contains Mg)\n" +
                "Plant Hormones: Auxin (growth/phototropism), Gibberellin (stem elongation), Cytokinin (cell division)\n" +
                "Ethylene (fruit ripening — only gaseous hormone), Abscisic Acid (ABA — stress/stomata closure)\n" +
                "Human Chromosomes: 23 pairs (46 total = 44 autosomes + 2 sex chromosomes); DNA double helix (Watson & Crick)",
            memoryTip = "Xylem = 'W'ater up; Phloem = 'F'ood flows both ways."
        )
    )

    fun extraMathFormulas(): List<MathFormulaEntity> = listOf(
        MathFormulaEntity(
            id = "math_ari_4",
            topic = "Arithmetic",
            title = "Profit, Loss, Discount & Marked Price",
            formula = "CP / MP = (100 − D%) / (100 + P%)\nProfit% = (Profit / CP) × 100",
            variables = "CP = Cost Price, MP = Marked Price, D% = Discount %, P% = Profit %",
            exampleQuestion = "After giving a 20% discount on MP, a trader still gains 20%. If CP is ₹400, find MP.",
            exampleSteps = "Step 1: Use ratio CP / MP = (100 − D%) / (100 + P%)\n" +
                "Step 2: 400 / MP = (100 − 20) / (100 + 20) = 80 / 120 = 2 / 3\n" +
                "Step 3: MP = 400 × 3 / 2 = ₹600",
            shortcutTip = "For Dishonest Dealer selling at CP: Profit% = [Error / (True − Error)] × 100."
        ),
        MathFormulaEntity(
            id = "math_ari_5",
            topic = "Arithmetic",
            title = "Time & Work (LCM Efficiency Method)",
            formula = "Combined Days = (A × B) / (A + B)\nTotal Work = Efficiency × Time",
            variables = "A, B = days taken individually to finish 1 full work",
            exampleQuestion = "A can complete a job in 12 days and B in 18 days. How many days will they take working together?",
            exampleSteps = "Step 1: Assume Total Work = LCM(12, 18) = 36 units\n" +
                "Step 2: Daily rates: A = 36/12 = 3 units/day, B = 36/18 = 2 units/day\n" +
                "Step 3: Combined rate = 3 + 2 = 5 units/day\n" +
                "Step 4: Time = 36 / 5 = 7.2 days (7⅕ days)",
            shortcutTip = "Same LCM trick works for Pipes & Cisterns — simply treat emptying pipe rate as negative!"
        ),
        MathFormulaEntity(
            id = "math_ari_6",
            topic = "Arithmetic",
            title = "Boats, Streams & Relative Train Speed",
            formula = "Downstream (D) = B + S | Upstream (U) = B − S\nB = (D + U) / 2 | S = (D − U) / 2",
            variables = "B = boat speed in still water, S = stream speed",
            exampleQuestion = "A boat rows 24 km downstream in 2 hours and 16 km upstream in 2 hours. Find still-water speed and stream speed.",
            exampleSteps = "Step 1: D = 24 / 2 = 12 km/h; U = 16 / 2 = 8 km/h\n" +
                "Step 2: Still water B = (12 + 8) / 2 = 10 km/h\n" +
                "Step 3: Stream speed S = (12 − 8) / 2 = 2 km/h",
            shortcutTip = "Train crossing a platform: Distance = Train length + Platform length; Opposite trains: add speeds."
        ),
        MathFormulaEntity(
            id = "math_alg_2",
            topic = "Algebra",
            title = "Arithmetic & Geometric Progression (AP / GP)",
            formula = "AP: aₙ = a + (n−1)d  |  Sₙ = n/2 [2a + (n−1)d]\nGP: aₙ = a·rⁿ⁻¹  |  S∞ = a / (1 − r)  (|r|<1)",
            variables = "a = first term, d = common difference, r = common ratio, n = term count",
            exampleQuestion = "Find the sum of the first 20 odd natural numbers (1 + 3 + 5 + …).",
            exampleSteps = "Step 1: Identify a = 1, d = 2, n = 20\n" +
                "Step 2: S₂₀ = 20/2 × [2(1) + 19(2)] = 10 × [2 + 38]\n" +
                "Step 3: = 10 × 40 = 400",
            shortcutTip = "Sum of first n odd numbers = n² (20² = 400); first n natural numbers = n(n+1)/2."
        ),
        MathFormulaEntity(
            id = "math_geo_2",
            topic = "Geometry",
            title = "Circle Chord, Tangent & Angle Theorems",
            formula = "Central Angle = 2 × Inscribed Angle\nTangent ⊥ Radius | PT² = PA × PB",
            variables = "PT = tangent length from external point P, PA/PB = secant segments",
            exampleQuestion = "From point P outside a circle, tangent PT = 6 cm and secant meets at A & B with PA = 4 cm. Find AB.",
            exampleSteps = "Step 1: Apply Tangent-Secant theorem: PT² = PA × PB\n" +
                "Step 2: 6² = 4 × PB ⇒ 36 = 4 × PB ⇒ PB = 9 cm\n" +
                "Step 3: Chord AB = PB − PA = 9 − 4 = 5 cm",
            shortcutTip = "An angle inscribed in a semicircle is ALWAYS 90°; opposite angles of a cyclic quadrilateral sum to 180°."
        ),
        MathFormulaEntity(
            id = "math_tri_2",
            topic = "Trigonometry",
            title = "Heights & Distances (Angle Ratio Shortcut)",
            formula = "30°-60°-90° sides = 1 : √3 : 2\n45°-45°-90° sides = 1 : 1 : √2",
            variables = "Opposite to 30° = 1 part, opposite to 60° = √3 parts, hypotenuse = 2 parts",
            exampleQuestion = "A tower casts a 15√3 m shadow when the Sun's elevation is 30°. Find the tower height.",
            exampleSteps = "Step 1: tan 30° = Height / Shadow ⇒ 1/√3 = h / (15√3)\n" +
                "Step 2: h = (15√3) / √3 = 15 m",
            shortcutTip = "At 45° elevation, Height ALWAYS equals Shadow length — zero calculation needed!"
        ),
        MathFormulaEntity(
            id = "math_men_2",
            topic = "Mensuration",
            title = "Cube, Cuboid & Space Diagonal",
            formula = "Cuboid Vol = lbh | Diagonal = √(l²+b²+h²)\nCube TSA = 6a² | Vol = a³ | Diag = a√3",
            variables = "l, b, h = length, breadth, height; a = cube side",
            exampleQuestion = "Find the longest rod that can fit inside a room measuring 12 m × 9 m × 8 m.",
            exampleSteps = "Step 1: Longest rod = 3D space diagonal\n" +
                "Step 2: d = √(12² + 9² + 8²) = √(144 + 81 + 64)\n" +
                "Step 3: = √289 = 17 m",
            shortcutTip = "When melting/recasting solids, TOTAL VOLUME stays constant (surface area changes!)."
        ),
        MathFormulaEntity(
            id = "math_pro_2",
            topic = "Probability",
            title = "Statistics: Mean, Median, Mode & Variance",
            formula = "Mode = 3 Median − 2 Mean\nStd Dev (σ) = √Variance",
            variables = "Empirical relation holds for moderately skewed data sets",
            exampleQuestion = "If a dataset has Mean = 20 and Median = 22, find the approximate Mode.",
            exampleSteps = "Step 1: Apply Mode = 3(Median) − 2(Mean)\n" +
                "Step 2: = 3(22) − 2(20) = 66 − 40 = 26",
            shortcutTip = "Remember '3-2' order: Mo = 3Me − 2Mn (alphabetically: Median comes before Mean)."
        )
    )
}
