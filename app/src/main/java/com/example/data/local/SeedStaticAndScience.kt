package com.example.data.local

object SeedStaticAndScience {
    fun staticGkItems(): List<StaticGkEntity> = listOf(
        StaticGkEntity(
            id = "gk_pol_1",
            section = "Polity",
            title = "Fundamental Rights (Articles 12–35)",
            keyFact = "Part III of the Indian Constitution, known as the Magna Carta of India, guarantees six enforceable Fundamental Rights.",
            bulletPoints = "Art 14–18: Right to Equality (Art 17 abolishes untouchability)\n" +
                "Art 19–22: Right to Freedom (Art 21 Life & Personal Liberty)\n" +
                "Art 23–24: Right against Exploitation\n" +
                "Art 25–28: Right to Freedom of Religion\n" +
                "Art 29–30: Cultural & Educational Rights\n" +
                "Art 32: Constitutional Remedies (Heart & Soul — Dr. Ambedkar)",
            examTags = "UPSC,SSC,State PSC,Defence,Railways"
        ),
        StaticGkEntity(
            id = "gk_pol_2",
            section = "Polity",
            title = "Key Constitutional Amendments",
            keyFact = "Article 368 empowers Parliament to amend the Constitution without altering its Basic Structure (Kesavananda Bharati, 1973).",
            bulletPoints = "42nd (1976): Added Socialist, Secular, Integrity & Fundamental Duties (Art 51A)\n" +
                "44th (1978): Right to Property moved to legal right under Art 300A\n" +
                "61st (1988): Lowered voting age from 21 to 18 years\n" +
                "73rd & 74th (1992): Panchayati Raj & Municipalities\n" +
                "86th (2002): Free compulsory education (Art 21A)\n" +
                "101st (2016): Goods and Services Tax (GST)",
            examTags = "UPSC,SSC,State PSC,Banking"
        ),
        StaticGkEntity(
            id = "gk_his_1",
            section = "History",
            title = "Indian National Movement Milestones",
            keyFact = "Major freedom-struggle landmarks between 1885 and 1947 asked repeatedly in SSC, Railways, and UPSC Prelims.",
            bulletPoints = "1885: Indian National Congress founded (A.O. Hume, Bombay)\n" +
                "1905: Partition of Bengal & Swadeshi Movement\n" +
                "1919: Jallianwala Bagh Massacre & Rowlatt Act\n" +
                "1920: Non-Cooperation Movement launched\n" +
                "1930: Dandi Salt March & Civil Disobedience\n" +
                "1942: Quit India Movement ('Do or Die' call)",
            examTags = "UPSC,SSC,Railways,Defence,State PSC"
        ),
        StaticGkEntity(
            id = "gk_geo_1",
            section = "Geography",
            title = "Major Himalayan & Peninsular Rivers",
            keyFact = "Himalayan rivers are perennial (snow + rain fed), whereas Peninsular rivers are mostly seasonal.",
            bulletPoints = "Ganga: Longest river in India (2,525 km); originates at Gangotri (Bhagirathi)\n" +
                "Brahmaputra: Known as Tsangpo in Tibet, Jamuna in Bangladesh\n" +
                "Godavari: Largest Peninsular river ('Dakshin Ganga')\n" +
                "Narmada & Tapi: Major west-flowing rift-valley rivers draining into Arabian Sea\n" +
                "Kaveri: Forms Shivanasamudra waterfalls & fertile delta",
            examTags = "SSC,Railways,UPSC,State PSC,Defence"
        ),
        StaticGkEntity(
            id = "gk_geo_2",
            section = "Geography",
            title = "Important National Parks & Biosphere Reserves",
            keyFact = "Jim Corbett (Uttarakhand, 1936) is India's first National Park, originally named Hailey National Park.",
            bulletPoints = "Kaziranga (Assam): One-horned rhinoceros\n" +
                "Gir (Gujarat): Only natural habitat of Asiatic lions\n" +
                "Keibul Lamjao (Manipur): World's only floating national park (Loktak Lake)\n" +
                "Sundarbans (West Bengal): Royal Bengal Tiger & mangroves\n" +
                "Hemis (Ladakh): Largest national park in India (Snow Leopard)",
            examTags = "SSC,Railways,UPSC,State PSC"
        ),
        StaticGkEntity(
            id = "gk_eco_1",
            section = "Economy",
            title = "Monetary Policy Tools of RBI",
            keyFact = "The Monetary Policy Committee (MPC) has 6 members (3 RBI + 3 Govt) chaired by the RBI Governor, targeting 4% ± 2% CPI inflation.",
            bulletPoints = "Repo Rate: Rate at which banks borrow short-term funds from RBI\n" +
                "Reverse Repo / SDF: Rate used to absorb excess liquidity\n" +
                "CRR: Cash Reserve Ratio held with RBI (no interest paid)\n" +
                "SLR: Statutory Liquidity Ratio maintained in liquid assets/G-Secs\n" +
                "Bank Rate: Long-term lending rate without collateral",
            examTags = "Banking,UPSC,SSC,State PSC"
        ),
        StaticGkEntity(
            id = "gk_org_1",
            section = "Organisations",
            title = "World Bodies & Headquarters",
            keyFact = "High-frequency one-liner table for Banking, Railways, and SSC General Awareness sections.",
            bulletPoints = "United Nations (UN): New York, USA (1945)\n" +
                "World Bank & IMF: Washington, D.C., USA\n" +
                "WHO, WTO, ILO & WIPO: Geneva, Switzerland\n" +
                "UNESCO: Paris, France | FAO: Rome, Italy\n" +
                "ADB (Asian Development Bank): Manila, Philippines\n" +
                "ASEAN: Jakarta, Indonesia | SAARC: Kathmandu, Nepal",
            examTags = "Banking,SSC,Railways,UPSC,Defence"
        ),
        StaticGkEntity(
            id = "gk_cul_1",
            section = "Culture",
            title = "Classical Dances of India (8 Forms)",
            keyFact = "Recognized by Sangeet Natak Akademi based on Bharata Muni's Natyashastra traditions.",
            bulletPoints = "Bharatanatyam — Tamil Nadu\n" +
                "Kathak — North India (UP)\n" +
                "Kathakali & Mohiniyattam — Kerala\n" +
                "Kuchipudi — Andhra Pradesh\n" +
                "Odissi — Odisha | Manipuri — Manipur\n" +
                "Sattriya — Assam (introduced by Srimanta Sankardev)",
            examTags = "SSC,Railways,State PSC,UPSC"
        )
    )

