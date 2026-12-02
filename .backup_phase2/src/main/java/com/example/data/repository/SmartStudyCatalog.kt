package com.example.data.repository

import com.example.data.model.AchievementLevel
import com.example.data.model.ChapterLevelMaterial
import com.example.data.model.ContentOrigin
import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationGroup
import com.example.data.model.EducationLevel
import com.example.data.model.ExamOption
import com.example.data.model.LeaderboardEntry
import com.example.data.model.LearningLevel
import com.example.data.model.McqQuestion
import com.example.data.model.PlannedFeature
import com.example.data.model.PremiumCourseItem
import com.example.data.model.StudyNote
import com.example.data.model.StudyTask
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusTopic
import com.example.data.model.TaskGoalType

object SmartStudyCatalog {

    val indianStates = listOf(
        "Uttar Pradesh",
        "Bihar",
        "Madhya Pradesh",
        "Rajasthan",
        "Maharashtra",
        "Delhi NCR",
        "Haryana",
        "Jharkhand",
        "Uttarakhand",
        "West Bengal",
        "Gujarat",
        "Karnataka",
        "Tamil Nadu",
        "Other State / UT"
    )

    val allSubjects = listOf(
        "Science",
        "Mathematics",
        "Physics",
        "Chemistry",
        "Biology",
        "Social Science",
        "English",
        "Hindi",
        "Computer Science"
    )

    val curriculumFocusClasses = listOf(
        EducationLevel.CLASS_7,
        EducationLevel.CLASS_8,
        EducationLevel.CLASS_9,
        EducationLevel.CLASS_10
    )

    val examOptions = listOf(
        ExamOption(
            id = "school_board",
            nameEn = "School & Board Exams",
            nameHi = "स्कूल एवं बोर्ड परीक्षा",
            categoryTag = "School / Board",
            applicableGroups = setOf(
                EducationGroup.MIDDLE_SCHOOL,
                EducationGroup.SECONDARY,
                EducationGroup.SENIOR_SECONDARY,
                EducationGroup.OTHER_LEVELS
            ),
            tagline = "Concept clarity & board-pattern structured chapters"
        ),
        ExamOption(
            id = "scholarship_nmms",
            nameEn = "Scholarship Exams (NMMS / NTSE / Inspire)",
            nameHi = "छात्रवृत्ति परीक्षा (NMMS / NTSE)",
            categoryTag = "Scholarship",
            applicableGroups = setOf(
                EducationGroup.MIDDLE_SCHOOL,
                EducationGroup.SECONDARY,
                EducationGroup.SENIOR_SECONDARY
            ),
            tagline = "Mental ability, reasoning & scholastic preparation"
        ),
        ExamOption(
            id = "jee_foundation",
            nameEn = "JEE Foundation & Engineering",
            nameHi = "JEE फाउंडेशन एवं इंजीनियरिंग",
            categoryTag = "Competitive",
            applicableGroups = setOf(
                EducationGroup.SECONDARY,
                EducationGroup.SENIOR_SECONDARY,
                EducationGroup.HIGHER_COLLEGE
            ),
            tagline = "Physics, Chemistry & Mathematics analytical focus"
        ),
        ExamOption(
            id = "neet_ug",
            nameEn = "NEET Medical Foundation",
            nameHi = "NEET मेडिकल तैयारी",
            categoryTag = "Competitive",
            applicableGroups = setOf(
                EducationGroup.SECONDARY,
                EducationGroup.SENIOR_SECONDARY
            ),
            tagline = "Biology, Chemistry & Physics core conceptual mastery"
        ),
        ExamOption(
            id = "cuet_ug",
            nameEn = "CUET & University Entrance",
            nameHi = "CUET एवं विश्वविद्यालय प्रवेश",
            categoryTag = "College Entrance",
            applicableGroups = setOf(
                EducationGroup.SENIOR_SECONDARY,
                EducationGroup.HIGHER_COLLEGE
            ),
            tagline = "Domain subjects, language & general aptitude"
        ),
        ExamOption(
            id = "competitive_skills",
            nameEn = "Polytechnic, SSC & Digital Skills",
            nameHi = "पॉलिटेक्निक, SSC एवं डिजिटल कौशल",
            categoryTag = "Competitive & Skill",
            applicableGroups = setOf(
                EducationGroup.SENIOR_SECONDARY,
                EducationGroup.HIGHER_COLLEGE,
                EducationGroup.OTHER_LEVELS
            ),
            tagline = "Quantitative aptitude, computing & career readiness"
        )
    )

    fun subjectsForLevel(level: EducationLevel): List<String> = when (level.group) {
        EducationGroup.MIDDLE_SCHOOL -> listOf("Science", "Mathematics", "Social Science", "English", "Hindi")
        EducationGroup.SECONDARY -> listOf("Science", "Mathematics", "Social Science", "English", "Hindi", "Computer Science")
        EducationGroup.SENIOR_SECONDARY -> listOf("Physics", "Chemistry", "Mathematics", "Biology", "English", "Computer Science")
        EducationGroup.HIGHER_COLLEGE -> listOf("Computer Science", "Mathematics", "Physics", "Chemistry", "English")
        EducationGroup.OTHER_LEVELS -> listOf("Computer Science", "Mathematics", "Science", "English", "Hindi")
    }

