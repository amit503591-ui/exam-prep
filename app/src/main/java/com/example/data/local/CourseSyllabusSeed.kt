package com.example.data.local

/**
 * Syllabus & core concept study material for Certificate, Diploma, UG Degree & PG Degree courses
 * mapped to major Indian universities and boards (VMOU, RU, RTU, AKTU, IGNOU, DU, BTER, NIELIT,
 * RKCL, RGPV, GTU, MSBTE, VTU, SPPU). Links strictly to official HTTPS syllabus portals.
 */
object CourseSyllabusSeed {

    private data class UnivInfo(
        val code: String,
        val fullNameEn: String,
        val fullNameHi: String,
        val url: String
    )

    private val univMap = mapOf(
        "VMOU" to UnivInfo("VMOU", "Vardhman Mahaveer Open Univ, Kota", "वर्धमान महावीर खुला विश्वविद्यालय, कोटा", "https://www.vmou.ac.in/"),
        "RU" to UnivInfo("RU", "University of Rajasthan, Jaipur", "राजस्थान विश्वविद्यालय, जयपुर", "https://www.uniraj.ac.in/"),
        "RTU" to UnivInfo("RTU", "Rajasthan Technical Univ, Kota", "राजस्थान तकनीकी विश्वविद्यालय, कोटा", "https://www.rtu.ac.in/"),
        "BTER" to UnivInfo("BTER", "Board of Technical Edu Rajasthan", "तकनीकी शिक्षा मंडल, राजस्थान (पॉलिटेक्निक)", "https://techedu.rajasthan.gov.in/"),
        "RKCL" to UnivInfo("RKCL", "RKCL (RS-CIT Rajasthan)", "आर.के.सी.एल. (RS-CIT राजस्थान)", "https://www.rkcl.in/"),
        "NIELIT" to UnivInfo("NIELIT", "NIELIT (CCC / O-Level / A-Level)", "नाइलिट (CCC / O-Level)", "https://www.nielit.gov.in/"),
        "IGNOU" to UnivInfo("IGNOU", "Indira Gandhi National Open Univ", "इंदिरा गांधी राष्ट्रीय मुक्त विश्वविद्यालय", "https://www.ignou.ac.in/"),
        "DU" to UnivInfo("DU", "University of Delhi (NEP UGCF)", "दिल्ली विश्वविद्यालय (DU)", "https://www.du.ac.in/"),
        "AKTU" to UnivInfo("AKTU", "APJ Abdul Kalam Tech Univ, UP", "ए.के.टी.यू. उत्तर प्रदेश", "https://aktu.ac.in/"),
        "RGPV" to UnivInfo("RGPV", "RGPV Bhopal (MP)", "आर.जी.पी.वी. भोपाल", "https://www.rgpv.ac.in/"),
        "GTU" to UnivInfo("GTU", "Gujarat Technological Univ", "गुजरात टेक्नोलॉजिकल यूनिवर्सिटी", "https://www.gtu.ac.in/"),
        "MSBTE" to UnivInfo("MSBTE", "MSBTE Maharashtra Polytechnic", "एम.एस.बी.टी.ई. महाराष्ट्र", "https://msbte.org.in/"),
        "VTU" to UnivInfo("VTU", "Visvesvaraya Tech Univ, Karnataka", "वी.टी.यू. कर्नाटक", "https://vtu.ac.in/"),
        "SPPU" to UnivInfo("SPPU", "Savitribai Phule Pune Univ", "सावित्रीबाई फुले पुणे विश्वविद्यालय", "http://www.unipune.ac.in/".replace("http://", "https://"))
    )

    private data class CourseBlueprint(
        val level: String,          // Certificate, Diploma, UG Degree, PG Degree
        val courseName: String,     // e.g. "B.Tech CSE", "RS-CIT", "BCA"
        val duration: String,
        val univCodes: List<String>,
        val modules: List<Triple<String, String, String>> // (Sem/Unit, EN Topic & Core Notes, HI Core Notes)
    )

