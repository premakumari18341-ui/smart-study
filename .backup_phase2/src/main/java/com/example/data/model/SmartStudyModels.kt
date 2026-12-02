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
    val isDemoMode: Boolean = false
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
    val explanation: String
)

data class ChapterTestResult(
    val chapterId: String,
    val chapterTitle: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val incorrectCount: Int,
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
