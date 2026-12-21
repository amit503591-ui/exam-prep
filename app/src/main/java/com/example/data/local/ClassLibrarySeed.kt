package com.example.data.local

/**
 * Class 1-12 complete curriculum, prescribed textbook guides & chapter study cards
 * across CBSE, RBSE (BSER), ICSE (CISCE) and KV (Kendriya Vidyalaya / NCERT) boards.
 * Streams covered for Classes 11-12: Science PCM, Science PCB, Commerce, Arts.
 * Links strictly to official government/board textbook portals (no pirated PDFs).
 */
object ClassLibrarySeed {

    private data class BoardInfo(
        val code: String,
        val fullNameEn: String,
        val fullNameHi: String,
        val portalUrl: String
    )

    private val boards = listOf(
        BoardInfo("CBSE", "CBSE (NCERT)", "सी.बी.एस.ई. (एनसीईआरटी)", "https://ncert.nic.in/textbook.php"),
        BoardInfo("RBSE", "RBSE (BSER Rajasthan)", "आर.बी.एस.ई. (राजस्थान बोर्ड)", "https://rajeduboard.rajasthan.gov.in/books/"),
        BoardInfo("ICSE", "ICSE / ISC (CISCE)", "आई.सी.एस.ई. / आई.एस.सी. (CISCE)", "https://cisce.org/publications/"),
        BoardInfo("KV", "KV (KVS / ePathshala)", "केंद्रीय विद्यालय (KVS / NCERT)", "https://epathshala.nic.in/")
    )

    private data class SubjectUnit(
        val subjectEn: String,
        val subjectHi: String,
        val bookBase: String,
        val units: List<Pair<String, String>> // (EN chapter/summary, HI summary)
    )