    fun scienceItems(): List<ScienceNoteEntity> = listOf(
        ScienceNoteEntity(
            id = "sci_phy_1",
            branch = "Physics",
            topic = "Mechanics & Laws",
            title = "Newton's Laws & Essential SI Units",
            summary = "Fundamental classical mechanics relationships and SI derived units tested in almost every competitive exam.",
            keyFacts = "1st Law (Inertia): Body resists state change unless net external force acts\n" +
                "2nd Law: F = m × a (Unit: Newton, 1 N = 1 kg·m/s²)\n" +
                "3rd Law: Every action has equal & opposite reaction\n" +
                "Power: Watt (J/s) | Pressure: Pascal (N/m²) | Frequency: Hertz (s⁻¹)\n" +
                "Charge: Coulomb | Potential: Volt | Resistance: Ohm (Ω)",
            memoryTip = "Work, Energy & Heat all share the exact same SI unit: Joule (J)."
        ),
        ScienceNoteEntity(
            id = "sci_phy_2",
            branch = "Physics",
            topic = "Optics & Waves",
            title = "Mirrors, Lenses & Human Eye Defects",
            summary = "Quick comparison of image formation and optical corrections for vision defects.",
            keyFacts = "Concave mirror: Shaving mirrors, headlights, solar furnaces\n" +
                "Convex mirror: Vehicle rear-view mirrors (wide field, virtual & erect)\n" +
                "Myopia (near-sightedness): Corrected using Concave lens\n" +
                "Hypermetropia (far-sightedness): Corrected using Convex lens\n" +
                "Sky appears blue due to Rayleigh Scattering; stars twinkle due to refraction",
            memoryTip = "Remember 'Myo-Concave' (M-C): Minus/Concave lens fixes Myopia."
        ),
        ScienceNoteEntity(
            id = "sci_che_1",
            branch = "Chemistry",
            topic = "Everyday Chemistry",
            title = "Common Chemical Names & Formulas",
            summary = "Most frequently repeated household and industrial compounds in SSC, Railways, and Defence papers.",
            keyFacts = "Baking Soda (Sodium Bicarbonate): NaHCO₃\n" +
                "Washing Soda (Sodium Carbonate): Na₂CO₃·10H₂O\n" +
                "Bleaching Powder (Calcium Oxychloride): CaOCl₂\n" +
                "Plaster of Paris: CaSO₄·½H₂O | Gypsum: CaSO₄·2H₂O\n" +
                "Laughing Gas: Nitrous Oxide (N₂O) | Dry Ice: Solid CO₂",
            memoryTip = "Gypsum has '2' waters (2H₂O); heating removes 1½ waters to leave Plaster of Paris (½H₂O)."
        ),
        ScienceNoteEntity(
            id = "sci_che_2",
            branch = "Chemistry",
            topic = "Acids, Bases & pH",
            title = "pH Scale & Natural Acid Sources",
            summary = "Acids have pH < 7 (turn blue litmus red), neutral is 7, bases have pH > 7 (turn red litmus blue).",
            keyFacts = "Lemon / Orange: Citric Acid | Vinegar: Acetic Acid\n" +
                "Curd / Sour Milk: Lactic Acid | Tamarind / Grapes: Tartaric Acid\n" +
                "Ant / Nettle Sting: Formic (Methanoic) Acid\n" +
                "Human Blood pH: ~7.35–7.45 (slightly alkaline)\n" +
                "Acid Rain: pH below 5.6 (mainly SO₂ & NOₓ oxides)",
            memoryTip = "ABeR: Acid turns Blue litmus to Red."
        ),
        ScienceNoteEntity(
            id = "sci_bio_1",
            branch = "Biology",
            topic = "Nutrition & Health",
            title = "Vitamins, Chemical Names & Deficiencies",
            summary = "Classic high-yield exam topic linking every essential vitamin to its deficiency disorder.",
            keyFacts = "Vit A (Retinol): Night blindness — Fat soluble\n" +
                "Vit B₁ (Thiamine): Beriberi | B₁₂ (Cyanocobalamin): Pernicious anemia\n" +
                "Vit C (Ascorbic Acid): Scurvy — Water soluble\n" +
                "Vit D (Calciferol): Rickets / Osteomalacia — Fat soluble\n" +
                "Vit E (Tocopherol): Muscle/nerve weakness | Vit K (Phylloquinone): Impaired clotting",
            memoryTip = "Fat-soluble vitamins are K, E, D, A ('KEDA'). Only B & C are water-soluble."
        ),
        ScienceNoteEntity(
            id = "sci_bio_2",
            branch = "Biology",
            topic = "Human Physiology",
            title = "Cell Organelles & Blood Groups",
            summary = "Rapid facts about cell biology and human circulatory/endocrine systems.",
            keyFacts = "Mitochondria: Powerhouse of the cell (produces ATP)\n" +
                "Ribosomes: Protein synthesis | Lysosomes: Suicide bags\n" +
                "Blood Group O⁻: Universal donor | AB⁺: Universal recipient\n" +
                "Normal blood pressure: 120/80 mmHg (measured by Sphygmomanometer)\n" +
                "Insulin: Secreted by pancreas (Beta cells of Islets of Langerhans)",
            memoryTip = "RBC lifespan ≈ 120 days; destroyed in the Spleen ('graveyard of RBCs')."
        )
    )
}
