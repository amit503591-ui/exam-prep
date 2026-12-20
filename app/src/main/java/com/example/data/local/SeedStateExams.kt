package com.example.data.local

object SeedStateExams {
    fun items(): List<StateExamNoteEntity> = listOf(
        StateExamNoteEntity(
            id = "state_up_1",
            stateName = "Uttar Pradesh",
            examBody = "UPPSC · UPSSSC · RO/ARO",
            title = "Uttar Pradesh Special GK Digest",
            quickFacts = "Capital: Lucknow · Formation: 24 Jan 1950 · 75 Districts · 80 Lok Sabha Seats",
            keyPoints = "State Bird: Sarus Crane | State Animal: Barasingha | Flower: Palash | Tree: Ashoka\n" +
                "First Governor: Sarojini Naidu | First CM: Govind Ballabh Pant\n" +
                "Only UP National Park: Dudhwa NP (Lakhimpur Kheri); Ramsar leader among states\n" +
                "Major UNESCO Sites: Taj Mahal, Agra Fort, Fatehpur Sikri\n" +
                "GI Highlights: Banarasi Silk, Lucknow Chikankari, Kannauj Perfume, Firozabad Glass",
            schemesAndRivers = "Rivers: Ganga, Yamuna, Gomti, Ghaghara, Betwa · Schemes: ODOP (One District One Product), Kanya Sumangala Yojana"
        ),
        StateExamNoteEntity(
            id = "state_br_1",
            stateName = "Bihar",
            examBody = "BPSC · BSSC · Bihar Police",
            title = "Bihar Heritage, History & Polity Notes",
            quickFacts = "Capital: Patna · Formation: 22 Mar 1912 (Bihar Diwas) · 38 Districts · 40 Lok Sabha Seats",
            keyPoints = "Ancient centres: Nalanda & Vikramshila Universities; Pataliputra (Mauryan capital)\n" +
                "Buddhist & Jain landmarks: Bodh Gaya (Mahabodhi Temple), Vaishali, Rajgir, Pawapuri\n" +
                "1917 Champaran Satyagraha: Mahatma Gandhi's first civil disobedience in India\n" +
                "Only National Park: Valmiki Tiger Reserve (West Champaran)\n" +
                "Folk Art & GI Tags: Madhubani Painting, Shahi Litchi, Bhagalpuri Silk, Katarni Rice",
            schemesAndRivers = "Rivers: Ganga, Kosi ('Sorrow of Bihar'), Gandak, Son · Schemes: Saat Nischay-2, Mukhyamantri Kanya Utthan"
        ),
        StateExamNoteEntity(
            id = "state_rj_1",
            stateName = "Rajasthan",
            examBody = "RPSC · RAS · RSMSSB",
            title = "Rajasthan Geography, Forts & Culture",
            quickFacts = "Capital: Jaipur · Formation: 30 Mar 1949 · Largest State by Area · 25 Lok Sabha Seats",
            keyPoints = "Aravalli Range: Oldest fold mountains in India; highest peak Guru Shikhar (1,722 m, Mount Abu)\n" +
                "UNESCO Sites: Jaipur Pink City, Jantar Mantar, Keoladeo NP, 6 Hill Forts (Chittorgarh, Kumbhalgarh, Amber, etc.)\n" +
                "Tiger Reserves: Ranthambore, Sariska, Mukundra Hills, Ramgarh Vishdhari, Dholpur-Karauli\n" +
                "Lakes: Sambhar (largest inland saline lake), Pushkar, Pichola, Fateh Sagar\n" +
                "Classical/Folk Dances: Ghoomar, Kalbeliya (UNESCO Intangible Heritage)",
            schemesAndRivers = "Rivers: Luni (inland drainage), Chambal, Banas · Schemes: Indira Gandhi Nahar Project (lifeline of Thar)"
        ),
        StateExamNoteEntity(
            id = "state_mp_1",
            stateName = "Madhya Pradesh",
            examBody = "MPPSC · MPESB · Patwari",
            title = "Madhya Pradesh Forests, Tribes & Heritage",
            quickFacts = "Capital: Bhopal · Formation: 1 Nov 1956 · 'Heart of India' · 29 Lok Sabha Seats",
            keyPoints = "Highest forest cover (area) and highest number of National Parks & Tiger Reserves in India\n" +
                "Key Parks: Kanha, Bandhavgarh, Pench, Satpura, Panna, Kuno (Cheetah reintroduction)\n" +
                "UNESCO Sites: Khajuraho Temples, Sanchi Stupa, Bhimbetka Rock Shelters\n" +
                "Mineral Hub: Panna (Diamond mines), Malanjkhand (Copper), Singrauli (Energy capital)\n" +
                "Cleanest city streak leader: Indore; Major Tribes: Bhil, Gond, Baiga, Sahariya",
            schemesAndRivers = "Rivers: Narmada (Amarkantak origin), Tapi, Son, Betwa, Chambal · Schemes: Ladli Behna, CM Rise Schools"
        ),
        StateExamNoteEntity(
            id = "state_mh_1",
            stateName = "Maharashtra",
            examBody = "MPSC · Rajyaseva · Talathi",
            title = "Maharashtra Polity, Sahyadri & Economy",
            quickFacts = "Capital: Mumbai (Winter: Nagpur) · Formation: 1 May 1960 · 36 Districts · 48 Lok Sabha Seats",
            keyPoints = "Highest state GDP contributor; Mumbai hosts RBI, SEBI, BSE, NSE headquarters\n" +
                "Western Ghats (Sahyadri): Highest peak Kalsubai (1,646 m); Lonar crater lake (impact lake)\n" +
                "UNESCO Sites: Ajanta, Ellora, Elephanta Caves, Chhatrapati Shivaji Maharaj Terminus\n" +
                "Social Reformers: Jyotirao Phule, Savitribai Phule, Dr. B. R. Ambedkar, Shahu Maharaj\n" +
                "GI & Culture: Warli Art, Lavani, Paithani Sarees, Alphonso (Hapus) Mango",
            schemesAndRivers = "Rivers: Godavari (Trimbakeshwar), Krishna (Mahabaleshwar), Bhima, Tapi · Focus: Samruddhi Mahamarg, Jalyukt Shivar"
        ),
        StateExamNoteEntity(
            id = "state_wb_1",
            stateName = "West Bengal",
            examBody = "WBPSC · WBCS · WB Police",
            title = "West Bengal Sundarbans, History & Culture",
            quickFacts = "Capital: Kolkata · Formation: 26 Jan 1950 · 23 Districts · 42 Lok Sabha Seats",
            keyPoints = "Sundarbans Biosphere Reserve: World's largest mangrove forest & Royal Bengal Tiger habitat\n" +
                "Renaissance leaders: Raja Ram Mohan Roy, Ishwar Chandra Vidyasagar, Swami Vivekananda, Rabindranath Tagore\n" +
                "UNESCO Sites: Sundarbans NP, Darjeeling Himalayan Railway, Santiniketan\n" +
                "Key Peaks & Plateau: Sandakphu (highest peak in WB), Singalila NP, Chota Nagpur fringe\n" +
                "GI Tags: Darjeeling Tea (India's first GI tag, 2004), Baluchari Saree, Banglar Rasogolla",
            schemesAndRivers = "Rivers: Hooghly (Ganga distributary), Teesta, Damodar, Mahananda · Schemes: Kanyashree, Lakshmir Bhandar"
        ),
        StateExamNoteEntity(
            id = "state_tn_1",
            stateName = "Tamil Nadu",
            examBody = "TNPSC Group 1, 2 & 4",
            title = "Tamil Nadu Sangam History, Temples & Polity",
            quickFacts = "Capital: Chennai · Formation: 1 Nov 1956 (renamed TN in 1969) · 38 Districts · 39 Lok Sabha Seats",
            keyPoints = "Sangam Literature, Chola, Chera, Pandya & Pallava architectural legacies\n" +
                "UNESCO Sites: Great Living Chola Temples (Brihadeeswarar), Mahabalipuram, Nilgiri Mountain Railway\n" +
                "Nilgiri Peak: Doddabetta (2,637 m); Biosphere Reserves: Nilgiri, Gulf of Mannar, Agasthyamalai\n" +
                "Classical Dance: Bharatanatyam; Harvest Festival: Pongal (Jallikattu heritage)\n" +
                "High industrial & EV hub: Chennai, Coimbatore, Hosur; Spaceport expansion at Kulasekarapattinam",
            schemesAndRivers = "Rivers: Kaveri, Vaigai, Tamirabarani, Palar · Schemes: Pudhumai Penn, Chief Minister's Breakfast Scheme"
        ),
        StateExamNoteEntity(
            id = "state_ka_1",
            stateName = "Karnataka",
            examBody = "KPSC · KAS · KSP",
            title = "Karnataka Vijayanagara, Coffee & Tech Notes",
            quickFacts = "Capital: Bengaluru · Formation: 1 Nov 1956 (Rajyotsava) · 31 Districts · 28 Lok Sabha Seats",
            keyPoints = "Largest producer of coffee, raw silk, and gold (Hutti Mines) in India\n" +
                "UNESCO Sites: Hampi (Vijayanagara), Pattadakal, Sacred Ensembles of the Hoysalas\n" +
                "Key Wildlife: Bandipur, Nagarhole, Kudremukh, Kali (Anshi-Dandeli) reserves\n" +
                "Highest peak: Mullayanagiri (Baba Budangiri hills); Jog Falls on Sharavathi River\n" +
                "Science & Space: ISRO HQ, IISc, HAL & major aerospace ecosystem in Bengaluru",
            schemesAndRivers = "Rivers: Kaveri, Krishna, Tungabhadra, Sharavathi · Schemes: Gruha Lakshmi, Shakti free bus travel"
        ),
        StateExamNoteEntity(
            id = "state_gj_1",
            stateName = "Gujarat",
            examBody = "GPSC · GSSSB · Talati",
            title = "Gujarat Indus Valley, Coastline & Economy",
            quickFacts = "Capital: Gandhinagar · Formation: 1 May 1960 · Longest Coastline (1,600+ km) · 26 Lok Sabha Seats",
            keyPoints = "Harappan/IVC sites: Dholavira (UNESCO), Lothal (ancient dockyard, National Maritime Heritage Complex)\n" +
                "Only natural habitat of Asiatic Lions: Gir National Park; Marine NP in Gulf of Kutch\n" +
                "UNESCO Sites: Rani ki Vav (Patan), Champaner-Pavagadh, Historic City of Ahmedabad, Dholavira\n" +
                "Statue of Unity (182 m) at Ekta Nagar on Narmada; World's largest solar-wind park at Khavda\n" +
                "White Revolution hub: Amul Cooperative, Anand; GIFT City (IFSC financial hub)",
            schemesAndRivers = "Rivers: Narmada, Tapi, Sabarmati, Mahi · Projects: Sardar Sarovar Dam, Kalpsar & Sujalam Sufalam"
        ),
        StateExamNoteEntity(
            id = "state_hp_1",
            stateName = "Haryana & Punjab",
            examBody = "HPSC · HSSC · PPSC · PSSSB",
            title = "Haryana & Punjab Agrarian, Sports & History",
            quickFacts = "Joint Capital: Chandigarh · Reorganisation: 1 Nov 1966 · Major Green Revolution Belt",
            keyPoints = "Historic Battles of Panipat (1526, 1556, 1761) & Kurukshetra (Bhagavad Gita heritage)\n" +
                "IVC Highlights: Rakhigarhi (Haryana — largest known Harappan site), Ropar (Punjab)\n" +
                "Major Wetlands: Sultanpur & Bhindawas (Haryana); Harike, Kanjli & Ropar (Punjab)\n" +
                "Highest share of Olympic & Asian Games wrestling, boxing, and hockey medallists\n" +
                "Punjab Five Rivers (Doab system): Sutlej, Beas, Ravi, Chenab & Jhelum basin heritage",
            schemesAndRivers = "Key Dams & Canals: Bhakra-Nangal (Sutlej), Indira Gandhi Canal headworks (Harike Barrage)"
        )
    )
}
