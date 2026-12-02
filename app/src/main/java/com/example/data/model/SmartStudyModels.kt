package com.example.data.model

enum class AppLanguage(val label: String, val shortLabel: String) {
    HINDI("हिंदी (Hindi)", "हिंदी"),
    ENGLISH("English", "English"),
    BILINGUAL("Bilingual (हिंदी + EN)", "हिंदी / EN")
}

enum class EducationGroup(val labelEn: String, val labelHi: String) {
    MIDDLE_SCHOOL("School Classes (Class 6–8)", "स्कूल कक्षाएं (कक्षा 6–8)"),
    SECONDARY("Secondary School (Class 9–10)", "माध्यमिक (कक्षा 9–10)"),
    SENIOR_SECONDARY("Higher Secondary (Class 11–12)", "उच्च माध्यमिक (कक्षा 11–12)"),
    HIGHER_COLLEGE("College & Higher Education", "कॉलेज एवं उच्च शिक्षा"),
    OTHER_LEVELS("Other / Skill & Foundation", "अन्य एवं कौशल स्तर")
}

enum class EducationLevel(
    val id: String,
    val labelEn: String,
    val labelHi: String,
    val group: EducationGroup
) {
    CLASS_6("class_6", "Class 6", "कक्षा 6", EducationGroup.MIDDLE_SCHOOL),
    CLASS_7("class_7", "Class 7", "कक्षा 7", EducationGroup.MIDDLE_SCHOOL),
    CLASS_8("class_8", "Class 8", "कक्षा 8", EducationGroup.MIDDLE_SCHOOL),
    CLASS_9("class_9", "Class 9", "कक्षा 9", EducationGroup.SECONDARY),
    CLASS_10("class_10", "Class 10 (Board)", "कक्षा 10 (बोर्ड)", EducationGroup.SECONDARY),
    CLASS_11("class_11", "Class 11", "कक्षा 11", EducationGroup.SENIOR_SECONDARY),
    CLASS_12("class_12", "Class 12 (Board)", "कक्षा 12 (बोर्ड)", EducationGroup.SENIOR_SECONDARY),
    DIPLOMA("diploma", "Polytechnic / Diploma", "पॉलिटेक्निक / डिप्लोमा", EducationGroup.HIGHER_COLLEGE),
    COLLEGE_UG("college_ug", "College / Undergraduate", "स्नातक (College UG)", EducationGroup.HIGHER_COLLEGE),
    POSTGRADUATE("postgraduate", "Postgraduate / Research", "स्नातकोत्तर (PG)", EducationGroup.HIGHER_COLLEGE),
    FOUNDATION_OTHER("other_foundation", "Open / Foundation / Skill Course", "ओपन / कौशल पाठ्यक्रम", EducationGroup.OTHER_LEVELS)
}

enum class CurriculumBoard(val label: String, val description: String) {
    NCERT("NCERT", "National Council of Educational Research and Training"),
    SCERT("SCERT", "State Council of Educational Research and Training"),
    CBSE("CBSE", "Central Board of Secondary Education")
}

enum class LearningLevel(
    val levelNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val subtitle: String
) {
    LEVEL_1(1, "Level 1 • Basic", "स्तर 1 • बुनियादी", "Beginner-friendly simple explanations"),
    LEVEL_2(2, "Level 2 • School", "स्तर 2 • स्कूली स्तर", "School-level explanations & examples"),
    LEVEL_3(3, "Level 3 • Detailed", "स्तर 3 • विस्तृत", "Detailed concepts & deeper clarity"),
    LEVEL_4(4, "Level 4 • Exam Prep", "स्तर 4 • परीक्षा स्तर", "Advanced concepts & exam preparation")
}

enum class ContentOrigin(val badgeText: String) {
    DEMO_SAMPLE("Demo Sample"),
    UPLOADED_ORIGINAL("Uploaded Content"),
    AI_PLANNED("AI Planned")
}

