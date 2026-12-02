package com.example.data.model

// --- PHASE 4: DIGITAL SKILLS TEACHER ---

enum class DigitalSkillLevel(
    val labelEn: String,
    val labelHi: String,
    val badgeShort: String
) {
    BEGINNER("Beginner", "प्रारंभिक (Beginner)", "Level 1"),
    INTERMEDIATE("Intermediate", "मध्यम (Intermediate)", "Level 2"),
    ADVANCED("Advanced", "उन्नत (Advanced)", "Level 3")
}

enum class DigitalSkillDiagramType {
    HARDWARE_FLOW,
    LAPTOP_CARE,
    KEYBOARD_MOUSE,
    WINDOWS_DESKTOP,
    DOCUMENT_LAYOUT,
    SPREADSHEET_GRID,
    SLIDE_STRUCTURE,
    FOLDER_TREE,
    SEARCH_QUERY_FLOW,
    BROWSER_HTTPS,
    EMAIL_ENVELOPE,
    ANDROID_SETTINGS,
    CYBER_SHIELD_2FA,
    SAFE_PRIVACY_RULES,
    CLOUD_SYNC_DEVICES,
    AI_CODING_LOOP
}

enum class DigitalSkillCategory(
    val number: Int,
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val subtitleHi: String,
    val diagramType: DigitalSkillDiagramType
) {
    COMPUTER_FUNDAMENTALS(1, "cat_computer", "Computer Fundamentals", "कंप्यूटर के मूल सिद्धांत", "हार्डवेयर, सॉफ्टवेयर, CPU, RAM और इनपुट-आउटपुट", DigitalSkillDiagramType.HARDWARE_FLOW),
    LAPTOP_LEARNING(2, "cat_laptop", "Laptop Learning", "लैपटॉप चलाना सीखें", "बैटरी देखभाल, टचपैड, पोर्ट्स और सही शटडाउन", DigitalSkillDiagramType.LAPTOP_CARE),
    KEYBOARD_MOUSE(3, "cat_keyboard_mouse", "Keyboard and Mouse", "कीबोर्ड और माउस", "टाइपिंग नियम, शॉर्टकट कुंजियाँ, क्लिक व ड्रैग", DigitalSkillDiagramType.KEYBOARD_MOUSE),
    WINDOWS_OS(4, "cat_windows", "Windows Operating System", "विंडोज़ ऑपरेटिंग सिस्टम", "डेस्कटॉप, टास्कबार, सेटिंग्स और विंडो प्रबंधन", DigitalSkillDiagramType.WINDOWS_DESKTOP),
    MS_WORD(5, "cat_word", "MS Word", "एमएस वर्ड", "डॉक्यूमेंट बनाना, फॉर्मेटिंग, टेबल और प्रिंटिंग", DigitalSkillDiagramType.DOCUMENT_LAYOUT),
    MS_EXCEL(6, "cat_excel", "MS Excel", "एमएस एक्सेल", "सेल, रो-कॉलम, SUM/AVERAGE फ़ॉर्मूला और चार्ट", DigitalSkillDiagramType.SPREADSHEET_GRID),
    MS_POWERPOINT(7, "cat_powerpoint", "MS PowerPoint", "एमएस पावरपॉइंट", "प्रस्तुति स्लाइड्स, लेआउट, बुलेट्स और ट्रांज़िशन", DigitalSkillDiagramType.SLIDE_STRUCTURE),
    FILES_FOLDERS(8, "cat_files", "Files and Folders", "फ़ाइलें और फ़ोल्डर", "फ़ोल्डर बनाना, नाम बदलना, कॉपी-मूव और एक्सटेंशन", DigitalSkillDiagramType.FOLDER_TREE),
    INTERNET_GOOGLE_SEARCH(9, "cat_search", "Internet and Google Search", "इंटरनेट और गूगल सर्च", "सटीक खोज, विश्वसनीय स्रोत और शैक्षणिक उपयोग", DigitalSkillDiagramType.SEARCH_QUERY_FLOW),
    BROWSER_SKILLS(10, "cat_browser", "Browser Skills", "ब्राउज़र कौशल", "टैब्स, बुकमार्क, डाउनलोड और HTTPS लॉक चिह्न", DigitalSkillDiagramType.BROWSER_HTTPS),
    EMAIL_SKILLS(11, "cat_email", "Email Skills", "ईमेल कौशल", "ईमेल भेजना, CC/BCC, अटैचमेंट और स्पैम पहचान", DigitalSkillDiagramType.EMAIL_ENVELOPE),
    ANDROID_MOBILE(12, "cat_android", "Android Mobile Skills", "एंड्रॉइड मोबाइल कौशल", "स्टोरेज प्रबंधन, अनुमतियाँ, अपडेट व सुरक्षित सेटिंग्स", DigitalSkillDiagramType.ANDROID_SETTINGS),
    CYBER_SECURITY(13, "cat_cyber", "Cyber Security", "साइबर सुरक्षा", "मज़बूत पासवर्ड, 2FA, फ़िशिंग और OTP सुरक्षा", DigitalSkillDiagramType.CYBER_SHIELD_2FA),
    ONLINE_SAFETY(14, "cat_online_safety", "Online Safety", "ऑनलाइन सुरक्षा", "व्यक्तिगत जानकारी सुरक्षा, साइबरबुलिंग रोकथाम", DigitalSkillDiagramType.SAFE_PRIVACY_RULES),
    CLOUD_STORAGE(15, "cat_cloud", "Cloud Storage", "क्लाउड स्टोरेज", "ऑनलाइन बैकअप, लिंक शेयरिंग अनुमति और सिंक", DigitalSkillDiagramType.CLOUD_SYNC_DEVICES),
    AI_CODING_BASICS(16, "cat_ai_coding", "AI Tools and Basic Coding", "AI टूल्स और बेसिक कोडिंग", "सही AI प्रॉम्प्ट, सत्यापन, एल्गोरिदम और लॉजिक", DigitalSkillDiagramType.AI_CODING_LOOP)
}

