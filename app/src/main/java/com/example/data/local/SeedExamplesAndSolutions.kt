package com.example.data.local

object SeedExamplesAndSolutions {

    fun rpscCiSolvedExamples(): List<StateExamNoteEntity> = listOf(
        StateExamNoteEntity(
            id = "rpsc_ci_21",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "21. Solved: Binary, Octal, Hex & 2's Complement",
            quickFacts = "Worked Examples + Solutions · Paper-II Digital Logic Numericals",
            keyPoints = "Q1: Convert (156)₁₀ to Octal & Hex.\n" +
                "  Sol: 156÷8 = 19 R4, 19÷8 = 2 R3, 2÷8 = 0 R2 → (234)₈ | 156 = 9×16 + 12 → (9C)₁₆\n" +
                "Q2: Add binary 10110 + 11011.\n" +
                "  Sol: 22₁₀ + 27₁₀ = 49₁₀ = 32+16+1 = (110001)₂\n" +
                "Q3: Range of 8-bit Signed 2's Complement integers?\n" +
                "  Sol: −2ⁿ⁻¹ to +(2ⁿ⁻¹−1) = −2⁷ to +(2⁷−1) = −128 to +127 (only ONE zero!)\n" +
                "Q4: Simplify F = A'B' + A'B + AB using Boolean Algebra.\n" +
                "  Sol: A'(B'+B) + AB = A'(1) + AB = A' + AB = (A'+A)(A'+B) = A' + B",
            schemesAndRivers = "Fast Check: To verify hexadecimal conversion quickly, convert Octal → 3-bit Binary → group into 4 bits → Hex."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_22",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "22. Solved: CPU Scheduling (FCFS, SJF & RR)",
            quickFacts = "Worked Numerical · Turnaround Time (TAT) · Waiting Time (WT)",
            keyPoints = "Given (Arrival = 0 for all): P1 = 6 ms, P2 = 8 ms, P3 = 7 ms, P4 = 3 ms.\n" +
                "Formulas: TAT = Completion Time − Arrival Time | WT = TAT − Burst Time\n" +
                "FCFS Order (P1→P2→P3→P4): CT = [6, 14, 21, 24] → WT = [0, 6, 14, 21] → Avg WT = 41/4 = 10.25 ms\n" +
                "SJF Non-Preemptive Order (P4→P1→P3→P2): CT = [3, 9, 16, 24] → WT = [0, 3, 9, 16] → Avg WT = 28/4 = 7.0 ms\n" +
                "Round Robin (Quantum = 4 ms): P1(0–4), P2(4–8), P3(8–12), P4(12–15), P1(15–17), P2(17–21), P3(21–24) → P4 finishes first!",
            schemesAndRivers = "Fact: SJF always produces the lowest average waiting time among all scheduling algorithms for any given burst set."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_23",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "23. Solved: Page Replacement (FIFO, LRU & Optimal)",
            quickFacts = "Worked Solution · Reference String · Page Fault Counting",
            keyPoints = "Reference String (3 Frames): 7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2\n" +
                "FIFO (replace oldest loaded): Hits only on 0, 3, 2 → Total Page Faults = 10 (Hit Ratio = 3/13)\n" +
                "LRU (replace least recently used): Keeps active pages [2,0,3] smarter → Total Page Faults = 9 (or lower vs FIFO)\n" +
                "Optimal (replace page unused longest in future): Theoretical best benchmark → Total Page Faults = 7\n" +
                "Memory Address Calc Example: 4 GB RAM with 4 KB pages → Frames = 2³² / 2¹² = 2²⁰ = 1,048,576 frames (20 bits)",
            schemesAndRivers = "Exam Trap: Increasing frames in FIFO (3 → 4) can INCREASE faults on string 1,2,3,4,1,2,5,1,2,3,4,5 (9 → 10 faults) — Belady's Anomaly!"
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_24",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "24. Solved: Candidate Keys & Normalization (Closure)",
            quickFacts = "Worked Solution · Attribute Closure (X⁺) · 2NF / 3NF / BCNF Check",
            keyPoints = "Problem: Relation R(A, B, C, D) with FDs: A→B, B→C, C→D. Find Candidate Key & Highest NF.\n" +
                "  Sol (Closure): A⁺ = {A, B, C, D} (covers all attributes!) → Minimal Candidate Key = {A}\n" +
                "  NF Check: No partial dep. (single-attr key) ⇒ in 2NF. Check B→C: B is not super key, C is non-prime ⇒ transitive dep.!\n" +
                "  Verdict: Highest Normal Form = 2NF (decompose into R1(A,B), R2(B,C), R3(C,D) for lossless BCNF!)\n" +
                "Trick for Super Keys: In R(A,B,C,D) with key {A}, number of super keys = 2^(n − k) = 2^(4−1) = 8 super keys",
            schemesAndRivers = "Shortcut: Any attribute that NEVER appears on the RHS of any FD MUST be inside every Candidate Key."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_25",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "25. Solved: Subnetting, CRC & Stop-and-Wait",
            quickFacts = "Worked Numericals · CIDR Allocation · Modulo-2 CRC · Throughput",
            keyPoints = "Q1: Split 192.168.10.0/24 into 8 equal subnets.\n" +
                "  Sol: 2ˢ = 8 ⇒ s = 3 bits borrowed → New prefix = /27 (255.255.255.224). Block size = 256−224 = 32; usable = 2⁵−2 = 30 hosts/subnet.\n" +
                "Q2: Stop-and-Wait with Bandwidth = 1 Mbps, Frame = 1000 bits, Tp = 2 ms. Find efficiency η.\n" +
                "  Sol: Tt = 1000 / 10⁶ = 1 ms | a = Tp/Tt = 2/1 = 2 | η = 1/(1+2a) = 1/(1+4) = 20%\n" +
                "Q3: CRC Data = 10110, Generator = 1001 (4 bits → append 3 zeros → 10110000).\n" +
                "  Sol: Divide using XOR (no borrow): remainder (3 bits) appended to original data gives transmitted codeword.",
            schemesAndRivers = "Fact: Adding 1 bit to the subnet mask always doubles the number of subnets and halves usable hosts per subnet."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_26",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "26. Solved: Postfix Evaluation, BST & QuickSort",
            quickFacts = "Worked DSA Examples · Stack Trace · Tree Height · Recursion Tree",
            keyPoints = "Q1: Evaluate Postfix expression: 5 3 + 8 2 − *\n" +
                "  Sol: Push 5, 3 → '+' pops (5+3=8) → Push 8, 2 → '−' pops (8−2=6) → '*' pops (8×6) = 48\n" +
                "Q2: Convert Infix (A + B) * C to Prefix & Postfix.\n" +
                "  Sol: Postfix = A B + C *  |  Prefix = * + A B C\n" +
                "Q3: Insert keys 50, 30, 70, 20, 40 into an empty BST. Give Inorder & Preorder.\n" +
                "  Sol: Root=50, Left=(30: 20,40), Right=70 → Inorder = 20,30,40,50,70 | Preorder = 50,30,20,40,70\n" +
                "Q4: Max nodes in binary tree of height h (root h=0)? Sol: 2^(h+1) − 1 (e.g., h=3 → 15 nodes).",
            schemesAndRivers = "Exam Fact: A strictly binary tree with L leaf nodes has exactly (L − 1) internal nodes with 2 children."
        )
    )

