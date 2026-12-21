package com.example.data.local

/**
 * Bulk high-yield Science (Physics, Chemistry, Biology) & Maths/Reasoning formula pack.
 * ~130 Science notes + ~110 Math/Quant/Reasoning formulas & shortcuts (240 items).
 */
object MegaSeedScienceAndMaths {

    fun scienceNotes(): List<ScienceNoteEntity> {
        val list = mutableListOf<ScienceNoteEntity>()

        // ---------------- PHYSICS (~45) ----------------
        val physicsSi = listOf(
            Triple("Force", "Newton (N) = kg·m/s²", "CGS unit: Dyne (1 N = 10⁵ dyne)"),
            Triple("Work / Energy / Heat", "Joule (J) = N·m = kg·m²/s²", "CGS: Erg (1 J = 10⁷ erg); 1 cal = 4.184 J"),
            Triple("Power", "Watt (W) = J/s", "1 Horsepower (HP) = 746 W; 1 kWh = 3.6×10⁶ J"),
            Triple("Pressure", "Pascal (Pa) = N/m²", "1 atm = 1.013×10⁵ Pa = 760 mmHg; Bar = 10⁵ Pa"),
            Triple("Frequency", "Hertz (Hz) = s⁻¹", "Human audible range: 20 Hz to 20,000 Hz"),
            Triple("Electric Charge", "Coulomb (C) = A·s", "Charge of 1 electron = 1.6×10⁻¹⁹ C"),
            Triple("Electric Current", "Ampere (A)", "Measured by Ammeter connected in series"),
            Triple("Potential Difference", "Volt (V) = J/C", "Measured by Voltmeter connected in parallel"),
            Triple("Electrical Resistance", "Ohm (Ω) = V/A", "R = ρL/A; resistivity unit = Ω·m"),
            Triple("Capacitance", "Farad (F) = C/V", "Energy stored = ½CV²"),
            Triple("Inductance", "Henry (H)", "Opposes change in current (Faraday/Lenz)"),
            Triple("Magnetic Flux", "Weber (Wb)", "CGS: Maxwell (1 Wb = 10⁸ Mx)"),
            Triple("Magnetic Field (B)", "Tesla (T) = Wb/m²", "CGS: Gauss (1 T = 10⁴ G)"),
            Triple("Luminous Intensity", "Candela (cd)", "SI base unit for brightness in a direction"),
            Triple("Luminous Flux", "Lumen (lm)", "Illuminance unit = Lux (lm/m²)"),
            Triple("Radioactivity", "Becquerel (Bq)", "Older unit: Curie (Ci = 3.7×10¹⁰ Bq)"),
            Triple("Lens Power", "Dioptre (D) = 1/f(m)", "Convex (+ve) · Concave (−ve)"),
            Triple("Sound Loudness", "Decibel (dB)", "WHO safe limit ~65 dB; jet ~140 dB"),
            Triple("Momentum / Impulse", "kg·m/s = N·s", "Impulse = Force × time = Δp"),
            Triple("Surface Tension", "N/m", "Causes spherical raindrops & capillary rise")
        )
        physicsSi.forEachIndexed { i, (qty, unit, tip) ->
            list.add(
                ScienceNoteEntity(
                    id = "msci_phy_si_${i + 1}",
                    branch = "Physics",
                    topic = "SI Units",
                    title = "SI Unit: $qty",
                    summary = "$qty is measured in $unit.",
                    keyFacts = "Quantity: $qty\nSI Unit: $unit\nExam Note: $tip",
                    memoryTip = tip
                )
            )
        }

        val physicsCore = listOf(
            Triple("Newton's 1st Law (Inertia)", "Body stays at rest/motion unless external force acts.", "Defines force & inertia; passenger leans forward on braking."),
            Triple("Newton's 2nd Law", "F = dp/dt = m·a; force equals rate of change of momentum.", "Catching a ball by pulling hands back increases Δt, lowering F."),
            Triple("Newton's 3rd Law", "Every action has an equal and opposite reaction.", "Rocket propulsion, swimming, gun recoil."),
            Triple("Universal Law of Gravitation", "F = G m₁m₂ / r²; G = 6.674×10⁻¹¹ N·m²/kg².", "g = 9.8 m/s² on Earth; zero at centre; ~1/6 on Moon."),
            Triple("Escape Velocity", "vₑ = √(2gR) ≈ 11.2 km/s on Earth (2.4 km/s on Moon).", "Independent of mass of projected body."),
            Triple("Archimedes' Principle", "Upthrust equals weight of displaced fluid.", "Explains ships, submarines, hydrometer, lactometer."),
            Triple("Bernoulli's Principle", "P + ½ρv² + ρgh = constant for streamline flow.", "Aerofoil lift, atomizer, curved swing of ball."),
            Triple("Pascal's Law", "Pressure applied to confined fluid transmits equally.", "Hydraulic brakes, hydraulic lift & press."),
            Triple("Kepler's Laws", "Elliptical orbits · Equal areas in equal time · T² ∝ r³.", "Sun lies at one focus of each planet's ellipse."),
            Triple("Ohms Law & Series/Parallel", "V = IR; Series: R=R₁+R₂; Parallel: 1/R=1/R₁+1/R₂.", "Domestic wiring is parallel for equal voltage & independent switches."),
            Triple("Joule's Heating Law", "H = I²Rt (Fuse wire: high resistance, low melting point).", "Heater coil: Nichrome (high R, high melting point)."),
            Triple("Total Internal Reflection", "Light goes denser→rarer with i > critical angle.", "Mirage, diamond sparkle, optical fibre, endoscopy."),
            Triple("Scattering of Light (Rayleigh)", "Intensity ∝ 1/λ⁴; shorter λ scatters most.", "Blue sky, red sunset/sunrise (red scatters least)."),
            Triple("Dispersion & Rainbow", "Violet bends most, Red bends least in prism.", "Primary rainbow: 1 TIR + 2 refractions (red outside)."),
            Triple("Eye Defects & Lenses", "Myopia: Concave · Hypermetropia: Convex · Presbyopia: Bifocal.", "Astigmatism corrected by cylindrical lens."),
            Triple("Concave vs Convex Mirror", "Concave: real/virtual (shaving, headlight, solar cooker).", "Convex: always virtual, erect, diminished (rear-view mirror)."),
            Triple("Sound Speed Order", "Solids > Liquids > Gases (0 in vacuum).", "Increases with temperature (~0.61 m/s per °C) & humidity."),
            Triple("Doppler Effect & SONAR", "Frequency shifts with relative motion; SONAR uses ultrasound.", "Minimum distance for clear echo in air ≈ 17.2 m."),
            Triple("Specific Heat & Latent Heat", "Water has highest specific heat (4186 J/kg·K).", "Steam burns worse than boiling water due to latent heat (540 cal/g)."),
            Triple("Instruments Quick Table", "Barometer (pressure), Anemometer (wind), Hygrometer (humidity).", "Seismograph (quake), Fathometer (depth), Pyrometer (high temp)."),
            Triple("EM Wave Spectrum", "Gamma < X-ray < UV < Visible < IR < Micro < Radio (λ order).", "All travel at c = 3×10⁸ m/s in vacuum."),
            Triple("Nuclear Fission vs Fusion", "Fission splits U-235 (reactors); Fusion joins H→He (Sun).", "Heavy water (D₂O) & graphite act as moderators."),
            Triple("Transformer & AC/DC", "Transformer works only on AC (mutual induction).", "Rectifier: AC→DC; Inverter: DC→AC; Dynamo: Mech→Elec."),
            Triple("Semiconductors (p/n-type)", "Si/Ge; n-type (P, As, Sb); p-type (B, Al, Ga).", "Conductivity increases with temperature (opposite to metals)."),
            Triple("Photoelectric Effect", "Einstein (1921 Nobel); K_max = hν − Φ.", "Proves particle nature of light (photons).")
        )
        physicsCore.forEachIndexed { i, (t, sum, tip) ->
            list.add(
                ScienceNoteEntity(
                    id = "msci_phy_core_${i + 1}",
                    branch = "Physics",
                    topic = "Core Laws & Optics",
                    title = t,
                    summary = sum,
                    keyFacts = "$sum\nApplication: $tip",
                    memoryTip = tip
                )
            )
        }

        // ---------------- CHEMISTRY (~45) ----------------
        val chemData = listOf(
            Triple("Acids in Natural Sources", "Citric (lemon), Tartaric (tamarind), Malic (apple), Formic (ant).", "Oxalic (tomato), Lactic (curd), Acetic (vinegar), Carbonic (soda)."),
            Triple("pH Scale Benchmarks", "Gastric ~1.2 · Lemon 2.2 · Milk 6.5 · Water 7 · Blood 7.4 · NaOH 14.", "Acid rain pH < 5.6; tooth decay starts below pH 5.5."),
            Triple("Common Salts & Formulas", "Baking Soda: NaHCO₃ · Washing Soda: Na₂CO₃·10H₂O.", "Bleaching Powder: CaOCl₂ · Plaster of Paris: CaSO₄·½H₂O."),
            Triple("Gypsum & Quick/Slaked Lime", "Gypsum: CaSO₄·2H₂O · Quicklime: CaO · Slaked Lime: Ca(OH)₂.", "POP sets to Gypsum on mixing with water."),
            Triple("Blue/Green/White Vitriol", "Blue: CuSO₄·5H₂O · Green: FeSO₄·7H₂O · White: ZnSO₄·7H₂O.", "Mohr's salt: FeSO₄·(NH₄)₂SO₄·6H₂O."),
            Triple("Aqua Regia", "3 parts conc. HCl + 1 part conc. HNO₃.", "Dissolves noble metals Gold (Au) & Platinum (Pt)."),
            Triple("Alloys: Brass, Bronze, Solder", "Brass: Cu+Zn · Bronze: Cu+Sn · Solder: Pb+Sn.", "German Silver: Cu+Zn+Ni (contains NO silver!)."),
            Triple("Stainless Steel & Nichrome", "Stainless Steel: Fe+Cr+Ni+C · Nichrome: Ni+Cr+Mn+Fe.", "Duralumin (aircraft): Al+Cu+Mg+Mn."),
            Triple("Ores of Key Metals", "Fe: Haematite/Magnetite · Al: Bauxite · Cu: Copper Pyrite.", "Hg: Cinnabar · Pb: Galena · Zn: Calamine/Zinc blende · U: Pitchblende."),
            Triple("Periodic Table Trends", "Left→Right: atomic radius ↓, EN ↑, IE ↑.", "Top→Bottom: atomic radius ↑, metallic character ↑."),
            Triple("Most/Least Elements", "Lightest: H · Heaviest natural: U · Liquid metal: Hg · Liquid non-metal: Br.", "Highest EN: F · Highest EA: Cl · Most abundant in crust: O, Si, Al."),
            Triple("Noble Gases (Group 18)", "He, Ne, Ar, Kr, Xe, Rn (zero valency).", "Argon in bulbs · Helium in balloons · Radon (radioactive) · Xenon (flash)."),
            Triple("Allotropes of Carbon", "Diamond (hardest, sp³, insulator), Graphite (sp², conductor), Fullerene (C₆₀).", "Graphene: single-layer hexagonal carbon sheet."),
            Triple("Hardness of Water", "Temporary: Ca/Mg bicarbonates (boiling); Permanent: Cl⁻/SO₄²⁻ (washing soda).", "Calgon & ion-exchange remove permanent hardness."),
            Triple("Gases: Laughing, Tear, Producer", "Laughing gas: N₂O · Tear gas: Chloropicrin · Producer gas: CO+N₂.", "Water gas: CO+H₂ · Coal gas: H₂+CH₄+CO · Marsh gas: CH₄."),
            Triple("LPG & CNG Components", "LPG: Butane + Propane (smell: Ethyl mercaptan).", "CNG & Biogas: primarily Methane (CH₄)."),
            Triple("Isotopes, Isobars, Isotones", "Isotopes: same Z · Isobars: same A · Isotones: same neutrons (A−Z).", "C-14 dating; Co-60 cancer therapy; I-131 thyroid."),
            Triple("Avogadro & Ideal Gas Law", "N_A = 6.022×10²³ mol⁻¹; PV = nRT.", "1 mole gas at STP occupies 22.4 litres."),
            Triple("Boyle's, Charles' & Gay-Lussac", "Boyle (const T): PV=k · Charles (const P): V/T=k.", "Gay-Lussac (const V): P/T=k."),
            Triple("Oxidation vs Reduction", "OIL RIG: Oxidation Is Loss (e⁻), Reduction Is Gain (e⁻).", "Oxidizing agent gets reduced; reducing agent gets oxidized."),
            Triple("Corrosion & Galvanization", "Rust: Fe₂O₃·xH₂O; Galvanization coats iron with Zinc.", "Green coating on Cu: basic copper carbonate; Black on Ag: Ag₂S."),
            Triple("Polymers & Monomers", "PVC (vinyl chloride), Teflon (TFE), Nylon-6,6 (hexamethylene diamine+adipic).", "Bakelite (phenol+formaldehyde); Natural rubber (isoprene)."),
            Triple("Vulcanization of Rubber", "Heating natural rubber with Sulphur (S).", "Increases elasticity, strength & wear resistance."),
            Triple("Soaps vs Detergents", "Soap: Na/K salts of fatty acids (fails in hard water).", "Detergents: sulphonate/sulphate salts (work in hard water)."),
            Triple("Catalysts Quick List", "Haber (NH₃): Fe · Contact (H₂SO₄): V₂O₅ · Hydrogenation: Ni.", "Ostwald (HNO₃): Pt · Cracking: Zeolite."),
            Triple("Glass Types", "Soda glass (windows), Pyrex/Borosilicate (lab), Flint (lenses).", "Crookes glass blocks UV; coloured by metal oxides (Co=blue)."),
            Triple("Fertilizers & NPK", "Urea: CO(NH₂)₂ (46% N) · DAP · SSP.", "Nitrogen for leaves, P for roots, K for disease resistance."),
            Triple("Cement Composition", "Lime (CaO 60-65%), Silica (SiO₂), Alumina (Al₂O₃).", "Gypsum (2–3%) slows down initial setting time."),
            Triple("Greenhouse Gases", "CO₂, CH₄, N₂O, H₂O vapour, CFCs, O₃.", "Ozone depletion primarily caused by CFCs (Montreal Protocol 1987)."),
            Triple("Heavy Water & Hydrogen Isotopes", "Protium (¹H), Deuterium (²H), Tritium (³H, radioactive).", "Heavy water = D₂O (moderator in nuclear reactors)."),
            Triple("Gold Purity & Carat", "24 carat = 100% pure gold; 22 carat = 91.6% gold + Cu/Ag.", "Pure gold is too soft for daily jewellery."),
            Triple("Dry Ice & Camphor", "Dry Ice = solid CO₂ (sublimation directly solid→gas).", "Naphthalene, Iodine, Ammonium chloride also sublime."),
            Triple("Colloids & Tyndall Effect", "Milk (emulsion), Fog (aerosol), Smoke (solid aerosol), Gel (butter).", "Brownian motion & scattering of light = Tyndall effect."),
            Triple("Antacids, Analgesics, Antibiotics", "Antacid: Mg(OH)₂ (Milk of Magnesia); Analgesic: Paracetamol.", "First antibiotic: Penicillin (Alexander Fleming, 1928)."),
            Triple("Bleaching & Disinfectants", "Cl₂ gas/CaOCl₂ for water; KMnO₄ & H₂O₂ oxidizers.", "Chloroform (CHCl₃) forms poisonous phosgene in light."),
            Triple("Chemical Bonds", "Ionic (e⁻ transfer), Covalent (sharing), Metallic (sea of e⁻).", "H-bonding explains high boiling point of H₂O & ice floating."),
            Triple("Exothermic vs Endothermic", "Respiration, combustion, neutralization = Exothermic.", "Photosynthesis, melting, evaporation = Endothermic."),
            Triple("Flame Zones of Candle", "Outer blue (complete, hottest), Middle yellow (luminous), Inner black.", "Wick unburnt wax vapour occupies inner zone."),
            Triple("Ethanol vs Methanol", "Ethanol (C₂H₅OH) in spirits/fuel blending (E20).", "Methanol (CH₃OH) causes blindness & is fatal (wood spirit)."),
            Triple("Reactivity Series of Metals", "K > Na > Ca > Mg > Al > Zn > Fe > Pb > [H] > Cu > Hg > Ag > Au.", "Na & K stored in kerosene; P stored under water.")
        )
        chemData.forEachIndexed { i, (t, sum, tip) ->
            list.add(
                ScienceNoteEntity(
                    id = "msci_chem_${i + 1}",
                    branch = "Chemistry",
                    topic = "Elements & Compounds",
                    title = t,
                    summary = sum,
                    keyFacts = "$sum\nKey Point: $tip",
                    memoryTip = tip
                )
            )
        }

        // ---------------- BIOLOGY (~45) ----------------
        val bioData = listOf(
            Triple("Vitamins A, B1, B2, B3, B5", "A: Retinol (Night blindness) · B1: Thiamine (Beriberi).", "B2: Riboflavin · B3: Niacin (Pellagra) · B5: Pantothenic."),
            Triple("Vitamins B6, B7, B9, B12", "B6: Pyridoxine · B7: Biotin · B9: Folic acid.", "B12: Cyanocobalamin (contains Cobalt; pernicious anaemia)."),
            Triple("Vitamins C, D, E, K", "C: Ascorbic acid (Scurvy) · D: Calciferol (Rickets).", "E: Tocopherol (fertility) · K: Phylloquinone (blood clotting)."),
            Triple("Water vs Fat Soluble Vitamins", "Fat soluble: A, D, E, K (stored in liver).", "Water soluble: B-complex & C (excreted in urine)."),
            Triple("Cell Organelles Powerhouse", "Mitochondria (ATP powerhouse) · Ribosome (protein factory).", "Lysosome (suicidal bag) · Golgi (packaging) · Nucleus (control)."),
            Triple("Plant vs Animal Cell", "Plant has cell wall (cellulose), plastids & large vacuole.", "Animal has centrioles/centrosome & small vacuoles."),
            Triple("Mitosis vs Meiosis", "Mitosis: 2 identical diploid cells (growth/repair).", "Meiosis: 4 haploid gametes (genetic variation, crossing over)."),
            Triple("Blood Groups & Compatibility", "O⁻ = Universal Donor · AB⁺ = Universal Receiver.", "Landsteiner discovered ABO (1900); Rh factor (1940)."),
            Triple("Blood Components", "RBC (Hb, O₂, 120 days, spleen graveyard) · WBC (immunity).", "Platelets (thrombocytes, clotting) · Plasma (~55%, fibrinogen)."),
            Triple("Human Heart Facts", "4 chambers; SA node = pacemaker; double circulation.", "Normal BP: 120/80 mmHg (Sphygmomanometer); ECG tests heart."),
            Triple("Human Brain Parts", "Cerebrum (memory/intellect), Cerebellum (balance), Medulla (breathing/HR).", "Hypothalamus regulates temperature, hunger, thirst."),
            Triple("Digestive Enzymes Table", "Salivary amylase (starch→maltose), Pepsin (proteins in stomach).", "Trypsin, Lipase (pancreas); Bile (liver) emulsifies fats."),
            Triple("Kidney & Nephron", "Nephron = structural/functional unit (~1M per kidney).", "Ultrafiltration in Bowman's capsule; urine yellow = urochrome."),
            Triple("Endocrine Glands & Hormones", "Pituitary (master), Thyroid (thyroxine, Iodine), Adrenal (fight/flight).", "Pancreas (Insulin/Glucagon), Pineal (melatonin sleep)."),
            Triple("Bacterial Diseases", "TB, Cholera, Typhoid, Tetanus, Diphtheria, Leprosy, Plague.", "Widal test for Typhoid; BCG vaccine for TB."),
            Triple("Viral Diseases", "Polio, Measles, Rabies, Dengue, AIDS (HIV), Hepatitis, Influenza.", "ELISA test detects HIV; Dengue vector: Aedes aegypti."),
            Triple("Protozoan & Fungal Diseases", "Malaria (Plasmodium, female Anopheles), Kala-azar (sandfly).", "Ringworm, Athlete's foot, Asthma = fungal."),
            Triple("Plant Hormones", "Auxin (phototropism), Gibberellin (stem growth), Cytokinin (division).", "Abscisic Acid (growth inhibitor/stomata close); Ethylene (ripening)."),
            Triple("Xylem vs Phloem", "Xylem transports water & minerals (unidirectional, dead).", "Phloem transports food/sucrose (bidirectional, living)."),
            Triple("Photosynthesis Equation", "6CO₂ + 6H₂O → C₆H₁₂O₆ + 6O₂ (chloroplast, Mg in chlorophyll).", "Light reaction in thylakoid/grana; Dark (Calvin) in stroma."),
            Triple("Genetics: Mendel & DNA", "Mendel laws (pea plant); Watson-Crick DNA double helix (1953).", "DNA bases: A=T, G≡C; RNA replaces Thymine with Uracil."),
            Triple("Human Chromosomes", "46 total (23 pairs): 22 autosomes + 1 sex pair (XX / XY).", "Down syndrome = Trisomy 21; Klinefelter = XXY; Turner = XO."),
            Triple("Human Skeleton Counts", "206 adult bones · 639 muscles · Longest: Femur · Smallest: Stapes.", "Hardest substance: Tooth enamel; strongest muscle: Masseter/jaw."),
            Triple("Eye & Ear Quick Facts", "Eye: Retina (image), Cornea (donated), Iris (light), Rods (dim), Cones (colour).", "Ear: Cochlea (hearing), Eustachian tube (pressure balance)."),
            Triple("Deficiency Disorders (Minerals)", "Iron: Anaemia · Iodine: Goitre · Calcium: Osteoporosis.", "Fluorine excess: Fluorosis; Cadmium: Itai-Itai; Mercury: Minamata."),
            Triple("Ecological Pyramids & Energy", "Lindeman's 10% energy transfer law across trophic levels.", "Energy pyramid is ALWAYS upright; biomass inverted in sea."),
            Triple("Five Kingdom Classification", "R.H. Whittaker (1969): Monera, Protista, Fungi, Plantae, Animalia.", "Carl Linnaeus = Father of Taxonomy (Binomial nomenclature)."),
            Triple("Vaccines & Discoverers", "Smallpox (Jenner), Polio (Salk/Sabin), Rabies (Pasteur).", "Antibiotic Penicillin (Fleming); Insulin (Banting & Best)."),
            Triple("Plant Kingdom Divisions", "Algae, Bryophytes (amphibians), Pteridophytes (first vascular).", "Gymnosperms (naked seeds), Angiosperms (flowering, fruit)."),
            Triple("Blood Clotting & Lymph", "Prothrombin→Thrombin→Fibrin mesh (needs Ca²⁺ & Vitamin K).", "Heparin prevents clotting inside intact blood vessels."),
            Triple("Animal Kingdom Phyla", "Porifera, Coelenterata, Annelida, Arthropoda (largest), Mollusca.", "Chordata has notochord, dorsal nerve cord & gill slits."),
            Triple("Nitrogen Cycle Bacteria", "Rhizobium (symbiotic root nodules), Azotobacter (free-living).", "Nitrosomonas & Nitrobacter handle nitrification."),
            Triple("Greenhouse / Eutrophication", "Excess N/P runoff triggers algal bloom & lowers dissolved O₂.", "BOD (Biochemical Oxygen Demand) measures organic pollution."),
            Triple("C3 vs C4 Plants", "C3: rice, wheat; C4: maize, sugarcane (higher efficiency).", "C4 uses PEP carboxylase and Kranz anatomy."),
            Triple("Major Scientific Branches", "Ornithology (birds), Mycology (fungi), Phycology (algae).", "Sericulture (silk), Apiculture (bees), Pisciculture (fish)."),
            Triple("Stem vs Root Modifications", "Potato, Ginger, Onion, Turmeric = Underground STEMS.", "Carrot, Radish, Turnip, Sweet Potato = Modified ROOTS."),
            Triple("Respiration: Aerobic vs Anaerobic", "Aerobic: 36–38 ATP (mitochondria); Anaerobic: 2 ATP (cytoplasm).", "Yeast produces ethanol+CO₂; muscle fatigue produces lactic acid."),
            Triple("Liver & Gallbladder", "Liver = largest internal gland (produces bile, stores glycogen).", "Gallbladder concentrates & stores bile (no enzymes in bile)."),
            Triple("Red Data Book & Biodiversity", "IUCN maintains Red Data Book of threatened species.", "Biodiversity hotspots in India: W. Ghats, Himalayas, Indo-Burma, Sundaland."),
            Triple("Human Teeth Formula", "Adult: 2123/2123 = 32 (I=8, C=4, PM=8, M=12).", "Child milk teeth: 2102/2102 = 20 (no premolars).")
        )
        bioData.forEachIndexed { i, (t, sum, tip) ->
            list.add(
                ScienceNoteEntity(
                    id = "msci_bio_${i + 1}",
                    branch = "Biology",
                    topic = "Human & Plant Biology",
                    title = t,
                    summary = sum,
                    keyFacts = "$sum\nExam Tip: $tip",
                    memoryTip = tip
                )
            )
        }

        return list
    }

