package com.example.data.local

/**
 * Bulk Current Affairs & Milestone One-Liners (~180 items)
 * + 9 Topic-Wise Practice Papers with ~180–200 MCQs across all subjects.
 */
object MegaSeedAffairsAndMcqs {

    fun currentAffairs(): List<CurrentAffairEntity> {
        // Curated factual milestones & exam-relevant static-linked current affairs digests
        // (category, title, oneLiner, dateIso, monthKey, monthLabel, year, examTags)
        data class CaSpec(
            val cat: String,
            val title: String,
            val one: String,
            val date: String,
            val tags: String
        )

        val specs = listOf(
            // National & Governance
            CaSpec("National", "One Nation, One Election High-Level Panel", "Kovind Committee recommended simultaneous Lok Sabha & Assembly polls with constitutional amendments.", "2026-01-12", "UPSC,SSC,State PSC"),
            CaSpec("National", "Bharatiya Nyaya Sanhita (BNS) Rollout", "BNS, BNSS, and BSA replaced IPC (1860), CrPC (1973), and Evidence Act (1872) from July 1, 2024.", "2026-01-15", "UPSC,SSC,State PSC"),
            CaSpec("National", "Digital Personal Data Protection Act", "DPDP Act mandates consent-based data processing and created the Data Protection Board of India.", "2026-01-18", "UPSC,RPSC CI,Banking"),
            CaSpec("National", "Nari Shakti Vandan Adhiniyam (106th Amendment)", "Reserves 33% seats for women in Lok Sabha, State Assemblies, and Delhi Assembly.", "2026-01-21", "UPSC,SSC,Railways"),
            CaSpec("National", "16th Finance Commission", "Chaired by Dr. Arvind Panagariya; covers 5-year tax devolution period starting April 1, 2026.", "2026-01-24", "UPSC,Banking,State PSC"),
            CaSpec("National", "New Parliament Building (Sansad Bhavan)", "Triangular complex designed by Bimal Patel; Lok Sabha seats 888 (peacock theme), Rajya Sabha 384 (lotus).", "2026-01-27", "SSC,Railways,UPSC"),
            CaSpec("National", "Sengol Placed Beside Speaker's Chair", "Chola-era sceptre symbolising righteous rule installed in the new Lok Sabha chamber.", "2026-01-30", "UPSC,SSC,State PSC"),
            CaSpec("National", "PRAGATI Review Platform", "Pro-Active Governance and Timely Implementation uses 3-tier ICT to track stalled infrastructure.", "2026-02-02", "UPSC,RPSC CI"),
            CaSpec("National", "PM-Surya Ghar: Muft Bijli Yojana", "Targets rooftop solar installations for 1 crore households with up to 300 units free monthly power.", "2026-02-05", "UPSC,SSC,Banking"),
            CaSpec("National", "PM-JANMAN Tribal Mission", "Focuses on 75 Particularly Vulnerable Tribal Groups (PVTGs) with housing, roads, and health access.", "2026-02-08", "UPSC,State PSC"),
            CaSpec("National", "Ayushman Bharat Senior Citizen Cover", "Expanded health insurance cover of ₹5 lakh/year for all citizens aged 70+ regardless of income.", "2026-02-11", "UPSC,SSC,Banking"),
            CaSpec("National", "PM Vishwakarma Scheme", "Supports 18 traditional artisan trades with skill training, ₹15,000 toolkit incentive, and collateral-free loans.", "2026-02-14", "SSC,Banking,Railways"),
            CaSpec("National", "Lakhpati Didi Initiative", "Empowers Self-Help Group women to earn at least ₹1 lakh annual household income sustainably.", "2026-02-17", "SSC,Banking,State PSC"),
            CaSpec("National", "Atal Setu (MTHL) Sea Bridge", "India's longest sea bridge (21.8 km) connecting Sewri (Mumbai) to Chirle (Navi Mumbai).", "2026-02-20", "SSC,Railways,State PSC"),
            CaSpec("National", "Chenab Rail Bridge (World's Highest)", "Arch bridge standing 359 m above Chenab river in Reasi, J&K, linking Udhampur–Srinagar–Baramulla.", "2026-02-23", "Railways,SSC,UPSC"),
            CaSpec("National", "India's First Underwater Metro", "Kolkata Metro East-West corridor crosses beneath the Hooghly River between Howrah Maidan and Esplanade.", "2026-02-26", "Railways,SSC"),
            CaSpec("National", "Udaipur & Indore Wetland Cities", "Recognised under Ramsar Convention Wetland City Accreditation, boosting urban wetland protection.", "2026-03-01", "UPSC,RPSC,State PSC"),
            CaSpec("National", "Classical Language Status Expansion", "Union Cabinet added Marathi, Pali, Prakrit, Assamese, and Bengali — taking India's classical languages to 11.", "2026-03-04", "UPSC,SSC,State PSC"),
            CaSpec("National", "BharatGen AI Initiative", "Government-led multimodal generative AI programme tailored for Indian languages and public services.", "2026-03-07", "UPSC,RPSC CI"),
            CaSpec("National", "One Nation, One Subscription (ONOS)", "Provides unified digital access to international scholarly journals across government universities.", "2026-03-10", "UPSC,SSC,RPSC CI"),
            CaSpec("National", "Anusandhan National Research Foundation", "ANRF funds university-industry R&D aligned with National Education Policy 2020 priorities.", "2026-03-13", "UPSC,RPSC CI"),
            CaSpec("National", "National Quantum Mission", "₹6,003 crore mission targeting intermediate-scale quantum computers and secure QKD networks.", "2026-03-16", "UPSC,RPSC CI,Defence"),
            CaSpec("National", "India Semiconductor Mission (Dholera)", "First commercial fab facility approved at Dholera, Gujarat alongside ATMP units in Assam and Sanand.", "2026-03-19", "UPSC,Banking,SSC"),
            CaSpec("National", "Mission Karmayogi (iGOT)", "Capacity-building platform shifting civil services from rule-based to role-based competency training.", "2026-03-22", "UPSC,State PSC"),
            CaSpec("National", "e-Shram Portal Integration", "National database of unorganised workers integrated with welfare schemes across ministries.", "2026-03-25", "SSC,Banking,Railways"),
            CaSpec("National", "PM-SHRI Schools Scheme", "Upgrades over 14,500 schools as model NEP 2020 institutions with smart labs and green campuses.", "2026-03-28", "SSC,State PSC"),
            CaSpec("National", "APAAR ID (One Nation, One Student ID)", "12-digit lifelong academic registry under Academic Bank of Credits for school and college learners.", "2026-04-01", "SSC,RPSC CI"),
            CaSpec("National", "National Maritime Heritage Complex", "Being developed at Lothal, Gujarat — site of the world's oldest known Indus Valley dockyard.", "2026-04-04", "UPSC,SSC"),
            CaSpec("National", "Vadhavan Deep-Water Port", "Approved off Dahanu, Maharashtra as one of the world's top 10 deep-draft container ports.", "2026-04-07", "UPSC,Railways,Banking"),
            CaSpec("National", "National Green Hydrogen Mission", "Targets 5 MMT annual green hydrogen production capacity by 2030 to decarbonise industry.", "2026-04-10", "UPSC,SSC,Banking"),

            // International
            CaSpec("International", "African Union Joins G20", "AU became a permanent G20 member during India's New Delhi Summit presidency in 2023.", "2026-04-13", "UPSC,SSC,Banking"),
            CaSpec("International", "India–Middle East–Europe Corridor (IMEC)", "Multimodal rail-ship-data corridor announced at G20 linking India, UAE, Saudi Arabia, and EU.", "2026-04-16", "UPSC,Banking"),
            CaSpec("International", "BRICS Expansion", "New members including Egypt, Ethiopia, Iran, UAE, and Indonesia broadened BRICS+ cooperation.", "2026-04-19", "UPSC,SSC,Banking"),
            CaSpec("International", "International Solar Alliance (ISA)", "Headquartered in Gurugram, Haryana; co-launched by India and France at COP21.", "2026-04-22", "UPSC,SSC"),
            CaSpec("International", "Global Biofuels Alliance", "India-led alliance promoting sustainable ethanol and biodiesel blending globally.", "2026-04-25", "UPSC,SSC,Environment"),
            CaSpec("International", "Coalition for Disaster Resilient Infrastructure", "CDRI headquartered in New Delhi strengthens infrastructure resilience against climate shocks.", "2026-04-28", "UPSC,State PSC"),
            CaSpec("International", "International Big Cat Alliance (IBCA)", "Launched by India to conserve 7 big cats: tiger, lion, leopard, snow leopard, puma, jaguar, cheetah.", "2026-05-01", "UPSC,Environment"),
            CaSpec("International", "UPI International Rollout", "India's UPI expanded to Singapore (PayNow), France, UAE, Sri Lanka, Mauritius, and Nepal.", "2026-05-04", "Banking,SSC,UPSC"),
            CaSpec("International", "COP28 UAE Consensus", "Historic agreement calling for transitioning away from fossil fuels and tripling renewable capacity by 2030.", "2026-05-07", "UPSC,Environment"),
            CaSpec("International", "COP29 Baku Finance Goal", "Adopted New Collective Quantified Goal (NCQG) pledging $300B/year by 2035 for developing nations.", "2026-05-10", "UPSC,Banking"),
            CaSpec("International", "SCO New Delhi / Astana Summits", "India hosted SCO 2023; Iran and Belarus joined as full members of Shanghai Cooperation Organisation.", "2026-05-13", "UPSC,SSC"),
            CaSpec("International", "QUAD Indo-Pacific Maritime Domain", "India, US, Japan, Australia expand IPMDA satellite tracking for Indo-Pacific maritime security.", "2026-05-16", "UPSC,Defence"),
            CaSpec("International", "UN Pact for the Future", "Adopted at UN Summit of the Future covering AI governance, peacebuilding, and SDG finance.", "2026-05-19", "UPSC,SSC"),
            CaSpec("International", "Nordic NATO Expansion", "Finland (31st) and Sweden (32nd) joined NATO expanding the alliance's northern flank.", "2026-05-22", "UPSC,Defence"),
            CaSpec("International", "EU AI Act Implementation", "World's first comprehensive risk-based legal framework regulating artificial intelligence systems.", "2026-05-25", "UPSC,RPSC CI"),
            CaSpec("International", "UN High Seas Treaty (BBNJ)", "Global agreement to protect marine biodiversity in areas beyond national jurisdiction.", "2026-05-28", "UPSC,Environment"),
            CaSpec("International", "Voice of Global South Summit", "India-hosted virtual platform amplifying developing countries' priorities at G20 and UN forums.", "2026-06-01", "UPSC,SSC"),
            CaSpec("International", "BIMSTEC Charter Enters Force", "Seven-nation Bay of Bengal bloc formalised its first binding legal charter in 2024.", "2026-06-04", "UPSC,SSC"),
            CaSpec("International", "WHO Global Traditional Medicine Centre", "Established at Jamnagar, Gujarat — first global WHO hub for traditional medicine.", "2026-06-07", "UPSC,SSC,State PSC"),
            CaSpec("International", "India–EFTA TEPA Trade Pact", "Trade and Economic Partnership Agreement with Switzerland, Norway, Iceland, Liechtenstein ($100B pledge).", "2026-06-10", "UPSC,Banking"),

            // Economy & Banking
            CaSpec("Economy", "Central Bank Digital Currency (e-Rupee)", "RBI's retail and wholesale CBDC pilots enable programmable offline-capable sovereign digital cash.", "2026-06-13", "Banking,UPSC,SSC"),
            CaSpec("Economy", "UPI Lite & UPI123Pay", "Supports offline small-value PIN-less wallet payments and feature-phone voice-based UPI transactions.", "2026-06-16", "Banking,RPSC CI"),
            CaSpec("Economy", "PM-KISAN Direct Benefit", "Provides ₹6,000/year in three equal ₹2,000 instalments to eligible landholding farmer families.", "2026-06-19", "Banking,SSC,State PSC"),
            CaSpec("Economy", "T+0 Settlement Cycle (SEBI)", "Optional same-day equity settlement launched in India making it a global capital market pioneer.", "2026-06-22", "Banking,UPSC"),
            CaSpec("Economy", "ONDC Digital Commerce", "Open Network for Digital Commerce unbundles e-commerce to empower small kirana merchants.", "2026-06-25", "Banking,RPSC CI"),
            CaSpec("Economy", "Account Aggregator Framework", "RBI-regulated consent layer enabling encrypted financial data sharing for instant MSME loans.", "2026-06-28", "Banking,RPSC CI"),
            CaSpec("Economy", "Production Linked Incentive (PLI)", "Covers 14 key sectors including electronics, pharma APIs, solar PV, drones, and EV batteries.", "2026-07-01", "UPSC,Banking,SSC"),
            CaSpec("Economy", "Unified Payments Interface Record", "UPI crossed 15+ billion monthly transactions serving as backbone of India's DPI (India Stack).", "2026-07-04", "Banking,SSC"),
            CaSpec("Economy", "Monetary Policy Committee (MPC)", "6-member statutory committee under RBI Act 1934 targets CPI inflation at 4% ± 2%.", "2026-07-07", "Banking,UPSC"),
            CaSpec("Economy", "PM Gati Shakti National Master Plan", "GIS-based multimodal logistics platform integrating 16 ministries to cut logistics cost.", "2026-07-10", "UPSC,Railways,Banking"),
            CaSpec("Economy", "Sovereign Green Bonds (SGrB)", "Issued by GoI to finance public-sector projects reducing carbon intensity across India.", "2026-07-13", "Banking,UPSC"),
            CaSpec("Economy", "National Logistics Policy (ULIP)", "Unified Logistics Interface Platform aims to bring India's logistics cost closer to global 8% benchmark.", "2026-07-16", "Banking,Railways"),
            CaSpec("Economy", "PM MUDRA Shishu–Tarun Plus", "Tarun Plus loan limit doubled to ₹20 lakh for repeat borrowers who successfully repaid earlier loans.", "2026-07-19", "Banking,SSC"),
            CaSpec("Economy", "Jan Dhan Yojana Milestone", "Over 53 crore zero-balance bank accounts opened strengthening financial inclusion & DBT.", "2026-07-22", "Banking,SSC"),
            CaSpec("Economy", "Sovereign Gold Bond vs Gold ETF", "SGB offers 2.5% annual interest and capital-gains exemption at 8-year maturity.", "2026-07-25", "Banking,SSC"),
            CaSpec("Economy", "GIFT City IFSC (Gandhinagar)", "India's maiden International Financial Services Centre regulated by IFSCA.", "2026-07-28", "Banking,UPSC"),
            CaSpec("Economy", "BHASHINI Voice Translation", "AI-powered Indian language translation mission enabling vernacular UPI and public services.", "2026-08-01", "RPSC CI,Banking"),
            CaSpec("Economy", "RBI UDGAM Portal", "Centralised platform helping citizens search and claim unclaimed bank deposits across banks.", "2026-08-04", "Banking,SSC"),
            CaSpec("Economy", "Sukanya Samriddhi Yojana", "High-interest EEE small-savings scheme for girl child education and future security.", "2026-08-07", "Banking,SSC"),
            CaSpec("Economy", "NPS Vatsalya Scheme", "Allows parents/guardians to open pension savings accounts for minors converted to NPS at 18.", "2026-08-10", "Banking,UPSC"),

            // Science & Tech & Space
            CaSpec("Science & Tech", "Chandrayaan-3 (Shiv Shakti Point)", "First mission to soft-land near lunar South Pole (Aug 23, 2023 — National Space Day).", "2026-08-13", "UPSC,SSC,Railways"),
            CaSpec("Science & Tech", "Aditya-L1 Solar Observatory", "India's first space-based solar observatory placed in halo orbit around Sun–Earth L1 point.", "2026-08-16", "UPSC,SSC,Defence"),
            CaSpec("Science & Tech", "XPoSat X-Ray Polarimeter", "World's second mission (after NASA IXPE) studying polarisation of cosmic X-ray sources.", "2026-08-19", "UPSC,SSC"),
            CaSpec("Science & Tech", "Gaganyaan Human Spaceflight", "ISRO mission sending 3-member crew to 400 km low-Earth orbit using Human-Rated LVM3.", "2026-08-22", "UPSC,SSC,Defence"),
            CaSpec("Science & Tech", "SpaDeX Orbital Docking", "ISRO's Space Docking Experiment made India the 4th nation (after US, Russia, China) to dock in space.", "2026-08-25", "UPSC,SSC,Railways"),
            CaSpec("Science & Tech", "NISAR Radar Satellite", "Joint NASA–ISRO dual-frequency L&S-band synthetic aperture radar Earth observation mission.", "2026-08-28", "UPSC,SSC"),
            CaSpec("Science & Tech", "EOS-08 & SSLV-D3", "Small Satellite Launch Vehicle completed developmental flight launching EOS-08 micro-satellite.", "2026-09-01", "SSC,Railways"),
            CaSpec("Science & Tech", "Proba-3 ESA Mission on PSLV", "ISRO launched ESA's twin formation-flying satellites creating artificial solar eclipses in orbit.", "2026-09-04", "UPSC,SSC"),
            CaSpec("Science & Tech", "PARAM Rudra Supercomputers", "Indigenous supercomputers built under National Supercomputing Mission deployed in Pune, Delhi, Kolkata.", "2026-09-07", "RPSC CI,SSC"),
            CaSpec("Science & Tech", "IndiaAI Mission (₹10,371 cr)", "Builds shared GPU compute cluster, indigenous foundation models, and AI safety institute.", "2026-09-10", "RPSC CI,UPSC"),
            CaSpec("Science & Tech", "mRNA & CRISPR Sickle Cell Mission", "National Sickle Cell Anaemia Elimination Mission targets eradication across India by 2047.", "2026-09-13", "UPSC,State PSC"),
            CaSpec("Science & Tech", "Cervavac Indigenous HPV Vaccine", "India's first quadrivalent human papillomavirus vaccine developed by SII & DBT.", "2026-09-16", "UPSC,SSC"),
            CaSpec("Science & Tech", "KAVACH Automatic Train Protection", "Indigenous SIL-4 anti-collision signalling system rolled out across high-density rail routes.", "2026-09-19", "Railways,SSC"),
            CaSpec("Science & Tech", "Vande Bharat Sleeper & Namo Bharat", "Semi-high-speed RRTS rapid rail & overnight sleeper Vande Bharat trainsets expand rail capacity.", "2026-09-22", "Railways,SSC"),
            CaSpec("Science & Tech", "James Webb Space Telescope", "Infrared deep-space observatory at Sun–Earth L2 revealing earliest galaxies & exoplanet atmospheres.", "2026-09-25", "UPSC,SSC"),
            CaSpec("Science & Tech", "AlphaFold Nobel Chemistry 2024", "Demis Hassabis & John Jumper won Nobel for AI protein structure prediction with David Baker.", "2026-09-28", "UPSC,SSC,RPSC CI"),
            CaSpec("Science & Tech", "microRNA Nobel Medicine 2024", "Victor Ambros & Gary Ruvkun discovered microRNA's role in post-transcriptional gene regulation.", "2026-10-01", "UPSC,SSC"),
            CaSpec("Science & Tech", "Neural Networks Nobel Physics 2024", "John Hopfield & Geoffrey Hinton honoured for foundational discoveries in machine learning.", "2026-10-04", "UPSC,RPSC CI"),
            CaSpec("Science & Tech", "Shukrayaan-1 Venus Orbiter", "Approved ISRO mission to study Venus atmosphere, sulphuric acid clouds, and surface geology.", "2026-10-07", "UPSC,SSC"),
            CaSpec("Science & Tech", "Bharatiya Antariksh Station (BAS)", "India targets launching first BAS module by 2028 and completing the station by 2035.", "2026-10-10", "UPSC,SSC,Defence"),

            // Defence
            CaSpec("Defence", "Agni-5 MIRV (Mission Divyastra)", "Successful flight test of Multiple Independently Targetable Re-entry Vehicle warhead capability.", "2026-10-12", "Defence,UPSC,SSC"),
            CaSpec("Defence", "INS Vikrant (IAC-1)", "India's first indigenously built aircraft carrier constructed by Cochin Shipyard Ltd.", "2026-10-14", "Defence,SSC"),
            CaSpec("Defence", "INS Arighaat & Arihant SSBN", "Indigenous nuclear-powered ballistic missile submarines completing India's nuclear triad.", "2026-10-16", "Defence,UPSC"),
            CaSpec("Defence", "INS Tushil & Nilgiri Class", "Stealth frigates inducting advanced BrahMos supersonic cruise missile and radar suites.", "2026-10-18", "Defence,SSC"),
            CaSpec("Defence", "LCA Tejas Mk1A & AMCA", "4.5-gen indigenous fighter Tejas Mk1A; 5th-gen stealth AMCA approved for development.", "2026-10-20", "Defence,UPSC"),
            CaSpec("Defence", "S-400 Triumf (Sudarshan Chakra)", "Long-range surface-to-air missile defence system inducted by Indian Air Force.", "2026-10-22", "Defence,SSC"),
            CaSpec("Defence", "BrahMos Supersonic Cruise Missile", "Joint India–Russia Mach 2.8–3.0 missile exported to the Philippines for coastal defence.", "2026-10-24", "Defence,SSC,UPSC"),
            CaSpec("Defence", "Prachand LCH Helicopter", "World's only attack helicopter capable of operating above 5,000 m altitude (Siachen).", "2026-10-26", "Defence,SSC"),
            CaSpec("Defence", "Exercise Malabar (QUAD Naval)", "Annual maritime interoperability drill among India, US, Japan, and Australia.", "2026-10-28", "Defence,UPSC"),
            CaSpec("Defence", "Exercise Yudh Abhyas & Vajra Prahar", "Bilateral Army & Special Forces exercises conducted between India and United States.", "2026-10-30", "Defence,SSC"),
            CaSpec("Defence", "Exercise Shakti, Varuna, Garuda", "India–France joint Army (Shakti), Navy (Varuna), and Air Force (Garuda) exercises.", "2026-11-01", "Defence,SSC"),
            CaSpec("Defence", "Exercise Dharma Guardian & Veer Guardian", "India–Japan bilateral Army and Air Force joint defence exercises.", "2026-11-03", "Defence,SSC"),
            CaSpec("Defence", "Exercise Indra & Surya Kiran", "Indra = India–Russia tri-service; Surya Kiran = India–Nepal Army exercise.", "2026-11-05", "Defence,SSC"),
            CaSpec("Defence", "DRDO Zorawar Light Tank", "Indigenous 25-tonne amphibious light tank designed for high-altitude Ladakh operations.", "2026-11-07", "Defence,UPSC"),
            CaSpec("Defence", "Project 75 & 75(I) Submarines", "Six Scorpene-class submarines (Kalvari, Khanderi, Karanj, Vela, Vagir, Vagsheer).", "2026-11-09", "Defence,SSC"),

            // Environment & Geography
            CaSpec("Environment", "India's Ramsar Wetlands Cross 85", "Tamil Nadu leads India with the highest number of Ramsar wetlands of international importance.", "2026-11-11", "UPSC,State PSC"),
            CaSpec("Environment", "Project Cheetah (Kuno NP, MP)", "First intercontinental translocation of African cheetahs into Kuno National Park, Madhya Pradesh.", "2026-11-13", "UPSC,SSC,State PSC"),
            CaSpec("Environment", "Project Tiger 50+ Years & NTCA", "India hosts over 75% of the world's wild tiger population across 55+ tiger reserves.", "2026-11-15", "UPSC,SSC"),
            CaSpec("Environment", "Moidams — UNESCO World Heritage", "Ahom burial mounds in Charaideo, Assam inscribed as India's 43rd UNESCO World Heritage Site.", "2026-11-17", "UPSC,SSC,State PSC"),
            CaSpec("Environment", "Hoysala Temples & Santiniketan", "Santiniketan (WB) and Sacred Ensembles of Hoysalas (Karnataka) added to UNESCO list.", "2026-11-19", "UPSC,SSC"),
            CaSpec("Environment", "MISHTI Mangrove Initiative", "Mangrove Initiative for Shoreline Habitats & Tangible Incomes along India's coastline.", "2026-11-21", "UPSC,Environment"),
            CaSpec("Environment", "Amrit Dharohar Wetland Scheme", "Promotes conservation, eco-tourism, and carbon stock monitoring of Ramsar wetlands.", "2026-11-23", "UPSC,State PSC"),
            CaSpec("Environment", "Ek Ped Maa Ke Naam", "Nationwide afforestation campaign boosting green cover & community tree stewardship.", "2026-11-25", "SSC,State PSC"),
            CaSpec("Environment", "India's Panchamrit Climate Goals", "500 GW non-fossil by 2030, 50% RE share, 1B t CO₂ cut, 45% intensity drop, Net Zero 2070.", "2026-11-27", "UPSC,SSC,Banking"),
            CaSpec("Environment", "Great Nicobar & Aravalli Green Wall", "1,400 km Aravalli Green Wall buffer spans Gujarat, Rajasthan, Haryana, and Delhi.", "2026-11-29", "UPSC,RPSC,State PSC"),

            // Awards & Honours
            CaSpec("Awards", "Bharat Ratna 2024 Awardees", "Conferred on Karpoori Thakur, L.K. Advani, P.V. Narasimha Rao, Charan Singh & M.S. Swaminathan.", "2026-12-01", "SSC,UPSC,State PSC"),
            CaSpec("Awards", "Dadasaheb Phalke Award", "Mithun Chakraborty (2024) and Waheeda Rehman (2023) received Indian cinema's highest honour.", "2026-12-02", "SSC,Railways"),
            CaSpec("Awards", "Jnanpith Award (58th)", "Conferred on Sanskrit scholar Jagadguru Rambhadracharya and Urdu poet-lyricist Gulzar.", "2026-12-03", "SSC,UPSC,State PSC"),
            CaSpec("Awards", "Nobel Literature 2024 (Han Kang)", "South Korean author Han Kang became first Asian woman to win Nobel Prize in Literature.", "2026-12-04", "UPSC,SSC"),
            CaSpec("Awards", "Nobel Peace 2024 (Nihon Hidankyo)", "Japanese atomic bomb survivors' confederation awarded for activism against nuclear weapons.", "2026-12-05", "UPSC,SSC"),
            CaSpec("Awards", "International Booker Prize", "Geetanjali Shree's 'Tomb of Sand' (2022) was first Hindi novel to win; Kairos won in 2024.", "2026-12-06", "SSC,UPSC"),
            CaSpec("Awards", "Pritzker Architecture Prize", "Highest architecture prize; Riken Yamamoto (2024); B.V. Doshi was first Indian laureate (2018).", "2026-12-07", "UPSC,SSC"),
            CaSpec("Awards", "Abel Prize (Maths)", "Often called Nobel of Mathematics; awarded by Norwegian Academy of Science and Letters.", "2026-12-08", "SSC,UPSC"),
            CaSpec("Awards", "Saraswati & Vyas Samman", "KK Birla Foundation awards honouring outstanding Indian literary works across languages.", "2026-12-09", "SSC,RPSC,State PSC"),
            CaSpec("Awards", "Major Dhyan Chand Khel Ratna", "India's highest sporting honour; D. Gukesh, Manu Bhaker, Harmanpreet, Praveen Kumar honoured.", "2026-12-10", "SSC,Railways,Defence"),

            // Sports
            CaSpec("Sports", "D. Gukesh — Youngest World Chess Champ", "18-year-old Indian GM defeated Ding Liren in Singapore (2024) to become 18th World Champion.", "2026-12-11", "SSC,Railways,UPSC"),
            CaSpec("Sports", "India Wins Chess Olympiad Gold", "Both Open and Women's Indian teams clinched historic team gold medals in Budapest 2024.", "2026-12-12", "SSC,Railways"),
            CaSpec("Sports", "Paris Olympics 2024 India Tally", "India won 6 medals (1 Silver — Neeraj Chopra; 5 Bronze including Manu Bhaker's historic double).", "2026-12-13", "SSC,Railways,Defence"),
            CaSpec("Sports", "Paris Paralympics 2024 Record", "India achieved its all-time best tally of 29 medals (7 Gold, 9 Silver, 13 Bronze).", "2026-12-14", "SSC,Railways,UPSC"),
            CaSpec("Sports", "ICC T20 World Cup 2024", "India beat South Africa by 7 runs in Barbados to lift second T20 World Cup title undefeated.", "2026-12-15", "SSC,Railways"),
            CaSpec("Sports", "WPL & Women's Cricket Milestones", "Women's Premier League elevated domestic depth; Smriti Mandhana & Harmanpreet lead records.", "2026-12-16", "SSC,Banking"),
            CaSpec("Sports", "Olympic 2028 Los Angeles (Cricket)", "T20 Cricket returns to the Olympics after 128 years alongside Squash, Flag Football & Lacrosse.", "2026-12-17", "SSC,Railways,UPSC"),
            CaSpec("Sports", "Asian Games 2026 (Aichi-Nagoya)", "Japan hosts 20th Asian Games following India's record 107-medal haul at Hangzhou 2023.", "2026-12-18", "SSC,Railways"),
            CaSpec("Sports", "Khelo India Youth & Para Games", "Flagship grassroots talent pipeline feeding Olympic Target Podium Scheme (TOPS).", "2026-12-19", "SSC,State PSC"),
            CaSpec("Sports", "India Bids for 2036 Olympics", "India submitted Letter of Intent to IOC proposing Ahmedabad as anchor host city for 2036.", "2026-12-20", "UPSC,SSC,State PSC")
        )

        val monthNames = mapOf(
            "01" to "January", "02" to "February", "03" to "March", "04" to "April",
            "05" to "May", "06" to "June", "07" to "July", "08" to "August",
            "09" to "September", "10" to "October", "11" to "November", "12" to "December"
        )

        return specs.mapIndexed { i, s ->
            val mk = s.date.substring(0, 7)
            val mm = s.date.substring(5, 7)
            val wkNum = ((i / 3) + 1).coerceIn(1, 52)
            val wkKey = "2026-W%02d".format(wkNum)
            CurrentAffairEntity(
                id = "mca_${i + 1}",
                title = s.title,
                oneLiner = s.one,
                detail = "${s.one}\n\nExam Relevance: ${s.tags}\nCategory: ${s.cat}. Revise this key milestone with linked static facts before prelims and one-day objective exams.",
                dateIso = s.date,
                weekKey = wkKey,
                weekLabel = "Week $wkNum · 2026",
                monthKey = mk,
                monthLabel = "${monthNames[mm] ?: "2026"} 2026",
                year = 2026,
                category = s.cat,
                examTags = s.tags,
                source = "DailyPulse Exam Archive",
                isFromLiveFeed = false
            )
        }
    }