    private fun buildDefaultLevels(
        titleEn: String,
        summaryEn: String,
        keyTerms: List<String>,
        exampleText: String
    ): Map<LearningLevel, ChapterLevelMaterial> = mapOf(
        LearningLevel.LEVEL_1 to ChapterLevelMaterial(
            simpleExplanation = "Level 1 (Basic): $summaryEn Think of $titleEn in everyday life first before memorizing technical terms.",
            definitionsAndRules = keyTerms.take(2),
            examples = listOf("Everyday example: $exampleText"),
            importantPoints = listOf("Start with the core idea in plain Hindi or English.", "Review one topic at a time."),
            questionsAndAnswers = listOf(
                "Q: What is the main idea of $titleEn?" to "A: $summaryEn"
            ),
            practicePrompts = listOf("Write two daily-life observations connected to $titleEn in your own words.")
        ),
        LearningLevel.LEVEL_2 to ChapterLevelMaterial(
            simpleExplanation = "Level 2 (School): Builds textbook-ready understanding of $titleEn with clear definitions and worked examples.",
            definitionsAndRules = keyTerms,
            examples = listOf("School worked example: $exampleText"),
            importantPoints = listOf("Focus on standard definitions and SI units / formulas.", "Practice short-answer explanations."),
            questionsAndAnswers = listOf(
                "Q: Why is $titleEn important in school exams?" to "A: It builds foundational reasoning needed for higher chapters."
            ),
            practicePrompts = listOf("Solve 3 short-answer questions using key terms from this chapter.")
        ),
        LearningLevel.LEVEL_3 to ChapterLevelMaterial(
            simpleExplanation = "Level 3 (Detailed): Connects cause-and-effect relationships, comparisons, and multi-step reasoning in $titleEn.",
            definitionsAndRules = keyTerms,
            examples = listOf("Applied reasoning: $exampleText", "Compare edge cases carefully before concluding."),
            importantPoints = listOf("Avoid common misconceptions.", "Link formulas or principles to real situations."),
            questionsAndAnswers = listOf(
                "Q: How do you analyze a multi-step question on $titleEn?" to "A: Identify given facts, state the governing rule, and verify units/steps."
            ),
            practicePrompts = listOf("Explain one misconception and how to correct it.")
        ),
        LearningLevel.LEVEL_4 to ChapterLevelMaterial(
            simpleExplanation = "Level 4 (Exam Prep): High-precision revision of $titleEn for board & scholarship/competitive readiness.",
            definitionsAndRules = keyTerms,
            examples = listOf("Exam application: $exampleText"),
            importantPoints = listOf("Check time management and eliminate close MCQ distractors.", "Attempt the Chapter Test after reviewing all 4 levels."),
            questionsAndAnswers = listOf(
                "Q: What should you double-check in exam questions on $titleEn?" to "A: Verify conditions, units, signs, and keywords like 'except' or 'always'."
            ),
            practicePrompts = listOf("Take the timed Chapter MCQ Test and review any missed topic.")
        )
    )