    fun grammarSolvedExamples(): List<StateExamNoteEntity> = listOf(
        // === Hindi Grammar Solved Practice Sets ===
        StateExamNoteEntity(
            id = "hin_g_9",
            stateName = "Language",
            examBody = "Hindi Grammar",
            title = "9. हल-सहित अभ्यास: संधि-विच्छेद व समास विग्रह",
            quickFacts = "10 महत्वपूर्ण परीक्षा प्रश्न · पूर्ण विच्छेद, भेद व उत्तर सहित",
            keyPoints = "1. 'सज्जन' = सत् + जन (व्यंजन संधि) | 2. 'तथैव' = तथा + एव (वृद्धि संधि)\n" +
                "3. 'अत्यंत' = अति + अंत (यण संधि) | 4. 'पावक' = पौ + अक (अयादि संधि)\n" +
                "5. 'नमस्ते' = नमः + ते (विसर्ग संधि) | 6. 'गिरीश' = गिरि + ईश (दीर्घ संधि)\n" +
                "7. 'चन्द्रमुख' = चन्द्र के समान मुख — कर्मधारय समास\n" +
                "8. 'गौशाला' = गौ के लिए शाला — संप्रदान तत्पुरुष समास\n" +
                "9. 'त्रिलोचन' = तीन हैं लोचन जिसके (शिव) — बहुव्रीहि समास\n" +
                "10. 'भरपेट' = पेट भरकर — अव्ययीभाव समास",
            schemesAndRivers = "टिप: 'नमः + ते = नमस्ते' और 'निः + फल = निष्फल' विसर्ग के सबसे अधिक पूछे जाने वाले अपवाद/नियम हैं।"
        ),
        StateExamNoteEntity(
            id = "hin_g_10",
            stateName = "Language",
            examBody = "Hindi Grammar",
            title = "10. हल-सहित अभ्यास: वाक्य शुद्धि, वाच्य व कारक",
            quickFacts = "सामान्य अशुद्धियाँ बनाम शुद्ध वाक्य · 8 Solved Exam Examples",
            keyPoints = "अशुद्ध: 'मुझे भारी प्यास लगी है।' → शुद्ध: 'मुझे बहुत प्यास लगी है।'\n" +
                "अशुद्ध: 'यह सबसे सर्वश्रेष्ठ पुस्तक है।' → शुद्ध: 'यह सर्वश्रेष्ठ पुस्तक है।' (द्विरुक्ति दोष हटाएँ)\n" +
                "अशुद्ध: 'कृपया आज का अवकाश देने की कृपा करें।' → शुद्ध: 'कृपया आज का अवकाश दें।'\n" +
                "अशुद्ध: 'मैंने हस्ताक्षर कर दिया।' → शुद्ध: 'मैंने हस्ताक्षर कर दिए।' ('आँसू, प्राण, दर्शन, हस्ताक्षर' सदैव बहुवचन!)\n" +
                "वाच्य हल: 'पक्षी आकाश में उड़ते हैं।' → कर्तृवाच्य | 'चिट्ठी लिखी गई।' → कर्मवाच्य | 'रोगी से बैठा नहीं जाता।' → भाववाच्य\n" +
                "कारक हल: 'मोहन छत से कूदा।' → अपादान कारक (अलग होना) | 'वह कार से आया।' → करण कारक (साधन)",
            schemesAndRivers = "गोल्डन रूल: 'आँसू, प्राण, दर्शन, लोग, हस्ताक्षर, होश' शब्द हमेशा बहुवचन क्रिया लेते हैं।"
        ),
        StateExamNoteEntity(
            id = "hin_g_11",
            stateName = "Language",
            examBody = "Hindi Grammar",
            title = "11. हल-सहित अभ्यास: शब्द-शक्ति, अलंकार व प्रत्यय",
            quickFacts = "तत्सम-तद्भव · उपसर्ग-प्रत्यय · अलंकार पहचान उदाहरण सहित",
            keyPoints = "Q1: 'अन्याय' व 'संस्कार' में उपसर्ग बताइए → हल: अन् + न्याय (अन्), सम् + स्कार (सम्)\n" +
                "Q2: 'वैज्ञानिक' व 'मनुष्यत्व' में प्रत्यय → हल: विज्ञान + इक (इक), मनुष्य + त्व (त्व)\n" +
                "Q3: 'चरण कमल बंदौ हरि राई' → हल: रूपक अलंकार (चरण और कमल में अभेद आरोप)\n" +
                "Q4: 'तीन बेर खाती थीं वे तीन बेर खाती हैं।' → हल: यमक अलंकार (समय × फल)\n" +
                "Q5: 'रहिमन पानी राखिये, बिन पानी सब सून।' → हल: श्लेष अलंकार (चमक, सम्मान, जल)\n" +
                "Q6: 'क्षुधा' (तत्सम) → 'भूख' | 'अक्षत' → 'अखत' | 'उष्ट्र' → 'ऊँट' | 'घोटक' → 'घोड़ा'",
            schemesAndRivers = "टिप: 'इक' प्रत्यय जुड़ते ही पहले स्वर की वृद्धि होती है — समाज+इक = सामाजिक, भूगोल+इक = भौगोलिक।"
        ),

        // === English Grammar Solved Practice Sets ===
        StateExamNoteEntity(
            id = "eng_g_9",
            stateName = "Language",
            examBody = "English Grammar",
            title = "9. Solved Practice: 8 Error-Spotting PYQs",
            quickFacts = "Find the Error + Exact Corrected Sentence & Grammar Rule",
            keyPoints = "1. ❌ 'He is senior than me.' → ✅ 'He is senior TO me.' (Latin adjectives take 'to')\n" +
                "2. ❌ 'Neither of the two boys have come.' → ✅ 'Neither… HAS come.' (Neither = singular)\n" +
                "3. ❌ 'Scarcely had I left than it rained.' → ✅ 'Scarcely had I left WHEN it rained.'\n" +
                "4. ❌ 'I am living here since 2020.' → ✅ 'I HAVE BEEN living here since 2020.'\n" +
                "5. ❌ 'She gave me many advices.' → ✅ 'She gave me many pieces of advice.' (uncountable)\n" +
                "6. ❌ 'One must do his duty.' → ✅ 'One must do ONE'S duty.' (pronoun consistency)\n" +
                "7. ❌ 'He returned back yesterday.' → ✅ 'He returned yesterday.' ('back' is redundant)\n" +
                "8. ❌ 'Although he worked hard, but he failed.' → ✅ 'Although…, YET he failed.'",
            schemesAndRivers = "Redundancy Rule: Never pair 'repeat again', 'return back', 'cousin brother', or 'final conclusion' together."
        ),
        StateExamNoteEntity(
            id = "eng_g_10",
            stateName = "Language",
            examBody = "English Grammar",
            title = "10. Solved Practice: Voice & Narration Conversions",
            quickFacts = "Active↔Passive & Direct↔Indirect Step-by-Step Solutions",
            keyPoints = "Voice 1: 'Who broke the vase?' → ✅ 'By whom was the vase broken?'\n" +
                "Voice 2: 'Someone has stolen my watch.' → ✅ 'My watch has been stolen.' (vague agent dropped)\n" +
                "Voice 3: 'The police are investigating the case.' → ✅ 'The case is being investigated by the police.'\n" +
                "Voice 4: 'She knows him.' → ✅ 'He is known TO her.' (NOT 'by her'!)\n" +
                "Narration 1: Ravi said, \"I am busy now.\" → ✅ Ravi said that he was busy then.\n" +
                "Narration 2: Teacher said, \"Honesty is the best policy.\" → ✅ Teacher said that honesty IS… (universal truth!)\n" +
                "Narration 3: She said to me, \"Did you finish the work?\" → ✅ She asked me if I had finished the work.",
            schemesAndRivers = "Check: In indirect questions, NEVER invert verb before subject ('if had I finished' is always WRONG)."
        ),
        StateExamNoteEntity(
            id = "eng_g_11",
            stateName = "Language",
            examBody = "English Grammar",
            title = "11. Solved Practice: Prepositions, Tenses & Tags",
            quickFacts = "Fill-in-the-Blank Exam Drills with Instant Reasoning",
            keyPoints = "1. 'He is addicted ___ gaming.' → ✅ TO (fixed preposition)\n" +
                "2. 'The cat jumped ___ the table.' → ✅ ONTO (motion upward onto surface)\n" +
                "3. 'He died ___ malaria.' → ✅ OF (disease = OF; hunger/overwork = FROM; accident = IN)\n" +
                "4. 'She congratulated me ___ my success.' → ✅ ON (never 'for'!)\n" +
                "5. 'If I ___ rich, I would travel.' → ✅ WERE (Type-2 subjunctive uses 'were' for all subjects)\n" +
                "6. 'Hardly anyone attended, ___?' → ✅ DID THEY? (hardly = negative → positive tag)\n" +
                "7. 'He prevented me ___ going.' → ✅ FROM (prevent/abstain/refrain + FROM + V-ing)\n" +
                "8. 'Divide the sweets ___ the four children.' → ✅ AMONG (more than two = among)",
            schemesAndRivers = "Preposition Fact: 'Made OF' = physical form remains (ring made of gold); 'Made FROM' = transformed (cheese made from milk)."
        )
    )