data class DigitalSkillTerm(
    val termEn: String,
    val meaningHi: String
)

data class DigitalSkillLesson(
    val id: String,
    val category: DigitalSkillCategory,
    val level: DigitalSkillLevel,
    val titleEn: String,
    val titleHi: String,
    val easyExplanationHi: String,
    val explanationEn: String,
    val terminology: List<DigitalSkillTerm>,
    val stepByStepHi: List<String>,
    val practicalExamplesHi: List<String>,
    val visualCaptionHi: String,
    val commonMistakesHi: List<String>,
    val quickRevisionHi: List<String>,
    val practiceExercisesHi: List<String>,
    val mcqs: List<McqQuestion>
)

// --- PHASE 4: ADVANCED GYAN AI VOICE TEACHER ---

enum class VoiceGenderOption(val labelEn: String, val labelHi: String) {
    FEMALE("Female Voice", "महिला आवाज़ (Female)"),
    MALE("Male Voice", "पुरुष आवाज़ (Male)")
}

data class DeviceVoiceEntry(
    val id: String,
    val displayLabel: String,
    val localeTag: String,
    val inferredGender: VoiceGenderOption?
)

// --- PHASE 4: ADVANCED SMART APPLICATION GUIDE ---

enum class ApplicationGuideCategory(val labelEn: String, val labelHi: String) {
    NMMS_SCHOLARSHIP("NMMS Scholarship", "NMMS छात्रवृत्ति"),
    BIHAR_SCHOLARSHIPS("Bihar Scholarships", "बिहार छात्रवृत्तियाँ"),
    NATIONAL_SCHOLARSHIPS("National Scholarships", "राष्ट्रीय छात्रवृत्तियाँ"),
    COMPETITIVE_EXAMS("Competitive Exams", "प्रतियोगी परीक्षाएँ"),
    SCHOOL_ADMISSIONS("School Admissions", "विद्यालय प्रवेश"),
    OTHER_EDUCATION("Other Educational Apps", "अन्य शैक्षणिक आवेदन")
}

data class ApplicationFaqItem(
    val questionHi: String,
    val answerHi: String
)