    private val blueprints = listOf(
        // === CERTIFICATE COURSES ===
        CourseBlueprint("Certificate", "RS-CIT", "3 Months", listOf("RKCL", "VMOU"), listOf(
            Triple("Unit 1–4", "Computer Basics, Hardware/Software, Windows 11 OS & File Management", "कंप्यूटर परिचय, हार्डवेयर-सॉफ्टवेयर, विंडोज़ ऑपरेटिंग सिस्टम व फ़ाइल प्रबंधन"),
            Triple("Unit 5–8", "Internet Applications, Digital Payments (UPI/AEPS/BHIM) & e-Governance (SSO/eMitra)", "इंटरनेट, डिजिटल भुगतान (UPI/BHIM) व ई-गवर्नेंस (SSO, ई-मित्र, भामाशाह/जन-आधार)"),
            Triple("Unit 9–12", "MS Word (Mail Merge, Formatting), Excel (SUM/IF/VLOOKUP/Charts) & PowerPoint", "MS Word, Excel फ़ॉर्मूले (SUM, IF, VLOOKUP) व PowerPoint प्रेजेंटेशन"),
            Triple("Unit 13–16", "Cyber Security, Malware/Phishing, IT Act 2000 & Mobile Useful Apps", "साइबर सुरक्षा, फ़िशिंग से बचाव, IT एक्ट 2000 व उपयोगी मोबाइल ऐप")
        )),
        CourseBlueprint("Certificate", "CCC (NIELIT)", "80 Hours", listOf("NIELIT"), listOf(
            Triple("Ch 1–3", "Introduction to Computer, Operating System (Ubuntu/Windows) & LibreOffice Writer", "कंप्यूटर परिचय, ऑपरेटिंग सिस्टम व LibreOffice Writer शॉर्टकट"),
            Triple("Ch 4–6", "LibreOffice Calc (Formulas, Pivot), Impress & Internet/WWW/Email Basics", "LibreOffice Calc फ़ॉर्मूले, Impress व इंटरनेट/ईमेल प्रोटोकॉल"),
            Triple("Ch 7–9", "Digital Financial Tools (NEFT/RTGS/IMPS/UPI) & Future Skills (AI/IoT/BigData/Blockchain)", "डिजिटल बैंकिंग (NEFT/RTGS/IMPS/UPI) व AI, IoT, क्लाउड परिचय")
        )),
        CourseBlueprint("Certificate", "O-Level (IT)", "1 Year (2 Sem)", listOf("NIELIT"), listOf(
            Triple("M1-R5", "IT Tools & Network Basics: OS, LibreOffice, LAN/WAN, Cyber Hygiene", "IT टूल्स व नेटवर्क बेसिक्स: OS, ऑफिस पैकेज व नेटवर्किंग"),
            Triple("M2-R5", "Web Designing & Publishing: HTML5, CSS3, JavaScript, AngularJS Basics", "वेब डिज़ाइनिंग: HTML5 टैग्स, CSS3 लेआउट व जावास्क्रिप्ट"),
            Triple("M3-R5", "Programming through Python: Data Types, Functions, File I/O & NumPy", "पायथन प्रोग्रामिंग: डेटा टाइप, फ़ंक्शन, फ़ाइल व NumPy"),
            Triple("M4-R5", "Internet of Things (IoT): Arduino, Sensors, Actuators, MQTT & Security", "IoT व एप्लिकेशन: सेंसर, Arduino, MQTT व सुरक्षा")
        )),
        CourseBlueprint("Certificate", "Tally Prime & GST", "3 Months", listOf("RKCL", "IGNOU"), listOf(
            Triple("Module 1", "Company Creation, Groups, Ledgers, Voucher Entry (Contra/Payment/Receipt/Journal)", "कंपनी बनाना, लेजर, वाउचर एंट्री (F4–F9) व शॉर्टकट"),
            Triple("Module 2", "Inventory Management, Godowns, Units & Purchase/Sales Orders", "इन्वेंटरी प्रबंधन, गोदाम, बैच व क्रय-विक्रय ऑर्डर"),
            Triple("Module 3", "GST (CGST/SGST/IGST), HSN/SAC Codes, GSTR-1/3B, TDS & Payroll", "GST गणना, HSN कोड, GSTR-1/3B रिटर्न व TDS/पेरोल")
        )),
        CourseBlueprint("Certificate", "Cyber Security & Ethics", "6 Months", listOf("IGNOU", "NIELIT"), listOf(
            Triple("Module 1", "CIA Triad, Threats, Trojans, Ransomware, Zero-Day & Social Engineering", "CIA ट्रायड, मैलवेयर, रैनसमवेयर व सोशल इंजीनियरिंग"),
            Triple("Module 2", "Network Security: Firewalls, IDS/IPS, VPN, TLS 1.3 & OWASP Top 10", "नेटवर्क सुरक्षा: फ़ायरवॉल, VPN, TLS व OWASP Top 10")
        )),

        // === DIPLOMA COURSES ===
        CourseBlueprint("Diploma", "Polytechnic CSE", "3 Years (6 Sem)", listOf("BTER", "MSBTE", "GTU", "RGPV"), listOf(
            Triple("Sem 1", "Applied Maths I, Physics, Chemistry, Engineering Graphics & C Basics", "अनुप्रयुक्त गणित-I, भौतिकी, रसायन, ग्राफ़िक्स व C प्रोग्रामिंग"),
            Triple("Sem 2", "Applied Maths II, Digital Electronics, Web Dev (HTML/CSS) & C++ OOPs", "गणित-II, डिजिटल इलेक्ट्रॉनिक्स, HTML/CSS व C++ OOPs"),
            Triple("Sem 3", "Data Structures (Array/Stack/Queue/Tree), DBMS (SQL/ER), OS & Computer Arch", "डेटा स्ट्रक्चर, DBMS (SQL/ER), ऑपरेटिंग सिस्टम व आर्किटेक्चर"),
            Triple("Sem 4", "Computer Networks (OSI/TCP-IP), Java Programming, Software Engg & Python", "कंप्यूटर नेटवर्क (OSI/TCP-IP), जावा, सॉफ्टवेयर इंजीनियरिंग व पायथन"),
            Triple("Sem 5", "PHP/MySQL Web Tech, Microprocessors (8086), Android App Dev & Cloud", "PHP/MySQL वेब टेक, 8086 माइक्रोप्रोसेसर व एंड्रॉइड विकास"),
            Triple("Sem 6", "Information Security, Machine Learning Basics, Major Project & Seminar", "सूचना सुरक्षा, ML परिचय, प्रमुख प्रोजेक्ट व सेमिनार")
        )),
        CourseBlueprint("Diploma", "Polytechnic Civil", "3 Years (6 Sem)", listOf("BTER", "MSBTE", "GTU"), listOf(
            Triple("Sem 1–2", "Engg Maths, Applied Mechanics, Building Construction & Surveying I", "इंजी. गणित, अनुप्रयुक्त यांत्रिकी, भवन निर्माण व सर्वेक्षण-I"),
            Triple("Sem 3–4", "Strength of Materials, Hydraulics, Concrete Technology & RCC Design", "पदार्थों की सामर्थ्य, हाइड्रोलिक्स, कंक्रीट टेक व RCC डिज़ाइन"),
            Triple("Sem 5–6", "Transportation/Highway Engg, Environmental Engg, Estimation & Costing", "परिवहन व राजमार्ग, पर्यावरण इंजी., आकलन व लागत")
        )),
        CourseBlueprint("Diploma", "Polytechnic Electrical", "3 Years (6 Sem)", listOf("BTER", "MSBTE", "GTU"), listOf(
            Triple("Sem 1–2", "Electrical Circuits (KCL/KVL/Thevenin), Analog Electronics & Workshop", "विद्युत परिपथ (KCL/KVL), एनालॉग इलेक्ट्रॉनिक्स व वर्कशॉप"),
            Triple("Sem 3–4", "Electrical Machines (DC/Transformer/Induction), Power Generation & Measurements", "विद्युत मशीनें (ट्रांसफार्मर/मोटर), शक्ति उत्पादन व मापन"),
            Triple("Sem 5–6", "Switchgear & Protection, Power Electronics, PLC/SCADA & Solar Systems", "स्विचगियर सुरक्षा, पावर इलेक्ट्रॉनिक्स, PLC/SCADA व सौर ऊर्जा")
        )),
        CourseBlueprint("Diploma", "Polytechnic Mechanical", "3 Years (6 Sem)", listOf("BTER", "MSBTE", "RGPV"), listOf(
            Triple("Sem 1–2", "Engineering Drawing, Thermodynamics, Fluid Mechanics & Manufacturing", "इंजी. ड्राइंग, ऊष्मागतिकी, तरल यांत्रिकी व विनिर्माण"),
            Triple("Sem 3–4", "Theory of Machines, Metrology, IC Engines & Heat Transfer", "मशीन सिद्धांत, मापिकी, IC इंजन व ऊष्मा अंतरण"),
            Triple("Sem 5–6", "CAD/CAM, CNC Machining, Industrial Engg & Refrigeration/AC", "CAD/CAM, CNC मशीनिंग, औद्योगिक इंजी. व प्रशीतन")
        )),
        CourseBlueprint("Diploma", "D.Pharm (Pharmacy)", "2 Years", listOf("BTER", "MSBTE", "RGPV"), listOf(
            Triple("Year 1", "Pharmaceutics, Pharmaceutical Chemistry, Pharmacognosy, Human Anatomy & Social Pharmacy", "फार्मास्यूटिक्स, फार्मा रसायन, मानव शरीर रचना व सामाजिक फार्मेसी"),
            Triple("Year 2", "Pharmacology, Community Pharmacy, Biochemistry, Pharmacotherapeutics & Hospital Pharmacy", "फार्माकोलॉजी, जैव रसायन, क्लिनिकल व अस्पताल फार्मेसी")
        )),
        CourseBlueprint("Diploma", "D.El.Ed / BSTC", "2 Years", listOf("VMOU", "IGNOU"), listOf(
            Triple("Year 1", "Childhood & Development, Education in Contemporary India, Pedagogy of Hindi/Math/EVS", "बाल विकास, समकालीन शिक्षा व हिंदी/गणित/पर्यावरण शिक्षणशास्त्र"),
            Triple("Year 2", "Cognition & Learning, School Culture, Inclusive Education, Internship & Action Research", "अधिगम, विद्यालय संस्कृति, समावेशी शिक्षा व इंटर्नशिप")
        )),
        CourseBlueprint("Diploma", "PGDCA", "1 Year (2 Sem)", listOf("VMOU", "IGNOU", "RGPV"), listOf(
            Triple("Sem 1", "IT Fundamentals, PC Packages, MS Access/SQL DBMS & C Programming", "IT आधार, ऑफिस पैकेज, DBMS/SQL व C प्रोग्रामिंग"),
            Triple("Sem 2", "Object Oriented Java/Python, Web Design, Networks & Project Work", "OOPs जावा/पायथन, वेब डिज़ाइन, नेटवर्क व प्रोजेक्ट")
        )),

        // === UG DEGREE COURSES ===
        CourseBlueprint("UG Degree", "B.Tech CSE", "4 Years (8 Sem)", listOf("RTU", "AKTU", "VTU", "GTU", "RGPV"), listOf(
            Triple("Sem 1–2", "Engg Maths I-II, Physics, Basic Electrical, Programming in C, Engg Graphics", "गणित I-II, भौतिकी, बेसिक इलेक्ट्रिकल, C प्रोग्रामिंग व ड्राइंग"),
            Triple("Sem 3", "DSA (Trees/Graphs/Heaps), Digital Electronics, Discrete Maths & OOPs (Java/C++)", "डेटा स्ट्रक्चर (ट्री/ग्राफ़), डिजिटल इलेक्ट्रॉनिक्स, विविक्त गणित व OOPs"),
            Triple("Sem 4", "Computer Organisation (COA), Operating Systems, Theory of Computation & DBMS", "कंप्यूटर संगठन, ऑपरेटिंग सिस्टम, TOC व DBMS"),
            Triple("Sem 5", "Design & Analysis of Algorithms (DAA), Computer Networks, Compiler Design & Software Engg", "एल्गोरिथ्म विश्लेषण, कंप्यूटर नेटवर्क, कंपाइलर व SE"),
            Triple("Sem 6", "Artificial Intelligence, Machine Learning, Distributed Systems & Web Tech", "कृत्रिम बुद्धिमत्ता (AI), मशीन लर्निंग, वितरित सिस्टम व वेब टेक"),
            Triple("Sem 7–8", "Cloud Computing, Cyber Security, Big Data, IoT, Research Seminar & Capstone Project", "क्लाउड कंप्यूटिंग, साइबर सुरक्षा, बिग डेटा व अंतिम प्रोजेक्ट")
        )),
        CourseBlueprint("UG Degree", "B.Tech ECE", "4 Years (8 Sem)", listOf("RTU", "AKTU", "VTU", "GTU"), listOf(
            Triple("Sem 3–4", "Signals & Systems, Analog/Digital Circuits, EMT & Network Theory", "सिग्नल व सिस्टम, एनालॉग/डिजिटल सर्किट व विद्युत चुंबकत्व"),
            Triple("Sem 5–6", "Analog/Digital Communication, Microcontrollers (8051/ARM), DSP & Control Systems", "संचार प्रणाली, माइक्रोकंट्रोलर, DSP व नियंत्रण प्रणाली"),
            Triple("Sem 7–8", "VLSI Design, Optical Fiber, Wireless 5G & Embedded Systems Project", "VLSI डिज़ाइन, ऑप्टिकल फ़ाइबर, 5G व एम्बेडेड प्रोजेक्ट")
        )),
        CourseBlueprint("UG Degree", "BCA", "3 Years (6 Sem)", listOf("VMOU", "RU", "IGNOU", "DU", "SPPU"), listOf(
            Triple("Sem 1", "Computer Fundamentals, C Programming, Discrete Maths & Office Automation", "कंप्यूटर मूल बातें, C प्रोग्रामिंग व विविक्त गणित"),
            Triple("Sem 2", "Data Structures, Digital Logic, Business Accounting & C++ OOPs", "डेटा स्ट्रक्चर, डिजिटल लॉजिक व C++ OOPs"),
            Triple("Sem 3", "DBMS (SQL/Normalisation), Operating Systems, Java & Software Engineering", "DBMS (SQL/नॉर्मलाइजेशन), OS, जावा व सॉफ्टवेयर इंजी."),
            Triple("Sem 4", "Computer Networks, Web Technologies (HTML/CSS/JS/PHP), Computer Graphics", "कंप्यूटर नेटवर्क, वेब टेक (PHP/JS) व ग्राफ़िक्स"),
            Triple("Sem 5", "Python Programming, AI/Data Mining, Cloud Computing & Cyber Security", "पायथन, AI/डेटा माइनिंग, क्लाउड व साइबर सुरक्षा"),
            Triple("Sem 6", "Android/Mobile Dev, E-Commerce, Software Testing & Major Project", "मोबाइल ऐप, ई-कॉमर्स, टेस्टिंग व मुख्य प्रोजेक्ट")
        )),
        CourseBlueprint("UG Degree", "B.Sc (PCM / CS)", "3 Years (6 Sem)", listOf("RU", "VMOU", "DU", "IGNOU", "SPPU"), listOf(
            Triple("Year 1", "Mechanics, Optics, Atomic/Inorganic/Organic Chem, Calculus, Algebra & 3D Geo", "यांत्रिकी, प्रकाशिकी, रसायन विज्ञान, कलन व बीजगणित"),
            Triple("Year 2", "Thermodynamics, Electromagnetism, Physical Chem, Differential Eq & Real Analysis", "ऊष्मागतिकी, विद्युत चुंबकत्व, अवकल समीकरण व वास्तविक विश्लेषण"),
            Triple("Year 3", "Quantum Mechanics, Nuclear Physics, Spectroscopy, Linear Algebra & Complex Analysis", "क्वांटम यांत्रिकी, नाभिकीय भौतिकी, रैखिक बीजगणित व सम्मिश्र विश्लेषण")
        )),
        CourseBlueprint("UG Degree", "B.Com", "3 Years (6 Sem)", listOf("RU", "VMOU", "DU", "IGNOU", "SPPU"), listOf(
            Triple("Year 1", "Financial Accounting, Business Law, Micro/Macro Economics & Management", "वित्तीय लेखांकन, व्यावसायिक विधि, अर्थशास्त्र व प्रबंधन"),
            Triple("Year 2", "Corporate Accounting, Cost Accounting, Income Tax Law & Company Law", "निगम लेखांकन, लागत लेखांकन, आयकर व कंपनी विधि"),
            Triple("Year 3", "Auditing, GST & Indirect Taxes, Financial Management & Banking/Insurance", "अंकेक्षण (Auditing), GST, वित्तीय प्रबंधन व बैंकिंग")
        )),
        CourseBlueprint("UG Degree", "BA (History / Polity / Econ)", "3 Years (6 Sem)", listOf("RU", "VMOU", "DU", "IGNOU", "SPPU"), listOf(
            Triple("Year 1", "Ancient & Medieval India, Political Theory, Micro Economics & Hindi/English Lit", "प्राचीन व मध्यकालीन भारत, राजनीतिक सिद्धांत व व्यष्टि अर्थशास्त्र"),
            Triple("Year 2", "Modern Indian History, Indian Constitution, Public Admin & Macro Economics", "आधुनिक भारत, भारतीय संविधान, लोक प्रशासन व समष्टि अर्थशास्त्र"),
            Triple("Year 3", "World History, International Relations, Indian Economy & Research Methodology", "विश्व इतिहास, अंतर्राष्ट्रीय संबंध व भारतीय अर्थव्यवस्था")
        )),
        CourseBlueprint("UG Degree", "BBA", "3 Years (6 Sem)", listOf("RU", "IGNOU", "DU", "SPPU"), listOf(
            Triple("Year 1–2", "Principles of Management, OB, Marketing, HRM, Business Stats & Financial Mgmt", "प्रबंधन, विपणन, मानव संसाधन, सांख्यिकी व वित्तीय प्रबंधन"),
            Triple("Year 3", "Strategic Management, Operations, Entrepreneurship, Business Analytics & Project", "रणनीतिक प्रबंधन, उद्यमिता व बिजनेस एनालिटिक्स")
        )),
        CourseBlueprint("UG Degree", "B.Ed", "2 Years (4 Sem)", listOf("VMOU", "RU", "IGNOU", "DU"), listOf(
            Triple("Sem 1–2", "Childhood & Growing Up, Contemporary India, Learning & Teaching, Pedagogy Subjects", "बाल्यावस्था, समकालीन भारत, अधिगम-शिक्षण व विषय शिक्षणशास्त्र"),
            Triple("Sem 3–4", "Knowledge & Curriculum, Assessment for Learning, Inclusive School, Internship & ICT", "पाठ्यचर्या, अधिगम आकलन, समावेशी विद्यालय व ICT")
        )),
        CourseBlueprint("UG Degree", "LLB (3 Year)", "3 Years (6 Sem)", listOf("RU", "DU", "SPPU"), listOf(
            Triple("Year 1", "Constitutional Law I-II, Law of Contracts, Torts, Family Law (Hindu/Muslim) & BNS Intro", "संवैधानिक विधि, संविदा, अपकृत्य, पारिवारिक विधि व BNS"),
            Triple("Year 2–3", "Jurisprudence, CPC, BNSS, BSA (Evidence), Administrative, Company & Cyber Law", "विधिशास्त्र, CPC, BNSS, BSA साक्ष्य, प्रशासनिक व साइबर विधि")
        )),

        // === PG DEGREE COURSES ===
        CourseBlueprint("PG Degree", "MCA", "2 Years (4 Sem)", listOf("RTU", "AKTU", "IGNOU", "VTU", "DU"), listOf(
            Triple("Sem 1", "Discrete Structures, Advanced DSA, Operating Systems & RDBMS (SQL/PL-SQL)", "विविक्त संरचना, उन्नत DSA, OS व RDBMS (PL-SQL)"),
            Triple("Sem 2", "Design & Analysis of Algorithms, Computer Networks, Full-Stack Web & OOPs", "एल्गोरिथ्म, नेटवर्क, फुल-स्टैक वेब व सॉफ्टवेयर आर्किटेक्चर"),
            Triple("Sem 3", "AI & Machine Learning, Data Science, Cloud/DevOps & Cyber Forensics", "AI/ML, डेटा साइंस, क्लाउड/DevOps व साइबर फॉरेंसिक"),
            Triple("Sem 4", "Major Industry Dissertation, Research Publication & Viva Voce", "प्रमुख उद्योग शोध-प्रबंध (Dissertation) व मौखिक परीक्षा")
        )),
        CourseBlueprint("PG Degree", "MBA", "2 Years (4 Sem)", listOf("RTU", "AKTU", "IGNOU", "DU", "SPPU"), listOf(
            Triple("Sem 1–2", "Managerial Economics, Accounting, OB, Marketing, Finance, HR & Quantitative Methods", "प्रबंधकीय अर्थशास्त्र, लेखांकन, विपणन, वित्त, HR व मात्रात्मक विधियाँ"),
            Triple("Sem 3–4", "Specialisations (Finance/Marketing/HR/IT), Strategic Mgmt, Ethics & Summer Project", "विशेषज्ञता (वित्त/विपणन/HR/IT), रणनीतिक प्रबंधन व प्रोजेक्ट")
        )),
        CourseBlueprint("PG Degree", "M.Sc CS / IT", "2 Years (4 Sem)", listOf("VMOU", "RU", "DU", "SPPU"), listOf(
            Triple("Sem 1–2", "Advanced Algorithms, DBMS Internals, Compiler, Networking & Theory of Computation", "उन्नत एल्गोरिथ्म, DBMS, कंपाइलर, नेटवर्किंग व TOC"),
            Triple("Sem 3–4", "Deep Learning, Big Data Analytics, Cryptography, Cloud Native & Thesis", "डीप लर्निंग, बिग डेटा, क्रिप्टोग्राफी व शोध-प्रबंध")
        )),
        CourseBlueprint("PG Degree", "M.Com / MA", "2 Years (4 Sem)", listOf("VMOU", "RU", "IGNOU", "DU"), listOf(
            Triple("Sem 1–2", "Core Theory, Research Methodology, Quantitative Tools & Discipline Electives", "मुख्य सिद्धांत, शोध प्रविधि, सांख्यिकी व ऐच्छिक विषय"),
            Triple("Sem 3–4", "Advanced Policy/Applied Papers, Dissertation & Seminar Presentation", "उन्नत नीति/अनुप्रयोग पत्र, शोध-प्रबंध व सेमिनार")
        ))
    )