    fun mathsAndReasoningSolved(): List<MathFormulaEntity> = listOf(
        MathFormulaEntity(
            id = "math_ari_7",
            topic = "Arithmetic",
            title = "Mixture, Alligation & Ratio Rule",
            formula = "Cheaper / Dearer = (D − M) / (M − C)",
            variables = "C = cheaper rate, D = dearer rate, M = mean mixture rate",
            exampleQuestion = "In what ratio must rice at ₹40/kg be mixed with rice at ₹55/kg so the mixture costs ₹46/kg?",
            exampleSteps = "Step 1: Set C = 40, D = 55, M = 46\n" +
                "Step 2: Cheaper qty : Dearer qty = (D − M) : (M − C)\n" +
                "Step 3: = (55 − 46) : (46 − 40) = 9 : 6\n" +
                "Step 4: Simplify → 3 : 2",
            shortcutTip = "Alligation also solves average marks, speed, and simple-interest split problems in seconds!"
        ),
        MathFormulaEntity(
            id = "math_ari_8",
            topic = "Arithmetic",
            title = "Half-Yearly Compound Interest & Doubling",
            formula = "Half-Yearly: Rate = R/2, Time = 2n\nRule of 72: Doubling Time ≈ 72 / R",
            variables = "R = annual % rate, n = years; for quarterly: R/4 and 4n",
            exampleQuestion = "Find the compound interest on ₹10,000 for 1 year at 10% p.a. compounded half-yearly.",
            exampleSteps = "Step 1: Effective rate = 10/2 = 5% per half-year; periods = 1×2 = 2\n" +
                "Step 2: A = 10000 × (1 + 5/100)² = 10000 × (1.05)²\n" +
                "Step 3: = 10000 × 1.1025 = ₹11,025\n" +
                "Step 4: CI = 11,025 − 10,000 = ₹1,025",
            shortcutTip = "Effective annual rate for 5% half-yearly = 5 + 5 + (5×5)/100 = 10.25%."
        ),
        MathFormulaEntity(
            id = "math_alg_3",
            topic = "Algebra",
            title = "Quadratic Roots & Discriminant Nature",
            formula = "ax² + bx + c = 0  |  D = b² − 4ac\nα + β = −b/a   |   α·β = c/a",
            variables = "D > 0 (real & distinct), D = 0 (real & equal), D < 0 (imaginary)",
            exampleQuestion = "If roots of x² − 7x + 12 = 0 are α and β, find α² + β².",
            exampleSteps = "Step 1: Sum α + β = −(−7)/1 = 7 | Product α·β = 12/1 = 12\n" +
                "Step 2: Identity: α² + β² = (α + β)² − 2αβ\n" +
                "Step 3: = 7² − 2(12) = 49 − 24 = 25",
            shortcutTip = "Verify by factoring: (x−3)(x−4)=0 ⇒ 3²+4² = 9+16 = 25."
        ),
        MathFormulaEntity(
            id = "math_geo_3",
            topic = "Geometry",
            title = "Triangle Centres & Area Ratio (Similarity)",
            formula = "Area(Δ1) / Area(Δ2) = (Side₁ / Side₂)²\nCentroid splits Median in 2 : 1",
            variables = "Centroid = medians, Incentre = angle bisectors, Circumcentre = perp. bisectors",
            exampleQuestion = "Two similar triangles have corresponding sides in ratio 3 : 5. If the smaller area is 27 cm², find the larger area.",
            exampleSteps = "Step 1: Area ratio = (3/5)² = 9 / 25\n" +
                "Step 2: 27 / A₂ = 9 / 25\n" +
                "Step 3: A₂ = (27 × 25) / 9 = 3 × 25 = 75 cm²",
            shortcutTip = "For right triangle with legs a, b & hypotenuse c: Inradius r = (a+b−c)/2; Circumradius R = c/2."
        ),
        MathFormulaEntity(
            id = "math_rea_1",
            topic = "Arithmetic",
            title = "Reasoning: Calendar Odd-Days & Direction",
            formula = "Odd days: Ordinary Yr = 1 | Leap Yr = 2\n100 yrs = 5 | 400 yrs = 0 odd days",
            variables = "Direction Pythagoras: Shortest distance = √(Δx² + Δy²)",
            exampleQuestion = "If 1 Jan 2024 (leap year) was Monday, what day was 1 Jan 2025?",
            exampleSteps = "Step 1: 2024 is divisible by 4 → Leap Year (366 days)\n" +
                "Step 2: 366 ÷ 7 = 52 weeks + 2 odd days\n" +
                "Step 3: Monday + 2 days = Wednesday",
            shortcutTip = "Century years (1900, 2100) are NOT leap years unless divisible by 400 (2000, 2400)."
        ),
        MathFormulaEntity(
            id = "math_rea_2",
            topic = "Arithmetic",
            title = "Reasoning: Dice Opposite & Handshake Formula",
            formula = "Standard Dice: Opposite faces sum to 7\nHandshakes = n(n − 1) / 2",
            variables = "n = total number of people; Gifts exchanged = n(n − 1)",
            exampleQuestion = "12 delegates shake hands with every other delegate exactly once. How many total handshakes occur?",
            exampleSteps = "Step 1: Order doesn't matter (A-B = B-A) → use n(n−1)/2\n" +
                "Step 2: = 12 × (12 − 1) / 2 = (12 × 11) / 2\n" +
                "Step 3: = 66 handshakes",
            shortcutTip = "For two views of a dice sharing ONE common face, rotate clockwise from that face to pair all opposites!"
        )
    )