data class ApplicationGuideItem(
    val id: String,
    val category: ApplicationGuideCategory,
    val titleEn: String,
    val titleHi: String,
    val officialSourceLabel: String,
    val officialWebsiteUrl: String,
    val lastVerifiedDate: String,
    val isDatesTentative: Boolean,
    val introductionHi: String,
    val eligibilityHi: String,
    val applicationDatesHi: String,
    val requiredDocumentsChecklist: List<String>,
    val registrationProcessHi: List<String>,
    val stepByStepFormHi: List<String>,
    val documentUploadGuidanceHi: List<String>,
    val finalSubmissionGuidanceHi: List<String>,
    val applicationStatusInfoHi: String,
    val commonMistakesHi: List<String>,
    val faqs: List<ApplicationFaqItem>
)

// --- PHASE 5 & 6: LEARNING SYSTEM, CERTIFICATES, NOTIFICATIONS & ADMIN CMS ---

enum class UserRole(val labelEn: String, val labelHi: String) {
    STUDENT("Student", "विद्यार्थी (Student)"),
    ADMIN("Administrator", "प्रशासक (Admin)")
}

enum class ContentPublishStatus(val labelEn: String, val labelHi: String) {
    DRAFT("Draft", "ड्राफ़्ट (Draft)"),
    PUBLISHED("Published", "प्रकाशित (Published)")
}

data class LearningHistoryEntry(
    val id: String,
    val timestampMillis: Long,
    val categoryTag: String,
    val titleHi: String,
    val titleEn: String,
    val detailText: String
)

data class WeakTopicRecord(
    val topicTag: String,
    val sourceModule: String,
    val incorrectCount: Int,
    val lastAttemptMillis: Long
)

data class CustomCmsNote(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val subject: String,
    val classLabel: String,
    val bodyText: String,
    val status: ContentPublishStatus,
    val updatedAtMillis: Long
)

data class CustomCmsMcq(
    val id: String,
    val targetChapterOrCategory: String,
    val questionHi: String,
    val questionEn: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationHi: String,
    val status: ContentPublishStatus,
    val updatedAtMillis: Long
)

data class CertificateRequirementProgress(
    val id: String,
    val titleHi: String,
    val titleEn: String,
    val subtitleHi: String,
    val criteriaSummaryHi: String,
    val completedSteps: Int,
    val totalSteps: Int,
    val isUnlocked: Boolean
)

data class NotificationPreferences(
    val studyRemindersEnabled: Boolean = true,
    val revisionRemindersEnabled: Boolean = true,
    val scholarshipAlertsEnabled: Boolean = true,
    val examAlertsEnabled: Boolean = true
)

data class SmartNotificationItem(
    val id: String,
    val categoryHi: String,
    val titleHi: String,
    val messageHi: String,
    val isTentative: Boolean,
    val timestampMillis: Long,
    val isRead: Boolean
)

// --- PHASE 7: T POINTS SHOP, OWNER UNLIMITED ACCESS, SECRET CODES & GYAAN EXPORTS ---

data class TPointPack(
    val id: String,
    val tPoints: Int,
    val priceInr: Int,
    val titleHi: String,
    val titleEn: String,
    val badgeHi: String
)

data class SecretCodeEntry(
    val code: String,
    val tPointsBonus: Int = 20,
    val isZeroPaymentGift: Boolean = true,
    val packLabelHi: String = "निःशुल्क सीक्रेट कोड (+20 T Points • 1 बार उपयोग)",
    val isCustomOwnerCode: Boolean = false
)

data class SecretCodeRedemptionRecord(
    val code: String,
    val redeemedBy: String,
    val redeemedAtMillis: Long
)

enum class GyaanExportFormat(
    val extension: String,
    val mimeType: String,
    val labelHi: String,
    val labelEn: String
) {
    PDF("pdf", "application/pdf", "PDF फ़ाइल", "Export PDF"),
    EXCEL_CSV("csv", "text/csv", "Excel शीट (.csv)", "Export Excel"),
    PPT_PPTX("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "PPT स्लाइड्स (.pptx)", "Export PPT")
}