    private data class McqSeed(
        val subject: String,
        val q: String,
        val a: String,
        val b: String,
        val c: String,
        val d: String,
        val ans: Int,
        val exp: String
    )

    fun papersAndQuestions(): Pair<List<QuestionPaperEntity>, List<PaperQuestionEntity>> {
        val papers = mutableListOf<QuestionPaperEntity>()
        val questions = mutableListOf<PaperQuestionEntity>()

        fun addPaper(
            id: String,
            exam: String,
            title: String,
            sections: String,
            stateName: String = "",
            items: List<McqSeed>
        ) {
            papers.add(
                QuestionPaperEntity(
                    id = id,
                    exam = exam,
                    title = title,
                    year = 2026,
                    durationMinutes = (items.size * 1.2).toInt().coerceAtLeast(15),
                    totalMarks = items.size * 2,
                    questionCount = items.size,
                    isDownloaded = true,
                    isMockTest = true,
                    marksPerCorrect = 2.0,
                    negativeMark = 0.5,
                    patternSummary = "+2 / −0.5 · Topic Drill",
                    sectionsSummary = sections,
                    stateName = stateName
                )
            )
            items.forEachIndexed { idx, m ->
                questions.add(
                    PaperQuestionEntity(
                        id = "${id}_q${idx + 1}",
                        paperId = id,
                        questionNumber = idx + 1,
                        subject = m.subject,
                        questionText = m.q,
                        optionA = m.a,
                        optionB = m.b,
                        optionC = m.c,
                        optionD = m.d,
                        correctIndex = m.ans,
                        explanation = m.exp
                    )
                )
            }
        }

        // 1. Indian Polity Topic Drill (25)
        addPaper("mp_polity_drill", "UPSC", "Indian Polity Mega Drill (25 Qs)", "Articles · Amendments · Parliament · Judiciary", items = listOf(
            McqSeed("Polity", "Which Article deals with Abolition of Untouchability?", "Art 15", "Art 16", "Art 17", "Art 18", 2, "Article 17 abolishes untouchability in any form."),
            McqSeed("Polity", "Which Amendment introduced the Anti-Defection Law (10th Schedule)?", "42nd", "44th", "52nd", "61st", 2, "52nd Amendment Act 1985 added the 10th Schedule."),
            McqSeed("Polity", "Right to Constitutional Remedies (Art 32) was called 'heart and soul' by:", "Nehru", "Dr. Ambedkar", "Dr. Rajendra Prasad", "Sardar Patel", 1, "Dr. B.R. Ambedkar described Art 32 as the heart and soul of the Constitution."),
            McqSeed("Polity", "Which Schedule lists the 22 officially recognised languages?", "6th", "7th", "8th", "9th", 2, "8th Schedule originally had 14, now 22 languages."),
            McqSeed("Polity", "GST was introduced by which Constitutional Amendment?", "99th", "100th", "101st", "102nd", 2, "101st Amendment Act 2016 introduced GST (effective July 1, 2017)."),
            McqSeed("Polity", "Who presides over a joint sitting of Parliament?", "President", "Vice-President", "Lok Sabha Speaker", "CJI", 2, "Art 108 joint sitting is summoned by President & presided by Speaker."),
            McqSeed("Polity", "Voting age was lowered from 21 to 18 by which Amendment?", "42nd", "52nd", "61st", "73rd", 2, "61st Amendment (1989) amended Art 326."),
            McqSeed("Polity", "Which writ literally means 'We Command'?", "Habeas Corpus", "Mandamus", "Certiorari", "Quo Warranto", 1, "Mandamus commands a public official to perform duty."),
            McqSeed("Polity", "Money Bills can be held by Rajya Sabha for maximum:", "10 days", "14 days", "30 days", "6 months", 1, "Under Art 109–110, RS has 14 days to return a Money Bill."),
            McqSeed("Polity", "Which Article establishes the Finance Commission?", "Art 266", "Art 275", "Art 280", "Art 300", 2, "President constitutes Finance Commission every 5 years under Art 280."),
            McqSeed("Polity", "Right to Property is now a legal right under:", "Art 19(1)(f)", "Art 31", "Art 300A", "Art 324", 2, "44th Amendment (1978) moved it to Art 300A."),
            McqSeed("Polity", "Panchayati Raj (11th Schedule) was added by:", "72nd", "73rd", "74th", "86th", 1, "73rd Amendment (1992) gave constitutional status to PRIs."),
            McqSeed("Polity", "Attorney General of India is appointed under:", "Art 72", "Art 74", "Art 76", "Art 148", 2, "Art 76 creates the highest law officer of the Union."),
            McqSeed("Polity", "National Emergency is proclaimed under which Article?", "Art 352", "Art 356", "Art 360", "Art 368", 0, "Art 352 (National), 356 (President's Rule), 360 (Financial)."),
            McqSeed("Polity", "Which case propounded the 'Basic Structure' doctrine?", "Golaknath", "Kesavananda Bharati", "Minerva Mills", "Maneka Gandhi", 1, "Kesavananda Bharati v. State of Kerala (1973, 13-judge bench)."),
            McqSeed("Polity", "Who administers the oath of office to the President?", "Vice-President", "PM", "Chief Justice of India", "Speaker", 2, "Under Art 60, CJI administers oath to the President."),
            McqSeed("Polity", "Right to Education (Art 21A) was added by:", "84th", "86th", "91st", "93rd", 1, "86th Amendment (2002) covers children aged 6–14."),
            McqSeed("Polity", "Uniform Civil Code is mentioned in which DPSP Article?", "Art 40", "Art 43", "Art 44", "Art 48", 2, "Art 44 directs the State to endeavour for UCC."),
            McqSeed("Polity", "Zero Hour in Parliament starts immediately after:", "Opening bell", "Question Hour", "Lunch", "Adjournment", 1, "Indian parliamentary innovation beginning at 12 noon."),
            McqSeed("Polity", "Which body appoints District Judges in a State?", "High Court", "Governor", "Law Minister", "PSC", 1, "Art 233: Governor in consultation with High Court."),
            McqSeed("Polity", "Maximum strength of Rajya Sabha is:", "238", "245", "250", "252", 2, "Art 80 sets cap at 250 (238 elected + 12 nominated)."),
            McqSeed("Polity", "Fundamental Duties were recommended by:", "Sarkaria", "Swaran Singh", "Punchhi", "Balwant Rai", 1, "42nd Amendment (1976) added Art 51A on Swaran Singh Committee advice."),
            McqSeed("Polity", "CAG submits Union audit reports to:", "PM", "Parliament", "President", "Finance Minister", 2, "Art 151: President lays CAG reports before Parliament."),
            McqSeed("Polity", "First state to implement Panchayati Raj (1959) was:", "Gujarat", "Rajasthan", "Andhra Pradesh", "Bihar", 1, "Nagaur, Rajasthan on 2 October 1959."),
            McqSeed("Polity", "Cooperative Societies gained constitutional status via:", "91st", "97th", "102nd", "104th", 1, "97th Amendment (2011) added Art 43B and Part IXB.")
        ))

        // 2. History & Culture Mega Drill (25)
        addPaper("mp_history_drill", "SSC", "Indian History Mega Drill (25 Qs)", "Ancient · Medieval · Modern · Culture", items = listOf(
            McqSeed("History", "The Great Bath was discovered at which Indus site?", "Harappa", "Mohenjo-daro", "Lothal", "Kalibangan", 1, "Great Bath & Dancing Girl were found at Mohenjo-daro."),
            McqSeed("History", "Which Indus site had a dockyard?", "Dholavira", "Lothal", "Ropar", "Banawali", 1, "Lothal (Gujarat) on Bhogava river was a tidal dockyard."),
            McqSeed("History", "Gautama Buddha delivered his first sermon at:", "Lumbini", "Bodh Gaya", "Sarnath", "Kushinagar", 2, "Dharmachakrapravartana took place at Sarnath (Deer Park)."),
            McqSeed("History", "Who wrote 'Arthashastra'?", "Kalidasa", "Kautilya", "Banabhatta", "Megasthenes", 1, "Chanakya / Kautilya wrote Arthashastra on statecraft."),
            McqSeed("History", "Ashoka's Kalinga War occurred in which year?", "273 BCE", "261 BCE", "250 BCE", "232 BCE", 1, "Major Rock Edict XIII describes the 261 BCE Kalinga War."),
            McqSeed("History", "Who started the Market Control system in Delhi Sultanate?", "Balban", "Alauddin Khilji", "Iltutmish", "Firoz Tughlaq", 1, "Alauddin Khilji fixed prices & introduced Dagh/Chehra."),
            McqSeed("History", "First Battle of Panipat (1526) was fought between:", "Babur & Rana Sanga", "Babur & Ibrahim Lodi", "Akbar & Hemu", "Marathas & Abdali", 1, "Babur defeated Ibrahim Lodi using artillery/tulughma."),
            McqSeed("History", "Din-i-Ilahi was propagated by which Mughal ruler?", "Babur", "Humayun", "Akbar", "Jahangir", 2, "Akbar introduced Din-i-Ilahi in 1582 (Birbal joined)."),
            McqSeed("History", "Battle of Plassey took place in:", "1757", "1761", "1764", "1773", 0, "23 June 1757: Clive defeated Siraj-ud-Daulah."),
            McqSeed("History", "Permanent Settlement (1793) was introduced by:", "Warren Hastings", "Cornwallis", "Dalhousie", "Curzon", 1, "Lord Cornwallis introduced Zamindari system in Bengal."),
            McqSeed("History", "Brahmo Samaj (1828) was founded by:", "Vivekananda", "Dayananda", "Raja Ram Mohan Roy", "Jyotiba Phule", 2, "Raja Ram Mohan Roy campaigned against Sati."),
            McqSeed("History", "Indian National Congress was founded in 1885 by:", "W.C. Bonnerjee", "A.O. Hume", "Tilak", "Gokhale", 1, "A.O. Hume organised the first session; W.C. Bonnerjee presided."),
            McqSeed("History", "Partition of Bengal (1905) happened under:", "Lord Curzon", "Lord Minto", "Lord Hardinge", "Lord Ripon", 0, "Annulled in 1911 Delhi Durbar under Hardinge."),
            McqSeed("History", "Who authored 'Gulamgiri'?", "Ambedkar", "Jyotiba Phule", "Periyar", "Narayana Guru", 1, "Mahatma Jyotiba Phule wrote Gulamgiri (1873)."),
            McqSeed("History", "Chauri Chaura incident (1922) led to suspension of:", "Swadeshi", "Non-Cooperation", "Civil Disobedience", "Quit India", 1, "Gandhi suspended NCM in February 1922."),
            McqSeed("History", "Dandi Salt March started on:", "26 Jan 1930", "12 Mar 1930", "6 Apr 1930", "8 Aug 1942", 1, "Started 12 March 1930; broke salt law 6 April 1930."),
            McqSeed("History", "'Do or Die' slogan was raised during:", "NCM", "CDM", "Quit India 1942", "Swadeshi", 2, "Gandhi's call at Gowalia Tank, August 8, 1942."),
            McqSeed("History", "Who gave the slogan 'Inquilab Zindabad'?", "Bhagat Singh", "Hasrat Mohani", "Bose", "Tilak", 1, "Coined by Hasrat Mohani; popularised by Bhagat Singh."),
            McqSeed("History", "Azad Hind Fauj HQ was set up in:", "Tokyo", "Berlin", "Singapore", "Rangoon", 2, "Netaji proclaimed Provisional Government in Singapore (1943)."),
            McqSeed("History", "Bharatanatyam originates from:", "Kerala", "Tamil Nadu", "Andhra", "Odisha", 1, "Oldest classical dance tradition from Tamil Nadu."),
            McqSeed("History", "Sattriya classical dance belongs to:", "Manipur", "Assam", "Tripura", "Sikkim", 1, "Propagated by Srimanta Sankardev in Assam."),
            McqSeed("History", "Ajanta Caves are mainly associated with:", "Jainism", "Buddhism", "Shaivism", "Vaishnavism", 1, "Buddhist murals and rock-cut viharas/chaityas."),
            McqSeed("History", "Brihadeeswarar Temple at Thanjavur was built by:", "Rajaraja Chola I", "Rajendra I", "Narasimhavarman", "Krishnadevaraya", 0, "UNESCO Great Living Chola Temple."),
            McqSeed("History", "Who founded the Nalanda University?", "Chandragupta I", "Samudragupta", "Kumaragupta I", "Skandagupta", 2, "Kumaragupta I (Gupta dynasty) established Nalanda."),
            McqSeed("History", "Satyagraha at Bardoli (1928) earned Patel the title 'Sardar' from:", "Gandhi", "Bardoli women", "Nehru", "Tilak", 1, "Women of Bardoli bestowed the title 'Sardar'.")
        ))

        // 3. Geography Mega Drill (25)
        addPaper("mp_geo_drill", "Railways", "Geography Mega Drill (25 Qs)", "Rivers · Passes · Parks · Soils · World", items = listOf(
            McqSeed("Geography", "Which river is called 'Dakshin Ganga'?", "Krishna", "Kaveri", "Godavari", "Mahanadi", 2, "Godavari is longest peninsular river (1465 km)."),
            McqSeed("Geography", "Which river flows west into Arabian Sea through rift valley?", "Mahanadi", "Narmada", "Godavari", "Kaveri", 1, "Narmada & Tapi flow west between Vindhya–Satpura."),
            McqSeed("Geography", "Majuli, world's largest river island, lies on:", "Ganga", "Brahmaputra", "Indus", "Godavari", 1, "Located in Assam on the Brahmaputra."),
            McqSeed("Geography", "Hirakud Dam is built across which river?", "Godavari", "Mahanadi", "Damodar", "Chambal", 1, "Longest earthen dam in India (Odisha)."),
            McqSeed("Geography", "Nathu La Pass connects Sikkim with:", "Nepal", "Bhutan", "Tibet (China)", "Myanmar", 2, "Strategic Indo-China trade pass in Sikkim."),
            McqSeed("Geography", "Zoji La Pass connects:", "Jammu–Srinagar", "Srinagar–Leh", "Manali–Leh", "Shimla–Kinnaur", 1, "Vital high-altitude link on NH-1."),
            McqSeed("Geography", "Regur soil (Black soil) is ideal for:", "Rice", "Tea", "Cotton", "Jute", 2, "Derived from Deccan basalt; self-ploughing."),
            McqSeed("Geography", "Keibul Lamjao, only floating national park, is in:", "Assam", "Manipur", "Tripura", "Mizoram", 1, "On Loktak Lake; home to Sangai deer."),
            McqSeed("Geography", "Tropic of Cancer passes through how many Indian states?", "6", "7", "8", "9", 2, "GJ, RJ, MP, CG, JH, WB, TR, MZ."),
            McqSeed("Geography", "Standard Meridian of India (82°30'E) passes through:", "Bhopal", "Mirzapur (Prayagraj)", "Nagpur", "Ranchi", 1, "5.5 hours ahead of GMT."),
            McqSeed("Geography", "Highest peak strictly inside India is:", "Mt. Everest", "K2", "Kanchenjunga", "Nanda Devi", 2, "Kanchenjunga (8,586 m) in Sikkim."),
            McqSeed("Geography", "Which strait separates India and Sri Lanka?", "Malacca", "Palk Strait", "Hormuz", "Bering", 1, "Palk Strait & Gulf of Mannar."),
            McqSeed("Geography", "Deepest trench on Earth is:", "Java", "Puerto Rico", "Mariana", "Tonga", 2, "Challenger Deep in Mariana Trench (~11 km)."),
            McqSeed("Geography", "World's largest hot desert is:", "Gobi", "Thar", "Sahara", "Kalahari", 2, "Sahara spans North Africa (~9.2M km²)."),
            McqSeed("Geography", "Kaziranga NP is famous for:", "Asiatic Lion", "One-horned Rhino", "Snow Leopard", "Tigers", 1, "Assam UNESCO World Heritage wetland park."),
            McqSeed("Geography", "Gir National Park is the only habitat of:", "Royal Bengal Tiger", "Asiatic Lion", "Hangul", "Wild Ass", 1, "Located in Gujarat."),
            McqSeed("Geography", "Which layer of atmosphere contains Ozone layer?", "Troposphere", "Stratosphere", "Mesosphere", "Thermosphere", 1, "Ozone shields Earth from UV-B radiation."),
            McqSeed("Geography", "Wular Lake (largest freshwater) is in:", "HP", "J&K", "Uttarakhand", "Rajasthan", 1, "Tectonic lake fed by Jhelum river."),
            McqSeed("Geography", "Chilika Lake is a:", "Freshwater lake", "Glacial lake", "Brackish lagoon", "Crater lake", 2, "Asia's largest brackish water lagoon (Odisha)."),
            McqSeed("Geography", "Lonar Lake in Maharashtra is a:", "Crater lake", "Oxbow lake", "Lagoon", "Glacial lake", 0, "Formed by a meteorite impact in basalt rock."),
            McqSeed("Geography", "Longest coastline among Indian states belongs to:", "Andhra", "Maharashtra", "Gujarat", "Tamil Nadu", 2, "Gujarat leads (~1,600 km)."),
            McqSeed("Geography", "Which winds cause winter rainfall in NW India?", "SW Monsoon", "NE Monsoon", "Western Disturbances", "Trade Winds", 2, "Cyclonic storms from Mediterranean Sea."),
            McqSeed("Geography", "Nilgiri Hills are the meeting point of:", "Aravalli & Vindhya", "W. & E. Ghats", "Satpura & Mahadeo", "Garo & Khasi", 1, "Doda Betta is Nilgiri's highest peak."),
            McqSeed("Geography", "Ten Degree Channel separates:", "India & Maldives", "Andaman & Nicobar", "Minicoy & Lakshadweep", "Gujarat & Pakistan", 1, "Lies at 10° N latitude."),
            McqSeed("Geography", "Which planet is known as 'Morning & Evening Star'?", "Mars", "Mercury", "Venus", "Jupiter", 2, "Venus is brightest and hottest planet.")
        ))

        // 4. General Science Mega Drill (25)
        addPaper("mp_sci_drill", "SSC", "General Science Mega Drill (25 Qs)", "Physics · Chemistry · Biology", items = listOf(
            McqSeed("Science", "SI unit of electric resistance is:", "Volt", "Ampere", "Ohm", "Watt", 2, "R = V/I; Ohm (Ω)."),
            McqSeed("Science", "1 Horsepower equals how many Watts?", "546 W", "646 W", "746 W", "846 W", 2, "1 HP = 746 Watts."),
            McqSeed("Science", "Myopia (nearsightedness) is corrected by:", "Convex lens", "Concave lens", "Cylindrical lens", "Plane glass", 1, "Concave diverges rays onto retina."),
            McqSeed("Science", "Diamond sparkles primarily due to:", "Diffraction", "Polarisation", "Total Internal Reflection", "Interference", 2, "Low critical angle (~24.4°) causes repeated TIR."),
            McqSeed("Science", "Chemical formula of Baking Soda is:", "Na₂CO₃", "NaHCO₃", "CaOCl₂", "CaSO₄", 1, "Sodium hydrogen carbonate."),
            McqSeed("Science", "Which metal is liquid at room temperature?", "Sodium", "Mercury", "Bromine", "Gallium", 1, "Hg is liquid metal; Br is liquid non-metal."),
            McqSeed("Science", "Aqua Regia is a 3:1 mixture of:", "HCl + H₂SO₄", "HCl + HNO₃", "HNO₃ + H₂SO₄", "HCl + HF", 1, "Dissolves gold and platinum."),
            McqSeed("Science", "pH of normal human blood is:", "6.4", "7.0", "7.4", "8.2", 2, "Slightly alkaline buffer ~7.35–7.45."),
            McqSeed("Science", "Vitamin responsible for blood clotting is:", "A", "C", "D", "K", 3, "Vitamin K (Phylloquinone)."),
            McqSeed("Science", "Scurvy is caused by deficiency of:", "Vit A", "Vit B1", "Vit C", "Vit D", 2, "Ascorbic acid deficiency."),
            McqSeed("Science", "Powerhouse of the cell is:", "Ribosome", "Lysosome", "Mitochondria", "Nucleus", 2, "Generates ATP via cellular respiration."),
            McqSeed("Science", "Universal donor blood group is:", "AB+", "AB−", "O+", "O−", 3, "No A, B, or Rh antigens."),
            McqSeed("Science", "Normal adult human bone count is:", "196", "206", "216", "300", 1, "Newborns ~300 fusing to 206."),
            McqSeed("Science", "Insulin is secreted by:", "Liver", "Thyroid", "Pancreas", "Pituitary", 2, "Beta cells of Islets of Langerhans."),
            McqSeed("Science", "Gas causing Bhopal Gas Tragedy (1984):", "CO", "Methyl Isocyanate", "Phosgene", "Chlorine", 1, "MIC leak at Union Carbide plant."),
            McqSeed("Science", "Bauxite is the principal ore of:", "Iron", "Copper", "Aluminium", "Zinc", 2, "Hydrated aluminium oxide."),
            McqSeed("Science", "Hardest natural substance in human body:", "Femur", "Tooth Enamel", "Skull", "Cartilage", 1, "Calcium hydroxyapatite enamel."),
            McqSeed("Science", "SI unit of pressure is:", "Joule", "Newton", "Pascal", "Bar", 2, "1 Pa = 1 N/m²."),
            McqSeed("Science", "Heavy water used in nuclear reactors is:", "H₂O₂", "D₂O", "T₂O", "CO₂", 1, "Deuterium oxide acts as moderator."),
            McqSeed("Science", "Which mirror is used as rear-view mirror?", "Plane", "Concave", "Convex", "Parabolic", 2, "Gives wider field & erect diminished image."),
            McqSeed("Science", "Deficiency of Vitamin B12 causes:", "Rickets", "Beriberi", "Pernicious anaemia", "Goitre", 2, "Contains cobalt (cyanocobalamin)."),
            McqSeed("Science", "Acid present in ant sting is:", "Acetic", "Formic (Methanoic)", "Oxalic", "Citric", 1, "Neutralised by baking soda."),
            McqSeed("Science", "Sound travels fastest in:", "Vacuum", "Air", "Water", "Steel", 3, "Speed increases with medium elasticity."),
            McqSeed("Science", "Element most abundant in Earth's crust:", "Silicon", "Aluminium", "Oxygen", "Iron", 2, "Oxygen (~46.6%) > Silicon (~27.7%)."),
            McqSeed("Science", "Ozone layer depletion is mainly linked to:", "CO₂", "CFCs", "SO₂", "N₂", 1, "Regulated by Montreal Protocol (1987).")
        ))

        // 5. Computer Science / RPSC CI Drill (25)
        addPaper("mp_cs_drill", "State PSC", "RPSC Computer Instructor Drill (25 Qs)", "OS · DBMS · Networks · DSA · Cyber", stateName = "Rajasthan", items = listOf(
            McqSeed("Operating Systems", "Which scheduling algorithm suffers from starvation?", "FCFS", "Round Robin", "SJF", "FIFO", 2, "Short jobs can perpetually starve long jobs."),
            McqSeed("Operating Systems", "Belady's Anomaly occurs in:", "LRU", "Optimal", "FIFO page replacement", "LFU", 2, "More frames can cause more page faults in FIFO."),
            McqSeed("Operating Systems", "Thrashing occurs when:", "CPU idle", "Too much paging/swapping", "Deadlock", "Cache hit", 1, "Low CPU utilization due to constant page faults."),
            McqSeed("DBMS", "A table in BCNF is always in:", "Only 1NF", "Only 2NF", "3NF", "4NF", 2, "BCNF is strictly stronger than 3NF."),
            McqSeed("SQL", "Which SQL command is DDL (Data Definition)?", "INSERT", "UPDATE", "TRUNCATE", "SELECT", 2, "CREATE/ALTER/DROP/TRUNCATE are DDL."),
            McqSeed("DBMS", "In ACID properties, 'I' stands for:", "Integrity", "Isolation", "Index", "Inheritance", 1, "Atomicity, Consistency, Isolation, Durability."),
            McqSeed("Networks", "TCP operates at which OSI layer?", "Network", "Transport", "Session", "Data Link", 1, "Layer 4 (Transport): reliable connection-oriented."),
            McqSeed("Networks", "Default port number of HTTPS is:", "21", "80", "110", "443", 3, "HTTP=80, HTTPS=443, SSH=22, DNS=53."),
            McqSeed("Subnetting", "How many usable hosts are in a /24 subnet?", "256", "254", "252", "128", 1, "2⁸ − 2 = 254 usable hosts."),
            McqSeed("Networks", "ARP maps:", "Domain→IP", "IP→MAC", "MAC→IP", "Port→IP", 1, "Address Resolution Protocol finds hardware address."),
            McqSeed("DSA", "Worst-case time of Binary Search is:", "O(1)", "O(log n)", "O(n)", "O(n log n)", 1, "Halves search space each step."),
            McqSeed("DSA", "Data structure used for BFS traversal:", "Stack", "Queue", "Heap", "Trie", 1, "BFS uses FIFO Queue; DFS uses Stack."),
            McqSeed("DSA", "Inorder traversal of a BST yields:", "Reverse order", "Sorted ascending", "Level order", "Random", 1, "Left–Root–Right gives ascending sequence."),
            McqSeed("DSA", "Worst-case time of Quick Sort:", "O(n)", "O(n log n)", "O(n²)", "O(log n)", 2, "Occurs with unbalanced pivots (already sorted)."),
            McqSeed("OOPs", "Runtime polymorphism in C++/Java uses:", "Function overloading", "Virtual methods / overriding", "Templates", "Constructors", 1, "Dynamic dispatch resolves at runtime."),
            McqSeed("Automata", "Regular languages are recognised by:", "PDA", "Finite Automata", "Turing Machine", "LBA", 1, "DFA/NFA accept Type-3 regular languages."),
            McqSeed("Cyber", "Which is an asymmetric encryption algorithm?", "AES", "DES", "RSA", "Blowfish", 2, "RSA uses public/private key pair."),
            McqSeed("Cyber", "SQL Injection can best be prevented by:", "Bigger DB", "Prepared statements", "HTTP", "Comments", 1, "Parameterized queries separate code & data."),
            McqSeed("Architecture", "Which cache mapping has lowest conflict misses?", "Direct", "Fully associative", "2-way", "None", 1, "Any block can map to any cache line."),
            McqSeed("Operating Systems", "Banker's Algorithm is used for:", "Scheduling", "Deadlock avoidance", "Paging", "Disk seek", 1, "Checks safe sequence before allocation."),
            McqSeed("SQL", "Which clause filters grouped aggregate results?", "WHERE", "HAVING", "ORDER BY", "DISTINCT", 1, "WHERE filters rows; HAVING filters groups."),
            McqSeed("Networks", "IPv6 address length is:", "32 bits", "64 bits", "128 bits", "256 bits", 2, "Written as 8 colon-separated hex groups."),
            McqSeed("Python", "Which Python collection is immutable?", "list", "dict", "set", "tuple", 3, "Tuples cannot be modified after creation."),
            McqSeed("MS Office", "Shortcut for starting PowerPoint slideshow from beginning:", "F2", "F5", "F7", "F11", 1, "F5 starts from slide 1; Shift+F5 from current."),
            McqSeed("Pedagogy", "Highest cognitive level in Bloom's Revised Taxonomy:", "Understand", "Apply", "Evaluate", "Create", 3, "Remember→Understand→Apply→Analyse→Evaluate→Create.")
        ))

        // 6. Rajasthan GK Mega Drill (20)
        addPaper("mp_rj_drill", "State PSC", "Rajasthan Static GK Drill (20 Qs)", "Forts · Rivers · Lakes · Folk · Minerals", stateName = "Rajasthan", items = listOf(
            McqSeed("Rajasthan GK", "Highest peak of Aravalli range is:", "Ser", "Guru Shikhar", "Jaraga", "Achalgarh", 1, "Guru Shikhar (1,722 m), Mount Abu."),
            McqSeed("Rajasthan GK", "Only perennial river of Rajasthan is:", "Luni", "Banas", "Chambal", "Mahi", 2, "Chambal flows year-round through Hadoti."),
            McqSeed("Rajasthan GK", "Which river crosses Tropic of Cancer twice?", "Chambal", "Mahi", "Banas", "Sabarmati", 1, "Mahi flows in inverted-U through Banswara/Dungarpur."),
            McqSeed("Rajasthan GK", "Largest inland saline lake in India:", "Didwana", "Sambhar", "Pachpadra", "Lunkaransar", 1, "Sambhar Lake near Jaipur (~8.7% of India's salt)."),
            McqSeed("Rajasthan GK", "Kumbhalgarh Fort wall length is approx:", "12 km", "24 km", "36 km", "48 km", 2, "Second longest continuous wall after Great Wall of China."),
            McqSeed("Rajasthan GK", "Ghoomar is traditional folk dance of:", "Gujarat", "Rajasthan", "MP", "Punjab", 1, "Iconic state dance of Rajasthan."),
            McqSeed("Rajasthan GK", "Keoladeo National Park is located in:", "Alwar", "Bharatpur", "Kota", "Udaipur", 1, "UNESCO bird sanctuary."),
            McqSeed("Rajasthan GK", "Khetri copper belt lies in:", "Sikar", "Jhunjhunu", "Ajmer", "Pali", 1, "Historic copper mining region."),
            McqSeed("Rajasthan GK", "Indira Gandhi Canal draws water from:", "Harike Barrage", "Bhakra Dam", "Pong Dam", "Kota Barrage", 0, "Confluence of Satluj and Beas in Punjab."),
            McqSeed("Rajasthan GK", "Jantar Mantar observatory in Jaipur was built by:", "Man Singh", "Sawai Jai Singh II", "Pratap", "Kumbha", 1, "UNESCO site featuring world's largest stone sundial."),
            McqSeed("Rajasthan GK", "RPSC headquarters is situated at:", "Jaipur", "Jodhpur", "Ajmer", "Udaipur", 2, "Ajmer hosts RPSC; Jodhpur hosts High Court principal seat."),
            McqSeed("Rajasthan GK", "First Chief Minister of Rajasthan was:", "Mohan Lal Sukhadia", "Hiralal Shastri", "Jaynarayan Vyas", "Bhairon Singh", 1, "Hiralal Shastri served as first CM (1949)."),
            McqSeed("Rajasthan GK", "Hawa Mahal has how many jharokhas (windows)?", "553", "753", "953", "1053", 2, "Built by Sawai Pratap Singh (1799)."),
            McqSeed("Rajasthan GK", "Which desert park protects Great Indian Bustard?", "Ranthambore", "Sariska", "Desert NP (Jaisalmer)", "Mukundra", 2, "State bird Godawan habitat."),
            McqSeed("Rajasthan GK", "Bisalpur Dam is constructed across:", "Chambal", "Banas", "Luni", "Mahi", 1, "Major drinking water source for Jaipur & Ajmer."),
            McqSeed("Rajasthan GK", "Kalibangan Indus site lies on river:", "Luni", "Ghaggar", "Banas", "Chambal", 1, "Hanumangarh district; ploughed field evidence."),
            McqSeed("Rajasthan GK", "Pushkar Fair is held in which Hindi month?", "Chaitra", "Shravana", "Kartik", "Magha", 2, "Kartik Purnima camel & cultural fair."),
            McqSeed("Rajasthan GK", "Makrana is world-famous for:", "Sandstone", "Granite", "White Marble", "Slate", 2, "Used in Taj Mahal and Victoria Memorial."),
            McqSeed("Rajasthan GK", "Battle of Haldighati was fought in:", "1527", "1568", "1576", "1582", 2, "18 June 1576 between Maharana Pratap and Akbar's army."),
            McqSeed("Rajasthan GK", "Longest tenure CM of Rajasthan:", "Ashok Gehlot", "Mohan Lal Sukhadia", "Vasundhara Raje", "Hiralal", 1, "Served 17 years across 4 terms.")
        ))

        // 7. Economy & Banking Drill (20)
        addPaper("mp_econ_drill", "Banking", "Economy & Banking Mega Drill (20 Qs)", "RBI · Inflation · Budget · Fiscal · Markets", items = listOf(
            McqSeed("Economy", "Repo Rate is the rate at which:", "Banks lend to RBI", "RBI lends short-term to banks", "Banks lend to public", "GoI borrows", 1, "Policy rate controlling liquidity & inflation."),
            McqSeed("Economy", "Statutory Liquidity Ratio (SLR) is held with:", "RBI", "Banks themselves", "SEBI", "NABARD", 1, "Cash/gold/G-secs maintained internally."),
            McqSeed("Economy", "Inflation targeting band for RBI MPC is:", "2% ± 1%", "4% ± 2%", "5% ± 2%", "6% ± 1%", 1, "CPI inflation target 2%–6%."),
            McqSeed("Economy", "NABARD was established in 1982 on advice of:", "Narasimham", "B. Sivaraman", "Rangarajan", "Kelkar", 1, "Sivaraman Committee (CRAFICARD)."),
            McqSeed("Economy", "SEBI received statutory status in:", "1988", "1992", "1996", "2000", 1, "SEBI Act 1992 regulates securities markets."),
            McqSeed("Economy", "Fiscal Deficit equals:", "Rev Exp − Rev Rec", "Total Exp − Total Rec (excl. borrowings)", "Tax − Non-tax", "Exports − Imports", 1, "Shows government's total borrowing requirement."),
            McqSeed("Economy", "Lorenz Curve & Gini Coefficient measure:", "Inflation", "Unemployment", "Income inequality", "GDP growth", 2, "Gini 0 = perfect equality, 1 = total inequality."),
            McqSeed("Economy", "Phillips Curve shows inverse relation between:", "Tax & GDP", "Inflation & Unemployment", "Saving & Investment", "Repo & CRR", 1, "Short-run trade-off."),
            McqSeed("Economy", "Stagflation refers to:", "Low inflation + High growth", "High inflation + Stagnant growth", "Deflation", "Hypergrowth", 1, "Simultaneous inflation & unemployment."),
            McqSeed("Economy", "Base year currently used for CPI (Combined):", "2004-05", "2011-12", "2012", "2015", 2, "CPI base = 2012 (GDP = 2011-12)."),
            McqSeed("Economy", "IFSC code has how many alphanumeric characters?", "9", "10", "11", "12", 2, "First 4 bank, 5th zero, last 6 branch."),
            McqSeed("Economy", "MICR cheque code contains how many digits?", "6", "9", "11", "12", 1, "City (3) + Bank (3) + Branch (3)."),
            McqSeed("Economy", "Gilt-edged securities refer to:", "Blue-chip stocks", "Government securities", "Gold bonds", "Crypto", 1, "Zero default-risk sovereign debt."),
            McqSeed("Economy", "Five-Year Plans in India were replaced by:", "Finance Commission", "NITI Aayog", "RBI", "SEBI", 1, "1 January 2015."),
            McqSeed("Economy", "Green Revolution father in India:", "Norman Borlaug", "M.S. Swaminathan", "Verghese Kurien", "Homi Bhabha", 1, "Verghese Kurien = White Revolution."),
            McqSeed("Economy", "M3 money supply is popularly called:", "Narrow money", "Broad money", "Reserve money", "Hot money", 1, "M3 = M1 + Time deposits."),
            McqSeed("Economy", "Which bank is India's largest public sector bank?", "PNB", "BoB", "SBI", "Canara", 2, "State Bank of India (Imperial Bank nationalised 1955)."),
            McqSeed("Economy", "GST Council is headed by:", "PM", "Union Finance Minister", "RBI Governor", "CAG", 1, "Constituted under Art 279A."),
            McqSeed("Economy", "Gresham's Law states:", "Good drives out bad", "Bad money drives out good", "Supply creates demand", "Prices fall with cash", 1, "When overvalued/undervalued coexist."),
            McqSeed("Economy", "SIDBI headquarters is located in:", "Mumbai", "New Delhi", "Lucknow", "Bengaluru", 2, "Apex MSME financing institution.")
        ))

        // 8. Quant & Reasoning Speed Drill (20)
        addPaper("mp_quant_drill", "Banking", "Quant & Reasoning Speed Drill (20 Qs)", "Arithmetic · Algebra · Series · Clocks", items = listOf(
            McqSeed("Quant", "Two successive discounts of 20% and 10% equal:", "30%", "28%", "26%", "32%", 1, "20+10−(20×10/100) = 28%."),
            McqSeed("Quant", "If CP of 12 pens = SP of 10 pens, profit % is:", "10%", "16.67%", "20%", "25%", 2, "(12−10)/10 × 100 = 20%."),
            McqSeed("Quant", "CI − SI on ₹10,000 at 10% p.a. for 2 years is:", "₹50", "₹100", "₹150", "₹200", 1, "P(R/100)² = 10000×0.01 = ₹100."),
            McqSeed("Quant", "Convert 72 km/h into m/s:", "15 m/s", "18 m/s", "20 m/s", "24 m/s", 2, "72 × 5/18 = 20 m/s."),
            McqSeed("Quant", "If x + 1/x = 4, then x² + 1/x² equals:", "12", "14", "16", "18", 1, "k² − 2 = 16 − 2 = 14."),
            McqSeed("Quant", "A does work in 10 days, B in 15 days. Together:", "5 days", "6 days", "7.5 days", "8 days", 1, "(10×15)/(10+15) = 6 days."),
            McqSeed("Quant", "Average speed for equal distances at 40 & 60 km/h:", "50 km/h", "48 km/h", "46 km/h", "52 km/h", 1, "2×40×60/(40+60) = 48 km/h."),
            McqSeed("Quant", "Angle between clock hands at 3:30 is:", "60°", "75°", "80°", "90°", 1, "|30(3) − 5.5(30)| = |90 − 165| = 75°."),
            McqSeed("Quant", "How many trailing zeros in 100!?", "20", "22", "24", "25", 2, "100/5 + 100/25 = 20 + 4 = 24."),
            McqSeed("Quant", "Sum of interior angles of a hexagon (6 sides):", "540°", "720°", "900°", "1080°", 1, "(6−2)×180 = 720°."),
            McqSeed("Quant", "Next number: 2, 6, 12, 20, 30, ?", "36", "40", "42", "44", 2, "n(n+1): 6×7 = 42."),
            McqSeed("Quant", "If sinθ = 3/5, then cosθ (acute) is:", "3/4", "4/5", "5/4", "2/5", 1, "3-4-5 Pythagorean triplet."),
            McqSeed("Quant", "Total factors of 36 (2² × 3²) are:", "6", "8", "9", "12", 2, "(2+1)(2+1) = 9."),
            McqSeed("Quant", "Mean proportional of 9 and 16 is:", "11", "12", "12.5", "14", 1, "√(9×16) = √144 = 12."),
            McqSeed("Quant", "Number of diagonals in an octagon (8 sides):", "16", "20", "24", "28", 1, "8×5/2 = 20."),
            McqSeed("Quant", "Probability of getting sum 7 on two dice:", "1/12", "1/9", "1/6", "1/4", 2, "6 favourable out of 36."),
            McqSeed("Quant", "Value of (256)^(1/4) is:", "2", "4", "8", "16", 1, "4⁴ = 256."),
            McqSeed("Quant", "In a class, A is 12th from left and 15th from right. Total:", "25", "26", "27", "28", 1, "12 + 15 − 1 = 26."),
            McqSeed("Quant", "How many odd days in 100 ordinary+leap years?", "3", "4", "5", "6", 2, "100 yrs = 5 odd days."),
            McqSeed("Quant", "If Mode = 12 and Median = 10, then Mean is:", "8", "9", "10", "11", 1, "Mode = 3M − 2Mean ⇒ 12 = 30 − 2Mean ⇒ Mean = 9.")
        ))

        return papers to questions
    }
}