    fun scienceSolvedExamples(): List<ScienceNoteEntity> = listOf(
        ScienceNoteEntity(
            id = "sci_phy_7",
            branch = "Physics",
            topic = "Optics Numericals",
            title = "Mirror, Lens Formula & Power (With Solution)",
            summary = "Sign-convention numericals frequently asked in RRB ALP, Group-D, NDA, and SSC Science.",
            keyFacts = "Mirror: 1/f = 1/v + 1/u | Lens: 1/f = 1/v − 1/u | Lens Power: P = 1 / f(m) [Unit: Dioptre, D]\n" +
                "Solved Ex 1: Find the power of a concave lens of focal length 25 cm.\n" +
                "  Sol: Concave f = −25 cm = −0.25 m → P = 1 / (−0.25) = −4 D\n" +
                "Solved Ex 2: Object 20 cm in front of a convex mirror (f = +20 cm). Find image position v.\n" +
                "  Sol: 1/v = 1/f − 1/u = 1/20 − 1/(−20) = 2/20 = 1/10 → v = +10 cm (virtual, erect, behind mirror)",
            memoryTip = "Convex lens/mirror always has +f (Positive Power); Concave always has −f (Negative Power)."
        ),
        ScienceNoteEntity(
            id = "sci_phy_8",
            branch = "Physics",
            topic = "Motion & Energy",
            title = "Equations of Motion & KE/PE Numericals",
            summary = "Step-by-step physics mechanics problems for Railways, Defence, and State Technical exams.",
            keyFacts = "3 Equations: v = u + at  |  s = ut + ½at²  |  v² = u² + 2as\n" +
                "Energy: Kinetic KE = ½mv²  |  Potential PE = mgh  |  Momentum p = mv (KE = p²/2m)\n" +
                "Solved Ex 1: A 2 kg ball moves at 5 m/s. Find its Kinetic Energy.\n" +
                "  Sol: KE = ½ × 2 × 5² = 25 Joules (doubling velocity makes KE 4×!)\n" +
                "Solved Ex 2: A car starts from rest (u=0) with a = 4 m/s² for 5 s. Distance covered?\n" +
                "  Sol: s = 0 + ½ × 4 × 5² = 2 × 25 = 50 m",
            memoryTip = "If momentum increases by 100% (doubles), Kinetic Energy increases by 300% (becomes 4×)!"
        ),
        ScienceNoteEntity(
            id = "sci_che_7",
            branch = "Chemistry",
            topic = "Stoichiometry & Mole",
            title = "Mole Concept, Molar Mass & Balancing (Solved)",
            summary = "Avogadro's constant, molar volume at STP, and quick atomic-mass calculations.",
            keyFacts = "1 Mole = 6.022 × 10²³ particles (Avogadro Nₐ) = Molar mass (g) = 22.4 L gas at STP\n" +
                "Molar Mass Ex: H₂SO₄ = 2(1) + 32 + 4(16) = 98 g/mol | CaCO₃ = 40 + 12 + 48 = 100 g/mol\n" +
                "Solved Ex 1: How many moles are in 45 g of Water (H₂O, molar mass = 18 g/mol)?\n" +
                "  Sol: n = Given mass / Molar mass = 45 / 18 = 2.5 moles\n" +
                "Solved Ex 2: Balance N₂ + H₂ → NH₃ → N₂ + 3H₂ → 2NH₃ (Haber Process; Law of Conservation of Mass)",
            memoryTip = "Mass number A = Protons + Neutrons; Number of Neutrons = A − Z (e.g., ²³Na has 23−11 = 12 neutrons)."
        ),
        ScienceNoteEntity(
            id = "sci_bio_7",
            branch = "Biology",
            topic = "Genetics & Inheritance",
            title = "Blood Group Genetics & Punnett Square (Solved)",
            summary = "Easy inheritance rules and phenotypic ratios tested in UPSC Prelims, SSC & State PSC.",
            keyFacts = "Mendel's Monohybrid Cross (Tt × Tt): Phenotype = 3 Tall : 1 Dwarf | Genotype = 1 TT : 2 Tt : 1 tt\n" +
                "Mendel's Dihybrid Cross (RrYy × RrYy): Phenotypic Ratio = 9 : 3 : 3 : 1\n" +
                "Solved Ex (Blood Group): Father = AB (IᴬIᴮ), Mother = O (ii). Possible children's blood groups?\n" +
                "  Sol: Gametes (Iᴬ, Iᴮ) × (i, i) → 50% Iᴬi (Group A) and 50% Iᴮi (Group B) — NEVER AB or O!\n" +
                "Sex Determination: Male = XY, Female = XX → Father's chromosome decides baby's biological sex (50/50)",
            memoryTip = "Vitamin K, Calcium (Ca²⁺), Platelets, and Fibrinogen all work together to form a blood clot."
        )
    )
}