enum class GyaanContentType(val labelEn: String, val labelHi: String) {
    CHAPTER_NOTES("Chapter Notes", "अध्याय नोट्स"),
    DETAILED_NOTES("Detailed Notes", "विस्तृत नोट्स"),
    SHORT_REVISION("Short Revision Notes", "संक्षिप्त रिविजन नोट्स"),
    IMPORTANT_QA("Important Q&A", "महत्वपूर्ण प्रश्नोत्तर"),
    MCQS("MCQs (4 Options)", "बहुविकल्पीय प्रश्न (MCQ)"),
    PRACTICE_PAPER("Practice Paper", "अभ्यास पत्र"),
    SAMPLE_PAPER("Sample Paper", "मॉडल पेपर"),
    CHAPTER_QUESTION_PAPER("Chapter Question Paper", "अध्याय प्रश्न पत्र"),
    SHORT_LONG_ANSWERS("Short & Long Answers", "लघु एवं दीर्घ उत्तर"),
    REVISION_WORKSHEET("Revision Worksheet", "रिविजन वर्कशीट")
}

enum class DeviceType(val label: String) {
    SMARTPHONE("Smartphone"),
    TABLET("Tablet"),
    LAPTOP_DESKTOP("Laptop / Desktop"),
    SHARED_FAMILY("Shared Family Device")
}

enum class TaskGoalType(val labelEn: String, val labelHi: String) {
    DAILY("Daily Goal", "दैनिक लक्ष्य"),
    WEEKLY("Weekly Goal", "साप्ताहिक लक्ष्य")
}

enum class ProfileVisibility(val label: String, val description: String) {
    PUBLIC_STUDENTS("Verified Students", "Visible to approved Smart Study learners (no contact info)"),
    FOLLOWERS_ONLY("Allowed Connections", "Only accounts you allow to follow or view"),
    PRIVATE_ONLY("Only Me", "Private — hidden from other learners")
}

enum class AvatarPreset(val id: String, val label: String) {
    OWL_SCHOLAR("owl_scholar", "Scholar Badge"),
    ATOM_EXPLORER("atom_explorer", "Science Star"),
    MATH_COMPASS("math_compass", "Math Explorer"),
    BOOK_LIGHT("book_light", "Light & Book")
}

enum class StoryStylePreset(val label: String, val bgHex: Long, val textHex: Long) {
    ROYAL_BLUE("Royal Blue", 0xFF0A1F68, 0xFFFFFFFF),
    PURPLE_GLOW("Purple Glow", 0xFF5B21B6, 0xFFFFFFFF),
    WARM_GOLD("Warm Yellow", 0xFFFACC15, 0xFF0F172A),
    SKY_FRESH("Sky Fresh", 0xFFE0F2FE, 0xFF0A1F68),
    CLEAN_WHITE("Clean White", 0xFFFFFFFF, 0xFF0F172A)
}

enum class ModerationStatus(val badgeText: String) {
    APPROVED("Approved"),
    PENDING_REVIEW("Pending Review"),
    REMOVED("Removed")
}

enum class ReelCategory(val label: String) {
    SCIENCE_EXPLANATION("Science Explanation"),
    MATH_TRICK("Math Trick & Concept"),
    EDU_FACT("Educational Fact"),
    CHAPTER_QUESTION("Chapter Question"),
    CONCEPT_DEMO("Concept Demo"),
    QUICK_REVISION("Quick Revision"),
    EXAM_PREP("Exam Preparation"),
    AI_VIDEO_PLANNED("AI Video (Planned)")
}

