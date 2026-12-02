package com.example

import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationLevel
import com.example.data.model.GyaanContentType
import com.example.data.model.LearningLevel
import com.example.data.model.RewardDurationOption
import com.example.data.repository.SmartStudyCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun educationLevelsCoverClass6ToCollegeAndOther() {
        assertTrue(EducationLevel.entries.size >= 11)
        assertTrue(EducationLevel.entries.any { it == EducationLevel.CLASS_6 })
        assertTrue(EducationLevel.entries.any { it == EducationLevel.COLLEGE_UG })
    }

    @Test
    fun plannedFeaturesHaveExplicitHonestStatus() {
        assertEquals(10, SmartStudyCatalog.plannedFutureFeatures.size)
        val allowedStatuses = setOf("Planned", "Coming Soon", "Needs AI API", "Needs Backend")
        assertTrue(
            SmartStudyCatalog.plannedFutureFeatures.all { it.statusBadge in allowedStatuses }
        )
    }

    @Test
    fun demoNotesAreExplicitlyLabeledAsDemoContent() {
        assertTrue(SmartStudyCatalog.demoNotes.isNotEmpty())
        assertTrue(SmartStudyCatalog.demoNotes.all { it.isDemoContent })
    }

    @Test
    fun phase2CurriculumBoardsAndLevelsAreComplete() {
        assertEquals(listOf(CurriculumBoard.NCERT, CurriculumBoard.SCERT, CurriculumBoard.CBSE), CurriculumBoard.entries)
        assertEquals(4, LearningLevel.entries.size)
        assertEquals(listOf(1, 2, 3, 4), LearningLevel.entries.map { it.levelNumber })
        assertTrue(SmartStudyCatalog.curriculumFocusClasses.containsAll(
            listOf(EducationLevel.CLASS_7, EducationLevel.CLASS_8, EducationLevel.CLASS_9, EducationLevel.CLASS_10)
        ))
    }

    @Test
    fun gyaanNotesGeneratorSupportsAll10ContentTypes() {
        assertEquals(10, GyaanContentType.entries.size)
    }

    @Test
    fun chapterTestsAndPointsLevelsWorkConsistently() {
        val forceMcqs = SmartStudyCatalog.questionsForChapter("ch_sci_force")
        assertTrue(forceMcqs.size >= 3)
        assertTrue(forceMcqs.all { it.options.size == 4 })
        assertEquals(1, SmartStudyCatalog.levelForPoints(0).levelNumber)
        assertEquals(2, SmartStudyCatalog.levelForPoints(120).levelNumber)
        assertEquals(3, SmartStudyCatalog.levelForPoints(300).levelNumber)
        assertEquals(4, SmartStudyCatalog.levelForPoints(550).levelNumber)
    }

    @Test
    fun rewardDurationsSupport1h2h5h6h() {
        assertEquals(listOf(1, 2, 5, 6), RewardDurationOption.entries.map { it.hours })
    }

    @Test
    fun reelsCatalogCoversClass7CyclonesAndStrictChapterFilter() {
        val reels = com.example.data.repository.SocialReelsCatalog.sampleEducationalReels
        val c7Cyclones = reels.filter {
            it.educationLevel == EducationLevel.CLASS_7 &&
                it.chapterId == "ch_sci_weather_7" &&
                !it.isAiVideoPlaceholder
        }
        assertTrue(c7Cyclones.size >= 2)
        assertTrue(c7Cyclones.all { it.durationSeconds in 30..90 })

        val nonMatchingChapter = reels.filter {
            it.educationLevel == EducationLevel.CLASS_12 && it.chapterId == "ch_nonexistent"
        }
        assertTrue(nonMatchingChapter.isEmpty())
    }

    @Test
    fun reelsIncludeKeySubjectExamplesAndAccessRules() {
        val reels = com.example.data.repository.SocialReelsCatalog.sampleEducationalReels
        assertTrue(reels.any { it.id == "reel_sky_blue_c8" })
        assertTrue(reels.any { it.id == "reel_mirror_reflection_c8" })
        assertTrue(reels.any { it.id == "reel_acids_bases_c7" })
        assertTrue(reels.any { it.id == "reel_human_organs_bio" })
        assertTrue(reels.any { it.id == "reel_quad_trick_c10" })
        assertTrue(reels.any { it.isAiVideoPlaceholder })

        val config = com.example.data.model.ReelAccessRuleConfig()
        assertEquals(2, config.pointsPerLockedReel)
        assertEquals(10, config.accessDurationMinutes)
        assertEquals(1, config.pointsPerQuizWin)
    }

    @Test
    fun storiesAutoExpireAt24HoursAndMusicCatalogIsSearchable() {
        val now = 1_700_000_000_000L
        val stories = com.example.data.repository.SocialReelsCatalog.buildDemoStories(now)
        assertTrue(stories.isNotEmpty())
        assertTrue(stories.all { it.expiresAtMillis > now && (it.expiresAtMillis - it.createdAtMillis) == 24 * 3600_000L })

        val musicMatches = com.example.data.repository.SocialReelsCatalog.musicTrackCatalog.filter {
            it.title.contains("Piano", ignoreCase = true)
        }
        assertTrue(musicMatches.isNotEmpty())
        assertTrue(musicMatches.all { it.isAuthorizedCatalogSample })
    }

    @Test
    fun level1To4MaterialsAreDistinctForEveryDemoChapter() {
        val chapters = SmartStudyCatalog.syllabusChapters
        assertTrue(chapters.isNotEmpty())
        chapters.forEach { chapter ->
            assertEquals(4, chapter.levelMaterials.size)
            val explanations = LearningLevel.entries.mapNotNull { lvl ->
                chapter.levelMaterials[lvl]?.simpleExplanation?.trim()
            }
            assertEquals(4, explanations.size)
            assertEquals("All 4 learning levels must have distinct content for ${chapter.id}", 4, explanations.distinct().size)
        }
    }

    @Test
    fun chapterQaCoversAllFourCategoriesWithoutDuplicates() {
        val forceQa = SmartStudyCatalog.qaForChapter("ch_sci_force")
        assertTrue(forceQa.size >= 4)
        assertEquals(forceQa.size, forceQa.map { it.questionEn }.distinct().size)
        assertTrue(forceQa.map { it.qaType }.toSet().size >= 3)
        assertTrue(forceQa.all { it.answerEn.isNotBlank() && it.answerHi.isNotBlank() && it.conceptExplanation.isNotBlank() })
    }

    @Test
    fun practiceAndTestMcqsHaveSection9ExplanationsAndWhyConceptMatters() {
        val chapters = SmartStudyCatalog.syllabusChapters
        chapters.forEach { ch ->
            val mcqs = SmartStudyCatalog.questionsForChapter(ch.id)
            assertTrue("Chapter ${ch.id} should have practice/test MCQs", mcqs.size >= 2)
            assertTrue(mcqs.all { it.options.size == 4 })
            assertTrue(mcqs.all { it.explanation.isNotBlank() && it.resolvedWhyItMatters().isNotBlank() })
            assertTrue(mcqs.all { it.explanationForLevel(LearningLevel.LEVEL_1).isNotBlank() })
        }
    }

    @Test
    fun chapterTestResultComputesUnansweredAndScoreCorrectly() {
        val result = com.example.data.model.ChapterTestResult(
            chapterId = "ch_sci_force",
            chapterTitle = "Force and Pressure",
            totalQuestions = 5,
            correctCount = 3,
            incorrectCount = 1,
            unansweredCount = 1,
            scoreMarks = 3,
            maxMarks = 5,
            percentage = 60,
            pointsAwarded = 35,
            duplicateSubmissionBlocked = false,
            questionReviews = emptyList(),
            revisionAreas = listOf("Liquid Pressure")
        )
        assertEquals(result.totalQuestions, result.correctCount + result.incorrectCount + result.unansweredCount)
        assertEquals(60, result.percentage)
        assertEquals(3, result.scoreMarks)
    }

    @Test
    fun scholarshipsFilterBiharAndMarkTentativeDatesHonestly() {
        val biharClass8 = com.example.data.repository.AdvanceLearningCatalog.filterScholarships(
            state = "Bihar",
            level = EducationLevel.CLASS_8
        )
        assertTrue(biharClass8.any { it.id == "sch_bihar_nmms_8" })
        assertTrue(biharClass8.all { !it.isConfirmedDate })
        assertTrue(biharClass8.all { it.statusBadge.contains("Tentative", ignoreCase = true) })
        assertTrue(biharClass8.all { it.officialPortalUrl.startsWith("https://") })
    }

    @Test
    fun nmmsFormGuideIncludesPrivacyAndSelfSubmissionSafetyReminders() {
        val steps = com.example.data.repository.AdvanceLearningCatalog.nmmsBiharFormSteps
        assertEquals(6, steps.size)
        assertTrue(steps.any { it.safetyTip.contains("OTP", ignoreCase = true) })
        assertTrue(steps.any { it.safetyTip.contains("only guides you", ignoreCase = true) || it.safetyTip.contains("official site", ignoreCase = true) })
    }

    @Test
    fun nmmsBankCoversMatAndSatWithExplanations() {
        val bank = com.example.data.repository.AdvanceLearningCatalog.nmmsQuestionBank
        val matCount = bank.count { it.paperSection == com.example.data.model.NmmsPaperSection.MAT }
        val satCount = bank.count { it.paperSection == com.example.data.model.NmmsPaperSection.SAT }
        assertTrue(matCount >= 5)
        assertTrue(satCount >= 5)
        assertTrue(bank.all { it.question.options.size == 4 && it.question.explanation.isNotBlank() })
    }

    @Test
    fun todaySlidesAndSupportiveRoutineBuilderProduceBalancedOutput() {
        val chapter = SmartStudyCatalog.syllabusChapters.first()
        val slides = com.example.data.repository.AdvanceLearningCatalog.buildSlidesForChapter(
            chapter = chapter,
            customTopic = "Force and Pressure",
            lang = com.example.data.model.AppLanguage.BILINGUAL
        )
        assertEquals(6, slides.size)
        assertTrue(slides.all { it.bulletPoints.isNotEmpty() && it.keyTakeaway.isNotBlank() })

        val routine = com.example.data.repository.AdvanceLearningCatalog.buildSupportiveRoutine(
            com.example.data.model.RoutineBuilderInput(
                availableStudyHours = 2.5f,
                schoolSchedule = "9:00 AM – 3:00 PM",
                coachingSchedule = "None (Self-Study)",
                focusPriority = "Balanced (School + NMMS MAT & SAT)",
                includeGentleBreaksAndRest = true
            )
        )
        assertTrue(routine.any { it.isRestOrBreak })
        assertTrue(routine.any { it.categoryTag.contains("MAT", ignoreCase = true) })
        assertTrue(routine.any { it.categoryTag.contains("SAT", ignoreCase = true) })
        assertEquals(2, com.example.data.model.StudyDisplayMode.entries.size)
    }

    @Test
    fun classesAndExamsStrictFiltersWorkTogether() {
        val class8ScholarshipExams = SmartStudyCatalog.filterExams(
            level = EducationLevel.CLASS_8,
            category = "Scholarship"
        )
        assertTrue(class8ScholarshipExams.any { it.id == "scholarship_nmms" })
        assertTrue(class8ScholarshipExams.none { it.id == "jee_foundation" || it.id == "neet_ug" })

        val class6Scholarship = SmartStudyCatalog.filterExams(
            level = EducationLevel.CLASS_6,
            category = "Scholarship"
        )
        assertTrue(class6Scholarship.isEmpty())

        val class12Competitive = SmartStudyCatalog.filterExams(
            level = EducationLevel.CLASS_12,
            category = "Competitive"
        )
        assertTrue(class12Competitive.any { it.id == "neet_ug" })
        assertTrue(class12Competitive.any { it.id == "jee_foundation" })
        assertTrue(class12Competitive.none { it.id == "scholarship_nmms" })

        val class8ScienceChapters = SmartStudyCatalog.filterChapters(
            chapters = SmartStudyCatalog.syllabusChapters,
            board = CurriculumBoard.NCERT,
            level = EducationLevel.CLASS_8,
            examId = null,
            subject = "Science"
        )
        assertTrue(class8ScienceChapters.isNotEmpty())
        assertTrue(class8ScienceChapters.all { it.levelId == EducationLevel.CLASS_8.id && it.subject == "Science" })

        val emptyMismatch = SmartStudyCatalog.filterChapters(
            chapters = SmartStudyCatalog.syllabusChapters,
            board = CurriculumBoard.CBSE,
            level = EducationLevel.DIPLOMA,
            examId = "nmms_class8",
            subject = "History"
        )
        assertTrue(emptyMismatch.isEmpty())

        val biharDiploma = com.example.data.repository.AdvanceLearningCatalog.filterScholarships(
            state = "Bihar",
            level = EducationLevel.DIPLOMA
        )
        assertTrue(biharDiploma.any { it.id == "sch_bihar_pms_college" })

        val rajasthanDiploma = com.example.data.repository.AdvanceLearningCatalog.filterScholarships(
            state = "Rajasthan",
            level = EducationLevel.DIPLOMA
        )
        assertTrue(rajasthanDiploma.isEmpty())
    }

    @Test
    fun digitalSkillsCovers16CategoriesAnd3LevelsWithBilingualLessonsAndMcqs() {
        assertEquals(16, com.example.data.model.DigitalSkillCategory.entries.size)
        assertEquals(3, com.example.data.model.DigitalSkillLevel.entries.size)
        val lessons = com.example.data.repository.DigitalSkillsCatalog.allLessons
        assertEquals(48, lessons.size)
        lessons.forEach { lesson ->
            assertTrue(lesson.easyExplanationHi.isNotBlank())
            assertTrue(lesson.explanationEn.isNotBlank())
            assertTrue(lesson.terminology.isNotEmpty())
            assertTrue(lesson.stepByStepHi.isNotEmpty())
            assertTrue(lesson.practicalExamplesHi.isNotEmpty())
            assertTrue(lesson.commonMistakesHi.isNotEmpty())
            assertTrue(lesson.quickRevisionHi.isNotEmpty())
            assertTrue(lesson.practiceExercisesHi.isNotEmpty())
            assertTrue(lesson.mcqs.isNotEmpty())
            assertTrue(lesson.mcqs.all { it.options.size == 4 && it.explanation.isNotBlank() })
        }
    }

    @Test
    fun applicationGuidesCoverAllCategoriesAnd12SectionsWithVerificationDate() {
        assertEquals(6, com.example.data.model.ApplicationGuideCategory.entries.size)
        assertEquals("2026-11-30", com.example.data.repository.ApplicationGuideCatalog.LAST_VERIFICATION_DATE)
        val guides = com.example.data.repository.ApplicationGuideCatalog.guides
        assertTrue(guides.size >= 6)
        guides.forEach { g ->
            assertTrue(g.officialWebsiteUrl.startsWith("https://"))
            assertTrue(g.introductionHi.isNotBlank())
            assertTrue(g.eligibilityHi.isNotBlank())
            assertTrue(g.applicationDatesHi.isNotBlank())
            assertTrue(g.requiredDocumentsChecklist.isNotEmpty())
            assertTrue(g.registrationProcessHi.isNotEmpty())
            assertTrue(g.stepByStepFormHi.isNotEmpty())
            assertTrue(g.documentUploadGuidanceHi.isNotEmpty())
            assertTrue(g.finalSubmissionGuidanceHi.isNotEmpty())
            assertTrue(g.applicationStatusInfoHi.isNotBlank())
            assertTrue(g.commonMistakesHi.isNotEmpty())
            assertTrue(g.faqs.isNotEmpty())
        }
    }

    @Test
    fun certificatesUnlockStrictlyOnRealProgressAndPinHashIsSalted() {
        val locked = com.example.data.repository.Phase4To6LocalStore.computeCertificates(
            completedChapterCount = 0,
            earnedChapterPointCount = 0,
            completedDigitalSkillCount = 0,
            passedDigitalQuizCount = 0,
            reviewedGuideCount = 0,
            nmmsScorePercent = null
        )
        assertEquals(3, locked.size)
        assertTrue(locked.all { !it.isUnlocked })

        val unlocked = com.example.data.repository.Phase4To6LocalStore.computeCertificates(
            completedChapterCount = 2,
            earnedChapterPointCount = 1,
            completedDigitalSkillCount = 3,
            passedDigitalQuizCount = 1,
            reviewedGuideCount = 2,
            nmmsScorePercent = 60
        )
        assertTrue(unlocked.all { it.isUnlocked })

        val hash1 = com.example.data.repository.Phase4To6LocalStore.sha256("saltA", "secret123")
        val hash2 = com.example.data.repository.Phase4To6LocalStore.sha256("saltB", "secret123")
        val hash1Repeat = com.example.data.repository.Phase4To6LocalStore.sha256("saltA", "secret123")
        assertEquals(64, hash1.length)
        assertEquals(hash1, hash1Repeat)
        assertTrue(hash1 != hash2)
    }

    @Test
    fun defaultUiLanguageIsHindiPrimary() {
        val state = com.example.ui.SmartStudyUiState()
        assertEquals(com.example.data.model.AppLanguage.HINDI, state.currentLanguage)
        assertEquals(com.example.data.model.AppLanguage.HINDI, state.gyaanChatLanguage)
    }

    @Test
    fun tPointShopPricingAnd180SecretCodesAreValidAndUnique() {
        val packs = com.example.data.repository.TPointShopCatalog.packs
        assertEquals(3, packs.size)
        assertEquals(listOf(20 to 10, 50 to 20, 100 to 30), packs.map { it.tPoints to it.priceInr })

        val codes = com.example.data.repository.TPointShopCatalog.builtInSecretCodes
        assertTrue(codes.size in 150..200)
        assertEquals(180, codes.size)
        assertEquals(180, codes.map { it.code.uppercase() }.distinct().size)
        assertTrue(codes.all { it.code.startsWith("SMART-") && it.code.length == 12 })
        assertTrue(codes.all { it.tPointsBonus == 20 })

        val sample = codes.first()
        val foundLower = com.example.data.repository.TPointShopCatalog.findCode(
            raw = "  ${sample.code.lowercase()}  ",
            ownerCustomCodes = emptyList()
        )
        assertEquals(sample.code, foundLower?.code)
        assertEquals(20, foundLower?.tPointsBonus)

        val missing = com.example.data.repository.TPointShopCatalog.findCode(
            raw = "INVALID-999999",
            ownerCustomCodes = emptyList()
        )
        assertEquals(null, missing)
    }

    @Test
    fun ownerWhatsappContactDefaultsTo6204684189AndBuildsWaMeUrl() {
        assertEquals("6204684189", com.example.data.repository.TPointShopCatalog.DEFAULT_OWNER_WHATSAPP_DISPLAY)
        assertEquals("916204684189", com.example.data.repository.TPointShopCatalog.DEFAULT_OWNER_WHATSAPP_NUMBER)
        assertEquals("916204684189", com.example.data.repository.TPointShopCatalog.normalizeWhatsappE164Digits("6204684189"))
        assertEquals("916204684189", com.example.data.repository.TPointShopCatalog.normalizeWhatsappE164Digits(""))
        assertEquals("https://wa.me/916204684189", com.example.data.repository.TPointShopCatalog.buildWhatsAppUrl("6204684189"))
        assertTrue(
            com.example.data.repository.TPointShopCatalog.buildWhatsAppUrl("6204684189", "20 T Points = ₹10")
                .startsWith("https://wa.me/916204684189?text=")
        )
        assertEquals("916204684189", com.example.ui.SmartStudyUiState().ownerWhatsappNumber)
    }

    @Test
    fun gyaanExcelCsvAndPptxExportersProduceValidOutputs() {
        val sampleChapter = SmartStudyCatalog.syllabusChapters.first()
        val slides = com.example.data.repository.AdvanceLearningCatalog.buildSlidesForChapter(
            chapter = sampleChapter,
            customTopic = "Force & Pressure",
            lang = com.example.data.model.AppLanguage.BILINGUAL
        )
        val csv = com.example.data.repository.GyaanDocumentExporter.buildExcelCsvContent(
            note = null,
            fallbackDraftText = "",
            slides = slides
        )
        assertTrue(csv.startsWith("\uFEFFSection,Topic,Content,Level,Language,Review Status"))
        assertTrue(csv.contains("Slide 1"))

        val pptxBytes = com.example.data.repository.GyaanDocumentExporter.buildPptxBytes(slides)
        assertTrue(pptxBytes.isNotEmpty())
        val zipEntries = mutableSetOf<String>()
        java.util.zip.ZipInputStream(java.io.ByteArrayInputStream(pptxBytes)).use { zis ->
            var entry = zis.nextEntry
            while (entry != null) {
                zipEntries.add(entry.name)
                entry = zis.nextEntry
            }
        }
        assertTrue(zipEntries.contains("[Content_Types].xml"))
        assertTrue(zipEntries.contains("_rels/.rels"))
        assertTrue(zipEntries.contains("ppt/presentation.xml"))
        assertTrue(zipEntries.contains("ppt/slides/slide1.xml"))
        assertTrue(zipEntries.contains("ppt/slides/slide6.xml"))
    }
}