    val syllabusChapters = listOf(
        SyllabusChapter(
            id = "ch_sci_nutrition_7",
            chapterNumber = 1,
            titleEn = "Nutrition & Heat Fundamentals",
            titleHi = "पोषण एवं ऊष्मा के मूल सिद्धांत",
            board = CurriculumBoard.NCERT,
            subject = "Science",
            levelId = "class_7",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 7 NCERT Track): Introduces how living organisms obtain energy and how heat transfers via conduction, convection, and radiation.",
            introductionHi = "डेमो सैंपल अध्याय (कक्षा 7): सजीवों में पोषण और ऊष्मा स्थानांतरण (चालन, संवहन, विकिरण) का सरल परिचय।",
            learningObjectives = listOf(
                "Compare autotrophic and heterotrophic nutrition.",
                "Distinguish conduction, convection, and radiation with daily examples."
            ),
            studyMaterialSections = listOf(
                "1. Green plants synthesize food using sunlight, water, CO₂, and chlorophyll (photosynthesis).",
                "2. Metals transfer heat mainly by conduction; liquids and gases transfer heat by convection."
            ),
            topics = listOf(
                SyllabusTopic("t7_1", "Photosynthesis Basics", "प्रकाश संश्लेषण", "Role of chlorophyll, sunlight, and stomata.", 20),
                SyllabusTopic("t7_2", "Modes of Heat Transfer", "ऊष्मा स्थानांतरण की विधियाँ", "Conduction, convection, and radiation.", 25)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Nutrition & Heat",
                summaryEn = "Living beings need food for energy, and heat always flows from a hotter object to a colder object.",
                keyTerms = listOf(
                    "Autotrophs make their own food using sunlight.",
                    "Conduction occurs mainly in solids; convection occurs in fluids."
                ),
                exampleText = "A metal spoon gets warm in hot tea (conduction), while sunlight warms Earth through space (radiation)."
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        ),
        SyllabusChapter(
            id = "ch_sci_force",
            chapterNumber = 1,
            titleEn = "Force and Pressure",
            titleHi = "बल तथा दाब",
            board = CurriculumBoard.NCERT,
            subject = "Science",
            levelId = "class_8",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 8): Introduces how pushes and pulls cause motion or shape change, and how force distributed over area creates pressure.",
            introductionHi = "डेमो सैंपल अध्याय: बल किसी वस्तु की गति या आकार को कैसे बदलता है और दाब ठोस, द्रव तथा गैस में कैसे कार्य करता है।",
            learningObjectives = listOf(
                "Distinguish between contact forces and non-contact forces.",
                "Apply Pressure = Force / Area to daily life examples.",
                "Explain liquid pressure dependence on depth and atmospheric pressure."
            ),
            studyMaterialSections = listOf(
                "1. Force arises from interaction between two objects and has both magnitude and direction.",
                "2. SI unit of Force is Newton (N); SI unit of Pressure is Pascal (Pa = N/m²).",
                "3. Atmospheric air exerts pressure equally in all directions around us."
            ),
            topics = listOf(
                SyllabusTopic("t1", "Force: Push and Pull", "बल: धक्का और खिंचाव", "How forces start, stop, or redirect motion.", 20),
                SyllabusTopic("t2", "Contact & Non-Contact Forces", "संपर्क और असंपर्क बल", "Friction, magnetic, electrostatic, and gravity.", 25),
                SyllabusTopic("t3", "Pressure Exerted by Liquids & Gases", "द्रवों और गैसों द्वारा दाब", "Why deep-sea walls are thicker at the base.", 25),
                SyllabusTopic("t4", "Atmospheric Pressure Examples", "वायुमंडलीय दाब के उदाहरण", "Suckers, straws, and barometric basics.", 15)
            ),
            levelMaterials = mapOf(
                LearningLevel.LEVEL_1 to ChapterLevelMaterial(
                    simpleExplanation = "Level 1 (Basic): A force is simply a push or a pull. When you push a door or pull a drawer, you apply force. Pressure means how concentrated that force is on an area.",
                    definitionsAndRules = listOf(
                        "Force = Push or Pull on an object.",
                        "Pressure = Force divided by Area (P = F / A)."
                    ),
                    examples = listOf(
                        "Wide school bag straps feel comfortable because they spread weight over a larger shoulder area (less pressure)."
                    ),
                    importantPoints = listOf("Smaller area = higher pressure.", "SI unit of force is Newton (N)."),
                    questionsAndAnswers = listOf(
                        "Q: Why are knives sharpened?" to "A: Reducing edge area increases pressure so cutting takes less effort."
                    ),
                    practicePrompts = listOf("List 2 pushes and 2 pulls you used today.")
                ),
                LearningLevel.LEVEL_2 to ChapterLevelMaterial(
                    simpleExplanation = "Level 2 (School): Forces are grouped into Contact Forces (muscular, friction) and Non-Contact Forces (magnetic, electrostatic, gravitational). Liquids and gases also exert pressure on container walls.",
                    definitionsAndRules = listOf(
                        "Contact Force: Needs physical contact (e.g., friction).",
                        "Non-Contact Force: Acts from a distance (e.g., gravity, magnet).",
                        "1 Pascal (Pa) = 1 Newton / 1 square meter."
                    ),
                    examples = listOf(
                        "If 100 N force acts on 2 m², Pressure = 100 / 2 = 50 Pa."
                    ),
                    importantPoints = listOf(
                        "Liquid pressure increases with depth.",
                        "At the same depth, liquids exert equal pressure in all directions."
                    ),
                    questionsAndAnswers = listOf(
                        "Q: Name two non-contact forces." to "A: Gravitational force and magnetic force."
                    ),
                    practicePrompts = listOf("Calculate pressure when 60 N force acts on 0.5 m².")
                ),
                LearningLevel.LEVEL_3 to ChapterLevelMaterial(
                    simpleExplanation = "Level 3 (Detailed): Resultant net force depends on direction: forces in the same direction add up, while opposing forces subtract. Atmospheric pressure (~10⁵ Pa at sea level) is balanced by internal body pressure.",
                    definitionsAndRules = listOf(
                        "Net force = F₁ + F₂ (same direction) or |F₁ - F₂| (opposite direction).",
                        "Balanced forces cause zero acceleration; unbalanced forces change velocity or shape."
                    ),
                    examples = listOf(
                        "Two students pushing a box right with 30 N and 20 N create 50 N net force; pulling opposite creates 10 N."
                    ),
                    importantPoints = listOf("Dam walls are broader at the base to withstand higher deep-water pressure."),
                    questionsAndAnswers = listOf(
                        "Q: Why doesn't atmospheric pressure crush us?" to "A: Internal pressure inside our body balances external air pressure."
                    ),
                    practicePrompts = listOf("Explain why mountaineers sometimes notice ear popping at high altitude.")
                ),
                LearningLevel.LEVEL_4 to ChapterLevelMaterial(
                    simpleExplanation = "Level 4 (Exam Prep): Exam questions often combine unit conversions (cm² to m²), net force vector sense, and depth-pressure comparisons across vessels of different shapes.",
                    definitionsAndRules = listOf(
                        "1 cm² = 10⁻⁴ m² (always convert cm² to m² before computing Pascals!).",
                        "Hydrostatic pressure depends on depth & fluid density, not vessel width."
                    ),
                    examples = listOf(
                        "20 N on 10 cm² -> Area = 10 × 10⁻⁴ m² = 10⁻³ m² -> P = 20 / 10⁻³ = 20,000 Pa."
                    ),
                    importantPoints = listOf("Check cm² to m² conversion carefully in numerical MCQs."),
                    questionsAndAnswers = listOf(
                        "Q: Two tanks have different widths but same water depth. Where is bottom pressure higher?" to "A: Equal at the same depth!"
                    ),
                    practicePrompts = listOf("Attempt the Force & Pressure Chapter Test to verify your accuracy.")
                )
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        ),
        SyllabusChapter(
            id = "ch_sci_light",
            chapterNumber = 2,
            titleEn = "Light, Reflection & Human Eye",
            titleHi = "प्रकाश, परावर्तन और मानव नेत्र",
            board = CurriculumBoard.CBSE,
            subject = "Science",
            levelId = "class_8",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 8 CBSE Track): Explains how light reflects off surfaces, forms mirror images, and enables vision.",
            introductionHi = "डेमो सैंपल अध्याय: प्रकाश के परावर्तन के नियम, दर्पण में प्रतिबिंब और मानव नेत्र की संरचना।",
            learningObjectives = listOf(
                "State and verify the two laws of reflection.",
                "Differentiate regular reflection from diffused reflection.",
                "Identify main parts of the human eye."
            ),
            studyMaterialSections = listOf(
                "1. Angle of incidence (∠i) is always equal to the angle of reflection (∠r).",
                "2. Splitting of white light into seven colours is called dispersion."
            ),
            topics = listOf(
                SyllabusTopic("t5", "Laws of Reflection", "परावर्तन के नियम", "Incident ray, reflected ray, and normal plane.", 20),
                SyllabusTopic("t6", "Regular & Diffused Reflection", "नियमित और विसरित परावर्तन", "Smooth vs rough reflective surfaces.", 20),
                SyllabusTopic("t7", "Structure of the Human Eye", "मानव नेत्र की संरचना", "Cornea, iris, pupil, lens, and retina.", 30)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Light & Reflection",
                summaryEn = "Light travels in straight lines and bounces back from polished surfaces following ∠i = ∠r.",
                keyTerms = listOf(
                    "First Law: Angle of incidence equals angle of reflection (∠i = ∠r).",
                    "Retina acts as the screen where eye images form."
                ),
                exampleText = "If a light ray strikes a mirror at 35° to the normal, it reflects at 35° on the opposite side of the normal."
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        ),
        SyllabusChapter(
            id = "ch_math_linear",
            chapterNumber = 1,
            titleEn = "Linear Equations & Number Systems",
            titleHi = "रैखिक समीकरण और संख्या पद्धति",
            board = CurriculumBoard.SCERT,
            subject = "Mathematics",
            levelId = "class_8",
            examId = "scholarship_nmms",
            introductionEn = "Demo Sample Chapter (Class 8 SCERT Track): Step-by-step rational numbers and single-variable linear equations.",
            introductionHi = "डेमो सैंपल अध्याय: परिमेय संख्याओं के गुणधर्म और एक चर वाले रैखिक समीकरण।",
            learningObjectives = listOf(
                "Represent rational numbers cleanly on a number line.",
                "Transpose terms safely while solving linear equations."
            ),
            studyMaterialSections = listOf(
                "1. Rational numbers are closed under addition, subtraction, and multiplication.",
                "2. Balancing an equation means applying the same operation on both sides."
            ),
            topics = listOf(
                SyllabusTopic("t8", "Rational Numbers Properties", "परिमेय संख्याओं के गुणधर्म", "Closure, commutativity, and associativity.", 25),
                SyllabusTopic("t9", "Solving One-Variable Equations", "एक चर वाले रैखिक समीकरण", "Isolating the unknown variable step-by-step.", 30)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Linear Equations",
                summaryEn = "An equation keeps LHS and RHS balanced like a weighing scale while solving for x.",
                keyTerms = listOf(
                    "Linear equation in one variable has highest power 1.",
                    "Moving a + term across '=' changes it to -."
                ),
                exampleText = "2x + 5 = 13 -> 2x = 8 -> x = 4."
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        ),
        SyllabusChapter(
            id = "ch_sst_constitution",
            chapterNumber = 1,
            titleEn = "Indian Constitution & Democracy",
            titleHi = "भारतीय संविधान एवं लोकतंत्र",
            board = CurriculumBoard.NCERT,
            subject = "Social Science",
            levelId = "class_9",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 9 NCERT Track): Constitutional values, Preamble, Fundamental Rights, and civic duties.",
            introductionHi = "डेमो सैंपल अध्याय (कक्षा 9): भारतीय संविधान की प्रस्तावना, मौलिक अधिकार और कर्तव्य।",
            learningObjectives = listOf(
                "Understand key ideals in the Preamble of India.",
                "Identify Fundamental Rights and Fundamental Duties."
            ),
            studyMaterialSections = listOf(
                "1. The Constitution guarantees Justice, Liberty, Equality, and Fraternity.",
                "2. Six Fundamental Rights protect citizens under Articles 14–32."
            ),
            topics = listOf(
                SyllabusTopic("t26", "Preamble & Core Values", "प्रस्तावना और मूल मूल्य", "Sovereign, Socialist, Secular, Democratic Republic.", 20),
                SyllabusTopic("t27", "Fundamental Rights & Duties", "मौलिक अधिकार और कर्तव्य", "Rights to Equality and Freedom.", 30)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Indian Constitution",
                summaryEn = "A constitution is the supreme set of rules defining citizen rights and how government works.",
                keyTerms = listOf(
                    "Preamble summarizes core constitutional ideals.",
                    "Fundamental Rights protect equality and liberty."
                ),
                exampleText = "Right to Equality ensures every citizen is equal before the law."
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        ),
        SyllabusChapter(
            id = "ch_math_quad",
            chapterNumber = 2,
            titleEn = "Quadratic Equations & Trigonometry",
            titleHi = "द्विघात समीकरण और त्रिकोणमिति",
            board = CurriculumBoard.CBSE,
            subject = "Mathematics",
            levelId = "class_10",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 10 CBSE Track): Quadratic roots, discriminant nature, and right-triangle trigonometry.",
            introductionHi = "डेमो सैंपल अध्याय (कक्षा 10): द्विघात समीकरण के मूल, विविक्तकर और त्रिकोणमितीय अनुपात।",
            learningObjectives = listOf(
                "Solve ax² + bx + c = 0 by factorization and quadratic formula.",
                "Determine root nature using discriminant D = b² - 4ac."
            ),
            studyMaterialSections = listOf(
                "1. Quadratic Formula: x = (-b ± √(b² - 4ac)) / 2a.",
                "2. Fundamental Identity: sin²θ + cos²θ = 1."
            ),
            topics = listOf(
                SyllabusTopic("t11", "Factorization & Quadratic Formula", "गुणनखंड एवं श्रीधराचार्य सूत्र", "Finding real roots reliably.", 35),
                SyllabusTopic("t12", "Trigonometric Ratios of Angles", "त्रिकोणमितीय अनुपात", "Standard angle table & identities.", 30)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Quadratic Equations",
                summaryEn = "Equations of degree 2 (ax² + bx + c = 0) can have 2 distinct real roots, 2 equal roots, or no real roots depending on D = b² - 4ac.",
                keyTerms = listOf(
                    "Discriminant D = b² - 4ac.",
                    "sin²θ + cos²θ = 1 for all angles θ."
                ),
                exampleText = "For x² - 5x + 6 = 0, factors are (x - 2)(x - 3) = 0, so roots are 2 and 3."
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        ),
        SyllabusChapter(
            id = "ch_eng_grammar",
            chapterNumber = 1,
            titleEn = "Reading Comprehension & Academic Writing",
            titleHi = "पठन बोध एवं लेखन कौशल",
            board = CurriculumBoard.SCERT,
            subject = "English",
            levelId = "class_10",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 10 SCERT Track): Comprehension accuracy and formal writing structure.",
            introductionHi = "डेमो सैंपल अध्याय: अपठित गद्यांश समझने की तकनीक और औपचारिक लेखन।",
            learningObjectives = listOf(
                "Skim passages to identify main idea and tone.",
                "Structure formal letters and analytical paragraphs cleanly."
            ),
            studyMaterialSections = listOf(
                "1. Always read comprehension questions once before scanning paragraphs.",
                "2. Formal letters follow Sender Address -> Date -> Receiver -> Subject -> Body."
            ),
            topics = listOf(
                SyllabusTopic("t28", "Unseen Passage Strategies", "अपठित गद्यांश तकनीक", "Inference & vocabulary in context.", 20),
                SyllabusTopic("t29", "Formal Letters & Notice Writing", "औपचारिक पत्र लेखन", "Clear tone and formatting.", 25)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Reading & Formal Writing",
                summaryEn = "Active reading finds key topic sentences first, and formal writing uses clear, polite, concise paragraphs.",
                keyTerms = listOf(
                    "Topic sentence carries a paragraph's main idea.",
                    "Formal letters avoid slang and keep subject lines brief."
                ),
                exampleText = "Subject: Request for Science Lab Reference Books — clear and specific."
            ),
            origin = ContentOrigin.DEMO_SAMPLE
        )
    )