data class StudentProfile(
    val id: Long = 0L,
    val fullName: String,
    val age: Int,
    val contact: String,
    val educationLevel: EducationLevel,
    val state: String,
    val district: String,
    val preferredLanguage: AppLanguage,
    val subjects: Set<String>,
    val examInterests: Set<String>,
    val availableDevice: DeviceType,
    val guardianConsentConfirmed: Boolean,
    val isDemoMode: Boolean = false,
    val username: String = "",
    val displayName: String = fullName,
    val profilePhotoUri: String? = null,
    val avatarPresetId: String = AvatarPreset.BOOK_LIGHT.id,
    val bio: String = "",
    val showClassAndInterests: Boolean = true,
    val profileVisibility: ProfileVisibility = ProfileVisibility.PUBLIC_STUDENTS,
    val storyVisibility: ProfileVisibility = ProfileVisibility.PUBLIC_STUDENTS,
    val allowStoryViewCounts: Boolean = true,
    val role: UserRole = UserRole.STUDENT
)

data class CreatorPublicProfile(
    val username: String,
    val displayName: String,
    val classLabel: String,
    val interests: List<String>,
    val achievementLevel: String,
    val points: Int,
    val storyCount: Int,
    val reelCount: Int,
    val totalLikesReceived: Int,
    val isCurrentLearner: Boolean,
    val isDemoCreator: Boolean
)

data class StoryItem(
    val id: String,
    val authorUsername: String,
    val authorDisplayName: String,
    val authorClassLabel: String,
    val photoUri: String? = null,
    val caption: String,
    val stylePreset: StoryStylePreset = StoryStylePreset.ROYAL_BLUE,
    val musicTrackId: String? = null,
    val musicTrackTitle: String? = null,
    val musicArtist: String? = null,
    val musicSegmentStartSec: Int = 0,
    val musicVolumePercent: Int = 70,
    val createdAtMillis: Long,
    val expiresAtMillis: Long,
    val baseLikeCount: Int = 0,
    val isLikedByMe: Boolean = false,
    val viewCount: Int = 1,
    val visibility: ProfileVisibility = ProfileVisibility.PUBLIC_STUDENTS,
    val isOwnedByMe: Boolean = false,
    val isDemoContent: Boolean = false,
    val moderationStatus: ModerationStatus = ModerationStatus.APPROVED
)

data class MusicTrack(
    val id: String,
    val title: String,
    val artist: String,
    val moodTag: String,
    val durationSeconds: Int,
    val licenseType: String,
    val isAuthorizedCatalogSample: Boolean = true
)

data class EducationalReel(
    val id: String,
    val title: String,
    val description: String,
    val category: ReelCategory,
    val board: CurriculumBoard,
    val educationLevel: EducationLevel,
    val subject: String,
    val chapterId: String,
    val chapterTitle: String,
    val topic: String,
    val durationSeconds: Int,
    val creatorUsername: String,
    val creatorDisplayName: String,
    val subtitlesPreview: String,
    val sourceReference: String,
    val videoUri: String? = null,
    val isLockedByPoints: Boolean = false,
    val pointCost: Int = 0,
    val baseLikeCount: Int = 0,
    val viewCount: Int = 0,
    val moderationStatus: ModerationStatus = ModerationStatus.APPROVED,
    val isDemoContent: Boolean = true,
    val isAiVideoPlaceholder: Boolean = false
)

data class PointTransaction(
    val id: Long = 0L,
    val referenceId: String,
    val deltaPoints: Int,
    val description: String,
    val createdAtMillis: Long
)

data class ReelUnlockSession(
    val id: Long = 0L,
    val reelId: String,
    val reelTitle: String,
    val pointsSpent: Int,
    val durationMinutes: Int,
    val unlockedAtMillis: Long,
    val expiresAtMillis: Long
)

data class ReelAccessRuleConfig(
    val pointsPerLockedReel: Int = 2,
    val accessDurationMinutes: Int = 10,
    val pointsPerQuizWin: Int = 1
)

data class ExamOption(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val categoryTag: String,
    val applicableGroups: Set<EducationGroup>,
    val tagline: String
)

data class SyllabusTopic(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val estimatedMinutes: Int
)

