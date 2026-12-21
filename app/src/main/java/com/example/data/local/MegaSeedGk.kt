package com.example.data.local

/**
 * 250+ high-yield Static GA facts across Polity, History, Geography, Economy,
 * Organisations, Culture, Books, Important Days, Awards & Sports.
 */
object MegaSeedGk {
    private fun gk(id: String, sec: String, title: String, fact: String, bullets: String, tags: String = "UPSC,SSC,Railways,State PSC") =
        StaticGkEntity(id = id, section = sec, title = title, keyFact = fact, bulletPoints = bullets, examTags = tags)

    fun items(): List<StaticGkEntity> = buildList {
        // --- POLITY: Key Articles (55) ---
        val articles = listOf(
            "Art. 1" to "Name and territory of the Union — India, that is Bharat, shall be a Union of States.",
            "Art. 3" to "Formation of new States and alteration of areas, boundaries or names of existing States.",
            "Art. 12" to "Definition of 'State' for Fundamental Rights (Part III).",
            "Art. 13" to "Laws inconsistent with Fundamental Rights are void — basis of Judicial Review.",
            "Art. 14" to "Equality before law and equal protection of the laws.",
            "Art. 15" to "Prohibition of discrimination on grounds of religion, race, caste, sex or place of birth.",
            "Art. 16" to "Equality of opportunity in matters of public employment.",
            "Art. 17" to "Abolition of Untouchability (enforced by Protection of Civil Rights Act, 1955).",
            "Art. 18" to "Abolition of Titles (except military and academic distinctions).",
            "Art. 19" to "Six freedoms: Speech, Assembly, Association, Movement, Residence & Profession.",
            "Art. 20" to "Protection in respect of conviction for offences (no ex-post facto, double jeopardy, self-incrimination).",
            "Art. 21" to "Protection of Life and Personal Liberty (includes Privacy, Clean Air, Speedy Trial).",
            "Art. 21A" to "Right to Education (6–14 yrs) added by 86th Amendment, 2002.",
            "Art. 22" to "Protection against arrest and detention in certain cases.",
            "Art. 23" to "Prohibition of traffic in human beings and forced labour (begar).",
            "Art. 24" to "Prohibition of employment of children under 14 years in factories/mines.",
            "Art. 25" to "Freedom of conscience and free profession, practice and propagation of religion.",
            "Art. 29" to "Protection of interests of minorities (language, script, culture).",
            "Art. 30" to "Right of minorities to establish and administer educational institutions.",
            "Art. 32" to "Right to Constitutional Remedies — 5 Writs (Heart & Soul of Constitution, Dr. Ambedkar).",
            "Art. 40" to "Organisation of Village Panchayats (Gandhian DPSP).",
            "Art. 44" to "Uniform Civil Code for citizens throughout the territory of India.",
            "Art. 45" to "Early childhood care and education for children below 6 years.",
            "Art. 48A" to "Protection and improvement of environment, forests and wildlife (42nd Amendment).",
            "Art. 50" to "Separation of Judiciary from Executive in public services.",
            "Art. 51" to "Promotion of international peace and security.",
            "Art. 51A" to "Fundamental Duties (11 duties; added by 42nd Amendment on Swaran Singh Committee).",
            "Art. 52" to "There shall be a President of India (Executive Head of Union).",
            "Art. 61" to "Procedure for Impeachment of the President of India.",
            "Art. 72" to "Pardoning powers of the President (Pardon, Commute, Remit, Respite, Reprieve).",
            "Art. 74" to "Council of Ministers headed by PM to aid and advise the President.",
            "Art. 76" to "Attorney General of India — highest law officer of the country.",
            "Art. 78" to "Duties of Prime Minister as respects furnishing of information to President.",
            "Art. 80" to "Composition of Rajya Sabha (max 250 members; 12 nominated).",
            "Art. 81" to "Composition of Lok Sabha (max 550 elected; Anglo-Indian nomination ended by 104th AA).",
            "Art. 108" to "Joint sitting of both Houses of Parliament (presided over by Lok Sabha Speaker).",
            "Art. 110" to "Definition of Money Bills (Speaker's decision is final).",
            "Art. 112" to "Annual Financial Statement (Union Budget).",
            "Art. 123" to "Power of President to promulgate Ordinances during recess of Parliament.",
            "Art. 124" to "Establishment and constitution of Supreme Court of India.",
            "Art. 143" to "Power of President to consult Supreme Court (Advisory Jurisdiction).",
            "Art. 148" to "Comptroller and Auditor-General (CAG) of India — Guardian of Public Purse.",
            "Art. 153" to "Governors of States (7th AA allowed one Governor for 2+ states).",
            "Art. 161" to "Pardoning power of Governor (cannot pardon death sentence or court-martial).",
            "Art. 165" to "Advocate General for the State.",
            "Art. 213" to "Power of Governor to promulgate Ordinances.",
            "Art. 226" to "Writ jurisdiction of High Courts (wider than Art. 32).",
            "Art. 243" to "Panchayati Raj Institutions (Part IX, 73rd AA, 1992).",
            "Art. 266" to "Consolidated Fund and Public Account of India.",
            "Art. 267" to "Contingency Fund of India.",
            "Art. 279A" to "GST Council (added by 101st Amendment, 2016).",
            "Art. 280" to "Finance Commission (constituted every 5 years by President).",
            "Art. 315" to "Public Service Commissions for Union (UPSC) and States (SPSC).",
            "Art. 324" to "Election Commission of India (superintendence, direction & control of elections).",
            "Art. 352" to "National Emergency (war, external aggression, or armed rebellion).",
            "Art. 356" to "President's Rule (failure of constitutional machinery in States).",
            "Art. 360" to "Financial Emergency (never proclaimed in India so far).",
            "Art. 368" to "Power of Parliament to amend the Constitution and procedure therefor."
        )
        articles.forEachIndexed { i, (art, desc) ->
            add(gk("mg_pol_$i", "Polity", "Constitution: $art", desc, "Part of Indian Constitution high-yield Articles list.\nFrequently asked in UPSC, SSC CGL, RPSC & State PSC prelims."))
        }

        // --- POLITY: Schedules & Amendments (22) ---
        val polityExtras = listOf(
            "1st Schedule" to "Names of States & Union Territories and their territorial jurisdiction.",
            "4th Schedule" to "Allocation of seats in Rajya Sabha to States and UTs.",
            "7th Schedule" to "Union List (100), State List (61) & Concurrent List (52).",
            "8th Schedule" to "22 Recognised Languages (initially 14; added Sindhi, Konkani, Manipuri, Nepali, Bodo, Dogri, Maithili, Santhali).",
            "9th Schedule" to "Land reform laws placed beyond judicial review (1st AA, 1951; subject to Basic Structure post-1973).",
            "10th Schedule" to "Anti-Defection Law added by 52nd Amendment, 1985.",
            "11th Schedule" to "29 subjects of Panchayati Raj (73rd AA, 1992).",
            "12th Schedule" to "18 subjects of Municipalities (74th AA, 1992).",
            "42nd Amendment (1976)" to "Mini-Constitution: added Socialist, Secular, Integrity & Fundamental Duties.",
            "44th Amendment (1978)" to "Removed Right to Property from FR (now Art. 300A); 'armed rebellion' replaced 'internal disturbance'.",
            "61st Amendment (1989)" to "Reduced voting age from 21 years to 18 years.",
            "73rd & 74th Amendments (1992)" to "Constitutional status to Panchayati Raj & Urban Local Bodies.",
            "86th Amendment (2002)" to "Made education (6–14 yrs) a Fundamental Right (Art. 21A) & 11th Duty.",
            "101st Amendment (2016)" to "Introduced Goods and Services Tax (GST) & Art. 279A.",
            "103rd Amendment (2019)" to "10% EWS reservation in education and public employment.",
            "104th Amendment (2020)" to "Extended SC/ST reservation; ended Anglo-Indian nomination.",
            "106th Amendment (2023)" to "Nari Shakti Vandan Adhiniyam — 33% reservation for women in Lok Sabha & State Assemblies.",
            "Sarkaria Commission (1983)" to "Reviewed Centre–State relations.",
            "Balwant Rai Mehta (1957)" to "Recommended 3-tier Panchayati Raj system.",
            "Ashok Mehta (1977)" to "Recommended 2-tier Panchayati Raj system.",
            "Kesavananda Bharati (1973)" to "Established the Basic Structure Doctrine (13-judge bench).",
            "Puttaswamy Case (2017)" to "Right to Privacy declared a Fundamental Right under Art. 21."
        )
        polityExtras.forEachIndexed { i, (t, f) ->
            add(gk("mg_polex_$i", "Polity", t, f, "Remember exact year, constitutional article & landmark ruling."))
        }

        // --- HISTORY: Ancient, Medieval & Modern Milestones (50) ---
        val history = listOf(
            "Indus Valley Civilization (2500–1750 BCE)" to "Harappa (Ravi, Daya Ram Sahni 1921) & Mohenjo-daro (Indus, R.D. Banerji 1922); grid town planning & drainage.",
            "Rigvedic Period (1500–1000 BCE)" to "10 Mandalas, 1028 Hymns; Gayatri Mantra in 3rd Mandala; Battle of Ten Kings on Parushni (Ravi).",
            "Buddhism: 4 Councils" to "1st Rajgir (Ajatashatru), 2nd Vaishali (Kalasoka), 3rd Pataliputra (Ashoka), 4th Kashmir (Kanishka).",
            "Jainism: 24 Tirthankaras" to "1st Rishabhadeva, 23rd Parshvanatha, 24th Mahavira (Kundagrama); Triratna: Right Faith, Knowledge, Conduct.",
            "Mauryan Empire (322–185 BCE)" to "Founded by Chandragupta Maurya (Chanakya's Arthashastra); Megasthenes wrote Indica.",
            "Emperor Ashoka (268–232 BCE)" to "Kalinga War (261 BCE, 13th Rock Edict); inscriptions deciphered by James Prinsep (1837).",
            "Gupta Age (Golden Age)" to "Samudragupta (Napoleon of India, Prayag Prashasti), Chandragupta II (Kalidasa, Aryabhata, Fa-Hien).",
            "Harshavardhana (606–647 CE)" to "Capital Kannauj; Xuanzang (Hiuen Tsang) visited; Banabhatta wrote Harshacharita.",
            "Chola Empire" to "Famous for bronze Nataraja, Brihadeeswarar Temple (Rajaraja I, Thanjavur) & village self-govt (Uttaramerur).",
            "First Battle of Tarain (1191)" to "Prithviraj Chauhan defeated Muhammad Ghori.",
            "Second Battle of Tarain (1192)" to "Muhammad Ghori defeated Prithviraj Chauhan — laid foundation of Delhi Sultanate.",
            "Slave Dynasty (1206–1290)" to "Qutb-ud-din Aibak (Qutub Minar start), Iltutmish (Iqta, silver Tanka), Razia Sultan, Balban (Sijdah/Paibos).",
            "Alauddin Khalji (1296–1316)" to "Market control policy, Dagh (horse branding) & Chehra (descriptive roll).",
            "Muhammad bin Tughlaq" to "Token currency, capital shift Delhi→Daulatabad; Ibn Battuta visited.",
            "First Battle of Panipat (1526)" to "Babur defeated Ibrahim Lodi — founded Mughal Empire using artillery.",
            "Battle of Khanwa (1527)" to "Babur defeated Rana Sanga of Mewar.",
            "Second Battle of Panipat (1556)" to "Akbar (Bairam Khan) defeated Hemu.",
            "Battle of Haldighati (1576)" to "Maharana Pratap vs Mughal army (Man Singh) near Khamnor.",
            "Akbar's Reforms" to "Abolished Jizya (1564), Ibadat Khana, Din-i-Ilahi (1582), Mansabdari & Dahsala (Todar Mal).",
            "Third Battle of Panipat (1761)" to "Ahmad Shah Abdali defeated the Marathas.",
            "Battle of Plassey (1757)" to "Robert Clive defeated Siraj-ud-Daulah — beginning of British political rule.",
            "Battle of Buxar (1764)" to "Hector Munro defeated Mir Qasim, Shuja-ud-Daulah & Shah Alam II → Treaty of Allahabad (1765).",
            "Regulating Act (1773)" to "First step to regulate EIC; Warren Hastings became Governor-General of Bengal.",
            "Permanent Settlement (1793)" to "Introduced by Lord Cornwallis in Bengal, Bihar & Odisha (Zamindari).",
            "Abolition of Sati (1829)" to "Lord William Bentinck with Raja Ram Mohan Roy (Brahmo Samaj, 1828).",
            "Wood's Despatch (1854)" to "Magna Carta of English Education in India (Lord Dalhousie).",
            "Revolt of 1857" to "Barrackpore (Mangal Pandey), Meerut (10 May), Delhi (Bahadur Shah Zafar), Jhansi (Rani Lakshmibai), Kanpur (Nana Saheb).",
            "Indian National Congress (1885)" to "Founded by A.O. Hume in Bombay; 1st President W.C. Bonnerjee (72 delegates).",
            "Partition of Bengal (1905)" to "By Lord Curzon; triggered Swadeshi & Boycott Movement; annulled in 1911.",
            "Surat Split (1907)" to "INC split into Moderates (Gokhale) & Extremists (Lal-Bal-Pal).",
            "Morley-Minto Reforms (1909)" to "Introduced separate electorates for Muslims (Father of Communal Electorate: Minto).",
            "Lucknow Pact (1916)" to "Reunion of INC factions & pact between Congress and Muslim League.",
            "Champaran Satyagraha (1917)" to "Gandhiji's first civil disobedience in India against Tinkathia indigo system.",
            "Kheda & Ahmedabad Mill (1918)" to "First non-cooperation & first hunger strike by Mahatma Gandhi.",
            "Jallianwala Bagh (13 Apr 1919)" to "Amritsar massacre under Gen. Dyer; Tagore returned Knighthood; Hunter Commission.",
            "Non-Cooperation Movement (1920)" to "Suspended in Feb 1922 after Chauri Chaura incident (Gorakhpur).",
            "Kakori Train Action (1925)" to "HRA revolutionaries (Ram Prasad Bismil, Ashfaqulla Khan, Rajendra Lahiri).",
            "Simon Commission (1928)" to "All-white 7-member commission; 'Simon Go Back'; Lala Lajpat Rai martyred.",
            "Lahore Session (1929)" to "Presided by J.L. Nehru; Purna Swaraj resolution; 26 Jan 1930 Independence Day pledge.",
            "Dandi March / CDM (12 Mar 1930)" to "Sabarmati to Dandi (240 miles, 24 days, 78 followers) to break Salt Law.",
            "Poona Pact (1932)" to "Between Mahatma Gandhi & Dr. B.R. Ambedkar (reserved seats instead of separate electorates).",
            "Govt. of India Act (1935)" to "Blueprint of Constitution: Provincial Autonomy, Federal Court, RBI (1935).",
            "Quit India Movement (8 Aug 1942)" to "Gowalia Tank, Bombay; slogan 'Do or Die' (Gandhiji).",
            "INA / Azad Hind Fauj" to "Led by Subhas Chandra Bose ('Give me blood, I will give you freedom'); Delhi Chalo.",
            "Cabinet Mission (1946)" to "Pethick-Lawrence, Stafford Cripps, A.V. Alexander — set up Constituent Assembly.",
            "Mountbatten Plan (3 June 1947)" to "Indian Independence Act 1947; Partition & Independence on 15 Aug 1947.",
            "Arya Samaj (1875)" to "Founded by Swami Dayanand Saraswati ('Go back to the Vedas', Satyarth Prakash).",
            "Ramakrishna Mission (1897)" to "Founded by Swami Vivekananda (1893 Chicago Parliament of Religions).",
            "Satyashodhak Samaj (1873)" to "Founded by Jyotirao Phule (wrote Gulamgiri).",
            "Prarthana Samaj (1867)" to "Founded by Atmaram Pandurang (later M.G. Ranade)."
        )
        history.forEachIndexed { i, (t, f) ->
            add(gk("mg_his_$i", "History", t, f, "Chronology is heavily tested — match year, leader & outcome."))
        }

        // --- GEOGRAPHY: Rivers, Passes, Parks, Lakes, Soils, Dams (55) ---
        val geo = listOf(
            "Indus River System" to "Origin: Bokhar Chu glacier (Tibet); tributaries: Jhelum, Chenab, Ravi, Beas, Sutlej (Indus Waters Treaty 1960).",
            "Ganga River System" to "Alaknanda + Bhagirathi meet at Devprayag; longest river in India (2,525 km); enters Bangladesh as Padma.",
            "Brahmaputra River" to "Tsangpo (Tibet) → Siang/Dihang (Arunachal) → Brahmaputra (Assam) → Jamuna (Bangladesh); Majuli largest river island.",
            "Peninsular East-Flowing Rivers" to "Mahanadi, Godavari (Dakshin Ganga, longest peninsular), Krishna, Kaveri — form deltas in Bay of Bengal.",
            "Peninsular West-Flowing Rivers" to "Narmada & Tapi (flow in rift valleys), Mahi (cuts Tropic of Cancer twice), Sabarmati, Luni (inland).",
            "Five Prayags (Uttarakhand)" to "Vishnuprayag (Dhauliganga), Nandaprayag (Nandakini), Karnaprayag (Pindar), Rudraprayag (Mandakini), Devprayag (Bhagirathi).",
            "Zoji La Pass" to "Connects Srinagar and Leh (Ladakh, Great Himalayas).",
            "Rohtang & Atal Tunnel" to "Pir Panjal range, Himachal Pradesh (Kullu–Lahaul–Spiti).",
            "Shipki La Pass" to "Himachal Pradesh–Tibet border; Sutlej enters India here.",
            "Nathu La & Jelep La" to "Sikkim–Tibet passes (Indo-China trade route).",
            "Bomdi La & Diphu" to "Arunachal Pradesh mountain passes.",
            "Western Ghats Passes" to "Thal Ghat (Mumbai–Nashik), Bhor Ghat (Mumbai–Pune), Pal Ghat (TN–Kerala).",
            "Wular Lake (J&K)" to "Largest freshwater lake in India (tectonic origin, fed by Jhelum).",
            "Chilika Lake (Odisha)" to "Largest brackish water lagoon in India; first Indian Ramsar site (1981).",
            "Loktak Lake (Manipur)" to "Famous for floating Phumdis & Keibul Lamjao (world's only floating National Park; Sangai deer).",
            "Sambhar Lake (Rajasthan)" to "Largest inland saltwater lake in India.",
            "Lonar Lake (Maharashtra)" to "Crater/meteorite impact lake in basalt rock.",
            "Pulicat Lake (AP–TN)" to "Second largest brackish lagoon; Sriharikota barrier island.",
            "Vembanad Lake (Kerala)" to "Longest lake in India (host of Nehru Trophy Boat Race).",
            "Jim Corbett NP (Uttarakhand)" to "India's oldest National Park (1936, formerly Hailey NP); Project Tiger launched here (1973).",
            "Kaziranga NP (Assam)" to "UNESCO site; world's largest population of Greater One-Horned Rhinoceros.",
            "Gir NP (Gujarat)" to "Only natural habitat of the Asiatic Lion.",
            "Sundarbans NP (West Bengal)" to "Largest mangrove forest; Royal Bengal Tiger; UNESCO site.",
            "Hemis NP (Ladakh)" to "Largest National Park in India by area (Snow Leopard).",
            "South Button NP (Andaman)" to "Smallest National Park in India.",
            "Dachigam NP (J&K)" to "Famous for Hangul (Kashmir Stag).",
            "Kuno NP (Madhya Pradesh)" to "Site of Project Cheetah reintroduction (Namibia & South Africa).",
            "Silent Valley NP (Kerala)" to "Tropical evergreen rainforest (Lion-tailed Macaque).",
            "Periyar NP (Kerala)" to "Elephant & Tiger reserve around Periyar Lake.",
            "Kanha & Bandhavgarh (MP)" to "High tiger density; Barasingha (hard ground swamp deer) at Kanha.",
            "Ranthambore & Sariska (RJ)" to "Famous Tiger Reserves in Rajasthan; Keoladeo (Bharatpur) UNESCO bird sanctuary.",
            "Dudhwa NP (UP)" to "Only National Park of Uttar Pradesh (Lakhimpur Kheri).",
            "Valmiki NP (Bihar)" to "Only National Park of Bihar (West Champaran).",
            "Nanda Devi & Valley of Flowers" to "UNESCO World Heritage sites in Uttarakhand.",
            "Jog Falls (Karnataka)" to "On Sharavati river (highest untiered plunge waterfall).",
            "Kunchikal Falls (Karnataka)" to "Highest tiered waterfall in India (Varahi river).",
            "Dhuandhar Falls (MP)" to "On Narmada river at Marble Rocks (Bhedaghat, Jabalpur).",
            "Alluvial Soil" to "Most widespread in India (~43%); Khadar (new, fertile) vs Bhangar (old).",
            "Black Soil (Regur)" to "Deccan basalt lava; self-ploughing, high moisture retention; ideal for Cotton.",
            "Red & Yellow Soil" to "Iron oxide gives red colour; crystalline igneous rocks.",
            "Laterite Soil" to "Formed by intense leaching in heavy rain; ideal for tea, coffee & cashew.",
            "Tropic of Cancer (23.5°N)" to "Passes through 8 Indian states: GJ, RJ, MP, CG, JH, WB, TR, MZ.",
            "IST Meridian (82.5°E)" to "Passes through Mirzapur (UP) & 5 states: UP, MP, CG, OD, AP (GMT +5:30).",
            "Longest Coastline States" to "Gujarat > Andhra Pradesh > Tamil Nadu > Maharashtra.",
            "Major Indian Peaks" to "K2/Godwin-Austen (8611m, Karakoram), Kangchenjunga (8586m, highest in India), Nanda Devi (7816m), Anamudi (2695m, highest S. India), Guru Shikhar (1722m, Aravalli).",
            "Bhakra Nangal Dam" to "Sutlej river (HP/PB); Gobind Sagar reservoir.",
            "Tehri Dam (Uttarakhand)" to "Bhagirathi river — highest dam in India (260.5 m).",
            "Hirakud Dam (Odisha)" to "Mahanadi river — longest earthen dam in India (~25.8 km).",
            "Sardar Sarovar Dam (Gujarat)" to "Narmada river (benefits GJ, MP, MH, RJ).",
            "Nagarjuna Sagar Dam" to "Krishna river (Telangana–Andhra Pradesh).",
            "Atmosphere Layers" to "Troposphere (weather) → Stratosphere (ozone) → Mesosphere (meteors burn) → Thermosphere (ionosphere/aurora) → Exosphere.",
            "Primary Ocean Currents" to "Warm: Gulf Stream, Kuroshio, Agulhas. Cold: Labrador, Humboldt (Peru), Benguela, Oyashio.",
            "Major World Deserts" to "Sahara (Africa), Gobi (Asia, cold), Atacama (Chile, driest), Kalahari (Africa), Thar (India–Pak).",
            "Major World Straits" to "Malacca (Andaman–S. China), Hormuz (Persian Gulf), Bab-el-Mandeb (Red Sea), Gibraltar (Med–Atlantic), Palk (India–SL).",
            "Project Tiger / Elephant" to "Project Tiger: 1973; Project Elephant: 1992; Wildlife Protection Act: 1972; Environment Act: 1986."
        )
        geo.forEachIndexed { i, (t, f) ->
            add(gk("mg_geo_$i", "Geography", t, f, "Map-based & pair-matching questions frequently test states, rivers & UNESCO tags."))
        }

        // --- ORGANISATIONS, ECONOMY, CULTURE, BOOKS, DAYS, AWARDS & SPORTS (75) ---
        val orgs = listOf(
            "UN Headquarters" to "New York, USA (Est. 24 Oct 1945; 193 members; 6 organs).",
            "WHO" to "World Health Organization — Geneva, Switzerland (7 Apr 1948).",
            "IMF & World Bank" to "Washington, D.C., USA (Bretton Woods twins, 1944).",
            "WTO" to "World Trade Organization — Geneva (1 Jan 1995; replaced GATT).",
            "ILO" to "International Labour Organization — Geneva (1919).",
            "UNESCO" to "Paris, France (1945; Education, Science & Culture).",
            "UNICEF" to "New York, USA (1946; Children's Fund).",
            "ICJ" to "International Court of Justice — The Hague, Netherlands (15 judges, 9-yr term).",
            "FAO & WFP" to "Rome, Italy (Food & Agriculture / World Food Programme).",
            "IAEA & OPEC" to "Vienna, Austria (Atomic Energy / Oil Exporting Countries).",
            "NATO" to "Brussels, Belgium (Est. 1949; 32 members).",
            "ASEAN" to "Jakarta, Indonesia (1967; 10 SE Asian nations).",
            "SAARC" to "Kathmandu, Nepal (1985; 8 South Asian nations).",
            "BRICS" to "Brazil, Russia, India, China, South Africa + expanded members (NDB HQ: Shanghai).",
            "ADB" to "Asian Development Bank — Manila, Philippines (1966).",
            "AIIB" to "Asian Infrastructure Investment Bank — Beijing, China (2016).",
            "ISA (Solar Alliance)" to "International Solar Alliance — Gurugram, India (2015, India–France).",
            "RBI" to "Reserve Bank of India — Mumbai (Est. 1 Apr 1935, Hilton Young Commission, nationalised 1949).",
            "SEBI" to "Mumbai (statutory 1992; regulates stock market & investors).",
            "NABARD" to "Mumbai (12 Jul 1982, B. Sivaraman Committee; rural credit).",
            "SIDBI" to "Lucknow (1990; MSME financing).",
            "IRDAI" to "Hyderabad (1999; insurance regulator).",
            "TRAI" to "New Delhi (1997; telecom regulator).",
            "ISRO" to "Bengaluru (15 Aug 1969; founder Vikram Sarabhai).",
            "DRDO" to "New Delhi (1958; defence R&D)."
        )
        orgs.forEachIndexed { i, (t, f) -> add(gk("mg_org_$i", "Organisations", t, f, "Remember HQ city + founding year.")) }

        val econCulture = listOf(
            "GDP vs GNP" to "GNP = GDP + Net Factor Income from Abroad (NFIA). NNP at Factor Cost = National Income.",
            "Monetary Policy Committee (MPC)" to "6 members (3 RBI incl. Governor + 3 Govt.); inflation target 4% ± 2%.",
            "Repo vs Reverse Repo" to "Repo: RBI lends short-term to banks. Reverse Repo: RBI absorbs liquidity. CRR (cash), SLR (liquid assets).",
            "Fiscal Deficit" to "Total Expenditure − Total Receipts (excluding borrowings). Primary Deficit = Fiscal Deficit − Interest Payments.",
            "Green Revolution (1966–67)" to "M.S. Swaminathan (India) & Norman Borlaug (World); HYV wheat & rice in PB, HR, W.UP.",
            "White Revolution (1970)" to "Operation Flood; Dr. Verghese Kurien (Amul, Anand, Gujarat).",
            "NITI Aayog" to "Replaced Planning Commission on 1 Jan 2015; PM is Chairperson; think-tank for cooperative federalism.",
            "GST Slabs" to "0%, 5%, 12%, 18%, 28% (effective 1 Jul 2017; Vijay Kelkar taskforce; 101st AA).",
            "Bharatanatyam (Tamil Nadu)" to "Oldest classical dance form; temple origins (Rukmini Devi Arundale).",
            "Kathak (North India / UP)" to "Birju Maharaj, Lucknow & Jaipur gharanas; storytelling dance.",
            "Kathakali & Mohiniyattam" to "Both classical dances of Kerala.",
            "Kuchipudi" to "Classical dance of Andhra Pradesh (brass plate dance).",
            "Odissi & Manipuri" to "Classical dances of Odisha & Manipur respectively.",
            "Sattriya (Assam)" to "Introduced by Vaishnava saint Srimanta Sankardev (8th classical dance).",
            "Hindustani vs Carnatic Music" to "North (Ragas, Gharanas, Tabla) vs South (Tyagaraja, Purandara Dasa, Mridangam).",
            "UNESCO Heritage Highlights" to "Ajanta/Ellora, Taj Mahal, Hampi, Konark, Khajuraho, Nalanda, Dholavira, Ramappa, Santiniketan, Hoysala Temples.",
            "Discovery of India / Glimpses" to "Jawaharlal Nehru (also Autobiography).",
            "Wings of Fire / Ignited Minds" to "Dr. A.P.J. Abdul Kalam.",
            "Arthashastra" to "Kautilya (Chanakya) — statecraft, taxation & espionage.",
            "Rajatarangini" to "Kalhana — history of Kashmir kings.",
            "Ain-i-Akbari & Akbarnama" to "Abul Fazl — Mughal administration under Akbar.",
            "Gitanjali" to "Rabindranath Tagore — Nobel Prize in Literature (1913, first Asian).",
            "Malgudi Days / The Guide" to "R.K. Narayan.",
            "Godan / Gaban / Kafan" to "Munshi Premchand.",
            "My Experiments with Truth" to "Mahatma Gandhi.",
            "Poverty & Un-British Rule" to "Dadabhai Naoroji (Drain of Wealth Theory, Grand Old Man of India).",
            "Annihilation of Caste" to "Dr. B.R. Ambedkar.",
            "Hind Swaraj (1909)" to "Mahatma Gandhi (written in Gujarati).",
            "World Environment Day" to "5 June (UN theme every year; est. Stockholm 1972).",
            "National Science Day" to "28 February (Raman Effect discovery, 1928).",
            "National Youth Day" to "12 January (Swami Vivekananda's birth anniversary).",
            "International Yoga Day" to "21 June (adopted by UN in 2014).",
            "National Sports Day" to "29 August (Major Dhyan Chand's birthday).",
            "Hindi Diwas" to "14 September (World Hindi Day: 10 January).",
            "Constitution Day" to "26 November (adopted 1949; enforced 26 Jan 1950).",
            "Kisan Diwas" to "23 December (Chaudhary Charan Singh).",
            "Earth Day & Ozone Day" to "Earth Day: 22 April | World Ozone Day: 16 September (Montreal Protocol).",
            "Human Rights Day" to "10 December (UDHR 1948).",
            "Teachers' Day" to "5 September (India, Dr. S. Radhakrishnan) | 5 October (World).",
            "Bharat Ratna" to "India's highest civilian award (instituted 1954; first: Rajagopalachari, Radhakrishnan, C.V. Raman).",
            "Jnanpith Award" to "Highest Indian literary award (first: G. Sankara Kurup, 1965).",
            "Dadasaheb Phalke Award" to "Highest award in Indian cinema (first: Devika Rani, 1969).",
            "Major Dhyan Chand Khel Ratna" to "Highest sporting honour in India (formerly Rajiv Gandhi Khel Ratna).",
            "Ramon Magsaysay Award" to "Often called Asia's Nobel Prize (first Indian: Vinoba Bhave, 1958).",
            "Indian Nobel Laureates" to "Tagore (1913), C.V. Raman (1930), Khorana (1968), Mother Teresa (1979), S. Chandrasekhar (1983), Amartya Sen (1998), V. Ramakrishnan (2009), Kailash Satyarthi (2014), Abhijit Banerjee (2019).",
            "Hockey Trophies" to "Aga Khan Cup, Dhyan Chand Trophy, Sultan Azlan Shah Cup, Rangaswami Cup.",
            "Cricket Trophies" to "Ranji, Duleep, Deodhar, Irani, Vijay Hazare, Border-Gavaskar.",
            "Football Trophies" to "Santosh Trophy, Durand Cup (oldest in Asia), Subroto Cup, Rovers Cup.",
            "Badminton Trophies" to "Thomas Cup (Men), Uber Cup (Women), Sudirman Cup (Mixed).",
            "Olympics Rings Colours" to "Blue (Europe), Yellow (Asia), Black (Africa), Green (Oceania), Red (Americas)."
        )
        econCulture.forEachIndexed { i, (t, f) ->
            val sec = when {
                i < 8 -> "Economy"
                i < 16 -> "Culture"
                i < 28 -> "Culture"
                i < 39 -> "Organisations"
                else -> "Culture"
            }
            add(gk("mg_ec_$i", sec, t, f, "High-frequency one-liner across SSC, Railways, Banking & State PSC exams."))
        }
    }
}