    val sampleMcqBank: Map<String, List<McqQuestion>> = mapOf(
        "ch_sci_force" to listOf(
            McqQuestion(
                id = "q_fp_1",
                chapterId = "ch_sci_force",
                topicTag = "SI Units & Pressure",
                questionEn = "What is the SI unit of Pressure?",
                questionHi = "दाब (Pressure) का SI मात्रक क्या है?",
                options = listOf("Newton (N)", "Pascal (Pa)", "Joule (J)", "Watt (W)"),
                correctOptionIndex = 1,
                explanation = "Pressure = Force / Area, so its SI unit is N/m², which is called Pascal (Pa)."
            ),
            McqQuestion(
                id = "q_fp_2",
                chapterId = "ch_sci_force",
                topicTag = "Contact vs Non-Contact Forces",
                questionEn = "Which of the following is a non-contact force?",
                questionHi = "निम्न में से कौन-सा असंपर्क बल है?",
                options = listOf("Friction force", "Muscular force", "Magnetic force", "Normal reaction"),
                correctOptionIndex = 2,
                explanation = "Magnetic force acts across space without physical contact between magnet and iron."
            ),
            McqQuestion(
                id = "q_fp_3",
                chapterId = "ch_sci_force",
                topicTag = "Pressure Formula",
                questionEn = "If a force of 80 N acts on an area of 4 m², what is the pressure?",
                questionHi = "यदि 4 m² क्षेत्रफल पर 80 N का बल लगे, तो दाब कितना होगा?",
                options = listOf("20 Pa", "320 Pa", "76 Pa", "84 Pa"),
                correctOptionIndex = 0,
                explanation = "Pressure = Force / Area = 80 N / 4 m² = 20 Pa."
            ),
            McqQuestion(
                id = "q_fp_4",
                chapterId = "ch_sci_force",
                topicTag = "Liquid Pressure",
                questionEn = "How does liquid pressure change as depth increases?",
                questionHi = "गहराई बढ़ने पर द्रव का दाब कैसे बदलता है?",
                options = listOf("Decreases", "Stays zero", "Increases", "Becomes negative"),
                correctOptionIndex = 2,
                explanation = "Greater depth has a taller liquid column above, so liquid pressure increases with depth."
            )
        ),
        "ch_sci_light" to listOf(
            McqQuestion(
                id = "q_lt_1",
                chapterId = "ch_sci_light",
                topicTag = "Laws of Reflection",
                questionEn = "If the angle of incidence is 40°, what is the angle of reflection?",
                questionHi = "यदि आपतन कोण 40° है, तो परावर्तन कोण कितना होगा?",
                options = listOf("20°", "40°", "50°", "90°"),
                correctOptionIndex = 1,
                explanation = "By the first law of reflection, angle of incidence equals angle of reflection (∠i = ∠r)."
            ),
            McqQuestion(
                id = "q_lt_2",
                chapterId = "ch_sci_light",
                topicTag = "Human Eye",
                questionEn = "Which part of the human eye acts as a screen where the image is formed?",
                questionHi = "मानव नेत्र के किस भाग पर वस्तु का प्रतिबिंब बनता है?",
                options = listOf("Cornea", "Iris", "Retina", "Pupil"),
                correctOptionIndex = 2,
                explanation = "Light focused by the cornea and eye lens forms an image on the light-sensitive retina."
            ),
            McqQuestion(
                id = "q_lt_3",
                chapterId = "ch_sci_light",
                topicTag = "Dispersion",
                questionEn = "Splitting of white light into seven colours is known as:",
                questionHi = "श्वेत प्रकाश का सात रंगों में विभक्त होना क्या कहलाता है?",
                options = listOf("Dispersion", "Conduction", "Evaporation", "Diffraction only"),
                correctOptionIndex = 0,
                explanation = "Dispersion separates white light into VIBGYOR spectrum colours."
            )
        ),
        "ch_math_quad" to listOf(
            McqQuestion(
                id = "q_qd_1",
                chapterId = "ch_math_quad",
                topicTag = "Discriminant",
                questionEn = "If discriminant D = b² - 4ac = 0 for ax² + bx + c = 0, the roots are:",
                questionHi = "यदि विविक्तकर D = 0 हो, तो द्विघात समीकरण के मूल कैसे होते हैं?",
                options = listOf("Two distinct real roots", "Two equal real roots", "No real roots", "Infinite roots"),
                correctOptionIndex = 1,
                explanation = "When D = 0, x = -b / (2a), giving two real and equal roots."
            ),
            McqQuestion(
                id = "q_qd_2",
                chapterId = "ch_math_quad",
                topicTag = "Trigonometric Identities",
                questionEn = "For any acute angle θ, sin²θ + cos²θ equals:",
                questionHi = "किसी भी न्यून कोण θ के लिए sin²θ + cos²θ का मान है:",
                options = listOf("0", "1", "2", "tan θ"),
                correctOptionIndex = 1,
                explanation = "sin²θ + cos²θ = 1 is the fundamental Pythagorean trigonometric identity."
            ),
            McqQuestion(
                id = "q_qd_3",
                chapterId = "ch_math_quad",
                topicTag = "Factorization",
                questionEn = "What are the roots of x² - 5x + 6 = 0?",
                questionHi = "x² - 5x + 6 = 0 के मूल क्या हैं?",
                options = listOf("1 and 6", "2 and 3", "-2 and -3", "5 and 1"),
                correctOptionIndex = 1,
                explanation = "(x - 2)(x - 3) = 0 gives x = 2 and x = 3."
            )
        )
    )

