package com.example.data.local

/**
 * Comprehensive bilingual (EN + HI) Short Tricks, Mnemonics & Shortcuts library
 * covering every major exam topic in DailyPulse. Stored in `study_library_items` with
 * hubType = "TRICK" so it supports instant SQLite search, topic filtering, and bookmarking.
 */
object ShortTricksSeed {

    val categories: List<String> = listOf(
        "All", "Polity", "History", "Geography", "Economy", "Physics", "Chemistry",
        "Biology", "Maths", "Reasoning", "Computer & CS", "English Grammar",
        "Hindi Grammar", "Rajasthan GK", "Static GK", "Environment",
        "Current Affairs", "Sports & Awards", "Defence", "Pedagogy", "State Special"
    )

    fun items(): List<StudyLibraryEntity> {
        var seq = 1
        fun t(
            category: String,
            trickType: String,
            exams: String,
            subtopic: String,
            titleEn: String,
            titleHi: String,
            bodyEn: String,
            bodyHi: String,
            acronymOrFormula: String
        ): StudyLibraryEntity {
            val id = "trick_${seq++}"
            return StudyLibraryEntity(
                id = id,
                hubType = "TRICK",
                boardOrUniv = category,
                levelOrClass = trickType,
                streamOrBranch = exams,
                subject = subtopic,
                titleEn = titleEn,
                titleHi = titleHi,
                bodyEn = bodyEn,
                bodyHi = bodyHi,
                metaTag = acronymOrFormula
            )
        }

        return listOf(
            // ───────── POLITY (5) ─────────
            t(
                "Polity", "Mnemonic", "UPSC,SSC,State PSC", "12 Schedules",
                "Remember All 12 Schedules Instantly",
                "सभी 12 अनुसूचियाँ सेकंडों में याद करें",
                "T-E-A-R-S  O-F  O-L-D  P-M:\nT: Territories · E: Emoluments · A: Affirmations · R: Rajya Sabha seats · S: Scheduled areas\nO: Other tribal areas (Assam/Meghalaya/Tripura/Mizoram) · F: Federal lists (7th)\nO: Official languages (22) · L: Land reforms (9th) · D: Defection (10th)\nP: Panchayats (11th) · M: Municipalities (12th)",
                "T-E-A-R-S  O-F  O-L-D  P-M:\nT: राज्य/UT क्षेत्र · E: वेतन-भत्ते · A: शपथ · R: राज्यसभा सीटें · S: अनुसूचित क्षेत्र\nO: अन्य जनजातीय क्षेत्र (AMTM) · F: संघ/राज्य/समवर्ती सूची (7वीं)\nO: 22 राजभाषाएँ (8वीं) · L: भूमि सुधार (9वीं) · D: दल-बदल (10वीं)\nP: पंचायती राज (11वीं) · M: नगरपालिका (12वीं)",
                "TEARS OF OLD PM"
            ),
            t(
                "Polity", "Mnemonic", "UPSC,SSC,State PSC", "Fundamental Rights",
                "6 Fundamental Rights Order (Art 12–35)",
                "6 मौलिक अधिकार क्रम (अनुच्छेद 12–35)",
                "Code: E-F-E-R-C-C\n14–18 Equality · 19–22 Freedom · 23–24 Exploitation (against) · 25–28 Religion · 29–30 Cultural & Educational · 32 Constitutional Remedies (Heart & Soul — Ambedkar).\nNote: Art 31 (Property) was moved to 300A by 44th Amendment (1978).",
                "कोड: स-स्व-श-ध-सं-सं\n14–18 समानता · 19–22 स्वतंत्रता · 23–24 शोषण के विरुद्ध · 25–28 धार्मिक स्वतंत्रता · 29–30 संस्कृति व शिक्षा · 32 संवैधानिक उपचार (आत्मा — डॉ. आंबेडकर)।\nनोट: अनुच्छेद 31 (संपत्ति) 44वें संशोधन से 300A में गया।",
                "E-F-E-R-C-C (14-19-23-25-29-32)"
            ),
            t(
                "Polity", "Formula Shortcut", "UPSC,SSC,Railways", "Emergency & Writs",
                "Emergency +4 Rule & 5 Writs",
                "आपातकाल +4 नियम व 5 रिट ट्रिक",
                "Emergency Articles: 352 (National) → +4 → 356 (President's Rule) → +4 → 360 (Financial).\n5 Writs (Art 32 / 226): H-M-P-C-Q\nHabeas Corpus (Body) · Mandamus (Command) · Prohibition (Stop lower court) · Certiorari (Quash order) · Quo-Warranto (By what authority?).",
                "आपातकाल अनुच्छेद: 352 (राष्ट्रीय) → +4 → 356 (राष्ट्रपति शासन) → +4 → 360 (वित्तीय)।\n5 रिट (अनु. 32 / 226): H-M-P-C-Q\nबंदी प्रत्यक्षीकरण · परमादेश · प्रतिषेध (रोक) · उत्प्रेषण (रद्द/ऊपर भेजो) · अधिकार पृच्छा।",
                "352 +4 = 356 +4 = 360 | H-M-P-C-Q"
            ),
            t(
                "Polity", "Rule", "UPSC,SSC,State PSC", "Key Amendments",
                "High-Yield Amendment Decoder",
                "प्रमुख संविधान संशोधन त्वरित ट्रिक",
                "42nd (1976) = Mini Constitution (Socialist, Secular, Integrity + Fundamental Duties).\n44th (1978) = Undid 42nd excesses + Property→300A.\n61st (1989) = Voting 21→18.\n73rd/74th (1992) = Panchayat / Urban bodies.\n86th (2002) = Art 21A Right to Education.\n101st = GST · 106th = Women's Reservation.",
                "42वाँ (1976) = लघु संविधान (समाजवादी, पंथनिरपेक्ष, अखंडता + मूल कर्तव्य)।\n44वाँ (1978) = संपत्ति अधिकार→300A।\n61वाँ (1989) = मतदान आयु 21→18।\n73वाँ/74वाँ = पंचायत / नगर निकाय।\n86वाँ = अनु. 21A शिक्षा अधिकार।\n101वाँ = GST · 106वाँ = नारी शक्ति वंदन।",
                "42·44·61·73·86·101·106"
            ),
            t(
                "Polity", "Mnemonic", "UPSC,SSC,State PSC", "6 States with Vidhan Parishad",
                "States Having Legislative Council",
                "विधान परिषद वाले 6 राज्य",
                "Code: K-U-M-B-A-T → Karnataka, UP, Maharashtra, Bihar, Andhra Pradesh, Telangana.\nTip: Only Article 169 lets Parliament create or abolish a Legislative Council.",
                "ट्रिक: K-U-M-B-A-T (कुम्बैट) → कर्नाटक, उत्तर प्रदेश, महाराष्ट्र, बिहार, आंध्र प्रदेश, तेलंगाना।\nनोट: अनुच्छेद 169 द्वारा संसद विधान परिषद बना/हटा सकती है।",
                "KUMBAT (6 States)"
            ),

            // ───────── HISTORY (5) ─────────
            t(
                "History", "Mnemonic", "UPSC,SSC,Railways", "Mughal Emperors",
                "Mughal Dynasty Order (1526–1707)",
                "मुग़ल बादशाहों का क्रम (1526–1707)",
                "B-H-A-J-S-A:\nBabur (1526) → Humayun → Akbar → Jahangir → Shah Jahan → Aurangzeb (died 1707).",
                "B-H-A-J-S-A (भाजसा):\nबाबर → हुमायूँ → अकबर → जहाँगीर → शाहजहाँ → औरंगज़ेब (1707)।",
                "BHAJSA"
            ),
            t(
                "History", "Mnemonic", "SSC,Railways,State PSC", "Delhi Sultanate",
                "5 Dynasties of Delhi Sultanate (1206–1526)",
                "दिल्ली सल्तनत के 5 वंश",
                "\"Gulab Khile To Saans Lo\":\nSlave (Ghulam) → Khilji → Tughlaq → Sayyid → Lodi.\nLongest rule: Tughlaq (94 yrs). Shortest: Khilji (30 yrs).",
                "\"गुलाब खिले तो साँस लो\":\nगुलाम → खिलजी → तुगलक → सैय्यद → लोदी।\nसबसे लंबा: तुगलक (94 वर्ष)। सबसे छोटा: खिलजी (30 वर्ष)।",
                "G-K-T-S-L"
            ),
            t(
                "History", "Mnemonic", "UPSC,SSC,State PSC", "Buddhist Councils",
                "4 Buddhist Councils Venues & Kings",
                "4 बौद्ध संगीतियाँ: स्थान व शासक",
                "Venue: R-V-P-K → Rajgir, Vaishali, Pataliputra, Kundalvan (Kashmir).\nPatron King: A-K-A-K → Ajatashatru, Kalashoka, Ashoka, Kanishka.",
                "स्थान: र-व-पा-कु → राजगृह, वैशाली, पाटलिपुत्र, कुंडलवन (कश्मीर)।\nशासक: अ-का-अ-क → अजातशत्रु, कालाशोक, अशोक, कनिष्क।",
                "RVPK | AKAK"
            ),
            t(
                "History", "Mnemonic", "UPSC,SSC,Railways", "Gandhian Movements",
                "Gandhi Timeline in Order",
                "गांधी आंदोलन कालक्रम",
                "\"Champ Kheda Ahmad, Non-Salt Quit\":\n1917 Champaran · 1918 Kheda & Ahmedabad Mill · 1920 Non-Cooperation · 1930 Civil Disobedience (Dandi) · 1942 Quit India.",
                "\"चम्प खेड़ा अहमद, असहयोग सविनय भारत छोड़ो\":\n1917 चम्पारण · 1918 खेड़ा व अहमदाबाद · 1920 असहयोग · 1930 सविनय अवज्ञा (दांडी) · 1942 भारत छोड़ो।",
                "1917→18→20→30→42"
            ),
            t(
                "History", "Mnemonic", "SSC,UPSC,State PSC", "Indus Valley Sites",
                "Harappan Sites & Rivers",
                "हड़प्पा स्थल व नदियाँ ट्रिक",
                "\"LoBh MoSi HaRa KaGha\":\nLothal–Bhogava · Mohenjodaro–Indus (Sindhu) · Harappa–Ravi · Kalibangan–Ghaggar.",
                "\"लोभ मोसी हरा कंघा\":\nलोथल–भोगवा · मोहनजोदड़ो–सिंधु · हड़प्पा–रावी · कालीबंगा–घग्घर।",
                "LoBh · MoSi · HaRa · KaGha"
            ),

            // ───────── GEOGRAPHY (5) ─────────
            t(
                "Geography", "Mnemonic", "SSC,UPSC,Railways", "Tropic of Cancer",
                "8 Indian States on Tropic of Cancer",
                "कर्क रेखा से गुजरने वाले 8 राज्य",
                "\"Garam Chaai Peene Mitra Jaa Raha\":\nGujarat, Rajasthan, MP, Chhattisgarh, Jharkhand, West Bengal, Tripura, Mizoram.",
                "\"मित्र पर गमछा झार\":\nमिज़ोरम, त्रिपुरा, पश्चिम बंगाल, राजस्थान, गुजरात, मध्य प्रदेश, छत्तीसगढ़, झारखंड।",
                "मित्र पर गमछा झार (8 States)"
            ),
            t(
                "Geography", "Mnemonic", "UPSC,SSC,Defence", "Atmosphere Layers",
                "5 Layers from Earth to Space",
                "वायुमंडल की 5 परतें (नीचे से ऊपर)",
                "\"Trust Me In The Exam\" / T-S-M-T-E:\nTroposphere (Weather) → Stratosphere (Ozone, Jets) → Mesosphere (Meteors burn) → Thermosphere (Ionosphere, Radio) → Exosphere.",
                "T-S-M-T-E:\nक्षोभमंडल (मौसम) → समतापमंडल (ओज़ोन, विमान) → मध्यमंडल (उल्का) → तापमंडल/आयनमंडल (रेडियो) → बहिर्मंडल।",
                "T-S-M-T-E"
            ),
            t(
                "Geography", "Mnemonic", "UPSC,SSC,State PSC", "Ganga Tributaries",
                "Left vs Right Bank Tributaries of Ganga",
                "गंगा की बाएँ व दाएँ तट की सहायक नदियाँ",
                "Left Bank: \"RaGa GoGha Ma\" → Ramganga, Gomti, Ghaghara, Gandak, Kosi, Mahananda.\nRight Bank: \"YaSo\" → Yamuna, Son (+ Damodar via Hooghly).",
                "बायाँ तट: रामगंगा, गोमती, घाघरा, गंडक, कोसी, महानंदा।\nदायाँ तट: \"यसो\" → यमुना, सोन (तथा दामोदर)।",
                "Left: RaGaGoGhaKMa | Right: YaSo"
            ),
            t(
                "Geography", "Mnemonic", "SSC,Railways,UPSC", "Neighbouring Borders",
                "India Land Borders Descending Length",
                "भारत की स्थलीय सीमा (घटता क्रम)",
                "\"BaChPaN Me MBA\":\nBangladesh (4096 km) > China (3488) > Pakistan (3323) > Nepal (1751) > Myanmar (1643) > Bhutan (699) > Afghanistan (106).",
                "\"बचपन में MBA\":\nबांग्लादेश > चीन > पाकिस्तान > नेपाल > म्यांमार > भूटान > अफ़ग़ानिस्तान।",
                "बचपन में MBA"
            ),
            t(
                "Geography", "Visual Hack", "UPSC,SSC,State PSC", "West vs East Flowing Rivers",
                "Delta vs Estuary Rivers Shortcut",
                "पश्चिम बनाम पूर्व बहने वाली नदियाँ",
                "\"N-M-T-S\" West-flowing (Arabian Sea, Estuary): Narmada, Mahi, Tapi, Sabarmati (Mahi cuts Tropic of Cancer twice!). All major Peninsular east rivers (Mahanadi, Godavari, Krishna, Kaveri) form Deltas in Bay of Bengal.",
                "\"समानता\": साबरमती, माही, नर्मदा, तापी — पश्चिम की ओर (अरब सागर, एश्चुअरी)। माही कर्क रेखा को दो बार काटती है! पूर्व की नदियाँ (महानदी, गोदावरी, कृष्णा, कावेरी) डेल्टा बनाती हैं।",
                "समानता = West (Estuary)"
            ),

            // ───────── ECONOMY (4) ─────────
            t(
                "Economy", "Mnemonic", "SSC,Banking,UPSC", "Direct vs Indirect Taxes",
                "Separate Direct & Indirect Taxes",
                "प्रत्यक्ष बनाम अप्रत्यक्ष कर ट्रिक",
                "Direct (\"WePro CoIn\"): Wealth, Property, Corporate, Income.\nIndirect (\"ExCuSe Me\"): Excise, Customs, Service, GST (replaced VAT/Service/Excise).",
                "प्रत्यक्ष (WePro CoIn): संपत्ति, निगम, आय कर।\nअप्रत्यक्ष (ExCuSe Me): उत्पाद, सीमा शुल्क, सेवा कर, GST।",
                "WePro CoIn vs ExCuSe"
            ),
            t(
                "Economy", "Rule", "Banking,UPSC,SSC", "RBI Monetary Tools",
                "Repo ↑ vs Inflation ↓ Seesaw Rule",
                "RBI रेपो रेट व महंगाई सी-सॉ नियम",
                "Inflation HIGH → RBI increases Repo/CRR/SLR → Loans costlier → Money supply falls → Inflation cools.\nRecession/Slowdown → RBI cuts Repo → Cheaper credit → Growth boosts.\nNote: Reverse Repo < Repo < MSF/Bank Rate.",
                "महंगाई अधिक → RBI रेपो/CRR/SLR बढ़ाता है → कर्ज़ महंगा → नकदी कम → महंगाई घटेगी।\nक्रम: Reverse Repo < Repo < MSF / Bank Rate।",
                "Repo↑ ⇒ Liquidity↓ ⇒ CPI↓"
            ),
            t(
                "Economy", "Formula Shortcut", "UPSC,Banking,SSC", "GDP → GNP → NNP",
                "3-Letter National Income Bridge",
                "GDP से GNP व NNP सूत्र ट्रिक",
                "G → N (Gross to Net): Subtract Depreciation.\nD → N (Domestic to National): Add NFIA (Net Factor Income from Abroad).\nM → F (Market Price to Factor Cost): Subtract Net Indirect Taxes (Taxes − Subsidies).",
                "G → N: मूल्यह्रास (Depreciation) घटाएँ।\nD → N: विदेश से शुद्ध आय (NFIA) जोड़ें।\nMP → FC: अप्रत्यक्ष कर घटाएँ, सब्सिडी जोड़ें।",
                "-Dep | +NFIA | -NIT"
            ),
            t(
                "Economy", "Mnemonic", "SSC,UPSC,State PSC", "Five-Year Plans",
                "Core Focus of First 5 Plans",
                "प्रथम 5 पंचवर्षीय योजनाओं का लक्ष्य",
                "\"A-I-S-S-P\":\n1st (1951): Agriculture (Harrod-Domar) · 2nd (1956): Heavy Industry (Mahalanobis) · 3rd: Self-Reliance (Gadgil) · 4th: Stability & Growth · 5th: Poverty Removal (Garibi Hatao).",
                "\"कृ-उ-आ-स्थि-ग\":\n1ली: कृषि (हैरोड-डोमर) · 2री: उद्योग (महालनोबिस) · 3री: आत्मनिर्भरता · 4थी: स्थिरता के साथ विकास · 5वीं: गरीबी हटाओ।",
                "A-I-S-S-P"
            ),

            // ───────── PHYSICS (4) ─────────
            t(
                "Physics", "Mnemonic", "SSC,Railways,Defence", "EM Spectrum",
                "Electromagnetic Waves by Energy",
                "विद्युत चुंबकीय तरंगों का क्रम",
                "\"Raging Martians Invaded Venus Using X-ray Guns\":\nRadio → Micro → Infrared → Visible → UV → X-ray → Gamma.\nLeft→Right: Wavelength DECREASES, Frequency & Energy INCREASE.",
                "R-M-I-V-U-X-G:\nरेडियो → माइक्रो → अवरक्त → दृश्य → पराबैंगनी → X-रे → गामा।\nबाएँ से दाएँ: तरंगदैर्घ्य घटती है, आवृत्ति व ऊर्जा बढ़ती है।",
                "RMI-V-UXG"
            ),
            t(
                "Physics", "Mnemonic", "SSC,Railways,Defence", "Scalar vs Vector",
                "Identify Vector Quantities Fast",
                "सदिश (Vector) राशियाँ पहचानें",
                "Vector Hint: Usually contain \"V/A/D/F/M/W\" with direction — Velocity, Acceleration, Displacement, Force, Momentum, Weight, Torque, Electric Field.\nScalar Exceptions: Speed, Distance, Work, Energy, Power, Time, Mass, Temp, Current (I).",
                "\"विद्युत बल व त्वरण — वेग-संवेग-विस्थापन सदिश हैं।\" (जिनमें 'व' या 'ब' अक्सर दिखे + भार)।\nअपवाद (अदिश): विद्युत धारा, द्रव्यमान, दाब, कार्य, ऊर्जा, शक्ति, समय, तापमान।",
                "V-A-D-F-M-W = Vector"
            ),
            t(
                "Physics", "Visual Hack", "Railways,SSC,Defence", "Mirrors & Lenses",
                "Concave vs Convex Exam Map",
                "अवतल व उत्तल दर्पण/लेंस उपयोग",
                "Concave Mirror = Converging (Shaving, Dentist, Headlights, Solar cooker).\nConvex Mirror = Diverging, wide view (Car Rear-view mirror — ALWAYS virtual & smaller).\nHypermetropia (Far) = Convex lens; Myopia (Near) = Concave lens (\"MaCN = Myopia-Concave\").",
                "अवतल दर्पण: शेविंग, डेंटिस्ट, हेडलाइट।\nउत्तल दर्पण: वाहन का साइड मिरर (सीधा व छोटा)।\nनिकट दृष्टि (Myopia) = अवतल लेंस · दूर दृष्टि = उत्तल लेंस।",
                "Myopia = Concave (MaC)"
            ),
            t(
                "Physics", "Formula Shortcut", "SSC,Railways,Defence", "Ohm's Law & Power",
                "V-I-R Triangle & Unit Conversion",
                "ओम नियम त्रिभुज व इकाई ट्रिक",
                "Cover what you want in V / (I × R):\nV = I×R | I = V/R | R = V/I.\nPower: P = V×I = I²R = V²/R.\n1 kWh (1 Unit) = 3.6 × 10⁶ J. 1 HP = 746 W.",
                "त्रिभुज V / (I × R): जो निकालना हो उसे ढक दें।\nशक्ति: P = VI = I²R = V²/R।\n1 यूनिट (kWh) = 3.6 × 10⁶ J · 1 HP = 746 W।",
                "V = IR | 1 kWh = 3.6×10⁶ J"
            ),

            // ───────── CHEMISTRY (4) ─────────
            t(
                "Chemistry", "Mnemonic", "SSC,Railways,UPSC", "Reactivity Series",
                "Metal Reactivity Series Top→Bottom",
                "धातु सक्रियता श्रेणी ट्रिक",
                "\"Please Stop Calling Me A Careless Zebra Instead Try Learning How Copper Saves Gold\":\nK > Na > Ca > Mg > Al > Zn > Fe > Pb > [H] > Cu > Ag > Au > Pt.",
                "\"केदार नाथ का माली आलू ज़रा फीके पकाता है, कौन है आगे आओ\":\nK > Na > Ca > Mg > Al > Zn > Fe > Pb > H > Cu > Ag > Au।",
                "K>Na>Ca>Mg>Al>Zn>Fe>H>Cu>Ag>Au"
            ),
            t(
                "Chemistry", "Mnemonic", "SSC,Railways,State PSC", "Important Alloys",
                "Brass, Bronze, Solder & German Silver",
                "मिश्रधातु: पीतल, कांसा, सोल्डर ट्रिक",
                "• Brass (पीतल) = Cu + Zn (\"PitaJi\" → पीतल = ताँबा + जिंक)\n• Bronze (कांसा) = Cu + Sn (\"KaTaTi\" → कांसा = ताँबा + टिन)\n• Solder = Pb + Sn\n• German Silver = Cu + Zn + Ni (ZERO silver!).",
                "• पीतल = ताँबा + जिंक (\"पिताजी\")\n• कांसा = ताँबा + टिन\n• सोल्डर/टांका = सीसा + टिन (Pb+Sn)\n• जर्मन सिल्वर = Cu + Zn + Ni (चाँदी 0%!)।",
                "पिताजी = पीतल (Cu+Zn)"
            ),
            t(
                "Chemistry", "Visual Hack", "SSC,Railways,Defence", "Daily Life pH Values",
                "Key pH Values Ladder",
                "प्रमुख पदार्थों के pH मान",
                "Lemon ~2.2 · Vinegar ~2.5–3 · Coffee ~5 · Milk ~6.5 · Pure Water = 7.0 · Blood = 7.4 (slightly alkaline!) · Sea Water ~8.2 · Baking Soda ~8.5 · NaOH = 14.",
                "नींबू 2.2 · सिरका 2.8 · दूध 6.5 · शुद्ध जल 7.0 · रक्त 7.4 · समुद्री जल 8.2 · बेकिंग सोडा 8.5 · NaOH 14।",
                "Blood 7.4 | Water 7 | Lemon 2.2"
            ),
            t(
                "Chemistry", "Rule", "SSC,Railways,UPSC", "Common Chemical Names",
                "Baking vs Washing Soda vs POP",
                "बेकिंग, धावन सोडा व POP पहचान",
                "• Baking Soda (Bicarbonate = B for Baking): NaHCO₃\n• Washing Soda (10 H₂O washes!): Na₂CO₃·10H₂O\n• Bleaching Powder: CaOCl₂\n• Plaster of Paris (half water!): CaSO₄·½H₂O\n• Gypsum (2 waters): CaSO₄·2H₂O.",
                "• बेकिंग सोडा: NaHCO₃ (B से Baking/Bicarbonate)\n• धावन सोडा: Na₂CO₃·10H₂O (धोने को 10 जल)\n• ब्लीचिंग पाउडर: CaOCl₂\n• POP: CaSO₄·½H₂O · जिप्सम: CaSO₄·2H₂O।",
                "Baking = H | Washing = 10H₂O"
            ),

            // ───────── BIOLOGY (4) ─────────
            t(
                "Biology", "Mnemonic", "SSC,Railways,UPSC", "Vitamins & Deficiencies",
                "Vitamins A–K Chemical Names & Diseases",
                "विटामिन A–K के नाम व रोग ट्रिक",
                "Chemical Names (\"RaTh Ek Toffee\"): A=Retinol (Night blindness) · B=Thiamine (Beriberi) · C=Ascorbic (Scurvy) · D=Calciferol (Rickets) · E=Tocopherol (Sterility) · K=Phylloquinone (Clotting).\nFat-Soluble: K-E-D-A (\"KEDA\"). Water-Soluble: B & C.",
                "रासायनिक नाम (\"रथ एक टॉफी\"): A-रेटिनॉल (रतौंधी) · B-थायमिन (बेरीबेरी) · C-एस्कॉर्बिक (स्कर्वी) · D-कैल्सिफेरॉल (रिकेट्स) · E-टोकोफेरॉल · K-फिलोक्विनोन (रक्त थक्का)।\nवसा में घुलनशील: KEDA | जल में: B, C।",
                "रथ एक टॉफी | Fat: KEDA"
            ),
            t(
                "Biology", "Mnemonic", "SSC,Railways,State PSC", "Protozoa & Viral Diseases",
                "Diseases by Pathogen Shortcut",
                "जीवाणु, विषाणु व प्रोटोजोआ रोग",
                "Protozoa (\"Papa Kaam Pe Sote Hain\"): Pyorrhea, Kala-azar, Malaria, Pechis (Dysentery), Sleeping sickness.\nFungal (\"Ganja Damaad Khaye Fruit\"): Baldness, Asthma, Ringworm, Scabies, Athlete's foot.",
                "प्रोटोजोआ (\"पापा काम पे सोते हैं\"): पायरिया, कालाजार, मलेरिया, पेचिश, निद्रा रोग।\nकवक (\"गंजा दामाद खाए फ्रूट\"): गंजापन, दमा, दाद, खाज, एथलीट फुट।",
                "पापा काम पे सोते हैं"
            ),
            t(
                "Biology", "Mnemonic", "SSC,Railways,UPSC", "Cell Division",
                "Mitosis Phases in Exact Order",
                "समसूत्री विभाजन (Mitosis) क्रम",
                "P-M-A-T: Prophase (Prepare/condense) → Metaphase (Middle line!) → Anaphase (Apart pull) → Telophase (Two new nuclei).\nRemember: M = Middle, A = Apart!",
                "P-M-A-T:\nप्रोफ़ेज़ → मेटाफ़ेज़ (Middle/मध्य रेखा) → एनाफ़ेज़ (Apart/ध्रुवों की ओर) → टेलोफ़ेज़ (Two/दो केंद्रक)।",
                "PMAT (Middle → Apart)"
            ),
            t(
                "Biology", "Visual Hack", "SSC,Railways,State PSC", "Blood Groups",
                "Universal Donor vs Recipient",
                "सर्वदाता व सर्वग्राही रक्त समूह",
                "O− = Universal DONOR (no A/B/Rh antigens to trigger attack).\nAB+ = Universal RECIPIENT (has all antigens, ZERO antibodies).\nTip: O = 'O'pen to Give | AB = Accepts Both.",
                "O− = सर्वदाता (कोई एंटीजन नहीं)।\nAB+ = सर्वग्राही (कोई एंटीबॉडी नहीं)।\nट्रिक: O = सबको दे, AB = सबसे ले।",
                "Donor: O− | Receiver: AB+"
            ),

            // ───────── MATHS (6) ─────────
            t(
                "Maths", "Formula Shortcut", "SSC,Banking,Railways", "Successive Percentage",
                "Net % Change in 3 Seconds",
                "क्रमागत प्रतिशत बदलाव 3 सेकंड में",
                "Net % = a + b + (a×b)/100.\n• +20% then −20% → always −(x²/100) = −4% loss!\n• 20% discount + 10% discount → 20+10−2 = 28% single discount (NOT 30%!).",
                "कुल % = a + b + (a×b)/100।\n• +x% फिर −x% → हमेशा −(x²/100)% हानि!\n• 20% और 10% छूट → 20+10−2 = 28% (30% नहीं!)।",
                "a + b + ab/100"
            ),
            t(
                "Maths", "Formula Shortcut", "SSC,Banking,Railways", "Fast Squaring",
                "Square Any Number Ending in 5 / Near 100",
                "5 पर समाप्त व 100 के पास संख्याओं का वर्ग",
                "• Ending in 5: n5² = n×(n+1) followed by 25.\nEx: 65² = (6×7)|25 = 4225.\n• Near 100: (100+d)² = (100+2d)|d².\nEx: 104² = 108|16 = 10816; 97² = 94|09 = 9409.",
                "• अंत में 5: n×(n+1) के बाद 25 लिखें। जैसे 65² = 4225।\n• 100 के पास: (100+d)² = (100+2d)|d²। जैसे 97² = 9409, 104² = 10816।",
                "n(n+1)|25  •  (100+2d)|d²"
            ),
            t(
                "Maths", "Formula Shortcut", "SSC,Banking,Railways", "CI − SI Difference",
                "2-Year & 3-Year CI−SI Instant Diff",
                "2 वर्ष व 3 वर्ष CI−SI अंतर ट्रिक",
                "• 2 Years: D₂ = P × (R/100)²\n• 3 Years: D₃ = P × (R/100)² × (3 + R/100)\nEx: P=10000, R=10%, 2yr → D₂ = 10000×0.01 = ₹100.",
                "• 2 वर्ष: अंतर = P × (R/100)²\n• 3 वर्ष: अंतर = P × (R/100)² × (3 + R/100)\nजैसे P=10000, R=10%, 2 वर्ष → ₹100।",
                "D₂ = P(R/100)²"
            ),
            t(
                "Maths", "Formula Shortcut", "SSC,Railways,State PSC", "Time & Work LCM",
                "Fraction-Free LCM Efficiency Hack",
                "समय व कार्य LCM दक्षता ट्रिक",
                "Never use 1/A + 1/B! Take Total Work = LCM(A, B).\nEx: A=12d, B=18d → LCM=36 units. Speed: A=3/d, B=2/d → Together = 36 / (3+2) = 7.2 days.",
                "1/A+1/B छोड़ें! कुल कार्य = LCM(A, B)।\nजैसे A=12, B=18 → LCM=36। क्षमता A=3, B=2 → साथ में = 36/5 = 7.2 दिन।",
                "Days = LCM / (E_A + E_B)"
            ),
            t(
                "Maths", "Formula Shortcut", "SSC,Railways,Banking", "Profit & Loss",
                "CP–MP Ratio & Dishonest Seller",
                "CP–MP अनुपात व बेईमान दुकानदार ट्रिक",
                "• CP / MP = (100 − Discount%) / (100 + Profit%).\n• Dishonest dealer using w gm instead of 1000 gm: Gain% = [(1000−w)/w] × 100.\nEx: 800 gm → (200/800)×100 = 25%!",
                "• CP / MP = (100 − छूट%) / (100 + लाभ%)।\n• कम तौल (1000 की जगह w ग्राम): लाभ% = [(1000−w)/w] × 100। 800 ग्राम पर 25% लाभ!",
                "CP:MP = (100-D):(100+P)"
            ),
            t(
                "Maths", "Formula Shortcut", "SSC,Railways,Defence", "Trigonometry Table",
                "Palm/Root Finger Trick for sin & cos",
                "त्रिकोणमिति मान: √n / 2 उंगली ट्रिक",
                "For 0°, 30°, 45°, 60°, 90°:\nsin θ = √(0, 1, 2, 3, 4) / 2\ncos θ = √(4, 3, 2, 1, 0) / 2 (reverse!)\ntan θ = sin θ / cos θ.",
                "0°, 30°, 45°, 60°, 90° हेतु:\nsin θ = √(0, 1, 2, 3, 4) / 2\ncos θ = √(4, 3, 2, 1, 0) / 2 (उल्टा!)\ntan θ = sin / cos।",
                "sin = √(0,1,2,3,4) / 2"
            ),

            // ───────── REASONING (5) ─────────
            t(
                "Reasoning", "Formula Shortcut", "SSC,Railways,State PSC", "Clock Angle",
                "Angle Between Clock Hands Instantly",
                "घड़ी की सुइयों के बीच का कोण",
                "Angle θ = |30H − 5.5M| (or |30H − 11M/2|). If >180°, subtract from 360°.\nEx: 3:20 → |90 − 110| = 20°.",
                "कोण θ = |30H − 11M/2|। यदि 180° से बड़ा आए तो 360° में से घटा दें।\nजैसे 3:20 → |90 − 110| = 20°।",
                "θ = |30H − 11M/2|"
            ),
            t(
                "Reasoning", "Mnemonic", "SSC,Railways,Banking", "Alphabet Positions",
                "EJOTY & Opposite Letter Pairs",
                "अक्षर स्थान (EJOTY) व विपरीत जोड़े",
                "E(5) J(10) O(15) T(20) Y(25).\nOpposite sum = 27! Pairs: AZ (A-to-Z), BY (Boy), CX (Six), DW (Dew), EV (Love), FU (Fun), GT (GT Road), HS (High School), IR (Indian Railway), JQ (Jungle Queen), KP (Kanpur), LO (Love), MN (Man).",
                "E(5) J(10) O(15) T(20) Y(25)।\nविपरीत जोड़े (योग=27): AZ, BY, CX, DW(दूधवाला), EV, FU, GT, HS(हाईस्कूल), IR(इंडियन रेलवे), JQ, KP(कानपुर), LO, MN(मन)।",
                "EJOTY | Opp Sum = 27"
            ),
            t(
                "Reasoning", "Rule", "SSC,Banking,Railways", "Syllogism",
                "100–50 Method (Zero Venn Errors)",
                "न्याय निगमन (Syllogism) 100–50 नियम",
                "All A are B → A(100), B(50)\nSome A are B → A(50), B(50)\nNo A is B → A(100), B(100)\nSome A are not B → A(50), B(100).\nRule: Income(statement) ≥ Expense(conclusion); common middle term must have ≥ one 100!",
                "सभी A,B हैं → 100,50 | कुछ A,B हैं → 50,50 | कोई A,B नहीं → 100,100 | कुछ A,B नहीं → 50,100।\nनियम: कथन में मान ≥ निष्कर्ष में मान; मध्यम पद में कम से कम एक 100 हो।",
                "100–50 (Statement ≥ Conclusion)"
            ),
            t(
                "Reasoning", "Formula Shortcut", "SSC,Railways,State PSC", "Calendar Odd Days",
                "Leap Year & Century Odd Days",
                "कैलेंडर विषम दिन व शताब्दी कोड",
                "Odd days per century: 100 yrs → 5 · 200 yrs → 3 · 300 yrs → 1 · 400 yrs → 0.\n\"5-3-1-0\"! A normal year shifts weekday by +1; leap year by +2. Same calendar repeats after +28 yrs (or +6/+11 near non-leap).",
                "शताब्दी विषम दिन: 100→5, 200→3, 300→1, 400→0 (\"5-3-1-0\")।\nसाधारण वर्ष +1 दिन, लीप वर्ष +2 दिन आगे खिसकता है।",
                "5 · 3 · 1 · 0"
            ),
            t(
                "Reasoning", "Visual Hack", "SSC,Railways,Defence", "Dice Opposite Faces",
                "1-Common & 2-Common Dice Rule",
                "पासा (Dice) विपरीत फलक ट्रिक",
                "• 1 face common: Rotate CLOCKWISE from the common face in both views — matching steps are opposite!\n• 2 faces common: The remaining 2 unshared faces are ALWAYS opposite to each other.",
                "• 1 अंक समान: समान अंक से दोनों पासों में दक्षिणावर्त (clockwise) घूमकर लिखें — आमने-सामने वाले विपरीत होंगे।\n• 2 अंक समान: बचे हुए दोनों अंक हमेशा विपरीत होते हैं।",
                "1-Match Clockwise | 2-Match Leftover"
            ),

            // ───────── COMPUTER & CS (5) ─────────
            t(
                "Computer & CS", "Mnemonic", "RPSC CI,SSC,Banking", "OSI 7 Layers",
                "OSI Model Bottom-to-Top Layers",
                "OSI मॉडल की 7 परतें ट्रिक",
                "\"Please Do Not Throw Sausage Pizza Away\":\n1. Physical (Bits) → 2. Data Link (Frames, MAC) → 3. Network (Packets, IP) → 4. Transport (Segments, TCP/UDP) → 5. Session → 6. Presentation (Encrypt/Compress) → 7. Application (HTTP/DNS).",
                "\"P-D-N-T-S-P-A\":\nफिजिकल (बिट) → डेटा लिंक (फ्रेम/MAC) → नेटवर्क (पैकेट/IP) → ट्रांसपोर्ट (सेगमेंट/TCP) → सेशन → प्रेजेंटेशन → एप्लिकेशन।",
                "PDNTSPA"
            ),
            t(
                "Computer & CS", "Mnemonic", "RPSC CI,GATE,CS", "SQL Execution Order",
                "Actual Order SQL Engine Runs Clauses",
                "SQL क्वेरी निष्पादन का वास्तविक क्रम",
                "\"F-J-W-G-H-S-O-L\":\n1. FROM / JOIN → 2. WHERE → 3. GROUP BY → 4. HAVING → 5. SELECT → 6. DISTINCT → 7. ORDER BY → 8. LIMIT.\nThat's why WHERE cannot use SELECT aliases or aggregates!",
                "\"F-W-G-H-S-O-L\":\nFROM/JOIN → WHERE → GROUP BY → HAVING → SELECT → ORDER BY → LIMIT।\nइसीलिए WHERE में SELECT का alias या aggregate नहीं चलता!",
                "F→W→G→H→S→O→L"
            ),
            t(
                "Computer & CS", "Rule", "RPSC CI,CS,Banking", "DBMS Normalization",
                "1NF → 2NF → 3NF → BCNF One-Liner",
                "नॉर्मलाइज़ेशन (1NF से BCNF) 1 लाइन में",
                "\"The Key, The Whole Key, and Nothing But The Key\":\n• 1NF = Atomic values\n• 2NF = No Partial dependency (whole key)\n• 3NF = No Transitive dependency (nothing but the key)\n• BCNF = Every determinant is a Candidate Key.",
                "• 1NF = केवल परमाणु (Atomic) मान\n• 2NF = कोई आंशिक निर्भरता नहीं\n• 3NF = कोई संक्रामक (Transitive) निर्भरता नहीं\n• BCNF = हर बायाँ पक्ष (determinant) Candidate Key हो।",
                "Atomic → No Partial → No Transitive → Superkey"
            ),
            t(
                "Computer & CS", "Formula Shortcut", "RPSC CI,CS,GATE", "Subnetting Quick Hack",
                "Instant /CIDR Host Count Shortcut",
                "सबनेटिंग व होस्ट संख्या शॉर्टकट",
                "Host bits h = 32 − CIDR. Usable hosts = 2ʰ − 2.\nBlock size = 256 − last nonzero subnet octet.\nEx: /26 → h=6 → 64 IPs (62 usable), mask .192, block size 64.",
                "होस्ट बिट h = 32 − CIDR। उपयोगी होस्ट = 2ʰ − 2।\nब्लॉक साइज = 256 − मास्क ऑक्टेट। जैसे /26 → 64 IP (62 उपयोगी)।",
                "Hosts = 2^(32−CIDR) − 2"
            ),
            t(
                "Computer & CS", "Visual Hack", "RPSC CI,CS,Banking", "Time Complexity Ladder",
                "Big-O Growth Speed Order",
                "Big-O समय जटिलता क्रम",
                "O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(2ⁿ) < O(n!).\nRule: Halving → log n (Binary Search); Merge/Heap sort → n log n; Nested loop → n².",
                "O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(2ⁿ) < O(n!)।\nबाइनरी सर्च = log n · मर्ज सॉर्ट = n log n · नेस्टेड लूप = n²।",
                "1 < log n < n < n log n < n² < 2ⁿ"
            ),

            // ───────── ENGLISH GRAMMAR (4) ─────────
            t(
                "English Grammar", "Mnemonic", "SSC,Banking,RPSC CI", "Conjunctions",
                "FANBOYS Coordinating Conjunctions",
                "FANBOYS संयोजक ट्रिक",
                "F: For · A: And · N: Nor · B: But · O: Or · Y: Yet · S: So.\nTip: Put a comma before FANBOYS when joining two independent clauses.",
                "F-For, A-And, N-Nor, B-But, O-Or, Y-Yet, S-So।\nदो स्वतंत्र वाक्यों को जोड़ते समय FANBOYS से पहले अल्पविराम (comma) लगता है।",
                "FANBOYS"
            ),
            t(
                "English Grammar", "Mnemonic", "SSC,Banking,State PSC", "Adjective Order",
                "Order of Multiple Adjectives",
                "विशेषणों का सही क्रम (OSASCOMP)",
                "O-S-A-S-C-O-M-P:\nOpinion → Size → Age → Shape → Color → Origin → Material → Purpose.\nEx: \"A lovely small old round red Indian wooden dining table.\"",
                "OSASCOMP:\nराय → आकार → आयु → रूप → रंग → उत्पत्ति → पदार्थ → उद्देश्य।",
                "OSASCOMP"
            ),
            t(
                "English Grammar", "Visual Hack", "SSC,Banking,RPSC CI", "Prepositions IN/ON/AT",
                "The IN–ON–AT Time/Place Pyramid",
                "IN–ON–AT समय व स्थान पिरामिड",
                "• IN (BIG/general): centuries, years, months, seasons, cities, countries.\n• ON (MEDIUM/surface): days, dates, streets, floors.\n• AT (SMALL/exact): clock times, exact addresses, night/noon.",
                "• IN (बड़ा/सामान्य): वर्ष, माह, शहर, देश।\n• ON (मध्यम/सतह): दिन, तिथि, सड़क।\n• AT (सटीक/छोटा): निश्चित समय, पता, noon/night।",
                "IN (Big) → ON (Day) → AT (Exact)"
            ),
            t(
                "English Grammar", "Rule", "SSC,Banking,RPSC CI", "Conditional Sentences",
                "If-Clause Tense Formula (Types 0–3)",
                "Conditional (If-वाक्य) 4 सूत्र",
                "• Type 0 (Fact): If + V1 → V1\n• Type 1 (Likely): If + V1 → will + V1\n• Type 2 (Unreal): If + V2/were → would + V1\n• Type 3 (Past regret): If + had V3 → would have + V3.",
                "• Type 0: If + V1 → V1\n• Type 1: If + V1 → will + V1\n• Type 2: If + V2/were → would + V1\n• Type 3: If + had V3 → would have + V3।",
                "V1→will | V2→would | had V3→would have V3"
            ),

            // ───────── HINDI GRAMMAR (4) ─────────
            t(
                "Hindi Grammar", "Rule", "RPSC CI,REET,State PSC", "संधि पहचान",
                "स्वर संधि पहचानने की 5-सेकंड ट्रिक",
                "स्वर संधि पहचानने की 5-सेकंड ट्रिक",
                "• दीर्घ: बीच में बड़ी मात्रा (आ, ई, ऊ) — विद्यालय, गिरीश।\n• गुण: एक मात्रा ऊपर (ए, ओ) या अर् — सुरेश, महोदय।\n• वृद्धि: दो मात्रा ऊपर (ऐ, औ) — सदैव, महौषधि।\n• यण: य/व/र से पहले आधा अक्षर — इत्यादि, स्वागत।\n• अयादि: अय/आय/अव/आव ध्वनि — नयन, पावक।",
                "• दीर्घ: बीच में बड़ी मात्रा (आ, ई, ऊ) — विद्यालय।\n• गुण: एक मात्रा ऊपर (ए, ओ, अर्) — सुरेश, महोदय।\n• वृद्धि: दो मात्रा ऊपर (ऐ, औ) — सदैव, महौषधि।\n• यण: य/व से पहले आधा अक्षर — इत्यादि, स्वागत।\n• अयादि: 3 अक्षर (अय/अव/आव) — नयन, पावक।",
                "आ/ई/ऊ · ए/ओ · ऐ/औ · आधा+य/व"
            ),
            t(
                "Hindi Grammar", "Mnemonic", "RPSC CI,REET,State PSC", "समास 6 प्रकार",
                "6 समास तुरंत पहचानने का सूत्र",
                "6 समास तुरंत पहचानने का सूत्र",
                "• अव्ययीभाव: पहला पद अव्यय/उपसर्ग (यथा, प्रति, आ) — यथाशक्ति।\n• तत्पुरुष: कारक चिह्न लोप (को, से, के लिए, का) — राजपुत्र।\n• कर्मधारय: विशेषण-विशेष्य ('है जो') — नीलकमल।\n• द्विगु: पहला पद संख्या — चौराहा, त्रिफला।\n• द्वंद्व: योजक (- / और) — माता-पिता।\n• बहुव्रीहि: तीसरा अर्थ — लंबोदर, दशानन।",
                "• अव्ययीभाव: पहला पद उपसर्ग (यथा/प्रति) — यथाशक्ति।\n• तत्पुरुष: कारक चिह्न लोप — राजपुत्र।\n• कर्मधारय: 'है जो' — नीलकमल।\n• द्विगु: संख्यावाचक — चौराहा।\n• द्वंद्व: योजक चिह्न / और — माता-पिता।\n• बहुव्रीहि: तीसरा विशेष अर्थ — दशानन।",
                "द्वंद्व-द्विगु-कर्म-तत्पु-अव्यय-बहु"
            ),
            t(
                "Hindi Grammar", "Rule", "REET,RPSC CI,State PSC", "तत्सम-तद्भव",
                "तत्सम बनाम तद्भव त्वरित पहचान",
                "तत्सम बनाम तद्भव त्वरित पहचान",
                "क्ष, त्र, ज्ञ, श्र, ऋ, ष्, व → अधिकांश तत्सम (क्षेत्र, रात्रि, वधू)।\nख, छ, त, ज, स, ब, चंद्रबिंदु (ँ) → अधिकांश तद्भव (खेत, रात, बहु, आँख)।",
                "क्ष, त्र, ज्ञ, श्र, ऋ, व, ष् → अधिकतर तत्सम (क्षेत्र, रात्रि, वधू)।\nख, ब, ँ (चंद्रबिंदु) → अधिकतर तद्भव (खेत, बहु, आँख)।",
                "क्ष/त्र/ज्ञ/व = तत्सम | ँ = तद्भव"
            ),
            t(
                "Hindi Grammar", "Mnemonic", "REET,RPSC CI,State PSC", "रस व स्थायी भाव",
                "प्रमुख 9 रस और स्थायी भाव ट्रिक",
                "प्रमुख रस व स्थायी भाव",
                "शृंगार–रति · हास्य–हास · करुण–शोक · रौद्र–क्रोध · वीर–उत्साह · भयानक–भय · वीभत्स–जुगुप्सा · अद्भुत–विस्मय · शांत–निर्वेद।",
                "शृंगार–रति · हास्य–हास · करुण–शोक · रौद्र–क्रोध · वीर–उत्साह · भयानक–भय · वीभत्स–घृणा/जुगुप्सा · अद्भुत–विस्मय · शांत–निर्वेद।",
                "9 रस → 9 स्थायी भाव"
            ),

            // ───────── RAJASTHAN GK (4) ─────────
            t(
                "Rajasthan GK", "Mnemonic", "RPSC CI,REET,RAS", "Aravalli Peaks",
                "Top 6 Aravalli Peaks (Height Order)",
                "अरावली की शीर्ष 6 चोटियाँ (ऊँचाई क्रम)",
                "\"Guru Se Dil Jara Acha Rakho\":\nGuru Shikhar (1722m) → Ser (1597) → Dilwara (1442) → Jarga (1431) → Achalgarh (1380) → Raghunathgarh (1055).",
                "\"गुरु से दिल ज़रा अच्छा रखो\":\nगुरुशिखर (1722) → सेर (1597) → दिलवाड़ा (1442) → जरगा (1431) → अचलगढ़ (1380) → रघुनाथगढ़ (1055)।",
                "गुरु से दिल ज़रा अच्छा रखो"
            ),
            t(
                "Rajasthan GK", "Mnemonic", "RPSC CI,REET,RAS", "Saline Lakes",
                "Saline Lakes of Rajasthan",
                "राजस्थान की खारे पानी की झीलें",
                "\"Saari Ka Pallu Kutta Phade Re\":\nSambhar, Kavod, Pachpadra, Lunkaransar, Kuchaman, Tal Chhapar, Phalodi, Didwana, Rewasa.",
                "\"साड़ी का पल्लू कुत्ता फाड़े रे\":\nसांभर, कावोद, पचपदरा, लूणकरणसर, कुचामन, तालछापर, फलौदी, डीडवाना, रेवासा।",
                "साड़ी का पल्लू कुत्ता फाड़े रे"
            ),
            t(
                "Rajasthan GK", "Mnemonic", "RPSC CI,REET,RAS", "Garasia & Bhil Dances",
                "Tribal Folk Dances Shortcut",
                "जनजातीय लोक नृत्य ट्रिक",
                "Bhil (\"Gauri Gair Ne Yuddh Karke Dwichakri Ghumai\"): Gavri, Gair, Yuddh, Dwichakri, Ghumra.\nGarasia (\"Wala MaGu MoJa Ku\"): Walar, Mandal, Gaur, Moria, Jawara, Kud (no instruments in Walar!).",
                "भील: गवरी, गैर, युद्ध, द्विचकरी, घूमरा।\nगरासिया (\"वालर मागु मोजा कू\"): वालर (बिना वाद्य), मांदल, गौर, मोरिया, जवारा, कूद।",
                "वालर = बिना वाद्य (गरासिया)"
            ),
            t(
                "Rajasthan GK", "Mnemonic", "RPSC CI,RAS,REET", "Pakistan Border",
                "Rajasthan Districts Touching Pakistan",
                "पाकिस्तान सीमा से लगे जिले (उत्तर→दक्षिण)",
                "International border (Redcliffe line) = 1070 km.\nNorth → South: Sri Ganganagar (210 km) → Anupgarh → Bikaner (168) → Phalodi/Jaisalmer (464, max) → Barmer (228).",
                "रेडक्लिफ सीमा = 1070 किमी।\nउत्तर→दक्षिण: गंगानगर → अनूपगढ़ → बीकानेर → फलौदी → जैसलमेर (सर्वाधिक 464 किमी) → बाड़मेर।",
                "1070 km (Max: Jaisalmer)"
            ),

            // ───────── STATIC GK (4) ─────────
            t(
                "Static GK", "Mnemonic", "SSC,UPSC,Railways", "Classical Dances",
                "8 Classical Dances & States",
                "8 शास्त्रीय नृत्य व राज्य ट्रिक",
                "\"Bharat(TN) Ka(KL) Kuchipudi(AP) Odi(OD) Kathak(UP) Mani(MN) Mohini(KL) Satriya(AS)\":\nTip: 'Katha + Kali' = Kerala; pure 'Kathak' = UP/North; 'Sattriya' = Assam (newest, 2000).",
                "• भरतनाट्यम (TN) · कथकली व मोहिनीअट्टम (केरल) · कुचिपुड़ी (AP) · ओडिसी (ओडिशा) · मणिपुरी (मणिपुर) · कथक (UP/उत्तर) · सत्रिया (असम)।",
                "8 Dances → 7 States"
            ),
            t(
                "Static GK", "Rule", "SSC,Railways,Banking", "UN Agencies HQ",
                "Headquarters Instant Pattern",
                "अंतर्राष्ट्रीय संगठन मुख्यालय पैटर्न",
                "• Money (IMF, World Bank) → Washington D.C.\n• World/Health/Labour/Trade/Weather (WHO, ILO, WTO, WMO, WIPO) → Geneva!\n• Culture/Heritage (UNESCO, OECD) → Paris\n• Food (FAO, WFP) → Rome\n• Atomic/Petrol (IAEA, OPEC) → Vienna.",
                "• धन (IMF, WB) → वॉशिंगटन DC\n• W.../O... (WHO, WTO, ILO, WMO, WIPO) → जिनेवा!\n• संस्कृति (UNESCO) → पेरिस\n• भोजन (FAO, WFP) → रोम\n• परमाणु/तेल (IAEA, OPEC) → वियना।",
                "Money=DC · Food=Rome · W=Geneva"
            ),
            t(
                "Static GK", "Mnemonic", "UPSC,SSC,Railways", "G7 & BRICS",
                "G7 Member Countries Code",
                "G7 सदस्य देशों की ट्रिक",
                "\"JUICE with GF\":\nJapan, USA, Italy, Canada, England (UK) + Germany, France.\nNote: India is NOT a G7 member (often invited guest). BRICS+ includes India!",
                "\"JUICE with GF\":\nजापान, USA, इटली, कनाडा, इंग्लैंड (UK), जर्मनी, फ्रांस।\nनोट: भारत G7 का स्थायी सदस्य नहीं है।",
                "JUICE + GF (7 Countries)"
            ),
            t(
                "Static GK", "Mnemonic", "SSC,Railways,UPSC", "Mughal & Gupta Authors",
                "Classical Books & Authors",
                "प्रमुख प्राचीन पुस्तकें व लेखक",
                "• Panchatantra → Vishnu Sharma\n• Arthashastra → Kautilya\n• Indica → Megasthenes\n• Harshacharita & Kadambari → Banabhatta\n• Rajatarangini → Kalhana (Kashmir history)\n• Ashtadhyayi → Panini (Sanskrit grammar).",
                "• पंचतंत्र → विष्णु शर्मा · अर्थशास्त्र → कौटिल्य · इंडिका → मेगस्थनीज़ · हर्षचरित → बाणभट्ट · राजतरंगिणी → कल्हण · अष्टाध्यायी → पाणिनि।",
                "Indica→Meg | Raja→Kalhana"
            ),

            // ───────── ENVIRONMENT (3) ─────────
            t(
                "Environment", "Mnemonic", "UPSC,SSC,State PSC", "Greenhouse Gases",
                "Primary Greenhouse Gases Trick",
                "मुख्य ग्रीनहाउस गैसें ट्रिक",
                "\"Meena Ka Jalwa Aur\":\nMe=Methane (CH₄) · na=N₂O (Nitrous oxide) · Ka=CO₂ · Jalwa=Water Vapour (H₂O) · Aur=Ozone (O₃).\nMost abundant: Water Vapour > CO₂. Highest GWP: SF₆/CFCs.",
                "\"मीना का जलवा और\":\nमीथेन (CH₄), नाइट्रस ऑक्साइड (N₂O), कार्बन डाइऑक्साइड (CO₂), जलवाष्प (H₂O), ओज़ोन (O₃)।",
                "मीना का जलवा और"
            ),
            t(
                "Environment", "Rule", "UPSC,SSC,State PSC", "Global Treaties",
                "Treaty–Year–Goal Fast Map",
                "पर्यावरण संधियाँ: वर्ष व लक्ष्य",
                "• Ramsar (1971) → Wetlands\n• Stockholm (1972) → UNEP born\n• Montreal (1987) → Ozone (CFC ban)\n• Rio/Earth Summit (1992) → UNFCCC & CBD\n• Kyoto (1997) → Binding GHG cut\n• Paris (2015) → Limit warming < 1.5/2°C.",
                "• रामसर (1971) → आर्द्रभूमि · मॉन्ट्रियल (1987) → ओज़ोन (CFC) · रियो (1992) → पृथ्वी सम्मेलन · क्योटो (1997) → ग्रीनहाउस कटौती · पेरिस (2015) → 1.5°C लक्ष्य।",
                "1971→87→92→97→2015"
            ),
            t(
                "Environment", "Formula Shortcut", "UPSC,SSC,State PSC", "Lindeman 10% Rule",
                "Food Chain Energy Transfer Shortcut",
                "खाद्य श्रृंखला 10% ऊर्जा नियम",
                "Only 10% of energy moves to the next trophic level (90% lost as heat).\nEx: Producer = 10,000 J → Primary consumer = 1,000 J → Secondary = 100 J → Tertiary = 10 J.",
                "प्रत्येक अगले पोषी स्तर पर केवल 10% ऊर्जा जाती है (90% ऊष्मा में नष्ट)। 10000J → 1000J → 100J → 10J।",
                "Next Level = Energy ÷ 10"
            ),

            // ───────── CURRENT AFFAIRS (3) ─────────
            t(
                "Current Affairs", "Elimination Tip", "UPSC,SSC,State PSC", "Extreme Words Rule",
                "Smart MCQ Elimination in CA Statements",
                "कथन वाले प्रश्नों में एलिमिनेशन ट्रिक",
                "Watch extreme words: \"only\", \"never\", \"100%\", \"first country ever\", \"all members\" — in UPSC/PCS statements these are false ~70% of the time unless backed by a hard fact. Check swapped ministries/years (e.g., NITI Aayog vs Finance Ministry).",
                "\"केवल\", \"कभी नहीं\", \"सभी\", \"पूर्णतः\" जैसे चरम शब्द अक्सर गलत संकेत होते हैं। मंत्रालय या रिपोर्ट जारी करने वाली संस्था के नाम विशेष रूप से जाँचें।",
                "Flag 'Only/All/Never' + Swapped Agency"
            ),
            t(
                "Current Affairs", "Rule", "UPSC,Banking,SSC", "Indexes & Publishers",
                "Global Index → Agency Quick Pair",
                "वैश्विक सूचकांक व जारीकर्ता ट्रिक",
                "• WEF → Global Gender Gap, Risk Report\n• UNDP → Human Development Index (HDI)\n• Transparency Intl → Corruption Perceptions\n• RSF → World Press Freedom\n• WIPO → Global Innovation Index\n• World Bank → Logistics Performance.",
                "• WEF → जेंडर गैप · UNDP → HDI · ट्रांसपेरेंसी → भ्रष्टाचार · RSF → प्रेस स्वतंत्रता · WIPO → नवाचार (Innovation) · विश्व बैंक → लॉजिस्टिक्स।",
                "UNDP=HDI | WIPO=Innovation"
            ),
            t(
                "Current Affairs", "Rule", "SSC,Railways,Banking", "3-Bucket CA Revision",
                "Daily 10-Min Retention Method",
                "दैनिक 10-मिनट करेंट रिवीज़न सूत्र",
                "Group every headline into: WHO (Person/Org) · WHERE (Host/State) · WHAT (Scheme/Missile/Value). Revise Day 1 → Day 7 → Month-end for 4× recall.",
                "हर समाचार को 3 भागों में बाँटें: कौन (व्यक्ति/संस्था) · कहाँ (स्थान/मेज़बान) · क्या (योजना/मान/रैंक)। दिन 1 → दिन 7 → माह अंत में दोहराएँ।",
                "WHO · WHERE · WHAT"
            ),

            // ───────── SPORTS & AWARDS (3) ─────────
            t(
                "Sports & Awards", "Mnemonic", "SSC,Railways,Banking", "Grand Slams",
                "4 Tennis Grand Slams Order & Courts",
                "टेनिस ग्रैंड स्लैम क्रम व कोर्ट",
                "Order: \"A-F-W-U\" → Australian (Hard, Jan) → French (Clay, May) → Wimbledon (Grass, Jul) → US (Hard, Sep).\nThink: Start & End on HARD, middle on Earth (Clay/Grass).",
                "क्रम: A-F-W-U → ऑस्ट्रेलियन (हार्ड) → फ्रेंच (क्ले/मिट्टी) → विंबलडन (घास) → US ओपन (हार्ड)।",
                "AFWU | H-C-G-H"
            ),
            t(
                "Sports & Awards", "Rule", "SSC,Railways,State PSC", "Civilian & Sports Awards",
                "India Award Hierarchy Ladder",
                "भारत के प्रमुख पुरस्कारों का क्रम",
                "Civilian: Bharat Ratna (1) → Padma Vibhushan (2) → Padma Bhushan (3) → Padma Shri (4).\nSports: Khel Ratna (Dhyan Chand, highest) → Arjuna (Athletes) → Dronacharya (Coaches) → Dhyan Chand Lifetime.",
                "नागरिक: भारत रत्न → पद्म विभूषण → पद्म भूषण → पद्म श्री।\nखेल: मेजर ध्यानचंद खेल रत्न → अर्जुन पुरस्कार → द्रोणाचार्य (कोच)।",
                "BR > PV > PB > PS"
            ),
            t(
                "Sports & Awards", "Mnemonic", "SSC,Railways,Banking", "Olympic Rings",
                "5 Olympic Rings Colour–Continent",
                "ओलंपिक के 5 छल्ले व महाद्वीप",
                "Blue = Europe · Yellow = Asia · Black = Africa · Green = Oceania/Australia · Red = Americas.\nTrick: A-Y (Asia Yellow), A-B (Africa Black), E-B (Europe Blue).",
                "नीला = यूरोप · पीला = एशिया · काला = अफ्रीका · हरा = ऑस्ट्रेलिया/ओशिनिया · लाल = अमेरिका।",
                "B-Y-B-G-R"
            ),

            // ───────── DEFENCE (3) ─────────
            t(
                "Defence", "Mnemonic", "Defence,SSC,Railways", "Indian Missile Matrix",
                "IGMDP 5 Missiles Code: P-A-T-N-A",
                "भारत की 5 मुख्य मिसाइलें (PATNA)",
                "P: Prithvi (Surface-to-Surface, short) · A: Agni (Surface-to-Surface, ballistic long) · T: Trishul (Surface-to-Air) · N: Nag (Anti-tank, Fire & Forget) · A: Akash (Surface-to-Air, medium).",
                "P: पृथ्वी (सतह-से-सतह) · A: अग्नि (बैलिस्टिक) · T: त्रिशूल (सतह-से-वायु) · N: नाग (एंटी-टैंक) · A: आकाश (सतह-से-वायु)।",
                "P-A-T-N-A"
            ),
            t(
                "Defence", "Rule", "Defence,UPSC,SSC", "Military Exercises",
                "Country–Exercise Instant Recall",
                "संयुक्त सैन्य अभ्यास याद रखें",
                "• USA: Yudh Abhyas, Vajra Prahar, Malabar\n• France: Shakti (Army), Varuna (Navy), Garuda (Air)\n• UK: Ajeya Warrior, Konkan, Indradhanush\n• Russia: Indra · Japan: Dharma Guardian, JIMEX\n• Sri Lanka: Mitra Shakti, SLINEX.",
                "• अमेरिका: युद्ध अभ्यास, वज्र प्रहार · फ्रांस: शक्ति, वरुण, गरुड़ · ब्रिटेन: अजेय वारियर, कोंकण · रूस: इंद्र · जापान: धर्म गार्जियन · श्रीलंका: मित्र शक्ति।",
                "FR: S-V-G | RU: Indra"
            ),
            t(
                "Defence", "Rule", "Defence,SSC,Railways", "Rank Equivalence",
                "3-Star / 4-Star Tri-Service Ranks",
                "थल-नौ-वायु सेना समकक्ष रैंक",
                "4-Star Chief: General (Army) = Admiral (Navy) = Air Chief Marshal (IAF).\n5-Star (ceremonial): Field Marshal = Admiral of the Fleet = Marshal of the Air Force.",
                "4-स्टार प्रमुख: जनरल = एडमिरल = एयर चीफ मार्शल।\n3-स्टार: लेफ्टिनेंट जनरल = वाइस एडमिरल = एयर मार्शल।",
                "Gen = Adm = ACM"
            ),

            // ───────── PEDAGOGY (3) ─────────
            t(
                "Pedagogy", "Mnemonic", "Teaching,RPSC CI,REET", "Piaget 4 Stages",
                "Piaget Cognitive Stages Order",
                "पियाजे की 4 संज्ञानात्मक अवस्थाएँ",
                "\"Some People Can Fly\" (S-P-C-F):\n0–2 Sensorimotor (Object permanence) · 2–7 Pre-operational (Egocentric) · 7–11 Concrete Operational (Conservation) · 11+ Formal Operational (Abstract logic).",
                "S-P-C-F:\n0–2 संवेदी-गामक · 2–7 पूर्व-संक्रियात्मक (आत्मकेंद्रित) · 7–11 मूर्त संक्रियात्मक (संरक्षण) · 11+ अमूर्त संक्रियात्मक (तर्क)।",
                "S-P-C-F (0-2-7-11+)"
            ),
            t(
                "Pedagogy", "Mnemonic", "Teaching,RPSC CI,REET", "Bloom's Taxonomy",
                "Revised Bloom's Levels Low→High",
                "ब्लूम वर्गीकरण (निम्न से उच्च स्तर)",
                "R-U-A-A-E-C:\nRemember → Understand → Apply → Analyze → Evaluate → Create.\nRemember: Top 3 (Analyze, Evaluate, Create) are HOTS (Higher-Order Thinking Skills).",
                "R-U-A-A-E-C:\nस्मरण → समझ → अनुप्रयोग → विश्लेषण → मूल्यांकन → सृजन (शीर्ष 3 उच्च स्तरीय कौशल / HOTS हैं)।",
                "R→U→A→A→E→C"
            ),
            t(
                "Pedagogy", "Rule", "Teaching,RPSC CI,REET", "Vygotsky vs Piaget",
                "One-Line Distinction for MCQs",
                "वाइगोत्स्की बनाम पियाजे त्वरित अंतर",
                "Piaget = Individual discovery, Development precedes learning.\nVygotsky = Social & Cultural + Language (ZPD, Scaffolding, MKO), Learning drives development!",
                "पियाजे = स्वयं खोज (विकास → अधिगम)।\nवाइगोत्स्की = समाज, संस्कृति व भाषा (ZPD, स्केफ़ोल्डिंग, MKO; अधिगम → विकास)।",
                "Vygotsky = S-C-L (ZPD)"
            ),

            // ───────── STATE SPECIAL (3) ─────────
            t(
                "State Special", "Mnemonic", "State PSC,SSC,Railways", "UP & Bihar Quick Map",
                "UP Neighbouring States (8 + 1 UT)",
                "UP के पड़ोसी राज्य (8 राज्य + 1 UT)",
                "\"UB HM JRDC + Delhi\": Uttarakhand, Bihar, Haryana, MP, Jharkhand, Rajasthan, Chhattisgarh, Himachal Pradesh + Delhi UT. Most borders in India! Sonbhadra touches 4 states (MP, CG, JH, BR).",
                "UP की सीमा सर्वाधिक 8 राज्यों (उत्तराखंड, बिहार, झारखंड, छत्तीसगढ़, MP, राजस्थान, हरियाणा, हिमाचल) + दिल्ली UT से लगती है। सोनभद्र 4 राज्यों को छूता है!",
                "UP = 8 States + Delhi"
            ),
            t(
                "State Special", "Mnemonic", "State PSC,SSC,Railways", "Seven Sisters (NE)",
                "7 North-East States + Brother",
                "पूर्वोत्तर की 7 बहनें व 1 भाई",
                "\"ATM Aana MaMi\": Assam, Tripura, Meghalaya, Arunachal Pradesh, Nagaland, Manipur, Mizoram.\nBrother = Sikkim (NOT part of Seven Sisters, separated by Siliguri Chicken's Neck!).",
                "\"ATM आना ममी\": असम, त्रिपुरा, मेघालय, अरुणाचल, नगालैंड, मणिपुर, मिज़ोरम। (सिक्किम 'भाई' है, 7 बहनों में नहीं)।",
                "ATM आना ममी (7 Sisters)"
            ),
            t(
                "State Special", "Rule", "State PSC,SSC,UPSC", "Major Indian Ports",
                "West Coast vs East Coast Major Ports",
                "पश्चिमी व पूर्वी तट के प्रमुख बंदरगाह",
                "West (Arabian Sea, \"KaNa MaMi Ko\"): Kandla (Deendayal), Nhava Sheva (JNPT), Mumbai, Mormugao, New Mangalore, Kochi.\nEast (Bay of Bengal): Tuticorin (VOC), Chennai, Ennore, Visakhapatnam, Paradip, Haldia/Kolkata.",
                "पश्चिमी तट: कांडला (दीनदयाल), मुंबई, JNPT, मर्मगाओ, न्यू मंगलौर, कोच्चि।\nपूर्वी तट: तूतीकोरिन, चेन्नई, एन्नोर, विशाखापत्तनम, पारादीप, हल्दिया/कोलकाता।",
                "West: 6 Ports | East: 6 Ports"
            )
        )
    }
}