data class ChapterLevelMaterial(
    val simpleExplanation: String,
    val definitionsAndRules: List<String>,
    val examples: List<String>,
    val importantPoints: List<String>,
    val questionsAndAnswers: List<Pair<String, String>>,
    val practicePrompts: List<String>
)

data class SyllabusChapter(
    val id: String,
    val chapterNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val board: CurriculumBoard = CurriculumBoard.NCERT,
    val subject: String,
    val levelId: String,
    val examId: String,
    val introductionEn: String,
    val introductionHi: String,
    val learningObjectives: List<String>,
    val studyMaterialSections: List<String>,
    val topics: List<SyllabusTopic>,
    val levelMaterials: Map<LearningLevel, ChapterLevelMaterial> = emptyMap(),
    val origin: ContentOrigin = ContentOrigin.DEMO_SAMPLE,
    val isDemoContent: Boolean = true
)

data class McqQuestion(
    val id: String,
    val chapterId: String,
    val topicTag: String,
    val questionEn: String,
    val questionHi: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
    val difficultyLevel: LearningLevel = LearningLevel.LEVEL_2,
    val whyConceptMatters: String = "",
    val levelExplanations: Map<LearningLevel, String> = emptyMap(),
    val isDemoQuestion: Boolean = true
) {
    fun explanationForLevel(level: LearningLevel): String {
        return levelExplanations[level]
            ?: when (level) {
                LearningLevel.LEVEL_1 -> "Simple Takeaway: $explanation"
                LearningLevel.LEVEL_2 -> "School Concept: $explanation"
                LearningLevel.LEVEL_3 -> "Deep Check: $explanation Pay attention to conditions and units."
                LearningLevel.LEVEL_4 -> "Exam Tip: $explanation Double-check edge cases and units in MCQs."
            }
    }

    fun resolvedWhyItMatters(): String {
        return whyConceptMatters.ifBlank {
            "Mastering '$topicTag' builds core conceptual accuracy needed across school and competitive questions."
        }
    }
}

enum class ChapterQaType(val labelEn: String, val labelHi: String) {
    IMPORTANT("Important Q&A", "महत्वपूर्ण प्रश्न"),
    SHORT_ANSWER("Short Answer", "लघु उत्तरीय"),
    LONG_ANSWER("Long Answer", "दीर्घ उत्तरीय"),
    CONCEPTUAL("Conceptual", "संकल्पनात्मक")
}

data class ChapterQaItem(
    val id: String,
    val chapterId: String,
    val topicTag: String,
    val qaType: ChapterQaType,
    val questionEn: String,
    val questionHi: String,
    val answerEn: String,
    val answerHi: String,
    val conceptExplanation: String,
    val isVerifiedOfficial: Boolean = false,
    val sourceLabel: String = "Demo Practice Q&A"
)

data class ShortPracticeQuestion(
    val id: String,
    val chapterId: String,
    val topicTag: String,
    val difficultyLevel: LearningLevel,
    val questionEn: String,
    val questionHi: String,
    val keyAnswerSummary: String,
    val whyCorrect: String,
    val whyConceptMatters: String,
    val levelSimpleNote: String,
    val isDemoQuestion: Boolean = true
)

data class ChapterTestResult(
    val chapterId: String,
    val chapterTitle: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val unansweredCount: Int = 0,
    val scoreMarks: Int,
    val maxMarks: Int,
    val percentage: Int,
    val pointsAwarded: Int,
    val duplicateSubmissionBlocked: Boolean,
    val questionReviews: List<QuestionReviewItem>,
    val revisionAreas: List<String>
)

data class QuestionReviewItem(
    val question: McqQuestion,
    val selectedIndex: Int?,
    val isCorrect: Boolean
)

data class GyaanChatMessage(
    val id: String,
    val isFromStudent: Boolean,
    val text: String,
    val isSystemNotice: Boolean = false
)