    fun questionsForChapter(chapterId: String): List<McqQuestion> {
        return sampleMcqBank[chapterId] ?: listOf(
            McqQuestion(
                id = "${chapterId}_sample_1",
                chapterId = chapterId,
                topicTag = "Core Concept",
                questionEn = "Demo Practice Check: Which study habit strengthens long-term retention best?",
                questionHi = "डेमो अभ्यास: दीर्घकालिक समझ के लिए कौन-सा तरीका सबसे उपयोगी है?",
                options = listOf(
                    "Understanding concepts step-by-step with examples",
                    "Skipping chapter definitions",
                    "Avoiding practice questions",
                    "Never reviewing mistakes"
                ),
                correctOptionIndex = 0,
                explanation = "Understanding concepts with worked examples and reviewing mistakes leads to durable mastery."
            ),
            McqQuestion(
                id = "${chapterId}_sample_2",
                chapterId = chapterId,
                topicTag = "Level 1–4 Progression",
                questionEn = "Demo Practice Check: Which learning level focuses on beginner-friendly basics first?",
                questionHi = "डेमो अभ्यास: बुनियादी समझ किस स्तर से शुरू होती है?",
                options = listOf("Level 4", "Level 3", "Level 1", "None"),
                correctOptionIndex = 2,
                explanation = "Level 1 provides basic beginner-friendly explanations before progressing to Level 2–4."
            )
        )
    }