    private fun unitsFor(grade: Int, stream: String): List<SubjectUnit> = when (grade) {
        1 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Joyful Math / Math-Magic 1", listOf(
                "Shapes & Space: Inside-outside, bigger-smaller, rolling-sliding solids" to "आकृतियाँ व स्थान: अंदर-बाहर, बड़ा-छोटा, लुढ़कने-खिसकने वाली वस्तुएँ",
                "Numbers 1 to 9 & Zero: Counting, comparing, number names & ordering" to "संख्याएँ 1 से 9 और शून्य: गिनती, तुलना व क्रम",
                "Addition & Subtraction (up to 20): Picture sums & carry-free subtraction" to "जोड़ व घटाव (20 तक): चित्र आधारित प्रश्न",
                "Measurement & Time: Longer-shorter, heavier-lighter, morning-night routines" to "मापन व समय: लंबा-छोटा, भारी-हल्का व दिनचर्या",
                "Money & Patterns: Coins/notes identification and repeating shapes" to "मुद्रा व पैटर्न: सिक्कों-नोटों की पहचान व पैटर्न"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Mridang / Marigold 1", listOf(
                "Alphabet Phonic Sounds: Short vowels, consonants & rhyming words" to "वर्णमाला ध्वनियाँ: स्वर, व्यंजन और तुकांत शब्द",
                "My Family & School: Simple greetings, nouns & naming words" to "मेरा परिवार व विद्यालय: अभिवादन और संज्ञा शब्द",
                "Animals, Birds & Nature: Action words (verbs) & short stories" to "पशु, पक्षी व प्रकृति: क्रिया शब्द और छोटी कहानियाँ",
                "Colours, Fruits & Days: Descriptive words & polite expressions" to "रंग, फल व सप्ताह के दिन: विशेषण और शिष्टाचार"
            )),
            SubjectUnit("Hindi", "हिंदी", "Sarangi / Rimjhim 1", listOf(
                "स्वर और व्यंजन परिचय: वर्ण पहचान, मात्राएँ व सही उच्चारण" to "स्वर, व्यंजन व मात्राएँ: बारहखड़ी और सरल शब्द निर्माण",
                "कविताएँ व बाल गीत: झूला, आम की कहानी, पत्ते ही पत्ते" to "रोचक कविताएँ: लय, तुक व वाचन कौशल",
                "चित्र कथा व संवाद: चार चने, बंदर और गिलहरी, बोलने का अभ्यास" to "चित्र कथाएँ व नैतिक शिक्षा के प्रश्न"
            )),
            SubjectUnit("EVS / General", "पर्यावरण / सामान्य ज्ञान", "My Surrounding World 1", listOf(
                "My Body & Hygiene: Sense organs, brushing, clean hands & healthy food" to "मेरा शरीर व स्वच्छता: इंद्रियाँ और स्वस्थ आदतें",
                "Home, Clothes & Seasons: Summer, winter, monsoon awareness" to "घर, वस्त्र व ऋतुएँ: गर्मी, सर्दी व बरसात"
            ))
        )
        2 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Joyful Math / Math-Magic 2", listOf(
                "Numbers up to 100: Place value (tens-ones), odd/even & skip counting" to "100 तक संख्याएँ: स्थानीय मान (दहाई-इकाई), सम-विषम",
                "2-Digit Addition & Subtraction: Regrouping & simple word problems" to "दो अंकों का जोड़-घटाव व इबारती प्रश्न",
                "Lines, Shapes & 3D Objects: Straight/curved lines & faces/edges" to "रेखाएँ व 3D आकृतियाँ: सीधी-वक्र रेखाएँ व फलक",
                "Measurement, Calendar & Clock: cm/m idea, days, months & full-hour time" to "मापन, कैलेंडर व घड़ी: माह, सप्ताह व समय पढ़ना"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Mridang / Marigold 2", listOf(
                "Nouns, Pronouns & Articles: a/an/the usage & singular-plural" to "संज्ञा, सर्वनाम, a/an/the तथा एकवचन-बहुवचन",
                "Picture Comprehension & Action Words: Present continuous basics" to "चित्र बोध व क्रिया शब्द: सरल वाक्य रचना",
                "Poems & Moral Fables: Opposites, prepositions (in/on/under)" to "कविताएँ व कहानियाँ: विलोम और संबंधसूचक शब्द"
            )),
            SubjectUnit("Hindi", "हिंदी", "Sarangi / Rimjhim 2", listOf(
                "संयुक्त व्यंजन व कठिन मात्राएँ: श्रुतलेख एवं शुद्ध वर्तनी" to "संयुक्त अक्षर, चंद्रबिंदु व वर्तनी अभ्यास",
                "वचन, लिंग व विलोम शब्द: सरल व्याकरण अभ्यास" to "हिंदी व्याकरण: लिंग, वचन व विलोम",
                "कहानियाँ व पाठ: ऊँट चला, भालू ने खेली फुटबॉल, म्याऊँ-म्याऊँ" to "बाल कहानियाँ: पठन बोध व प्रश्न-उत्तर"
            )),
            SubjectUnit("EVS / General", "पर्यावरण / सामान्य ज्ञान", "Surrounding World 2", listOf(
                "Plants & Animals Around Us: Uses of plants, domestic & wild animals" to "पेड़-पौधे व जीव-जंतु: उपयोगिता और संरक्षण",
                "Water, Transport & Festivals: Road safety & Indian festivals" to "जल, परिवहन व त्यौहार: सड़क सुरक्षा नियम"
            ))
        )
        3 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Maths Mela / Math-Magic 3", listOf(
                "Numbers to 1000 & Place Value: Expanded form, comparing & rounding" to "1000 तक संख्याएँ: विस्तारित रूप व स्थानीय मान",
                "Multiplication & Division Basics: Tables 2–12 & equal sharing" to "गुणा व भाग: 2 से 12 तक पहाड़े और बराबर बाँटना",
                "Fractions Intro & Money: Half/quarter (1/2, 1/4) & bill totals" to "भिन्न व मुद्रा: आधा-चौथाई और लेन-देन के सवाल",
                "Geometry, Time & Data: Symmetrical shapes, pictographs & minutes" to "ज्यामिति, समय व आँकड़े: सममिति और चित्रालेख"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Santoor / Marigold 3", listOf(
                "Parts of Speech Intro: Nouns, verbs, adjectives & punctuation" to "शब्द भेद: संज्ञा, क्रिया, विशेषण व विराम चिह्न",
                "Tenses (Simple Present/Past) & Reading Short Passages" to "काल (वर्तमान/भूत) और अपठित गद्यांश अभ्यास",
                "Paragraph Writing & Vocabulary: Synonyms, antonyms & homophones" to "अनुच्छेद लेखन: समानार्थी व विलोम शब्द"
            )),
            SubjectUnit("Hindi", "हिंदी", "Veena / Rimjhim 3", listOf(
                "संज्ञा, सर्वनाम व विशेषण: परिभाषा एवं पहचान" to "संज्ञा, सर्वनाम व विशेषण के भेद व उदाहरण",
                "पर्यायवाची, मुहावरे व पत्र लेखन (प्रार्थना पत्र)" to "प्रार्थना पत्र, मुहावरे एवं पर्यायवाची शब्द",
                "पाठ्यपुस्तक गद्य व पद्य: शेखीबाज़ मक्खी, चाँद वाली अम्मा" to "प्रमुख पाठ: सारांश, शब्दार्थ व बोध प्रश्न"
            )),
            SubjectUnit("EVS / Science", "पर्यावरण अध्ययन", "Our Wondrous World 3", listOf(
                "Food, Shelter & Families: Balanced diet, cooking methods & houses" to "भोजन, आवास व परिवार: संतुलित आहार व घर के प्रकार",
                "Water Cycle, Maps & Directions: Cardinal directions & saving water" to "जल चक्र, मानचित्र व दिशाएँ: जल संरक्षण उपाय",
                "Plants, Soil & Weather: Parts of plant, roots, leaves & seasons" to "पौधे, मिट्टी व मौसम: जड़, तना, पत्ती के कार्य"
            ))
        )
        4 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Maths Mela / Math-Magic 4", listOf(
                "Large Numbers & Roman Numerals: Place value to 10,000+" to "बड़ी संख्याएँ व रोमन अंक: 10,000+ स्थानीय मान",
                "Factors, Multiples & Fractions: Equivalent fractions & comparison" to "गुणनखंड, गुणज व तुल्य भिन्न",
                "Perimeter, Area & Measurement: Unit conversion (m↔cm, kg↔g, L↔mL)" to "परिमाप, क्षेत्रफल व इकाई रूपांतरण",
                "Angles, Circles & Bar Graphs: Radius, diameter & smart charts" to "कोण, वृत्त व दंड आरेख: त्रिज्या व व्यास"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Santoor / Marigold 4", listOf(
                "Adverbs, Prepositions & Conjunctions: Sentence connectors" to "क्रिया-विशेषण, संबंधसूचक व समुच्चयबोधक",
                "Continuous Tenses & Informal Letter Writing" to "अपूर्ण काल व अनौपचारिक पत्र लेखन",
                "Comprehension, Prefix/Suffix & Word Building" to "गद्यांश बोध, उपसर्ग-प्रत्यय व शब्द निर्माण"
            )),
            SubjectUnit("Hindi", "हिंदी", "Veena / Rimjhim 4", listOf(
                "क्रिया, काल व अव्यय परिचय" to "क्रिया के भेद, काल पहचान एवं उदाहरण",
                "अनेक शब्दों के लिए एक शब्द व विराम चिह्न" to "वाक्यांश हेतु एक शब्द और शुद्ध विराम चिह्न",
                "पठन बोध: मन के भोले-भाले बादल, जैसा सवाल वैसा जवाब" to "गद्य-पद्य पाठ: नैतिक निष्कर्ष व प्रश्नोत्तर"
            )),
            SubjectUnit("EVS / Science", "पर्यावरण अध्ययन", "Looking Around 4", listOf(
                "Animals, Ears & Habitats: Adaptations & food chains" to "पशु-पक्षी, आवास व खाद्य श्रृंखला",
                "Rivers, Bridges & Indian Heritage: Pollution & conservation" to "नदियाँ, पुल व भारतीय विरासत: प्रदूषण नियंत्रण",
                "Agriculture & Food Journey: Farm to plate, spices & states" to "कृषि व भोजन यात्रा: मसाले व राज्य विशेषताएँ"
            ))
        )
        5 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Maths Mela / Math-Magic 5", listOf(
                "Millions/Crores, Rounding & BODMAS basics" to "लाख-करोड़ संख्या पद्धति व BODMAS नियम",
                "HCF, LCM & Fractions Operations: Add/subtract/multiply fractions" to "म.स.प., ल.स.प. और भिन्न संक्रियाएँ",
                "Decimals, Percentages & Profit-Loss Intro" to "दशमलव, प्रतिशत और लाभ-हानि प्रारंभिक प्रश्न",
                "Angles, Protractor, Area, Volume & Maps Scale" to "कोण, चांदा, क्षेत्रफल, आयतन व मानचित्र पैमाना"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Santoor / Marigold 5", listOf(
                "Subject-Verb Agreement & Direct/Indirect Speech Intro" to "कर्ता-क्रिया मेल व प्रत्यक्ष/अप्रत्यक्ष कथन परिचय",
                "Active/Passive Basics, Degrees of Comparison" to "वाच्य परिवर्तन व विशेषण की अवस्थाएँ",
                "Story Writing, Notice & Unseen Comprehension" to "कहानी लेखन, सूचना व अपठित गद्यांश"
            )),
            SubjectUnit("Hindi", "हिंदी", "Veena / Rimjhim 5", listOf(
                "संधि व उपसर्ग-प्रत्यय की आधारभूत समझ" to "संधि के प्रकार एवं उपसर्ग-प्रत्यय अभ्यास",
                "कारक चिह्न, मुहावरे, लोकोक्तियाँ एवं निबंध लेखन" to "कारक विभक्ति, मुहावरे व निबंध लेखन",
                "प्रमुख पाठ: राख की रस्सी, फसलों के त्योहार, वे दिन भी क्या दिन थे" to "पाठ सारांश व परीक्षा उपयोगी प्रश्न"
            )),
            SubjectUnit("EVS / Science", "पर्यावरण अध्ययन", "Looking Around 5", listOf(
                "Super Senses, Seeds & Digestion: Taste buds & germination" to "पाचन तंत्र, बीज अंकुरण व संवेदी अंग",
                "Space, Sunita Williams & Mountain Climbing" to "अंतरिक्ष यात्रा, पर्वतारोहण व वायुमंडल",
                "Fuels, Renewable Energy & Natural Disasters (Earthquakes)" to "ईंधन संरक्षण, नवीकरणीय ऊर्जा व भूकंप सुरक्षा"
            ))
        )
        6 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Ganita Prakash / Maths 6", listOf(
                "Knowing Numbers, Whole Numbers & Playing with Numbers (Divisibility)" to "संख्याओं की जानकारी, विभाज्यता नियम, ल.स.प. व म.स.प.",
                "Integers, Fractions & Decimals Operations" to "पूर्णांक, भिन्न व दशमलव की संपूर्ण संक्रियाएँ",
                "Basic Geometry, Angles, Triangles, Perimeter & Area" to "मूलभूत ज्यामिति, कोण, परिमाप व क्षेत्रफल सूत्र",
                "Algebra Expressions, Ratio-Proportion & Data Handling" to "बीजगणित समीकरण, अनुपात-समानुपात व आँकड़े"
            )),
            SubjectUnit("Science", "विज्ञान", "Curiosity / Science 6", listOf(
                "Components of Food, Nutrients & Deficiency Diseases" to "भोजन के घटक, विटामिन व अभावजन्य रोग",
                "Separation of Substances, Materials & States of Matter" to "पदार्थों का पृथक्करण व पदार्थ की अवस्थाएँ",
                "Motion, Measurement, Light, Shadows & Electricity Circuits" to "गति, मापन, प्रकाश-छाया व विद्युत परिपथ",
                "Living Organisms, Plants, Magnets & Garbage Management" to "सजीव आवास, पौधों के भाग, चुंबक व कचरा प्रबंधन"
            )),
            SubjectUnit("Social Science", "सामाजिक विज्ञान", "Exploring Society 6", listOf(
                "History: Early Humans, Indus Valley (Harappa), Vedic & Mauryan Empire" to "इतिहास: सिंधु घाटी सभ्यता, वैदिक काल व मौर्य साम्राज्य",
                "Geography: Solar System, Latitudes/Longitudes, Earth Motions & Maps" to "भूगोल: सौरमंडल, अक्षांश-देशांतर व पृथ्वी की गतियाँ",
                "Civics: Diversity, Democracy, Panchayati Raj & Local Urban Bodies" to "नागरिक शास्त्र: विविधता, पंचायती राज व नगरीय निकाय"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Poorvi / Honeysuckle 6", listOf(
                "Tenses Mastery (Simple/Continuous/Perfect) & Modals" to "काल (Tenses) व सहायक क्रियाएँ (Modals)",
                "Pronouns, Prepositions, Formal/Informal Letters & Diary Entry" to "सर्वनाम, संबंधसूचक, पत्र व डायरी लेखन"
            )),
            SubjectUnit("Hindi", "हिंदी", "Malhar / Vasant 6", listOf(
                "वर्ण विचार, संज्ञा, सर्वनाम, विशेषण व तत्सम-तद्भव" to "वर्ण विचार व शब्द भेद: संपूर्ण अभ्यास",
                "गद्य-पद्य संकलन: वह चिड़िया जो, बचपन, नादान दोस्त, झाँसी की रानी" to "पाठ्यपुस्तक पाठ: भावार्थ व मुख्य प्रश्न"
            )),
            SubjectUnit("Sanskrit", "संस्कृत", "Deepakam / Ruchira 6", listOf(
                "शब्द परिचय (पुल्लिंग/स्त्रीलिंग/नपुंसकलिंग), धातु रूप (लट् लकार)" to "संस्कृत शब्द रूप, सर्वनाम व लट् लकार क्रियाएँ",
                "संख्यावाचक शब्द (1–50), सुभाषितानि व सरल अनुवाद" to "संस्कृत संख्याएँ व नीति श्लोक अर्थ"
            ))
        )
        7 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Maths 7", listOf(
                "Integers, Fractions, Decimals & Rational Numbers" to "पूर्णांक, भिन्न, दशमलव व परिमेय संख्याएँ",
                "Simple Equations, Lines & Angles, Triangle Properties & Congruence" to "सरल समीकरण, रेखा-कोण व त्रिभुज गुणधर्म",
                "Comparing Quantities: Percentage, Profit-Loss, Simple Interest" to "प्रतिशतता, लाभ-हानि व साधारण ब्याज सूत्र",
                "Exponents & Powers, Algebraic Expressions, Area & Data Handling" to "घातांक नियम, बीजीय व्यंजक व क्षेत्रमिति"
            )),
            SubjectUnit("Science", "विज्ञान", "Science 7", listOf(
                "Nutrition in Plants & Animals, Heat Transfer (Conduction/Convection)" to "पादप-जंतु पोषण व ऊष्मा संचरण विधियाँ",
                "Acids, Bases, Salts & Physical/Chemical Changes" to "अम्ल, क्षार, लवण व भौतिक-रासायनिक परिवर्तन",
                "Respiration, Transportation (Heart/Xylem) & Reproduction in Plants" to "श्वसन, परिवहन तंत्र व पादप प्रजनन",
                "Motion & Time, Electric Current Effects, Light (Mirrors/Lenses)" to "गति व समय, विद्युत धारा प्रभाव व दर्पण-लेंस"
            )),
            SubjectUnit("Social Science", "सामाजिक विज्ञान", "SST 7 (History/Geo/Civics)", listOf(
                "History: Delhi Sultanate, Mughal Empire, Bhakti & Sufi Movements" to "इतिहास: दिल्ली सल्तनत, मुगल साम्राज्य व भक्ति-सूफी आंदोलन",
                "Geography: Interior of Earth, Atmosphere, Air/Water & Ecosystems" to "भूगोल: पृथ्वी की आंतरिक संरचना, वायुमंडल व पारितंत्र",
                "Civics: Equality, State Government, Media & Gender Studies" to "नागरिक शास्त्र: समानता, राज्य शासन व मीडिया की भूमिका"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Honeycomb 7", listOf(
                "Active/Passive Voice, Reported Speech & Conditionals" to "वाच्य, कथन परिवर्तन व शर्तवाचक वाक्य",
                "Essay, Email, Notice & Reading Comprehension" to "निबंध, ईमेल, नोटिस व अपठित गद्यांश"
            )),
            SubjectUnit("Hindi", "हिंदी", "Vasant 7", listOf(
                "संधि, समास परिचय, उपसर्ग-प्रत्यय व मुहावरे" to "संधि, समास, उपसर्ग-प्रत्यय व्याकरण नोट्स",
                "प्रमुख पाठ: हम पंछी उन्मुक्त गगन के, हिमालय की बेटियाँ, कठपुतली" to "कविता व गद्य सार एवं प्रश्नोत्तर"
            )),
            SubjectUnit("Sanskrit", "संस्कृत", "Ruchira 7", listOf(
                "लृट् व लङ् लकार, उपपद विभक्ति व अव्यय पद" to "भूत/भविष्य लकार व प्रमुख अव्यय प्रयोग"
            ))
        )
        8 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Maths 8", listOf(
                "Rational Numbers, Linear Equations & Understanding Quadrilaterals" to "परिमेय संख्याएँ, रैखिक समीकरण व चतुर्भुज के प्रकार",
                "Squares-Square Roots, Cubes-Cube Roots & Exponents" to "वर्ग-वर्गमूल, घन-घनमूल व घातांक नियम",
                "Algebraic Identities, Factorisation & Comparing Quantities (CI/GST)" to "बीजीय सर्वसमिकाएँ, गुणनखंडन व चक्रवृद्धि ब्याज",
                "Mensuration (Trapezium, Cylinder, Cube/Cuboid), Direct-Inverse Proportion & Graphs" to "क्षेत्रमिति, अनुक्रमानुपाती/व्युत्क्रमानुपाती व ग्राफ़"
            )),
            SubjectUnit("Science", "विज्ञान", "Science 8", listOf(
                "Crop Production, Microorganisms & Conservation of Plants/Animals" to "फसल उत्पादन, सूक्ष्मजीव व जैव विविधता संरक्षण",
                "Coal & Petroleum, Combustion & Flame" to "कोयला-पेट्रोलियम, दहन व ज्वाला के क्षेत्र",
                "Force, Pressure, Friction, Sound & Chemical Effects of Current" to "बल, दाब, घर्षण, ध्वनि व विद्युत धारा के रासायनिक प्रभाव",
                "Light Reflection, Eyes, Stars/Solar System & Reproduction" to "प्रकाश परावर्तन, मानव नेत्र, सौरमंडल व प्रजनन"
            )),
            SubjectUnit("Social Science", "सामाजिक विज्ञान", "SST 8", listOf(
                "History: 1857 Revolt, Colonial Rule, Social Reformers & Freedom Struggle" to "इतिहास: 1857 क्रांति, समाज सुधारक व स्वतंत्रता आंदोलन",
                "Geography: Resources, Land/Soil/Water, Agriculture & Industries" to "भूगोल: संसाधन, मृदा-जल, कृषि प्रकार व प्रमुख उद्योग",
                "Civics: Indian Constitution, Fundamental Rights, Parliament & Judiciary" to "नागरिक शास्त्र: संविधान, मौलिक अधिकार, संसद व न्यायपालिका"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Honeydew 8", listOf(
                "Clauses, Determiners, Voice & Narration Mastery" to "उपवाक्य, निर्धारक, वाच्य व नरेशन नियम",
                "Article Writing, Formal Letters & Grammar Editing" to "आलेख, औपचारिक पत्र व त्रुटि सुधार"
            )),
            SubjectUnit("Hindi", "हिंदी", "Vasant 8", listOf(
                "समास के छह भेद, संधि विच्छेद, अलंकार परिचय व रस" to "समास, संधि व प्रमुख अलंकार उदाहरण",
                "प्रमुख पाठ: ध्वनि, लाख की चूड़ियाँ, बस की यात्रा, सुदामा चरित" to "पाठ सारांश व परीक्षा प्रश्नोत्तर"
            ))
        )
        9 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Maths 9 (Board Foundation)", listOf(
                "Number Systems: Irrational numbers, Laws of Exponents & Rationalising" to "संख्या पद्धति: अपरिमेय संख्याएँ व हर का परिमेयीकरण",
                "Polynomials & Linear Equations in Two Variables" to "बहुपद, शेषफल प्रमेय व दो चर वाले रैखिक समीकरण",
                "Coordinate Geometry, Euclid Geometry, Lines/Angles & Triangles" to "निर्देशांक ज्यामिति, रेखा-कोण व त्रिभुज सर्वांगसमता",
                "Quadrilaterals, Circles, Heron's Formula, Surface Areas/Volumes & Statistics" to "चतुर्भुज, वृत्त, हीरोन सूत्र, पृष्ठीय क्षेत्रफल व सांख्यिकी"
            )),
            SubjectUnit("Science", "विज्ञान", "Science 9 (Physics/Chem/Bio)", listOf(
                "Chemistry: Matter in Surroundings, Atoms/Molecules & Atomic Structure" to "रसायन: पदार्थ के गुण, परमाणु-अणु, मोल व परमाणु संरचना",
                "Biology: Cell (Fundamental Unit), Tissues & Food Resource Improvement" to "जीव विज्ञान: कोशिका, ऊतक व खाद्य संसाधन सुधार",
                "Physics: Motion Equations, Newton Laws, Gravitation, Work-Energy & Sound" to "भौतिकी: गति समीकरण, न्यूटन नियम, गुरुत्वाकर्षण, कार्य-ऊर्जा व ध्वनि"
            )),
            SubjectUnit("Social Science", "सामाजिक विज्ञान", "SST 9", listOf(
                "History: French Revolution, Russian Revolution, Nazism & Forest Society" to "इतिहास: फ्रांसीसी क्रांति, रूसी क्रांति व नाज़ीवाद",
                "Geography: India Size-Location, Physical Features, Drainage, Climate & Population" to "भूगोल: भारत की स्थिति, भौतिक स्वरूप, अपवाह व जलवायु",
                "Civics & Econ: Democracy, Electoral Politics, Institutions, Poverty & Food Security" to "राजनीति व अर्थशास्त्र: लोकतंत्र, चुनाव, निर्धनता व खाद्य सुरक्षा"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "Beehive & Moments 9", listOf(
                "Tenses, Modals, Subject-Verb Concord, Reported Speech & Determiners" to "व्याकरण: काल, मॉडल्स, नरेशन व निर्धारक",
                "Descriptive Paragraph, Story Writing & Literature Extracts" to "वर्णनात्मक अनुच्छेद, कहानी व साहित्य प्रश्न"
            )),
            SubjectUnit("Hindi", "हिंदी", "Kshitij & Kritika 9", listOf(
                "उपसर्ग-प्रत्यय, समास, अर्थ के आधार पर वाक्य भेद व अलंकार" to "उपसर्ग-प्रत्यय, समास, वाक्य भेद व अलंकार",
                "कबीर साखियाँ, ललद्यद, रसखान, प्रेमचंद (दो बैलों की कथा)" to "प्रमुख गद्य-पद्य पाठ एवं व्याख्या"
            ))
        )
        10 -> listOf(
            SubjectUnit("Mathematics", "गणित", "Board Class 10 Maths", listOf(
                "Real Numbers (HCF/LCM/Irrational Proof), Polynomials & Linear Pairs" to "वास्तविक संख्याएँ, बहुपद व रैखिक समीकरण युग्म",
                "Quadratic Equations & Arithmetic Progressions (AP: an, Sn)" to "द्विघात समीकरण व समांतर श्रेणी (AP सूत्र)",
                "Triangles (BPT/Similarity), Coordinate Geometry & Circles Tangents" to "त्रिभुज समरूपता (थेल्स), निर्देशांक ज्यामिति व वृत्त स्पर्श रेखा",
                "Trigonometry Ratios/Identities, Heights & Distances, Area of Circles" to "त्रिकोणमिति सर्वसमिकाएँ व ऊँचाई-दूरी प्रश्न",
                "Surface Areas & Volumes, Statistics (Mean/Median/Mode) & Probability" to "पृष्ठीय क्षेत्रफल-आयतन, सांख्यिकी (माध्य/माध्यिका/बहुलक) व प्रायिकता"
            )),
            SubjectUnit("Science", "विज्ञान", "Board Class 10 Science", listOf(
                "Chemical Reactions, Acids-Bases-Salts, Metals/Non-Metals & Carbon Compounds" to "रासायनिक अभिक्रियाएँ, अम्ल-क्षार-लवण, धातु-अधातु व कार्बन यौगिक",
                "Life Processes, Control-Coordination, Reproduction, Heredity (Mendel)" to "जैव प्रक्रम, नियंत्रण-समन्वय, जनन व आनुवंशिकता",
                "Light (Mirror/Lens Formula), Human Eye, Electricity (Ohm's Law), Magnetism" to "प्रकाश (दर्पण/लेंस सूत्र), मानव नेत्र, ओम नियम व चुंबकीय प्रभाव",
                "Our Environment: Trophic Levels, 10% Law & Ozone Depletion" to "हमारा पर्यावरण: खाद्य श्रृंखला, 10% ऊर्जा नियम व ओज़ोन"
            )),
            SubjectUnit("Social Science", "सामाजिक विज्ञान", "Board Class 10 SST", listOf(
                "History: Nationalism in Europe & India, Industrialisation, Print Culture" to "इतिहास: यूरोप व भारत में राष्ट्रवाद, औद्योगीकरण व मुद्रण संस्कृति",
                "Geography: Resources, Forest/Wildlife, Water, Agriculture, Minerals & Lifelines" to "भूगोल: संसाधन, जल, कृषि, खनिज ऊर्जा व परिवहन",
                "Civics: Power Sharing, Federalism, Political Parties & Outcomes of Democracy" to "राजनीति: सत्ता की साझेदारी, संघवाद व राजनीतिक दल",
                "Economics: Development, Sectors, Money & Credit, Globalisation" to "अर्थशास्त्र: विकास, मुद्रा-साख, क्षेत्रक व वैश्वीकरण"
            )),
            SubjectUnit("English", "अंग्रेज़ी", "First Flight & Footprints 10", listOf(
                "Analytical Paragraph, Formal Letter (Editor/Order/Enquiry) & Grammar" to "विश्लेषणात्मक अनुच्छेद, औपचारिक पत्र व एकीकृत व्याकरण",
                "Key Prose & Poetry: Letter to God, Mandela, Tiger in Zoo, Necklace" to "मुख्य पाठ: विषयवस्तु, पात्र व बोर्ड प्रश्नोत्तर"
            )),
            SubjectUnit("Hindi", "हिंदी", "Kshitij & Kritika 10", listOf(
                "रचना के आधार पर वाक्य भेद, वाच्य, पद परिचय व अलंकार" to "वाक्य भेद, वाच्य, पद परिचय व अलंकार",
                "सूरदास पद, तुलसीदास राम-लक्ष्मण-परशुराम संवाद, नेताजी का चश्मा" to "बोर्ड महत्वपूर्ण व्याख्याएँ व प्रश्न"
            ))
        )
        11, 12 -> {
            val is12 = grade == 12
            when (stream) {
                "Science PCM" -> listOf(
                    SubjectUnit("Physics", "भौतिक विज्ञान", "Physics $grade Part I & II",
                        if (is12) listOf(
                            "Electrostatics & Capacitance: Coulomb, Gauss Law, Electric Dipole" to "स्थिर वैद्युतिकी: कूलॉम, गॉस नियम, विभव व धारिता",
                            "Current Electricity & Magnetism: Kirchhoff, Biot-Savart, Ampere, EMI" to "विद्युत धारा, किरचॉफ, चुंबकत्व व विद्युत चुंबकीय प्रेरण",
                            "AC Circuits, EM Waves, Ray & Wave Optics (Snell, Interference, Diffraction)" to "प्रत्यावर्ती धारा, किरण व तरंग प्रकाशिकी (व्यतिकरण/विवर्तन)",
                            "Dual Nature, Atoms, Nuclei & Semiconductors (Diode, Logic Gates)" to "द्वैत प्रकृति, परमाणु, नाभिक व अर्धचालक (डायोड/लॉजिक गेट)"
                        ) else listOf(
                            "Units, Vectors, Kinematics & Laws of Motion" to "मात्रक, सदिश, गतिकी व न्यूटन के गति नियम",
                            "Work-Energy-Power, Rotational Motion & Gravitation" to "कार्य-ऊर्जा-शक्ति, घूर्णन गति व गुरुत्वाकर्षण",
                            "Mechanical Properties, Thermodynamics & Kinetic Theory" to "प्रत्यास्थता, द्रव दाब, ऊष्मागतिकी व अणुगति सिद्धांत",
                            "Oscillations (SHM) & Waves (Doppler, Beats, Harmonics)" to "सरल आवर्त गति (SHM) व तरंगें"
                        )
                    ),
                    SubjectUnit("Chemistry", "रसायन विज्ञान", "Chemistry $grade Part I & II",
                        if (is12) listOf(
                            "Solutions, Electrochemistry (Nernst) & Chemical Kinetics (Arrhenius)" to "विलयन, विद्युत रसायन (नर्न्स्ट) व रासायनिक बलगतिकी",
                            "d & f Block Elements and Coordination Compounds (VBT/CFT)" to "d व f ब्लॉक तत्व एवं उपसहसंयोजन यौगिक",
                            "Haloalkanes, Alcohols/Phenols/Ethers, Aldehydes/Ketones, Amines" to "कार्बनिक रसायन: हैलोऐल्केन, ऐल्कोहॉल, ऐल्डिहाइड, अमीन",
                            "Biomolecules: Carbohydrates, Proteins, Enzymes & Nucleic Acids" to "जैव-अणु: कार्बोहाइड्रेट, प्रोटीन, विटामिन व DNA/RNA"
                        ) else listOf(
                            "Mole Concept, Atomic Structure & Periodic Classification" to "मोल अवधारणा, परमाणु संरचना व आवर्त सारणी",
                            "Chemical Bonding (VSEPR/Hybridisation) & Thermodynamics" to "रासायनिक आबंधन व ऊष्मागतिकी",
                            "Equilibrium (pH/Buffer), Redox & Hydrocarbons (Alkane/Alkene/Alkyne)" to "साम्यावस्था, रेडॉक्स व हाइड्रोकार्बन"
                        )
                    ),
                    SubjectUnit("Mathematics", "गणित", "Mathematics $grade Part I & II",
                        if (is12) listOf(
                            "Relations & Functions, Inverse Trig, Matrices & Determinants" to "संबंध-फलन, प्रतिलोम त्रिकोणमिति, आव्यूह व सारणिक",
                            "Continuity, Differentiability & Applications of Derivatives" to "सांतत्य, अवकलनीयता व अवकलज के अनुप्रयोग",
                            "Integrals (Indefinite/Definite), Area & Differential Equations" to "समाकलन, वक्र क्षेत्रफल व अवकल समीकरण",
                            "Vectors, 3D Geometry, Linear Programming & Conditional Probability (Bayes)" to "सदिश, 3D ज्यामिति, रैखिक प्रोग्रामन व बेज़ प्रमेय"
                        ) else listOf(
                            "Sets, Relations, Functions & Trigonometric Identities" to "समुच्चय, संबंध-फलन व त्रिकोणमितीय फलन",
                            "Complex Numbers, Quadratic Eq, Linear Inequalities & P&C" to "सम्मिश्र संख्याएँ, क्रमचय-संचय व द्विपद प्रमेय",
                            "Straight Lines, Conic Sections (Circle/Parabola/Ellipse/Hyperbola)" to "सरल रेखा व शांकव परिच्छेद (वृत्त/परवलय/दीर्घवृत्त)",
                            "Limits & Derivatives, Statistics & Probability" to "सीमा-अवकलज, सांख्यिकी व प्रायिकता"
                        )
                    ),
                    SubjectUnit("Computer Science", "कंप्यूटर विज्ञान", "Python CS $grade",
                        if (is12) listOf(
                            "Python Functions, File Handling (Text/Binary/CSV) & Stacks" to "पायथन फ़ंक्शन, फ़ाइल हैंडलिंग व स्टैक डेटा संरचना",
                            "Computer Networks, Topologies, Protocols & SQL/MySQL Connectivity" to "नेटवर्क टोपोलॉजी, प्रोटोकॉल व SQL/MySQL क्वेरीज़"
                        ) else listOf(
                            "Computer System, Number Systems (Bin/Oct/Hex) & Boolean Logic" to "कंप्यूटर सिस्टम, संख्या प्रणाली व बूलियन लॉजिक",
                            "Python Basics: Loops, Strings, Lists, Tuples & Dictionaries" to "पायथन: लूप, स्ट्रिंग, लिस्ट, टपल व डिक्शनरी"
                        )
                    )
                )
                "Science PCB" -> listOf(
                    SubjectUnit("Biology", "जीव विज्ञान", "Biology $grade (NEET Base)",
                        if (is12) listOf(
                            "Reproduction in Flowering Plants & Human Reproduction" to "पुष्पीय पादपों व मानव में जनन एवं स्वास्थ्य",
                            "Genetics: Mendelian Inheritance, Molecular Basis (DNA Replication/Transcription)" to "आनुवंशिकता: मेंडल नियम व DNA प्रतिकृति/अनुलेखन",
                            "Evolution, Human Health & Diseases (Immunity/AIDS/Cancer)" to "जैव विकास, प्रतिरक्षा तंत्र व मानव रोग",
                            "Biotechnology Principles (PCR/rDNA) & Ecology/Biodiversity" to "जैव प्रौद्योगिकी (PCR/rDNA) व पारिस्थितिकी/जैव विविधता"
                        ) else listOf(
                            "Living World, Biological Classification & Plant/Animal Kingdom" to "जीव जगत का वर्गीकरण, पादप व जंतु जगत",
                            "Cell Structure, Biomolecules, Cell Cycle (Mitosis/Meiosis)" to "कोशिका संरचना, जैव अणु व कोशिका विभाजन",
                            "Plant Physiology: Photosynthesis, Respiration & Growth Hormones" to "पादप कार्यिकी: प्रकाश संश्लेषण व श्वसन",
                            "Human Physiology: Breathing, Circulation, Excretion, Neural & Endocrine" to "मानव कार्यिकी: श्वसन, परिसंचरण, उत्सर्जन व तंत्रिका तंत्र"
                        )
                    ),
                    SubjectUnit("Physics", "भौतिक विज्ञान", "Physics $grade", listOf(
                        (if (is12) "Optics, Electrostatics, Current, Modern Physics (NEET Formula Focus)" else "Kinematics, Laws of Motion, Work-Energy, Thermo, Waves (NEET Core)") to
                            (if (is12) "प्रकाशिकी, स्थिर वैद्युतिकी, धारा व आधुनिक भौतिकी सूत्र" else "गतिकी, गति नियम, ऊर्जा, ऊष्मागतिकी व तरंगें")
                    )),
                    SubjectUnit("Chemistry", "रसायन विज्ञान", "Chemistry $grade", listOf(
                        (if (is12) "Organic Name Reactions, Electrochemistry, Kinetics, Biomolecules" else "Atomic Structure, Bonding, Thermodynamics, Equilibrium, GOC") to
                            (if (is12) "प्रमुख नाम अभिक्रियाएँ, विद्युत रसायन व जैव-अणु" else "परमाणु संरचना, आबंधन, ऊष्मागतिकी व सामान्य कार्बनिक रसायन")
                    ))
                )
                "Commerce" -> listOf(
                    SubjectUnit("Accountancy", "लेखाशास्त्र", "Accountancy $grade",
                        if (is12) listOf(
                            "Partnership Accounts: Admission, Retirement, Death & Dissolution" to "साझेदारी खाते: प्रवेश, अवकाश, मृत्यु व विघटन",
                            "Company Accounts: Issue/Forfeiture of Shares & Debentures" to "कंपनी खाते: अंश व ऋणपत्रों का निर्गमन एवं हरण",
                            "Financial Statement Analysis, Ratios & Cash Flow Statement" to "वित्तीय विवरण विश्लेषण, अनुपात व नकदी प्रवाह विवरण"
                        ) else listOf(
                            "Accounting Principles, Double Entry, Journal, Ledger & Trial Balance" to "लेखांकन सिद्धांत, जर्नल, खाता-बही व तलपट",
                            "BRS, Depreciation, Bills of Exchange & Final Accounts" to "बैंक समाधान, मूल्यह्रास, विनिमय विपत्र व अंतिम खाते"
                        )
                    ),
                    SubjectUnit("Business Studies", "व्यवसाय अध्ययन", "Business Studies $grade",
                        if (is12) listOf(
                            "Management Principles (Fayol/Taylor), Planning, Organising & Staffing" to "प्रबंधन सिद्धांत (फ़ेयोल/टेलर), नियोजन व संगठन",
                            "Directing, Controlling, Financial Management, Marketing & Consumer Protection" to "निर्देशन, नियंत्रण, वित्तीय प्रबंधन व उपभोक्ता संरक्षण"
                        ) else listOf(
                            "Forms of Business (Sole/Partnership/Company) & E-Business" to "व्यवसाय के स्वरूप, ई-व्यवसाय व सामाजिक उत्तरदायित्व",
                            "Business Finance, MSME, Internal & International Trade" to "व्यावसायिक वित्त, MSME व अंतर्राष्ट्रीय व्यापार"
                        )
                    ),
                    SubjectUnit("Economics", "अर्थशास्त्र", "Economics $grade",
                        if (is12) listOf(
                            "Macroeconomics: National Income (GDP/GNP), Money/Banking, Budget & BoP" to "समष्टि अर्थशास्त्र: राष्ट्रीय आय, बैंकिंग, बजट व भुगतान संतुलन",
                            "Indian Economic Development: 1950–1991 Reforms, Human Capital & Rural Dev" to "भारतीय आर्थिक विकास: 1991 सुधार व ग्रामीण विकास"
                        ) else listOf(
                            "Microeconomics: Demand/Supply, Elasticity, Cost/Revenue & Market Forms" to "व्यष्टि अर्थशास्त्र: माँग-पूर्ति, लोच व बाज़ार स्वरूप",
                            "Statistics for Economics: Central Tendency, Dispersion & Correlation" to "अर्थशास्त्र सांख्यिकी: माध्य, मानक विचलन व सहसंबंध"
                        )
                    )
                )
                else -> listOf( // Arts / Humanities
                    SubjectUnit("History", "इतिहास", "Themes in History $grade",
                        if (is12) listOf(
                            "Harappan Civilisation, Kings/Farmers, Kinship & Thinkers/Buddhism" to "हड़प्पा सभ्यता, मौर्य-गुप्त काल, बौद्ध व जैन दर्शन",
                            "Travellers, Bhakti-Sufi, Vijayanagara & Mughal Agrarian Society" to "भक्ति-सूफी परंपरा, विजयनगर साम्राज्य व मुगल काल",
                            "1857 Revolt, Mahatma Gandhi & Making of the Indian Constitution" to "1857 क्रांति, गांधी युग व संविधान निर्माण"
                        ) else listOf(
                            "Writing & City Life (Mesopotamia), Roman Empire & Nomadic Empires" to "मेसोपोटामिया, रोमन साम्राज्य व यायावर साम्राज्य",
                            "Three Orders, Renaissance, Industrial Revolution & Modernisation" to "पुनर्जागरण, औद्योगिक क्रांति व आधुनिकता के मार्ग"
                        )
                    ),
                    SubjectUnit("Political Science", "राजनीति विज्ञान", "Political Science $grade",
                        if (is12) listOf(
                            "Contemporary World: Cold War, UN, Globalisation, South Asia & Environment" to "समकालीन विश्व: संयुक्त राष्ट्र, वैश्वीकरण व पर्यावरण सुरक्षा",
                            "India Since Independence: Nation Building, Emergency, Regional Aspirations" to "स्वतंत्र भारत में राजनीति: राष्ट्र निर्माण व लोकतांत्रिक संकट"
                        ) else listOf(
                            "Indian Constitution at Work: Rights, Election, Executive, Legislature, Judiciary" to "भारत का संविधान: अधिकार, चुनाव, कार्यपालिका, विधायिका, न्यायपालिका",
                            "Political Theory: Freedom, Equality, Justice, Citizenship & Secularism" to "राजनीतिक सिद्धांत: स्वतंत्रता, समानता, न्याय व धर्मनिरपेक्षता"
                        )
                    ),
                    SubjectUnit("Geography", "भूगोल", "Geography $grade",
                        if (is12) listOf(
                            "Human Geography: Population, Primary/Secondary/Tertiary Activities & Trade" to "मानव भूगोल: जनसंख्या, आर्थिक क्रियाकलाप व व्यापार",
                            "India People & Economy: Land, Water, Minerals, Planning & Transport" to "भारत लोग व अर्थव्यवस्था: संसाधन, ऊर्जा व परिवहन"
                        ) else listOf(
                            "Fundamentals of Physical Geo: Earth, Landforms, Atmosphere, Oceans" to "भौतिक भूगोल: भू-आकृतियाँ, वायुमंडल व महासागर",
                            "India Physical Environment: Drainage, Climate, Vegetation & Soils" to "भारत भौतिक पर्यावरण: अपवाह, जलवायु व मृदा"
                        )
                    ),
                    SubjectUnit("Hindi Literature", "हिंदी साहित्य", "Antra / Antral $grade", listOf(
                        "प्रमुख कवि व लेखक, काव्य शास्त्र (छंद/अलंकार/रस) एवं निबंध" to "हिंदी साहित्य इतिहास, काव्य गुण/दोष व प्रमुख रचनाएँ"
                    ))
                )
            }
        }
        else -> emptyList()
    }

    fun items(): List<StudyLibraryEntity> = buildList {
        var seq = 1
        for (board in boards) {
            for (grade in 1..12) {
                val streams = if (grade <= 10) listOf("General") else listOf("Science PCM", "Science PCB", "Commerce", "Arts")
                val level = "Class $grade"
                for (stream in streams) {
                    val subjectList = unitsFor(grade, stream)
                    for (sub in subjectList) {
                        val bookLabel = "${board.code} · ${sub.bookBase}"
                        for ((uIdx, pair) in sub.units.withIndex()) {
                            val (enText, hiText) = pair
                            val id = "sch_${board.code.lowercase()}_c${grade}_${stream.replace(" ", "").lowercase()}_${sub.subjectEn.take(3).lowercase()}_${uIdx}_$seq"
                            seq++
                            add(
                                StudyLibraryEntity(
                                    id = id,
                                    hubType = "SCHOOL",
                                    boardOrUniv = board.code,
                                    levelOrClass = level,
                                    streamOrBranch = stream,
                                    subject = sub.subjectEn,
                                    titleEn = "$level ${sub.subjectEn} · Ch ${uIdx + 1}",
                                    titleHi = "कक्षा $grade ${sub.subjectHi} · अध्याय ${uIdx + 1}",
                                    bodyEn = "$enText\n\nBoard: ${board.fullNameEn} | Prescribed Guide: ${sub.bookBase}. Read textbook summary, highlight definitions & practice end-of-chapter exercises offline.",
                                    bodyHi = "$hiText\n\nबोर्ड: ${board.fullNameHi} | पुस्तक: ${sub.bookBase}। मुख्य परिभाषाएँ याद करें और अध्याय के अंत के प्रश्न हल करें।",
                                    metaTag = bookLabel,
                                    officialUrl = board.portalUrl
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