data class GyaanChatSession(
    val id: String,
    val title: String,
    val language: AppLanguage = AppLanguage.BILINGUAL,
    val messages: List<GyaanChatMessage>,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

data class SavedAiNote(
    val id: String,
    val title: String,
    val board: CurriculumBoard,
    val educationLevel: EducationLevel,
    val examName: String,
    val subject: String,
    val chapterId: String,
    val chapterTitle: String,
    val topic: String,
    val learningLevel: LearningLevel,
    val language: AppLanguage,
    val contentType: GyaanContentType,
    val introSection: String,
    val simpleExplanation: String,
    val definitionsSection: List<String>,
    val rulesAndFactsSection: List<String>,
    val examplesSection: List<String>,
    val importantPointsSection: List<String>,
    val qaSection: List<Pair<String, String>>,
    val practiceSection: List<String>,
    val isBookmarked: Boolean = false,
    val isDemoPreview: Boolean = true,
    val createdAtMillis: Long = System.currentTimeMillis()
) {
    fun toFormattedText(): String = buildString {
        appendLine("Smart Study — GYAAN Notes Preview")
        appendLine("Status: ${if (isDemoPreview) "Local Structured Preview (Live AI API Not Connected)" else "Saved Note"}")
        appendLine("Title: $title")
        appendLine("Track: ${board.label} • ${educationLevel.labelEn} • $examName • $subject")
        appendLine("Chapter: $chapterTitle | Topic: $topic")
        appendLine("Learning Level: ${learningLevel.titleEn} | Language: ${language.label} | Format: ${contentType.labelEn}")
        appendLine()
        appendLine("1. Chapter Introduction")
        appendLine(introSection)
        appendLine()
        appendLine("2. Simple Explanation (${learningLevel.titleEn})")
        appendLine(simpleExplanation)
        appendLine()
        appendLine("3. Key Definitions")
        definitionsSection.forEach { appendLine("• $it") }
        appendLine()
        appendLine("4. Rules & Important Facts")
        rulesAndFactsSection.forEach { appendLine("• $it") }
        appendLine()
        appendLine("5. Worked Examples")
        examplesSection.forEach { appendLine("• $it") }
        appendLine()
        appendLine("6. Important Revision Points")
        importantPointsSection.forEach { appendLine("• $it") }
        appendLine()
        appendLine("7. Questions & Answers")
        qaSection.forEach { (q, a) ->
            appendLine(q)
            appendLine(a)
        }
        appendLine()
        appendLine("8. Practice Prompts")
        practiceSection.forEachIndexed { i, p -> appendLine("${i + 1}. $p") }
    }
}

data class StudyNote(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val subject: String,
    val levelLabel: String,
    val chapterId: String,
    val chapterTitle: String,
    val category: String,
    val summary: String,
    val keyPoints: List<String>,
    val readingMinutes: Int,
    val origin: ContentOrigin = ContentOrigin.DEMO_SAMPLE,
    val isDemoContent: Boolean = true
)

data class StudyTask(
    val id: Long = 0L,
    val title: String,
    val subject: String,
    val chapterTitle: String,
    val goalType: TaskGoalType,
    val scheduledSlot: String,
    val durationMinutes: Int,
    val isCompleted: Boolean,
    val isDemoSeed: Boolean = false
)

data class AchievementLevel(
    val levelNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val minPoints: Int,
    val nextLevelPoints: Int
)

data class LeaderboardEntry(
    val rank: Int,
    val safeDisplayName: String,
    val classLabel: String,
    val points: Int,
    val levelTitle: String,
    val isCurrentLearner: Boolean = false,
    val isDemoEntry: Boolean = true
)

enum class RewardDurationOption(val hours: Int, val label: String) {
    ONE_HOUR(1, "1 Hour"),
    TWO_HOURS(2, "2 Hours"),
    FIVE_HOURS(5, "5 Hours"),
    SIX_HOURS(6, "6 Hours")
}

data class PremiumCourseItem(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val boardAndClasses: String,
    val description: String,
    val isEligibleForReward: Boolean
)

data class ActiveRewardPass(
    val courseId: String,
    val courseTitle: String,
    val durationHours: Int,
    val startedAtMillis: Long,
    val expiresAtMillis: Long
)

data class PlannedFeature(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val description: String,
    val phaseLabel: String,
    val statusBadge: String
)

enum class StudyDisplayMode(val labelEn: String, val labelHi: String) {
    COLORFUL("Colorful Mode", "रंगीन मोड"),
    BLACK_AND_WHITE("Black & White (Print)", "ब्लैक एंड व्हाइट")
}

enum class TodayGoalRequestKind(val labelEn: String, val labelHi: String) {
    AUTO("Smart Detect (Quiz or Notes + Slides)", "स्मार्ट चुनें (क्विज़ या नोट्स + स्लाइड्स)"),
    QUIZ_TEST("Interactive Quiz / Test", "इंटरैक्टिव क्विज़ / टेस्ट"),
    CHAPTER_NOTES_AND_PPT("Chapter Notes + PPT Slides", "अध्याय नोट्स + PPT स्लाइड्स")
}

data class TodaySlide(
    val slideNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val bulletPoints: List<String>,
    val keyTakeaway: String
)

data class TodayStudySession(
    val id: String,
    val userQuery: String,
    val resolvedKind: TodayGoalRequestKind,
    val titleEn: String,
    val titleHi: String,
    val subject: String,
    val summaryNote: SavedAiNote? = null,
    val slides: List<TodaySlide> = emptyList(),
    val quizQuestions: List<McqQuestion> = emptyList(),
    val submittedAnswers: Map<String, Int>? = null
)

data class FormStepGuideItem(
    val stepNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val explanationEn: String,
    val explanationHi: String,
    val fieldChecklist: List<String>,
    val safetyTip: String
)

data class ScholarshipOpportunity(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val states: List<String>,
    val applicableLevels: List<EducationLevel>,
    val streamOrCategory: String,
    val expectedWindowEn: String,
    val expectedWindowHi: String,
    val isConfirmedDate: Boolean,
    val statusBadge: String,
    val isNewLaunchAlert: Boolean,
    val eligibilityEn: String,
    val eligibilityHi: String,
    val requiredDocuments: List<String>,
    val officialPortalUrl: String,
    val advanceGuidanceEn: String,
    val advanceGuidanceHi: String,
    val formSteps: List<FormStepGuideItem>
)

data class ScholarshipReminderState(
    val scholarshipId: String,
    val scholarshipTitle: String,
    val isOptedIn: Boolean = false,
    val isFormCompleted: Boolean = false,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

enum class NmmsPaperSection(val labelEn: String, val labelHi: String) {
    MAT("MAT • Mental Ability & Reasoning", "MAT • मानसिक योग्यता"),
    SAT("SAT • Science, Math & Social Studies", "SAT • शैक्षिक योग्यता"),
    COMBINED("Combined MAT + SAT Mock Set", "संयुक्त MAT + SAT अभ्यास")
}

data class NmmsTaggedQuestion(
    val paperSection: NmmsPaperSection,
    val topicLabel: String,
    val question: McqQuestion
)

data class RoutineBuilderInput(
    val availableStudyHours: Float = 2.5f,
    val schoolSchedule: String = "9:00 AM – 3:00 PM",
    val coachingSchedule: String = "None (Self-Study)",
    val focusPriority: String = "Balanced (School + NMMS MAT & SAT)",
    val includeGentleBreaksAndRest: Boolean = true
)

data class RoutineBlock(
    val timeSlot: String,
    val titleEn: String,
    val titleHi: String,
    val durationMinutes: Int,
    val categoryTag: String,
    val isRestOrBreak: Boolean = false
)