    val achievementLevels = listOf(
        AchievementLevel(1, "Level 1 • Explorer", "स्तर 1 • अन्वेषक", 0, 100),
        AchievementLevel(2, "Level 2 • Scholar", "स्तर 2 • अध्येता", 100, 250),
        AchievementLevel(3, "Level 3 • Achiever", "स्तर 3 • साधक", 250, 500),
        AchievementLevel(4, "Level 4 • Master", "स्तर 4 • निपुण", 500, 1000)
    )

    fun levelForPoints(points: Int): AchievementLevel {
        return achievementLevels.lastOrNull { points >= it.minPoints } ?: achievementLevels.first()
    }

    val demoLeaderboardAliases = listOf(
        LeaderboardEntry(1, "Scholar_Blue01 (Demo)", "Class 10", 340, "Level 3 • Achiever"),
        LeaderboardEntry(2, "ScienceStar_08 (Demo)", "Class 8", 260, "Level 3 • Achiever"),
        LeaderboardEntry(3, "MathLearner_09 (Demo)", "Class 9", 180, "Level 2 • Scholar"),
        LeaderboardEntry(4, "CuriousMind_07 (Demo)", "Class 7", 90, "Level 1 • Explorer")
    )

    val premiumCourseCatalog = listOf(
        PremiumCourseItem(
            id = "prem_science_mastery",
            titleEn = "Board Science Concept & Practical Mastery",
            titleHi = "बोर्ड विज्ञान अवधारणा एवं प्रयोग कोर्स",
            boardAndClasses = "NCERT / CBSE • Classes 8–10",
            description = "Structured video-ready lessons, Level 4 numericals, and exam question banks (Planned Backend Pack).",
            isEligibleForReward = true
        ),
        PremiumCourseItem(
            id = "prem_math_olympiad",
            titleEn = "Mathematics & Olympiad Problem Solving",
            titleHi = "गणित एवं ओलंपियाड अभ्यास कोर्स",
            boardAndClasses = "NCERT / SCERT • Classes 7–10",
            description = "Step-by-step algebra, geometry, and scholarship aptitude workshops (Planned Backend Pack).",
            isEligibleForReward = true
        ),
        PremiumCourseItem(
            id = "prem_hindi_eng_writing",
            titleEn = "Bilingual Academic Writing Excellence",
            titleHi = "हिंदी एवं अंग्रेजी लेखन दक्षता",
            boardAndClasses = "All Boards • Classes 7–10",
            description = "Structured answer presentation and grammar clinic (Requires Premium Enrollment).",
            isEligibleForReward = false
        )
    )