    fun items(): List<StudyLibraryEntity> = buildList {
        var seq = 1
        for (bp in blueprints) {
            for (uCode in bp.univCodes) {
                val u = univMap[uCode] ?: continue
                for ((mIdx, mod) in bp.modules.withIndex()) {
                    val (semLabel, enBody, hiBody) = mod
                    val id = "crs_${uCode.lowercase()}_${bp.courseName.replace(Regex("[^A-Za-z0-9]"), "").lowercase()}_${mIdx}_$seq"
                    seq++
                    add(
                        StudyLibraryEntity(
                            id = id,
                            hubType = "COURSE",
                            boardOrUniv = u.code,
                            levelOrClass = bp.level,
                            streamOrBranch = bp.courseName,
                            subject = semLabel,
                            titleEn = "${bp.courseName} · $semLabel (${u.code})",
                            titleHi = "${bp.courseName} · $semLabel (${u.code})",
                            bodyEn = "$enBody\n\nUniversity/Board: ${u.fullNameEn}\nDuration: ${bp.duration} | Track: ${bp.level}",
                            bodyHi = "$hiBody\n\nविश्वविद्यालय/बोर्ड: ${u.fullNameHi}\nअवधि: ${bp.duration} | स्तर: ${bp.level}",
                            metaTag = "${bp.level} · ${bp.duration} · ${u.code}",
                            officialUrl = u.url
                        )
                    )
                }
            }
        }
    }
}