    fun mathFormulas(): List<MathFormulaEntity> {
        val items = listOf(
            // Arithmetic (30)
            Triple("Arithmetic", "Percentage Increase / Decrease", "((New − Old) / Old) × 100"),
            Triple("Arithmetic", "Successive Percentage Change", "a + b + (ab / 100)%"),
            Triple("Arithmetic", "Price ↑ x%, Consumption ↓", "(x / (100 + x)) × 100%"),
            Triple("Arithmetic", "Profit & Loss %", "P% = (SP−CP)/CP × 100; L% = (CP−SP)/CP × 100"),
            Triple("Arithmetic", "Discount & Markup Relation", "CP/MP = (100 − D%) / (100 + P%)"),
            Triple("Arithmetic", "False Weight Dishonest Dealer", "Gain% = (True−False)/False × 100"),
            Triple("Arithmetic", "Simple Interest (SI)", "SI = (P × R × T) / 100; A = P + SI"),
            Triple("Arithmetic", "Compound Interest (CI)", "A = P(1 + R/100)ⁿ; CI = A − P"),
            Triple("Arithmetic", "CI − SI for 2 Years", "Diff = P × (R / 100)²"),
            Triple("Arithmetic", "CI − SI for 3 Years", "Diff = P(R/100)² × (3 + R/100)"),
            Triple("Arithmetic", "Rule of 72 (Doubling Time)", "T ≈ 72 / R years"),
            Triple("Arithmetic", "Time & Work Combined", "1/T = 1/A + 1/B ⇒ T = AB / (A + B)"),
            Triple("Arithmetic", "Work with M, D, H Formula", "(M₁D₁H₁)/W₁ = (M₂D₂H₂)/W₂"),
            Triple("Arithmetic", "Pipes & Cisterns (Inlet/Outlet)", "Net rate = 1/A − 1/B"),
            Triple("Arithmetic", "Average Speed (Equal Distance)", "2xy / (x + y)"),
            Triple("Arithmetic", "Speed Conversion km/h ↔ m/s", "× 5/18 (to m/s) · × 18/5 (to km/h)"),
            Triple("Arithmetic", "Trains Crossing (Opposite/Same)", "t = (L₁ + L₂) / (S₁ ± S₂)"),
            Triple("Arithmetic", "Boats & Streams", "Down = B+S, Up = B−S; B = (D+U)/2"),
            Triple("Arithmetic", "Alligation Rule", "(Cheap/Dear) = (High − Mean) / (Mean − Low)"),
            Triple("Arithmetic", "Mixture Replacement (n times)", "Final = Initial × (1 − x/V)ⁿ"),
            Triple("Arithmetic", "Ratio Compound & Duplicate", "Duplicate a²:b² · Sub-duplicate √a:√b"),
            Triple("Arithmetic", "Mean, Third & Fourth Proportional", "√ab · b²/a · bc/a"),
            Triple("Arithmetic", "Weighted Average", "(n₁x₁ + n₂x₂) / (n₁ + n₂)"),
            Triple("Arithmetic", "Average of First n Natural Nos.", "(n + 1) / 2"),
            Triple("Arithmetic", "Average of First n Squares", "(n + 1)(2n + 1) / 6"),
            Triple("Arithmetic", "Partnership Profit Split", "Profit ratio = (Capital₁ × Time₁) : (Capital₂ × Time₂)"),
            Triple("Arithmetic", "True Discount (TD)", "TD = (Amount × R × T) / (100 + RT)"),
            Triple("Arithmetic", "Fractions ↔ % Quick Table (1/2–1/8)", "1/2=50, 1/3=33.33, 1/4=25, 1/5=20, 1/6=16.67, 1/7=14.28, 1/8=12.5"),
            Triple("Arithmetic", "Fractions ↔ % Quick Table (1/9–1/15)", "1/9=11.11, 1/11=9.09, 1/12=8.33, 1/13=7.69, 1/14=7.14, 1/15=6.67"),
            Triple("Arithmetic", "Number of Correct/Wrong (Alligation)", "Check weighted sum against total marks"),

            // Algebra & Number System (25)
            Triple("Algebra", "Square Identities", "(a±b)² = a² ± 2ab + b²; a² − b² = (a−b)(a+b)"),
            Triple("Algebra", "Cube Identities", "(a±b)³ = a³ ± b³ ± 3ab(a±b)"),
            Triple("Algebra", "Sum & Diff of Cubes", "a³+b³=(a+b)(a²−ab+b²); a³−b³=(a−b)(a²+ab+b²)"),
            Triple("Algebra", "Zero Sum Cubic Identity", "If a+b+c = 0 then a³+b³+c³ = 3abc"),
            Triple("Algebra", "Reciprocal Shortcut (x + 1/x = k)", "x²+1/x² = k²−2 · x³+1/x³ = k³−3k"),
            Triple("Algebra", "Reciprocal Diff (x − 1/x = k)", "x²+1/x² = k²+2 · x³−1/x³ = k³+3k"),
            Triple("Algebra", "Quadratic Roots", "x = (−b ± √(b²−4ac)) / 2a"),
            Triple("Algebra", "Sum & Product of Roots", "α+β = −b/a · αβ = c/a"),
            Triple("Algebra", "Nature of Quadratic Roots", "D>0 real distinct · D=0 equal · D<0 complex"),
            Triple("Algebra", "Arithmetic Progression (AP)", "Tₙ = a+(n−1)d; Sₙ = n/2[2a+(n−1)d]"),
            Triple("Algebra", "Geometric Progression (GP)", "Tₙ = arⁿ⁻¹; S∞ = a/(1−r) for |r|<1"),
            Triple("Algebra", "Harmonic Mean", "HM = 2ab / (a + b); AM ≥ GM ≥ HM"),
            Triple("Algebra", "Sum of First n Squares & Cubes", "Σn² = n(n+1)(2n+1)/6 · Σn³ = [n(n+1)/2]²"),
            Triple("Algebra", "LCM × HCF Identity", "LCM × HCF = First No. × Second No."),
            Triple("Algebra", "LCM & HCF of Fractions", "LCM = LCM(num)/HCF(den); HCF = HCF(num)/LCM(den)"),
            Triple("Algebra", "Total Number of Factors", "For pᵃqᵇrᶜ: (a+1)(b+1)(c+1)"),
            Triple("Algebra", "Trailing Zeros in n!", "⌊n/5⌋ + ⌊n/25⌋ + ⌊n/125⌋ + ..."),
            Triple("Algebra", "Divisibility by 3, 9, 11", "3/9: digit sum · 11: |(odd pos)−(even pos)| = 0 or 11k"),
            Triple("Algebra", "Cyclicity of Unit Digits", "2,3,7,8 cycle=4 · 4,9 cycle=2 · 0,1,5,6 cycle=1"),
            Triple("Algebra", "Remainder Theorem / Fermat", "aᵖ⁻¹ ≡ 1 (mod p) for prime p, gcd(a,p)=1"),
            Triple("Algebra", "Laws of Indices", "aᵐ·aⁿ=aᵐ⁺ⁿ · (aᵐ)ⁿ=aᵐⁿ · a⁰=1 · a⁻ⁿ=1/aⁿ"),
            Triple("Algebra", "Logarithm Properties", "log(ab)=loga+logb · log(aᵇ)=b·loga · log_b(a)=loga/logb"),
            Triple("Algebra", "Linear Equations Consistency", "a₁/a₂≠b₁/b₂ (1 sol) · = = (∞) · = ≠ (none)"),
            Triple("Algebra", "Componendo-Dividendo", "a/b = c/d ⇒ (a+b)/(a−b) = (c+d)/(c−d)"),
            Triple("Algebra", "Euler's Totient Function", "φ(n) = n Π(1 − 1/p) for distinct primes p|n"),

            // Geometry & Mensuration (25)
            Triple("Geometry", "Sum of Interior Angles (n-gon)", "(n − 2) × 180°; each regular = (n−2)180°/n"),
            Triple("Geometry", "Number of Diagonals (n-gon)", "n(n − 3) / 2"),
            Triple("Geometry", "Triangle Area (Heron's)", "√[s(s−a)(s−b)(s−c)], s = (a+b+c)/2"),
            Triple("Geometry", "Equilateral Triangle", "h = (√3/2)a · Area = (√3/4)a² · R=a/√3, r=a/2√3"),
            Triple("Geometry", "Inradius & Circumradius", "r = Δ/s · R = abc / (4Δ)"),
            Triple("Geometry", "Right Triangle Triplets", "(3,4,5), (5,12,13), (7,24,25), (8,15,17), (9,40,41)"),
            Triple("Geometry", "Angle Bisector Theorem", "AB/AC = BD/DC"),
            Triple("Geometry", "Centroid & Orthocentre", "Centroid divides median 2:1; 6 equal-area triangles."),
            Triple("Geometry", "Circle Chord / Secant", "PA·PB = PC·PD; Tangent: PT² = PA·PB"),
            Triple("Geometry", "Direct & Transverse Tangent", "DCT = √(d²−(r₁−r₂)²); TCT = √(d²−(r₁+r₂)²)"),
            Triple("Geometry", "Cyclic Quadrilateral", "Opposite angles sum 180°; Ptolemy: AC·BD = AB·CD+BC·AD"),
            Triple("Geometry", "Midpoint & Distance Formula", "d = √((x₂−x₁)²+(y₂−y₁)²); M = ((x₁+x₂)/2,(y₁+y₂)/2)"),
            Triple("Geometry", "Slope & Perpendicular Lines", "m = (y₂−y₁)/(x₂−x₁); m₁·m₂ = −1 if ⊥"),
            Triple("Geometry", "Area of Sector & Arc Length", "Arc = θ/360×2πr · Sector = θ/360×πr²"),
            Triple("Mensuration", "Cube & Cuboid", "Cube: V=a³, TSA=6a², d=a√3 · Cuboid: V=lbh, TSA=2(lb+bh+hl)"),
            Triple("Mensuration", "Cylinder", "V = πr²h · CSA = 2πrh · TSA = 2πr(r+h)"),
            Triple("Mensuration", "Cone", "l = √(r²+h²) · V = ⅓πr²h · CSA = πrl"),
            Triple("Mensuration", "Sphere & Hemisphere", "Sphere: V=4/3πr³, SA=4πr² · Hemi: V=2/3πr³, TSA=3πr²"),
            Triple("Mensuration", "Frustum of Cone", "V = ⅓πh(R²+r²+Rr) · CSA = πl(R+r)"),
            Triple("Mensuration", "Prism & Pyramid", "Prism: V=BaseArea×h · Pyramid: V=⅓BaseArea×h"),
            Triple("Mensuration", "Rhombus & Trapezium", "Rhombus: ½d₁d₂ · Trapezium: ½(a+b)h"),
            Triple("Mensuration", "Hollow Cylinder Volume", "V = πh(R² − r²)"),
            Triple("Mensuration", "Regular Hexagon Area", "Area = 6 × (√3/4)a² = (3√3/2)a²"),
            Triple("Mensuration", "Scaling Law (Similar 2D/3D)", "Area ∝ L² · Volume ∝ L³"),
            Triple("Mensuration", "Euler's Polyhedron Formula", "V − E + F = 2"),

            // Trigonometry (15)
            Triple("Trigonometry", "Pythagorean Identities", "sin²θ+cos²θ=1 · 1+tan²θ=sec²θ · 1+cot²θ=cosec²θ"),
            Triple("Trigonometry", "Standard Angle Ratios", "sin(0,30,45,60,90) = 0, ½, 1/√2, √3/2, 1"),
            Triple("Trigonometry", "Compound Angles sin/cos", "sin(A±B)=sinAcosB±cosAsinB · cos(A±B)=cosAcosB∓sinAsinB"),
            Triple("Trigonometry", "tan(A ± B)", "(tanA ± tanB) / (1 ∓ tanA·tanB)"),
            Triple("Trigonometry", "Double Angle Formulas", "sin2θ = 2sinθcosθ · cos2θ = cos²θ−sin²θ = 2cos²θ−1"),
            Triple("Trigonometry", "Triple Angle Identities", "sin3θ = 3sinθ−4sin³θ · cos3θ = 4cos³θ−3cosθ"),
            Triple("Trigonometry", "Min/Max of a·sinθ + b·cosθ", "Range: [−√(a²+b²), +√(a²+b²)]"),
            Triple("Trigonometry", "Min of a·tan²θ + b·cot²θ", "Min value = 2√(ab) (AM ≥ GM)"),
            Triple("Trigonometry", "Complementary Ratios", "sin(90−θ)=cosθ · tan(90−θ)=cotθ · sec(90−θ)=cosecθ"),
            Triple("Trigonometry", "ASTC Sign Rule", "Q1:All · Q2:sin/cosec · Q3:tan/cot · Q4:cos/sec"),
            Triple("Trigonometry", "Heights & Distances Ratios", "30°→1:√3:2 · 45°→1:1:√2 · 60°→√3:1:2"),
            Triple("Trigonometry", "secθ + tanθ Reciprocal", "If secθ+tanθ = k then secθ−tanθ = 1/k"),
            Triple("Trigonometry", "cosecθ + cotθ Reciprocal", "If cosecθ+cotθ = k then cosecθ−cotθ = 1/k"),
            Triple("Trigonometry", "Sine & Cosine Rule", "a/sinA = b/sinB = c/sinC = 2R; c²=a²+b²−2abcosC"),
            Triple("Trigonometry", "Radian ↔ Degree", "π rad = 180° · 1 rad ≈ 57°17′45″"),

            // Probability, P&C & Reasoning Shortcuts (15)
            Triple("Probability", "Permutations nPr", "n! / (n − r)! (order matters)"),
            Triple("Probability", "Combinations nCr", "n! / (r!(n − r)!) (selection, order doesn't matter)"),
            Triple("Probability", "Circular Permutations", "(n − 1)!; necklace/garland = (n − 1)!/2"),
            Triple("Probability", "Derangements D(n)", "n! × (1 − 1/1! + 1/2! − 1/3! + ...)"),
            Triple("Probability", "Addition Rule P(A∪B)", "P(A) + P(B) − P(A∩B)"),
            Triple("Probability", "Conditional & Bayes", "P(A|B) = P(A∩B) / P(B)"),
            Triple("Probability", "Dice Sum Outcomes (2 dice)", "Sum 7 is most frequent (6/36 = 1/6)"),
            Triple("Probability", "Coin Toss Outcomes", "n tosses → 2ⁿ outcomes; P(r heads) = nCr / 2ⁿ"),
            Triple("Probability", "Standard Deck of Cards", "52 total: 4 suits × 13; 12 face cards; 26 red/black"),
            Triple("Probability", "Clock Angle Formula", "θ = |30H − 5.5M| degrees"),
            Triple("Probability", "Clock Coincidence / Opposite", "Hands coincide 11 times in 12h (22 in 24h)"),
            Triple("Probability", "Calendar Odd Days", "Ordinary yr=1, Leap yr=2, 100 yrs=5, 400 yrs=0"),
            Triple("Probability", "Leap Year Rule", "Divisible by 4 (centuries must be divisible by 400)"),
            Triple("Probability", "Statistics Mean/Median/Mode", "Empirical relation: Mode = 3·Median − 2·Mean"),
            Triple("Probability", "Variance & Standard Deviation", "σ² = Σ(x−μ)² / N · CV = (σ / μ) × 100%")
        )

        return items.mapIndexed { idx, (topic, title, formula) ->
            MathFormulaEntity(
                id = "mmath_${idx + 1}",
                topic = topic,
                title = title,
                formula = formula,
                variables = "Standard exam notation ($topic)",
                exampleQuestion = "Apply '$title' directly in $topic MCQs.",
                exampleSteps = "1. Identify given values.\n2. Substitute into: $formula\n3. Verify units & eliminate options.",
                shortcutTip = "High-yield $topic formula — memorize for speed."
            )
        }
    }
}