    val demoNotes = listOf(
        StudyNote(
            id = "note_force_pressure",
            titleEn = "Force and Pressure — Visual Concept Guide",
            titleHi = "बल तथा दाब — सरल नोट्स",
            subject = "Science",
            levelLabel = "Class 8",
            chapterId = "ch_sci_force",
            chapterTitle = "Force and Pressure",
            category = "Concept Notes",
            summary = "Sample Demo Note: Complete summary of contact forces, electrostatic & gravitational forces, and pressure formula P = F / A.",
            keyPoints = listOf(
                "Force is a push or pull that can change speed, direction, or shape of an object.",
                "SI unit of Force is Newton (N); SI unit of Pressure is Pascal (Pa = N/m²).",
                "Smaller contact area produces greater pressure for the same applied force.",
                "Liquids exert equal pressure at the same depth in all directions."
            ),
            readingMinutes = 6,
            isDemoContent = true
        ),
        StudyNote(
            id = "note_quad_formulas",
            titleEn = "Algebra & Quadratic Formula Sheet",
            titleHi = "बीजगणित एवं द्विघात सूत्र शीट",
            subject = "Mathematics",
            levelLabel = "Class 10",
            chapterId = "ch_math_quad",
            chapterTitle = "Quadratic Equations & Trigonometry",
            category = "Formulas",
            summary = "Sample Demo Note: Quick-reference algebraic identities, discriminant conditions (D = b² - 4ac), and sum/product of roots.",
            keyPoints = listOf(
                "Standard Quadratic Equation: ax² + bx + c = 0 (a ≠ 0).",
                "Discriminant D = b² - 4ac: D > 0 gives two distinct real roots; D = 0 gives equal roots.",
                "Sum of roots (α + β) = -b / a; Product of roots (αβ) = c / a.",
                "(a + b)² = a² + 2ab + b² and a² - b² = (a - b)(a + b)."
            ),
            readingMinutes = 5,
            isDemoContent = true
        ),
        StudyNote(
            id = "note_light_reflection",
            titleEn = "Laws of Reflection & Human Eye Notes",
            titleHi = "प्रकाश परावर्तन एवं मानव नेत्र नोट्स",
            subject = "Science",
            levelLabel = "Class 8",
            chapterId = "ch_sci_light",
            chapterTitle = "Light, Reflection & Human Eye",
            category = "Revision",
            summary = "Sample Demo Note: Crisp revision notes for ∠i = ∠r, dispersion, and parts of the human eye.",
            keyPoints = listOf(
                "Incident ray, reflected ray, and normal lie in the same plane.",
                "Angle of incidence equals angle of reflection (∠i = ∠r).",
                "Retina contains light-sensitive rod and cone cells."
            ),
            readingMinutes = 5,
            isDemoContent = true
        ),
        StudyNote(
            id = "note_constitution",
            titleEn = "Indian Constitution Key Values",
            titleHi = "भारतीय संविधान मुख्य बिंदु",
            subject = "Social Science",
            levelLabel = "Class 9",
            chapterId = "ch_sst_constitution",
            chapterTitle = "Indian Constitution & Democracy",
            category = "Concept Notes",
            summary = "Sample Demo Note: Summary of the Preamble, Fundamental Rights, and civic duties.",
            keyPoints = listOf(
                "Justice, Liberty, Equality, and Fraternity form core Preamble ideals.",
                "Fundamental Rights are enforceable through courts."
            ),
            readingMinutes = 5,
            isDemoContent = true
        )
    )

