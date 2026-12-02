package com.example.data.repository

import com.example.data.model.AchievementLevel
import com.example.data.model.ChapterLevelMaterial
import com.example.data.model.ChapterQaItem
import com.example.data.model.ChapterQaType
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
import com.example.data.model.ShortPracticeQuestion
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

    val examCategories = listOf(
        "All",
        "School / Board",
        "Scholarship",
        "Competitive",
        "College Entrance",
        "Competitive & Skill"
    )

    fun isExamRelevantForLevel(exam: ExamOption, level: EducationLevel): Boolean {
        if (level.group !in exam.applicableGroups) return false
        return when (exam.id) {
            // Class 6 focuses on School foundation before Class 7-8+ competitive/NMMS tracks
            "scholarship_nmms" -> level != EducationLevel.CLASS_6
            "jee_foundation" -> level in setOf(
                EducationLevel.CLASS_9,
                EducationLevel.CLASS_10,
                EducationLevel.CLASS_11,
                EducationLevel.CLASS_12,
                EducationLevel.DIPLOMA,
                EducationLevel.COLLEGE_UG
            )
            "neet_ug" -> level in setOf(
                EducationLevel.CLASS_9,
                EducationLevel.CLASS_10,
                EducationLevel.CLASS_11,
                EducationLevel.CLASS_12
            )
            "cuet_ug" -> level in setOf(
                EducationLevel.CLASS_11,
                EducationLevel.CLASS_12,
                EducationLevel.COLLEGE_UG
            )
            else -> true
        }
    }

    fun filterExams(
        level: EducationLevel?,
        category: String?
    ): List<ExamOption> {
        return examOptions.filter { exam ->
            val matchesLevel = level == null || isExamRelevantForLevel(exam, level)
            val matchesCategory = category.isNullOrBlank() ||
                category.equals("All", ignoreCase = true) ||
                exam.categoryTag.equals(category, ignoreCase = true)
            matchesLevel && matchesCategory
        }
    }

    fun filterChapters(
        chapters: List<SyllabusChapter>,
        board: CurriculumBoard? = null,
        level: EducationLevel? = null,
        examId: String? = null,
        subject: String? = null
    ): List<SyllabusChapter> {
        return chapters.filter { ch ->
            val matchesBoard = board == null || ch.board == board
            val matchesLevel = level == null || ch.levelId == level.id
            val matchesExam = examId.isNullOrBlank() ||
                examId.equals("All", ignoreCase = true) ||
                ch.examId == examId
            val matchesSubject = subject.isNullOrBlank() ||
                subject.equals("All", ignoreCase = true) ||
                ch.subject.equals(subject, ignoreCase = true)
            matchesBoard && matchesLevel && matchesExam && matchesSubject
        }
    }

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
    ): Map<LearningLevel, ChapterLevelMaterial> {
        val primaryRule = keyTerms.firstOrNull() ?: "Understand the basic definition of $titleEn."
        val secondaryRule = keyTerms.getOrNull(1) ?: "Connect formulas and rules in $titleEn to real conditions."
        return mapOf(
            LearningLevel.LEVEL_1 to ChapterLevelMaterial(
                simpleExplanation = "Level 1 (Basic • सरल समझ): $summaryEn First picture $titleEn in daily life around your home or school before memorizing textbook terms.",
                definitionsAndRules = listOf(
                    "Plain-language idea: $primaryRule",
                    "Beginner rule: Start by noticing what changes and what stays constant in $titleEn."
                ),
                examples = listOf("Everyday Starter Example: $exampleText"),
                importantPoints = listOf(
                    "Read the core idea in simple Hindi or English first.",
                    "Avoid memorizing without visualizing one everyday example."
                ),
                questionsAndAnswers = listOf(
                    "Q (Level 1): What is the simplest way to describe $titleEn?" to "A: $summaryEn"
                ),
                practicePrompts = listOf("Write two daily-life observations connected to $titleEn in simple words.")
            ),
            LearningLevel.LEVEL_2 to ChapterLevelMaterial(
                simpleExplanation = "Level 2 (School • कक्षा स्तर): Builds clear textbook definitions, standard terminology, and 2-mark / 3-mark school answers for $titleEn.",
                definitionsAndRules = keyTerms + listOf(
                    "School Exam Tip: State exact terms and units clearly when defining $titleEn."
                ),
                examples = listOf(
                    "School Worked Example: $exampleText",
                    "Textbook Structure: Write 'Given -> Rule -> Step-by-step Answer' for full marks."
                ),
                importantPoints = listOf(
                    "Focus on textbook keywords, symbols, and SI units.",
                    "Practice writing 2–3 sentence school-ready answers."
                ),
                questionsAndAnswers = listOf(
                    "Q (Level 2): Why is $titleEn taught with definitions and units?" to "A: Standard definitions and units ensure accurate communication and scoring in school exams."
                ),
                practicePrompts = listOf("Write 3 short school-exam answers using the key terms of $titleEn.")
            ),
            LearningLevel.LEVEL_3 to ChapterLevelMaterial(
                simpleExplanation = "Level 3 (Detailed • विस्तृत विश्लेषण): Explores cause-and-effect links, why rules work, comparisons, and multi-step reasoning inside $titleEn.",
                definitionsAndRules = listOf(
                    "Underlying Principle: $secondaryRule",
                    "Comparative Analysis: Contrast normal cases vs boundary conditions in $titleEn.",
                    "Conceptual Check: Verify assumptions before applying any shortcut."
                ),
                examples = listOf(
                    "Analytical Application: Apply $titleEn step-by-step and explain WHY each intermediate step holds ($exampleText).",
                    "Common Misconception Fix: Check direction, sign, or medium carefully instead of guessing."
                ),
                importantPoints = listOf(
                    "Connect reasons ('why' & 'how') behind each rule in $titleEn.",
                    "Compare related terms side-by-side to avoid mix-ups."
                ),
                questionsAndAnswers = listOf(
                    "Q (Level 3): How do you solve an unfamiliar multi-step question on $titleEn?" to "A: Break the problem into known facts, identify the governing principle, check constraints, and justify each step."
                ),
                practicePrompts = listOf("Explain one common mistake students make in $titleEn and how to verify the right answer.")
            ),
            LearningLevel.LEVEL_4 to ChapterLevelMaterial(
                simpleExplanation = "Level 4 (Exam Prep • परीक्षा और उच्च अभ्यास): High-precision synthesis for board exams, assertion-reason questions, numericals, and scholarship/competitive MCQs on $titleEn.",
                definitionsAndRules = listOf(
                    "Exam Mastery Checklist: Combine $primaryRule with $secondaryRule.",
                    "Distractor Elimination: Watch out for unit traps, extreme words ('always'/'never'), and sign flips."
                ),
                examples = listOf(
                    "Competitive / Board Challenge: Test edge cases on $titleEn ($exampleText) and cross-check units & dimensional sense in 15 seconds."
                ),
                importantPoints = listOf(
                    "Time-box each MCQ, eliminate two weak options first, and verify units.",
                    "Complete the Chapter MCQ Test and review every wrong or skipped item."
                ),
                questionsAndAnswers = listOf(
                    "Q (Level 4): What separates full-mark exam answers on $titleEn?" to "A: Stating conditions, exact values/units, edge-case awareness, and concise logical justification."
                ),
                practicePrompts = listOf("Attempt timed Level 4 MCQs and explain why each distractor option is incorrect.")
            )
        )
    }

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
            id = "ch_sci_weather_7",
            chapterNumber = 7,
            titleEn = "Winds, Storms & Cyclones",
            titleHi = "पवन, तूफ़ान और चक्रवात",
            board = CurriculumBoard.NCERT,
            subject = "Science",
            levelId = "class_7",
            examId = "school_board",
            introductionEn = "Demo Sample Chapter (Class 7 NCERT Track): Explains how uneven heating creates wind currents, thunderstorms, and low-pressure cyclone systems.",
            introductionHi = "डेमो सैंपल अध्याय (कक्षा 7): असमान तापन से पवन धाराएँ, तड़ितझंझा और निम्न-दाब चक्रवात कैसे बनते हैं।",
            learningObjectives = listOf(
                "Explain why moving air reduces local air pressure.",
                "Describe how warm moist air rising over oceans drives cyclone formation."
            ),
            studyMaterialSections = listOf(
                "1. High-speed winds are accompanied by reduced air pressure.",
                "2. Warm air rises up, creating a low-pressure eye around which spiral winds rotate."
            ),
            topics = listOf(
                SyllabusTopic("t7_c1", "Air Pressure & Wind", "वायु दाब और पवन", "How temperature differences move air from high to low pressure.", 20),
                SyllabusTopic("t7_c2", "How Cyclones Form", "चक्रवात कैसे बनते हैं", "Warm ocean evaporation, condensation heat release, and spiral wind rotation.", 25)
            ),
            levelMaterials = buildDefaultLevels(
                titleEn = "Winds, Storms & Cyclones",
                summaryEn = "Air moves from high-pressure regions to low-pressure regions; cyclones form over warm oceans when rising moist air creates a deep low-pressure center.",
                keyTerms = listOf(
                    "Wind moves from High Pressure to Low Pressure.",
                    "A cyclone rotates around a calm low-pressure center called the 'eye'."
                ),
                exampleText = "Warm ocean water heats moist air above it; as the air rises and condenses into clouds, surrounding cooler air rushes inward and spirals."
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
        "ch_sci_nutrition_7" to listOf(
            McqQuestion(
                id = "q_nut_1",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "Photosynthesis Basics",
                questionEn = "Which green pigment helps plants capture sunlight for photosynthesis?",
                questionHi = "पौधों में प्रकाश संश्लेषण के लिए सूर्य का प्रकाश अवशोषित करने वाला हरा वर्णक कौन-सा है?",
                options = listOf("Chlorophyll", "Haemoglobin", "Starch", "Nitrogen"),
                correctOptionIndex = 0,
                explanation = "Chlorophyll inside green leaves traps solar energy so the plant can convert CO₂ and water into glucose.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Photosynthesis is the primary source of food and oxygen for almost all living organisms on Earth."
            ),
            McqQuestion(
                id = "q_nut_2",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "Modes of Heat Transfer",
                questionEn = "How does heat from the Sun reach Earth across empty space?",
                questionHi = "सूर्य की ऊष्मा अंतरिक्ष से होकर पृथ्वी तक किस विधि द्वारा पहुँचती है?",
                options = listOf("Conduction", "Convection", "Radiation", "Condensation"),
                correctOptionIndex = 2,
                explanation = "Radiation does not require any solid, liquid, or gas medium, whereas conduction and convection need matter.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Distinguishing medium-dependent heat transfer (conduction/convection) from radiation explains weather and thermal insulation."
            ),
            McqQuestion(
                id = "q_nut_3",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "Modes of Heat Transfer",
                questionEn = "Why do coastal areas experience cool sea breeze during hot afternoons?",
                questionHi = "तटीय क्षेत्रों में दोपहर में समुद्र से ठंडी हवा (समुद्री समीर) क्यों चलती है?",
                options = listOf(
                    "Land heats faster than water, warm land air rises, and cooler sea air moves in (convection)",
                    "Water freezes faster than soil during afternoon",
                    "Soil reflects all heat back into space",
                    "Conduction pushes wind directly through sand"
                ),
                correctOptionIndex = 0,
                explanation = "Land warms faster than seawater; warm air above land expands and rises, so cooler higher-pressure air from the sea flows inland.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Sea and land breezes are real-world convection currents that also explain coastal climate moderation."
            )
        ),
        "ch_sci_weather_7" to listOf(
            McqQuestion(
                id = "q_cyc_1",
                chapterId = "ch_sci_weather_7",
                topicTag = "Air Pressure & Wind",
                questionEn = "In which direction does wind naturally move?",
                questionHi = "पवन (हवा) स्वाभाविक रूप से किस दिशा में बहती है?",
                options = listOf(
                    "From low pressure to high pressure",
                    "From high pressure to low pressure",
                    "Only vertically upward everywhere",
                    "Pressure difference does not affect wind"
                ),
                correctOptionIndex = 1,
                explanation = "Air moves from regions where air pressure is higher toward regions where air pressure is lower.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Pressure differences explain everything from gentle breezes to severe storms."
            ),
            McqQuestion(
                id = "q_cyc_2",
                chapterId = "ch_sci_weather_7",
                topicTag = "How Cyclones Form",
                questionEn = "What happens when wind speed increases over a roof or open surface?",
                questionHi = "तेज़ गति से हवा चलने पर वायु दाब पर क्या प्रभाव पड़ता है?",
                options = listOf(
                    "Air pressure decreases",
                    "Air pressure doubles immediately",
                    "Air becomes completely motionless",
                    "Air turns into solid ice"
                ),
                correctOptionIndex = 0,
                explanation = "Increased wind speed is accompanied by reduced local air pressure, creating upward lift over roofs.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Understanding Bernoulli-style pressure drops explains storm safety measures and weather dynamics."
            ),
            McqQuestion(
                id = "q_cyc_3",
                chapterId = "ch_sci_weather_7",
                topicTag = "How Cyclones Form",
                questionEn = "What is the calm, low-pressure center of a cyclone called?",
                questionHi = "चक्रवात के शांत, निम्न-दाब वाले केंद्र को क्या कहते हैं?",
                options = listOf("Core wall", "Eye of the cyclone", "Anemometer", "Jet stream"),
                correctOptionIndex = 1,
                explanation = "The 'eye' is a roughly circular calm zone of very low pressure surrounded by towering spiral storm clouds.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Recognizing cyclone structure helps students interpret weather warnings and satellite alerts accurately."
            )
        ),
        "ch_sci_force" to listOf(
            McqQuestion(
                id = "q_fp_1",
                chapterId = "ch_sci_force",
                topicTag = "SI Units & Pressure",
                questionEn = "What is the SI unit of Pressure?",
                questionHi = "दाब (Pressure) का SI मात्रक क्या है?",
                options = listOf("Newton (N)", "Pascal (Pa)", "Joule (J)", "Watt (W)"),
                correctOptionIndex = 1,
                explanation = "Pressure = Force / Area, so its SI unit is N/m², which is called Pascal (Pa).",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Using correct SI units prevents calculation mistakes in physics numericals and lab measurements."
            ),
            McqQuestion(
                id = "q_fp_2",
                chapterId = "ch_sci_force",
                topicTag = "Contact vs Non-Contact Forces",
                questionEn = "Which of the following is a non-contact force?",
                questionHi = "निम्न में से कौन-सा असंपर्क बल है?",
                options = listOf("Friction force", "Muscular force", "Magnetic force", "Normal reaction"),
                correctOptionIndex = 2,
                explanation = "Magnetic force acts across space without physical contact between magnet and iron.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Classifying forces tells you whether objects must touch (like friction) or can act across space (like gravity and magnetism)."
            ),
            McqQuestion(
                id = "q_fp_3",
                chapterId = "ch_sci_force",
                topicTag = "Pressure Formula",
                questionEn = "If a force of 80 N acts on an area of 4 m², what is the pressure?",
                questionHi = "यदि 4 m² क्षेत्रफल पर 80 N का बल लगे, तो दाब कितना होगा?",
                options = listOf("20 Pa", "320 Pa", "76 Pa", "84 Pa"),
                correctOptionIndex = 0,
                explanation = "Pressure = Force / Area = 80 N / 4 m² = 20 Pa.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Dividing force by area shows why sharp blades cut easily and wide tires prevent sinking in sand."
            ),
            McqQuestion(
                id = "q_fp_4",
                chapterId = "ch_sci_force",
                topicTag = "Liquid Pressure",
                questionEn = "How does liquid pressure change as depth increases?",
                questionHi = "गहराई बढ़ने पर द्रव का दाब कैसे बदलता है?",
                options = listOf("Decreases", "Stays zero", "Increases", "Becomes negative"),
                correctOptionIndex = 2,
                explanation = "Greater depth has a taller liquid column above, so liquid pressure increases with depth.",
                difficultyLevel = LearningLevel.LEVEL_4,
                whyConceptMatters = "Depth-based pressure explains why dam bases are thicker and why submarines must withstand immense deep-sea pressure."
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
                explanation = "By the first law of reflection, angle of incidence equals angle of reflection (∠i = ∠r).",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Angle equality governs plane mirrors, periscopes, and optical ray diagrams in higher physics."
            ),
            McqQuestion(
                id = "q_lt_2",
                chapterId = "ch_sci_light",
                topicTag = "Human Eye",
                questionEn = "Which part of the human eye acts as a screen where the image is formed?",
                questionHi = "मानव नेत्र के किस भाग पर वस्तु का प्रतिबिंब बनता है?",
                options = listOf("Cornea", "Iris", "Retina", "Pupil"),
                correctOptionIndex = 2,
                explanation = "Light focused by the cornea and eye lens forms an image on the light-sensitive retina.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Knowing eye anatomy helps understand vision defects (myopia/hypermetropia) and eye care."
            ),
            McqQuestion(
                id = "q_lt_3",
                chapterId = "ch_sci_light",
                topicTag = "Dispersion",
                questionEn = "Splitting of white light into seven colours is known as:",
                questionHi = "श्वेत प्रकाश का सात रंगों में विभक्त होना क्या कहलाता है?",
                options = listOf("Dispersion", "Conduction", "Evaporation", "Diffraction only"),
                correctOptionIndex = 0,
                explanation = "Dispersion separates white light into the VIBGYOR spectrum because different colours bend slightly differently in glass or water droplets.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Dispersion explains rainbows and introduces wave-optics properties studied in Class 10 and 12."
            )
        ),
        "ch_math_linear" to listOf(
            McqQuestion(
                id = "q_lin_1",
                chapterId = "ch_math_linear",
                topicTag = "Solving One-Variable Equations",
                questionEn = "Solve for x: 2x + 5 = 13",
                questionHi = "x का मान ज्ञात कीजिए: 2x + 5 = 13",
                options = listOf("x = 4", "x = 9", "x = 6", "x = 3"),
                correctOptionIndex = 0,
                explanation = "Subtract 5 from both sides to get 2x = 8, then divide both sides by 2 to obtain x = 4.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Balancing equations step-by-step is the foundation for all algebra, geometry, and physics word problems."
            ),
            McqQuestion(
                id = "q_lin_2",
                chapterId = "ch_math_linear",
                topicTag = "Rational Numbers Properties",
                questionEn = "Which rational number does NOT have a multiplicative reciprocal?",
                questionHi = "किस परिमेय संख्या का गुणनात्मक व्युत्क्रम (reciprocal) नहीं होता?",
                options = listOf("1", "-1", "0", "1/2"),
                correctOptionIndex = 2,
                explanation = "Division by zero is undefined, so 1/0 is not a rational number and 0 has no reciprocal.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Avoiding division by zero prevents domain errors in algebraic fractions and equations."
            ),
            McqQuestion(
                id = "q_lin_3",
                chapterId = "ch_math_linear",
                topicTag = "Solving One-Variable Equations",
                questionEn = "If 3(x - 2) = 2x + 4, find x.",
                questionHi = "यदि 3(x - 2) = 2x + 4 हो, तो x का मान क्या होगा?",
                options = listOf("6", "8", "10", "2"),
                correctOptionIndex = 2,
                explanation = "Expand 3x - 6 = 2x + 4. Subtract 2x from both sides -> x - 6 = 4 -> x = 10.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Careful bracket expansion before transposing terms avoids sign errors."
            )
        ),
        "ch_sst_constitution" to listOf(
            McqQuestion(
                id = "q_sst_1",
                chapterId = "ch_sst_constitution",
                topicTag = "Preamble & Core Values",
                questionEn = "Which document introduces the core ideals of Justice, Liberty, Equality, and Fraternity in India?",
                questionHi = "भारत में न्याय, स्वतंत्रता, समानता और बंधुत्व के मूल आदर्श किस भाग में प्रस्तुत हैं?",
                options = listOf("The Preamble", "Tax Schedule", "Weather Bulletin", "Railway Manual"),
                correctOptionIndex = 0,
                explanation = "The Preamble summarizes the guiding philosophy and core democratic values of the Constitution of India.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Understanding the Preamble clarifies how laws and citizen rights work together in a democracy."
            ),
            McqQuestion(
                id = "q_sst_2",
                chapterId = "ch_sst_constitution",
                topicTag = "Fundamental Rights & Duties",
                questionEn = "What does 'Secular' mean in the Indian Constitution?",
                questionHi = "भारतीय संविधान में 'पंथनिरपेक्ष / धर्मनिरपेक्ष (Secular)' शब्द का क्या अर्थ है?",
                options = listOf(
                    "Citizens have complete freedom to follow any religion or belief equally",
                    "Only one official religion is permitted",
                    "Elections are cancelled",
                    "Courts cannot protect citizen rights"
                ),
                correctOptionIndex = 0,
                explanation = "The State treats all religions with equal respect and citizens enjoy freedom of conscience and religion.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Civic literacy empowers students to understand constitutional protections and responsibilities."
            ),
            McqQuestion(
                id = "q_sst_3",
                chapterId = "ch_sst_constitution",
                topicTag = "Fundamental Rights & Duties",
                questionEn = "Under which mechanism can citizens approach courts if Fundamental Rights are violated?",
                questionHi = "मौलिक अधिकारों के उल्लंघन पर नागरिक किस अधिकार के तहत न्यायालय जा सकते हैं?",
                options = listOf(
                    "Right to Constitutional Remedies",
                    "Right to Traffic Rules",
                    "Private Trade Pact",
                    "Annual Budget Speech"
                ),
                correctOptionIndex = 0,
                explanation = "Right to Constitutional Remedies (Article 32) enables citizens to petition courts to enforce Fundamental Rights.",
                difficultyLevel = LearningLevel.LEVEL_4,
                whyConceptMatters = "Rights matter in practice only when there is an enforceable legal remedy."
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
                explanation = "When D = 0, x = -b / (2a), giving two real and equal roots.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "The sign of D lets you predict root nature immediately without solving the whole formula."
            ),
            McqQuestion(
                id = "q_qd_2",
                chapterId = "ch_math_quad",
                topicTag = "Trigonometric Identities",
                questionEn = "For any acute angle θ, sin²θ + cos²θ equals:",
                questionHi = "किसी भी न्यून कोण θ के लिए sin²θ + cos²θ का मान है:",
                options = listOf("0", "1", "2", "tan θ"),
                correctOptionIndex = 1,
                explanation = "sin²θ + cos²θ = 1 is the fundamental Pythagorean trigonometric identity.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "This identity simplifies complex trigonometric expressions in Class 10 boards and competitive exams."
            ),
            McqQuestion(
                id = "q_qd_3",
                chapterId = "ch_math_quad",
                topicTag = "Factorization",
                questionEn = "What are the roots of x² - 5x + 6 = 0?",
                questionHi = "x² - 5x + 6 = 0 के मूल क्या हैं?",
                options = listOf("1 and 6", "2 and 3", "-2 and -3", "5 and 1"),
                correctOptionIndex = 1,
                explanation = "(x - 2)(x - 3) = 0 gives x = 2 and x = 3.",
                difficultyLevel = LearningLevel.LEVEL_3,
                whyConceptMatters = "Splitting the middle term is the fastest method when integer roots exist."
            )
        ),
        "ch_eng_grammar" to listOf(
            McqQuestion(
                id = "q_eng_1",
                chapterId = "ch_eng_grammar",
                topicTag = "Unseen Passage Strategies",
                questionEn = "What is the best first step before answering unseen passage questions?",
                questionHi = "अपठित गद्यांश के प्रश्न हल करने से पहले सबसे अच्छा पहला कदम क्या है?",
                options = listOf(
                    "Read the questions once and skim the passage for the main idea",
                    "Guess answers before reading any line",
                    "Copy the entire passage word for word",
                    "Skip the opening and closing sentences"
                ),
                correctOptionIndex = 0,
                explanation = "Reading the questions first tells you what evidence to look for while scanning topic sentences.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Structured skimming saves exam time while improving reading accuracy."
            ),
            McqQuestion(
                id = "q_eng_2",
                chapterId = "ch_eng_grammar",
                topicTag = "Formal Letters & Notice Writing",
                questionEn = "Which greeting and tone belong in a formal school application or official letter?",
                questionHi = "औपचारिक पत्र में कौन-सा अभिवादन और भाषा उपयुक्त होती है?",
                options = listOf(
                    "Polite, concise language with 'Respected Sir/Madam'",
                    "Slang and emojis",
                    "No subject line or date",
                    "Incomplete fragments without reason"
                ),
                correctOptionIndex = 0,
                explanation = "Formal letters maintain polite, direct, respectful formatting including date, subject line, and clear request.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Clear formal writing earns full format marks in exams and is essential for real applications."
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
                explanation = "Understanding concepts with worked examples and reviewing mistakes leads to durable mastery.",
                difficultyLevel = LearningLevel.LEVEL_1,
                whyConceptMatters = "Active concept understanding + error review beats rote memorization in every subject."
            ),
            McqQuestion(
                id = "${chapterId}_sample_2",
                chapterId = chapterId,
                topicTag = "Level 1–4 Progression",
                questionEn = "Demo Practice Check: Which learning level focuses on beginner-friendly basics first?",
                questionHi = "डेमो अभ्यास: बुनियादी समझ किस स्तर से शुरू होती है?",
                options = listOf("Level 4", "Level 3", "Level 1", "None"),
                correctOptionIndex = 2,
                explanation = "Level 1 provides basic beginner-friendly explanations before progressing to Level 2–4.",
                difficultyLevel = LearningLevel.LEVEL_2,
                whyConceptMatters = "Building from Level 1 basics to Level 4 exam prep prevents conceptual gaps."
            )
        )
    }

    val chapterQaBank: Map<String, List<ChapterQaItem>> = mapOf(
        "ch_sci_nutrition_7" to listOf(
            ChapterQaItem(
                id = "qa_nut_1",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "Photosynthesis Basics",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "What is photosynthesis and why is it essential for life?",
                questionHi = "प्रकाश संश्लेषण क्या है और यह जीवन के लिए क्यों आवश्यक है?",
                answerEn = "Photosynthesis is the process by which green plants prepare glucose from carbon dioxide and water using sunlight and chlorophyll, releasing oxygen as a by-product.",
                answerHi = "प्रकाश संश्लेषण वह प्रक्रिया है जिसमें हरे पौधे सूर्य के प्रकाश और क्लोरोफिल की मदद से CO₂ तथा जल से भोजन (ग्लूकोज़) बनाते हैं और ऑक्सीजन छोड़ते हैं।",
                conceptExplanation = "Without photosynthesis, Earth would lack primary food production and atmospheric oxygen."
            ),
            ChapterQaItem(
                id = "qa_nut_2",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "Modes of Heat Transfer",
                qaType = ChapterQaType.SHORT_ANSWER,
                questionEn = "Give one clear difference between conduction and convection.",
                questionHi = "चालन (Conduction) और संवहन (Convection) में एक स्पष्ट अंतर लिखिए।",
                answerEn = "In conduction, heat passes from particle to particle without the particles moving from place to place (solids); in convection, warmer fluid actually rises and cooler fluid sinks to carry heat (liquids & gases).",
                answerHi = "चालन में कण अपने स्थान से हटे बिना ऊष्मा आगे बढ़ाते हैं (ठोस), जबकि संवहन में गर्म द्रव या गैस स्वयं ऊपर उठकर ऊष्मा का स्थानांतरण करते हैं।",
                conceptExplanation = "Solids have tightly packed particles so they conduct, whereas fluids flow to create convection loops."
            ),
            ChapterQaItem(
                id = "qa_nut_3",
                chapterId = "ch_sci_nutrition_7",
                topicTag = "Modes of Heat Transfer",
                qaType = ChapterQaType.CONCEPTUAL,
                questionEn = "Why are cooking utensils made of metal while their handles are made of wood or hard plastic?",
                questionHi = "खाना पकाने के बर्तन धातु के तथा उनके हैंडल लकड़ी या प्लास्टिक के क्यों बनाए जाते हैं?",
                answerEn = "Metals are good conductors of heat so they cook food quickly, whereas wood and bakelite plastic are insulators that keep the handle cool and safe to hold.",
                answerHi = "धातु ऊष्मा की सुचालक होती है जिससे भोजन जल्दी पकता है, जबकि लकड़ी/प्लास्टिक कुचालक होने से हैंडल ठंडा व सुरक्षित रहता है।",
                conceptExplanation = "Real engineering balances thermal conductivity (heating) with thermal insulation (safety)."
            )
        ),
        "ch_sci_weather_7" to listOf(
            ChapterQaItem(
                id = "qa_cyc_1",
                chapterId = "ch_sci_weather_7",
                topicTag = "Air Pressure & Wind",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "How does uneven heating between the equator and poles produce wind currents?",
                questionHi = "भूमध्य रेखा और ध्रुवों के बीच असमान तापन से पवन धाराएँ कैसे बनती हैं?",
                answerEn = "Equatorial regions receive stronger sunlight, so warm air rises and creates low pressure. Cooler, denser air from latitudes near 30° moves inward to replace it, creating steady wind belts.",
                answerHi = "भूमध्य रेखा पर अधिक गर्मी से हवा गर्म होकर ऊपर उठती है और निम्न दाब बनता है, जिसे भरने के लिए ठंडे क्षेत्रों की हवा तेजी से उस ओर बहती है।",
                conceptExplanation = "Earth's rotation then deflects these winds sideways, shaping global trade winds."
            ),
            ChapterQaItem(
                id = "qa_cyc_2",
                chapterId = "ch_sci_weather_7",
                topicTag = "How Cyclones Form",
                qaType = ChapterQaType.LONG_ANSWER,
                questionEn = "Explain the sequence of events that leads to the formation of a cyclone over warm oceans.",
                questionHi = "गर्म महासागर के ऊपर चक्रवात बनने की पूरी प्रक्रिया क्रम से समझाइए।",
                answerEn = "1. Warm ocean water heats moist air above it, making it rise.\n2. As water vapour condenses into clouds, it releases latent heat into surrounding air.\n3. This extra warmth forces air to rise even faster, dropping surface pressure.\n4. Surrounding air rushes toward the low-pressure center and spirals due to Earth's rotation, forming a rotating cyclone.",
                answerHi = "1. गर्म समुद्र के ऊपर नमी युक्त हवा गर्म होकर ऊपर उठती है।\n2. जलवाष्प के संघनित होकर बादल बनने पर गुप्त ऊष्मा निकलती है।\n3. इससे हवा और तेजी से ऊपर उठती है और केंद्र में गहरा निम्न दाब बनता है।\n4. चारों ओर की हवा पृथ्वी के घूर्णन के कारण घूमती हुई केंद्र की ओर बढ़ती है और चक्रवात बनता है।",
                conceptExplanation = "Energy comes from warm ocean moisture + condensation heat; once a cyclone hits dry land, its fuel cuts off and it weakens."
            ),
            ChapterQaItem(
                id = "qa_cyc_3",
                chapterId = "ch_sci_weather_7",
                topicTag = "Air Pressure & Wind",
                qaType = ChapterQaType.CONCEPTUAL,
                questionEn = "Why does a thin tin can crush inward if cold water is poured over it after boiling water inside?",
                questionHi = "अंदर भाप भरने के बाद बंद टिन के डिब्बे पर ठंडा पानी डालने पर वह अंदर की ओर क्यों पिचक जाता है?",
                answerEn = "Cold water condenses the hot steam inside back into a tiny drop of liquid water, sharply lowering internal pressure. Outside atmospheric pressure is then much higher and crushes the can.",
                answerHi = "ठंडा पानी अंदर की भाप को फिर से पानी में बदल देता है जिससे अंदर वायु दाब बहुत कम हो जाता है, और बाहर का अधिक वायुमंडलीय दाब डिब्बे को पिचका देता है।",
                conceptExplanation = "This classic experiment proves air exerts tremendous external pressure."
            )
        ),
        "ch_sci_force" to listOf(
            ChapterQaItem(
                id = "qa_fp_1",
                chapterId = "ch_sci_force",
                topicTag = "Force: Push and Pull",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "List four observable effects that a force can produce on an object.",
                questionHi = "बल किसी वस्तु पर कौन-से चार प्रमुख प्रभाव डाल सकता है?",
                answerEn = "A force can: (1) start motion from rest, (2) stop or slow a moving object, (3) change the direction of motion, and (4) change the shape or size of an object.",
                answerHi = "बल किसी वस्तु में: (1) गति शुरू कर सकता है, (2) गति रोक या धीमी कर सकता है, (3) गति की दिशा बदल सकता है, और (4) वस्तु का आकार बदल सकता है।",
                conceptExplanation = "Wait: force does NOT always produce motion (for instance, pushing a rigid wall), which is why 'tendency to change' matters too."
            ),
            ChapterQaItem(
                id = "qa_fp_2",
                chapterId = "ch_sci_force",
                topicTag = "Contact & Non-Contact Forces",
                qaType = ChapterQaType.SHORT_ANSWER,
                questionEn = "Differentiate between contact and non-contact forces with two examples each.",
                questionHi = "संपर्क बल और असंपर्क बल में दो-दो उदाहरण सहित अंतर लिखिए।",
                answerEn = "Contact forces require physical contact (e.g., muscular force, friction). Non-contact forces act across a gap without touching (e.g., gravitational force, magnetic force).",
                answerHi = "संपर्क बल के लिए भौतिक संपर्क आवश्यक है (पेशीय बल, घर्षण बल)। असंपर्क बल बिना स्पर्श किए दूरी से कार्य करते हैं (गुरुत्वाकर्षण, चुंबकीय बल)।",
                conceptExplanation = "Fields (magnetic, electric, gravitational) carry force across empty space without direct contact."
            ),
            ChapterQaItem(
                id = "qa_fp_3",
                chapterId = "ch_sci_force",
                topicTag = "Pressure Exerted by Liquids & Gases",
                qaType = ChapterQaType.LONG_ANSWER,
                questionEn = "Why are school bag straps made wide and dam walls made thicker at the bottom?",
                questionHi = "स्कूल बैग की पट्टियाँ चौड़ी तथा बांध की दीवारें नीचे से अधिक मोटी क्यों बनाई जाती हैं?",
                answerEn = "1. Wide bag straps increase contact area (A), so Pressure = Force / Area decreases on the shoulder.\n2. Water pressure increases with depth, so the deepest bottom layer of a dam faces the highest horizontal water pressure and needs thicker reinforcement.",
                answerHi = "1. चौड़ी पट्टियाँ क्षेत्रफल बढ़ाती हैं जिससे P = F/A के अनुसार कंधे पर दाब कम पड़ता है।\n2. पानी का दाब गहराई बढ़ने के साथ बढ़ता है, इसलिए बांध के निचले हिस्से को अधिक दबाव सहने के लिए मोटा बनाया जाता है।",
                conceptExplanation = "Both engineering choices directly apply pressure laws: P = F/A for solids and depth-dependent pressure for liquids."
            ),
            ChapterQaItem(
                id = "qa_fp_4",
                chapterId = "ch_sci_force",
                topicTag = "Atmospheric Pressure Examples",
                qaType = ChapterQaType.CONCEPTUAL,
                questionEn = "If atmospheric air presses down with huge pressure (~10⁵ Pa), why aren't we crushed?",
                questionHi = "यदि वायुमंडलीय हवा हम पर बहुत अधिक दाब डालती है, तो हमारा शरीर दबता क्यों नहीं?",
                answerEn = "Blood and fluids inside our body exert an equal outward pressure that balances the outside atmospheric pressure.",
                answerHi = "हमारे शरीर के भीतर रक्त और ऊतकों का आंतरिक दाब बाहर के वायुमंडलीय दाब को संतुलित कर लेता है।",
                conceptExplanation = "At high mountain altitudes external pressure drops slightly, which is why ears sometimes pop until internal pressure equalizes."
            )
        ),
        "ch_sci_light" to listOf(
            ChapterQaItem(
                id = "qa_lt_1",
                chapterId = "ch_sci_light",
                topicTag = "Laws of Reflection",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "State both Laws of Reflection of light.",
                questionHi = "प्रकाश के परावर्तन के दोनों नियम लिखिए।",
                answerEn = "Law 1: The angle of incidence is always equal to the angle of reflection (∠i = ∠r).\nLaw 2: The incident ray, the reflected ray, and the normal at the point of incidence all lie in the same plane.",
                answerHi = "नियम 1: आपतन कोण सदैव परावर्तन कोण के बराबर होता है (∠i = ∠r)।\nनियम 2: आपतित किरण, परावर्तित किरण और अभिलंब तीनों एक ही तल में स्थित होते हैं।",
                conceptExplanation = "Always measure both angles from the perpendicular 'normal' line—not from the mirror surface!"
            ),
            ChapterQaItem(
                id = "qa_lt_2",
                chapterId = "ch_sci_light",
                topicTag = "Regular & Diffused Reflection",
                qaType = ChapterQaType.CONCEPTUAL,
                questionEn = "Does diffused reflection violate the laws of reflection?",
                questionHi = "क्या विसरित (Diffused) परावर्तन में परावर्तन के नियम टूट जाते हैं?",
                answerEn = "No! Each microscopic ray still obeys ∠i = ∠r at its exact point of contact, but because the rough surface tilts in many directions, reflected rays scatter unevenly.",
                answerHi = "नहीं! खुरदरी सतह के प्रत्येक सूक्ष्म बिंदु पर ∠i = ∠r का पालन होता है, परंतु सतह असमान होने से किरणें अलग-अलग दिशाओं में फैल जाती हैं।",
                conceptExplanation = "Diffused reflection lets us read books comfortably from any angle without blinding glare."
            )
        ),
        "ch_math_linear" to listOf(
            ChapterQaItem(
                id = "qa_lin_1",
                chapterId = "ch_math_linear",
                topicTag = "Solving One-Variable Equations",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "Solve and verify: 5x - 7 = 3x + 9",
                questionHi = "हल करें और जाँच करें: 5x - 7 = 3x + 9",
                answerEn = "Step 1: Move 3x left and -7 right -> 5x - 3x = 9 + 7.\nStep 2: 2x = 16 -> x = 8.\nVerification: LHS = 5(8) - 7 = 33; RHS = 3(8) + 9 = 33.",
                answerHi = "चरण 1: 5x - 3x = 9 + 7 -> 2x = 16 -> x = 8।\nजाँच: LHS = 40 - 7 = 33; RHS = 24 + 9 = 33।",
                conceptExplanation = "Substituting x back into LHS and RHS takes 5 seconds and guarantees 100% accuracy."
            )
        ),
        "ch_sst_constitution" to listOf(
            ChapterQaItem(
                id = "qa_sst_1",
                chapterId = "ch_sst_constitution",
                topicTag = "Preamble & Core Values",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "What do 'Sovereign' and 'Republic' mean in the Preamble?",
                questionHi = "प्रस्तावना में 'संप्रभु (Sovereign)' और 'गणराज्य (Republic)' का क्या अर्थ है?",
                answerEn = "Sovereign means India takes independent internal and external decisions free from foreign control. Republic means the Head of State is elected, not a hereditary monarch.",
                answerHi = "'संप्रभु' का अर्थ है कि भारत अपने आंतरिक व बाहरी निर्णय लेने में पूर्ण स्वतंत्र है। 'गणराज्य' का अर्थ है कि राष्ट्र का प्रमुख निर्वाचित होता है, वंशानुगत नहीं।",
                conceptExplanation = "Every key word in the Preamble defines a structural pillar of Indian democracy."
            )
        ),
        "ch_math_quad" to listOf(
            ChapterQaItem(
                id = "qa_qd_1",
                chapterId = "ch_math_quad",
                topicTag = "Discriminant",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "Find the discriminant and root nature of 2x² - 4x + 3 = 0.",
                questionHi = "समीकरण 2x² - 4x + 3 = 0 का विविक्तकर और मूलों की प्रकृति ज्ञात कीजिए।",
                answerEn = "Here a = 2, b = -4, c = 3.\nD = b² - 4ac = (-4)² - 4(2)(3) = 16 - 24 = -8 < 0.\nSince D < 0, the equation has no real roots.",
                answerHi = "यहाँ a = 2, b = -4, c = 3।\nD = (-4)² - 4(2)(3) = 16 - 24 = -8 < 0।\nअतः कोई वास्तविक मूल नहीं है।",
                conceptExplanation = "Always enclose negative b values in parentheses when squaring: (-4)² = +16, not -16."
            ),
            ChapterQaItem(
                id = "qa_qd_2",
                chapterId = "ch_math_quad",
                topicTag = "Trigonometric Identities",
                qaType = ChapterQaType.SHORT_ANSWER,
                questionEn = "Why are trigonometric ratios independent of the size of a right triangle for a given acute angle θ?",
                questionHi = "किसी दिए गए कोण θ के लिए त्रिकोणमितीय अनुपात समकोण त्रिभुज के आकार पर निर्भर क्यों नहीं करते?",
                answerEn = "All right triangles sharing the same acute angle θ are similar (AA similarity), so ratios of corresponding sides remain identical.",
                answerHi = "समान कोण θ वाले सभी समकोण त्रिभुज समरूप (AA समरूपता) होते हैं, इसलिए संगत भुजाओं का अनुपात हमेशा समान रहता है।",
                conceptExplanation = "Similarity is the geometric reason sin θ, cos θ, and tan θ depend only on angle θ."
            )
        ),
        "ch_eng_grammar" to listOf(
            ChapterQaItem(
                id = "qa_eng_1",
                chapterId = "ch_eng_grammar",
                topicTag = "Formal Letters & Notice Writing",
                qaType = ChapterQaType.SHORT_ANSWER,
                questionEn = "What 5 mandatory parts should every formal school/official letter include?",
                questionHi = "प्रत्येक औपचारिक पत्र में कौन-से 5 अनिवार्य भाग होने चाहिए?",
                answerEn = "1. Sender's Address & Date, 2. Receiver's Designation & Address, 3. Crisp Subject Line, 4. Polite Salutation & Structured Body, 5. Courteous Sign-off & Name.",
                answerHi = "1. प्रेषक का पता व दिनांक, 2. प्राप्तकर्ता का पद व पता, 3. संक्षिप्त विषय, 4. विनम्र अभिवादन व मुख्य संदेश, 5. समापन व नाम।",
                conceptExplanation = "Clean layout immediately signals clarity and organization to readers and examiners."
            )
        )
    )

    fun qaForChapter(chapterId: String): List<ChapterQaItem> {
        return chapterQaBank[chapterId] ?: listOf(
            ChapterQaItem(
                id = "${chapterId}_qa_default_1",
                chapterId = chapterId,
                topicTag = "Core Chapter Review",
                qaType = ChapterQaType.IMPORTANT,
                questionEn = "How should you revise a newly added chapter for school & board clarity?",
                questionHi = "नए जुड़े अध्याय का अभ्यास बोर्ड व स्कूल परीक्षा के लिए कैसे करें?",
                answerEn = "Read Level 1 simple explanation first, write down 3 key definitions/rules, solve 2 examples without looking at the solution, and verify with MCQs.",
                answerHi = "पहले स्तर 1 की सरल व्याख्या पढ़ें, 3 मुख्य परिभाषाएँ लिखें, बिना देखे 2 उदाहरण हल करें और अंत में MCQ टेस्ट से जाँच करें।",
                conceptExplanation = "Gradual progression from simple understanding to timed recall prevents exam anxiety."
            )
        )
    }

    val shortPracticeBank: Map<String, List<ShortPracticeQuestion>> = mapOf(
        "ch_sci_force" to listOf(
            ShortPracticeQuestion(
                id = "sp_fp_1",
                chapterId = "ch_sci_force",
                topicTag = "Pressure Formula",
                difficultyLevel = LearningLevel.LEVEL_2,
                questionEn = "A brick weighs 40 N and rests on a face of area 0.2 m². Calculate the pressure exerted.",
                questionHi = "40 N भार की एक ईंट 0.2 m² क्षेत्रफल पर रखी है। लगाया गया दाब ज्ञात कीजिए।",
                keyAnswerSummary = "200 Pa (N/m²)",
                whyCorrect = "Using P = F / A: P = 40 N / 0.2 m² = 400 / 2 = 200 Pa.",
                whyConceptMatters = "Practicing decimal area division builds numerical confidence in Force & Pressure.",
                levelSimpleNote = "Dividing by 0.2 is the same as multiplying by 5: 40 × 5 = 200 Pa!"
            ),
            ShortPracticeQuestion(
                id = "sp_fp_2",
                chapterId = "ch_sci_force",
                topicTag = "Contact & Non-Contact Forces",
                difficultyLevel = LearningLevel.LEVEL_1,
                questionEn = "Name the force that slows down a rolling ball on the ground and classify it (contact or non-contact).",
                questionHi = "जमीन पर लुढ़कती गेंद को धीमा करने वाले बल का नाम व प्रकार बताइए।",
                keyAnswerSummary = "Friction (Contact force)",
                whyCorrect = "Friction arises only when two surfaces rub or touch each other, so it is a contact force opposing relative motion.",
                whyConceptMatters = "Recognizing opposing forces helps predict why objects speed up, slow down, or stop.",
                levelSimpleNote = "Remember: Friction happens where surfaces touch!"
            )
        ),
        "ch_math_quad" to listOf(
            ShortPracticeQuestion(
                id = "sp_qd_1",
                chapterId = "ch_math_quad",
                topicTag = "Discriminant",
                difficultyLevel = LearningLevel.LEVEL_3,
                questionEn = "For x² - 6x + 9 = 0, compute discriminant D and state the roots.",
                questionHi = "x² - 6x + 9 = 0 के लिए विविक्तकर D और मूल बताइए।",
                keyAnswerSummary = "D = 0; equal real roots x = 3, 3",
                whyCorrect = "a = 1, b = -6, c = 9 -> D = (-6)² - 4(1)(9) = 36 - 36 = 0 -> (x - 3)² = 0 -> x = 3, 3.",
                whyConceptMatters = "Recognizing D = 0 spots perfect-square trinomials in seconds.",
                levelSimpleNote = "Whenever D equals 0, the quadratic collapses into one repeated root!"
            )
        )
    )

    fun shortPracticeForChapter(chapterId: String): List<ShortPracticeQuestion> {
        return shortPracticeBank[chapterId] ?: listOf(
            ShortPracticeQuestion(
                id = "${chapterId}_sp_default",
                chapterId = chapterId,
                topicTag = "Concept Application",
                difficultyLevel = LearningLevel.LEVEL_1,
                questionEn = "In 2 lines, state the main rule or takeaway from this chapter and one real-life example.",
                questionHi = "इस अध्याय का मुख्य नियम और एक दैनिक जीवन का उदाहरण 2 पंक्तियों में लिखिए।",
                keyAnswerSummary = "State the core principle clearly + link 1 everyday example.",
                whyCorrect = "Explaining a rule in your own words proves genuine comprehension rather than rote memorization.",
                whyConceptMatters = "Self-explanation improves recall during both descriptive school answers and tricky MCQs.",
                levelSimpleNote = "Keep it short, accurate, and connect it to something you can picture."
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