    val defaultDemoStudyTasks = listOf(
        StudyTask(
            title = "Demo Goal: Read Force and Pressure (बल तथा दाब)",
            subject = "Science",
            chapterTitle = "Force and Pressure",
            goalType = TaskGoalType.DAILY,
            scheduledSlot = "05:00 PM – 05:45 PM",
            durationMinutes = 45,
            isCompleted = false,
            isDemoSeed = true
        ),
        StudyTask(
            title = "Demo Goal: Revise Quadratic Formula Sheet",
            subject = "Mathematics",
            chapterTitle = "Quadratic Equations & Trigonometry",
            goalType = TaskGoalType.DAILY,
            scheduledSlot = "06:30 PM – 07:00 PM",
            durationMinutes = 30,
            isCompleted = true,
            isDemoSeed = true
        ),
        StudyTask(
            title = "Demo Goal: Attempt Sample Chapter Test",
            subject = "Science",
            chapterTitle = "Light, Reflection & Human Eye",
            goalType = TaskGoalType.WEEKLY,
            scheduledSlot = "Weekend Review",
            durationMinutes = 30,
            isCompleted = false,
            isDemoSeed = true
        )
    )

    val plannedFutureFeatures = listOf(
        PlannedFeature(
            id = "ai_knowledge_teacher",
            titleEn = "GYAAN (ज्ञान) AI Teacher Live API",
            titleHi = "ज्ञान AI शिक्षक लाइव सेवा",
            description = "Step-by-step bilingual AI tutoring connected via verified backend API.",
            phaseLabel = "Phase 2 UI Ready • Needs AI API",
            statusBadge = "Needs AI API"
        ),
        PlannedFeature(
            id = "ai_notes_generator",
            titleEn = "GYAAN Notes Generator Live AI",
            titleHi = "ज्ञान नोट्स जनरेटर लाइव AI",
            description = "On-demand prompt & natural-language notes/worksheet generation when AI API is approved.",
            phaseLabel = "Phase 2 UI Ready • Needs AI API",
            statusBadge = "Needs AI API"
        ),
        PlannedFeature(
            id = "one_to_one_quiz",
            titleEn = "One-to-One Quiz Challenge",
            titleHi = "1-बनाम-1 क्विज़ चैलेंज",
            description = "Real-time head-to-head safe quiz matches with winner verification and moderation.",
            phaseLabel = "Phase 2 UI Ready • Coming Soon",
            statusBadge = "Coming Soon"
        ),
        PlannedFeature(
            id = "premium_rewards_sync",
            titleEn = "Premium Course Temporary Rewards",
            titleHi = "प्रीमियम कोर्स अस्थायी इनाम",
            description = "Server-verified 1h / 2h / 5h / 6h course unlock passes without billing.",
            phaseLabel = "Phase 2 UI Ready • Needs Backend",
            statusBadge = "Needs Backend"
        ),
        PlannedFeature(
            id = "cloud_leaderboard",
            titleEn = "Live Multi-Student Leaderboard & Test History",
            titleHi = "लाइव लीडरबोर्ड एवं टेस्ट इतिहास",
            description = "Verified cross-student safe alias rankings and permanent cloud test history.",
            phaseLabel = "Phase 2 UI Ready • Needs DB Sync",
            statusBadge = "Needs Backend"
        ),
        PlannedFeature(
            id = "ai_voice_teacher",
            titleEn = "GYAAN Voice Teacher",
            titleHi = "ज्ञान वॉइस शिक्षक",
            description = "Spoken Hindi & English concept explanations for audio-first learning.",
            phaseLabel = "Phase 3 • Planned",
            statusBadge = "Planned"
        ),
        PlannedFeature(
            id = "scholarship_alerts",
            titleEn = "Scholarship & Examination Alerts",
            titleHi = "छात्रवृत्ति एवं परीक्षा अलर्ट",
            description = "Verified eligibility reminders for NMMS, NTSE, Inspire, and state scholarships.",
            phaseLabel = "Phase 3 • Planned",
            statusBadge = "Planned"
        ),
        PlannedFeature(
            id = "digital_skills_teacher",
            titleEn = "Digital Skills Teacher",
            titleHi = "डिजिटल कौशल शिक्षक",
            description = "Practical coding, spreadsheets, and cyber safety lessons.",
            phaseLabel = "Phase 4 • Planned",
            statusBadge = "Planned"
        ),
        PlannedFeature(
            id = "smart_revision",
            titleEn = "Smart Revision & Study Arena",
            titleHi = "स्मार्ट रिविजन एवं एरीना",
            description = "Gentle spaced-repetition schedules and age-safe academic challenges.",
            phaseLabel = "Phase 4–5 • Planned",
            statusBadge = "Planned"
        ),
        PlannedFeature(
            id = "student_community",
            titleEn = "Moderated Student Community",
            titleHi = "सुरक्षित छात्र समुदाय",
            description = "Moderated academic Q&A spaces with strict child-safety protections.",
            phaseLabel = "Phase 6 • Planned",
            statusBadge = "Planned"
        )
    )
}
