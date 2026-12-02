package com.example.ui

import android.app.Application
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.SmartStudyDatabase
import com.example.data.local.UnlockTransactionOutcome
import com.example.data.model.ActiveRewardPass
import com.example.data.model.AppLanguage
import com.example.data.model.ChapterTestResult
import com.example.data.model.CreatorPublicProfile
import com.example.data.model.CurriculumBoard
import com.example.data.model.DeviceType
import com.example.data.model.EducationLevel
import com.example.data.model.EducationalReel
import com.example.data.model.GyaanChatMessage
import com.example.data.model.GyaanChatSession
import com.example.data.model.GyaanContentType
import com.example.data.model.LearningLevel
import com.example.data.model.ModerationStatus
import com.example.data.model.MusicTrack
import com.example.data.model.PointTransaction
import com.example.data.model.ProfileVisibility
import com.example.data.model.QuestionReviewItem
import com.example.data.model.ReelAccessRuleConfig
import com.example.data.model.ReelUnlockSession
import com.example.data.model.RewardDurationOption
import com.example.data.model.SavedAiNote
import com.example.data.model.ScholarshipOpportunity
import com.example.data.model.ScholarshipReminderState
import com.example.data.model.SecretCodeEntry
import com.example.data.model.SecretCodeRedemptionRecord
import com.example.data.model.StoryItem
import com.example.data.model.StudentProfile
import com.example.data.model.StudyDisplayMode
import com.example.data.model.StudyNote
import com.example.data.model.StudyTask
import com.example.data.model.SyllabusChapter
import com.example.data.model.TaskGoalType
import com.example.data.model.TodayGoalRequestKind
import com.example.data.model.TodayStudySession
import com.example.data.repository.AdvanceLearningCatalog
import com.example.data.repository.AuthResult
import com.example.data.repository.ChapterUploadPayload
import com.example.data.repository.CreateStoryPayload
import com.example.data.repository.GyaanDocumentExporter
import com.example.data.repository.LocalSmartStudyRepository
import com.example.data.repository.ProfileUpdatePayload
import com.example.data.repository.RegistrationPayload
import com.example.data.repository.SmartStudyCatalog
import com.example.data.repository.SmartStudyRepository
import com.example.data.repository.SocialReelsCatalog
import com.example.data.repository.SubmitReelPayload
import com.example.data.repository.TPointShopCatalog
import com.example.data.model.McqQuestion
import com.example.data.model.RoutineBlock
import com.example.data.model.ApplicationGuideCategory
import com.example.data.model.CertificateRequirementProgress
import com.example.data.model.CustomCmsMcq
import com.example.data.model.CustomCmsNote
import com.example.data.model.DigitalSkillCategory
import com.example.data.model.DigitalSkillLevel
import com.example.data.model.LearningHistoryEntry
import com.example.data.model.NotificationPreferences
import com.example.data.model.SmartNotificationItem
import com.example.data.model.UserRole
import com.example.data.model.VoiceGenderOption
import com.example.data.model.WeakTopicRecord
import com.example.data.repository.ApplicationGuideCatalog
import com.example.data.repository.DigitalSkillsCatalog
import com.example.data.repository.Phase4To6LocalStore
import com.example.data.repository.Phase4To6PersistedData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

data class SmartStudyUiState(
    val showSplash: Boolean = true,
    val isLoadingSession: Boolean = true,
    val activeStudent: StudentProfile? = null,
    val currentLanguage: AppLanguage = AppLanguage.HINDI,
    val selectedBoard: CurriculumBoard = CurriculumBoard.NCERT,
    val selectedLevel: EducationLevel = EducationLevel.CLASS_8,
    val selectedLearningLevel: LearningLevel = LearningLevel.LEVEL_1,
    val selectedExamId: String = "school_board",
    val selectedSubject: String = "Science",
    val selectedChapterId: String = "ch_sci_force",
    val notesSearchQuery: String = "",
    val selectedNoteCategory: String = "All",
    val showBookmarkedOnly: Boolean = false,
    val bookmarkedNoteIds: Set<String> = emptySet(),
    val recentNoteIds: List<String> = emptyList(),
    val completedChapterIds: Set<String> = emptySet(),
    val recentChapterIds: List<String> = emptyList(),
    val studyTasks: List<StudyTask> = emptyList(),
    val uploadedChapters: List<SyllabusChapter> = emptyList(),
    val earnedPointsByChapter: Map<String, Int> = emptyMap(),
    val gyaanMessages: List<GyaanChatMessage> = emptyList(),
    val gyaanChatLanguage: AppLanguage = AppLanguage.HINDI,
    val gyaanChatSessions: List<GyaanChatSession> = emptyList(),
    val activeGyaanSessionId: String = "default_session",
    val gyaanIsLoading: Boolean = false,
    val gyaanErrorMessage: String? = null,
    val gyaanDraftPreview: String = "",
    val gyaanDraftRequestedLabel: String = "",
    val gyaanDraftNote: SavedAiNote? = null,
    val savedAiNotes: List<SavedAiNote> = emptyList(),
    val lastTestResult: ChapterTestResult? = null,
    val configuredRewardDuration: RewardDurationOption = RewardDurationOption.TWO_HOURS,
    val activeRewardPass: ActiveRewardPass? = null,
    // Social Profile, Stories & Reels state
    val stories: List<StoryItem> = emptyList(),
    val likedStoryIds: Set<String> = emptySet(),
    val musicSearchQuery: String = "",
    val selectedStoryMusic: MusicTrack? = null,
    val selectedMusicSegmentStartSec: Int = 0,
    val selectedMusicVolumePercent: Int = 70,
    val submittedReels: List<EducationalReel> = emptyList(),
    val likedReelIds: Set<String> = emptySet(),
    val bookmarkedReelIds: Set<String> = emptySet(),
    val blockedCreators: Set<String> = emptySet(),
    val reelsFilterBoard: CurriculumBoard? = null,
    val reelsFilterLevel: EducationLevel? = null,
    val reelsFilterSubject: String? = null,
    val reelsFilterChapterId: String? = null,
    val reelsTopicQuery: String = "",
    val pointTransactions: List<PointTransaction> = emptyList(),
    val reelUnlockSessions: List<ReelUnlockSession> = emptyList(),
    val reelRuleConfig: ReelAccessRuleConfig = ReelAccessRuleConfig(),
    val studyDisplayMode: StudyDisplayMode = StudyDisplayMode.COLORFUL,
    val selectedScholarshipState: String = "Bihar",
    val scholarshipReminders: List<ScholarshipReminderState> = emptyList(),
    val activeFormGuideScholarshipId: String? = null,
    val activeFormGuideStepIndex: Int = 0,
    val todayStudySession: TodayStudySession? = null,
    val nmmsPracticeResult: ChapterTestResult? = null,
    val inspectedCreatorProfile: CreatorPublicProfile? = null,
    // Phase 4-6 Integrated Learning System, Voice Teacher, Guides, Certificates, Notifications & Admin CMS
    val selectedVoiceGender: VoiceGenderOption = VoiceGenderOption.FEMALE,
    val selectedDigitalCategory: DigitalSkillCategory = DigitalSkillCategory.COMPUTER_FUNDAMENTALS,
    val selectedDigitalLevel: DigitalSkillLevel = DigitalSkillLevel.BEGINNER,
    val completedDigitalSkillIds: Set<String> = emptySet(),
    val digitalSkillQuizScores: Map<String, Int> = emptyMap(),
    val lastDigitalLessonId: String? = null,
    val reviewedGuideIds: Set<String> = emptySet(),
    val checkedGuideDocKeys: Set<String> = emptySet(),
    val weakTopics: List<WeakTopicRecord> = emptyList(),
    val learningHistory: List<LearningHistoryEntry> = emptyList(),
    val certificates: List<CertificateRequirementProgress> = emptyList(),
    val cmsNotes: List<CustomCmsNote> = emptyList(),
    val cmsMcqs: List<CustomCmsMcq> = emptyList(),
    val notificationPrefs: NotificationPreferences = NotificationPreferences(),
    val smartNotifications: List<SmartNotificationItem> = emptyList(),
    val adminPinConfigured: Boolean = false,
    val adminSessionUnlocked: Boolean = false,
    // Phase 7: Owner Unlimited Access, T Points Shop, Secret Codes, Parent Talk & Gyaan Exports
    val ownerPinConfigured: Boolean = false,
    val isOwnerUnlimitedMode: Boolean = false,
    val redeemedSecretCodes: Set<String> = emptySet(),
    val redeemedSecretCodeRecords: Map<String, SecretCodeRedemptionRecord> = emptyMap(),
    val ownerCustomSecretCodes: List<SecretCodeEntry> = emptyList(),
    val ownerWhatsappNumber: String = TPointShopCatalog.DEFAULT_OWNER_WHATSAPP_NUMBER,
    val secretCodeFeedback: Pair<Boolean, String>? = null,
    val isGyaanParentTalkMode: Boolean = false,
    val gyaanNoteVariationIndex: Int = 0,
    val authError: String? = null,
    val statusMessage: String? = null
) {
    val isAuthenticatedOrDemo: Boolean
        get() = activeStudent != null

    val allAvailableChapters: List<SyllabusChapter>
        get() = uploadedChapters + SmartStudyCatalog.syllabusChapters

    val totalEarnedPoints: Int
        get() = earnedPointsByChapter.values.sum()

    val quizPointBalance: Int
        get() = pointTransactions.sumOf { it.deltaPoints }.coerceAtLeast(0)

    val allReelsCombined: List<EducationalReel>
        get() = (submittedReels + SocialReelsCatalog.sampleEducationalReels)
            .filter { it.creatorUsername !in blockedCreators }

    val approvedReels: List<EducationalReel>
        get() = allReelsCombined.filter { it.moderationStatus == ModerationStatus.APPROVED }

    val recentChapters: List<SyllabusChapter>
        get() = recentChapterIds.mapNotNull { id ->
            allAvailableChapters.firstOrNull { it.id == id }
        }

    val recentNotes: List<StudyNote>
        get() = recentNoteIds.mapNotNull { id ->
            SmartStudyCatalog.demoNotes.firstOrNull { it.id == id }
        }

    val activeChapter: SyllabusChapter
        get() = allAvailableChapters.firstOrNull { it.id == selectedChapterId }
            ?: allAvailableChapters.first()

    fun activeUnlockSessionForReel(reelId: String, nowMillis: Long): ReelUnlockSession? {
        if (isOwnerUnlimitedMode) {
            return ReelUnlockSession(
                id = -99L,
                reelId = reelId,
                reelTitle = "Owner Unlimited Access",
                pointsSpent = 0,
                durationMinutes = 999,
                unlockedAtMillis = nowMillis,
                expiresAtMillis = nowMillis + 86_400_000L
            )
        }
        return reelUnlockSessions.firstOrNull { it.reelId == reelId && it.expiresAtMillis > nowMillis }
    }
}

private data class InternalTransientState(
    val showSplash: Boolean = true,
    val isLoadingSession: Boolean = true,
    val activeStudent: StudentProfile? = null,
    val selectedBoard: CurriculumBoard = CurriculumBoard.NCERT,
    val selectedLevel: EducationLevel = EducationLevel.CLASS_8,
    val selectedLearningLevel: LearningLevel = LearningLevel.LEVEL_1,
    val selectedExamId: String = "school_board",
    val selectedSubject: String = "Science",
    val selectedChapterId: String = "ch_sci_force",
    val notesSearchQuery: String = "",
    val selectedNoteCategory: String = "All",
    val showBookmarkedOnly: Boolean = false,
    val gyaanMessages: List<GyaanChatMessage> = listOf(
        GyaanChatMessage(
            id = "gyaan_welcome",
            isFromStudent = false,
            text = "नमस्ते! I am GYAAN (ज्ञान), your patient Smart Study tutor.\n\n" +
                "Live AI API Status: Not connected yet (no paid AI service is activated automatically). " +
                "Ask any question in Hindi, English, or Hinglish to preview step-by-step tutoring backed by your local curriculum library.",
            isSystemNotice = true
        )
    ),
    val gyaanChatLanguage: AppLanguage = AppLanguage.HINDI,
    val activeGyaanSessionId: String = "session_${System.currentTimeMillis()}",
    val gyaanIsLoading: Boolean = false,
    val gyaanErrorMessage: String? = null,
    val gyaanDraftPreview: String = "",
    val gyaanDraftRequestedLabel: String = "",
    val gyaanDraftNote: SavedAiNote? = null,
    val lastTestResult: ChapterTestResult? = null,
    val configuredRewardDuration: RewardDurationOption = RewardDurationOption.TWO_HOURS,
    val activeRewardPass: ActiveRewardPass? = null,
    val musicSearchQuery: String = "",
    val selectedStoryMusic: MusicTrack? = null,
    val selectedMusicSegmentStartSec: Int = 0,
    val selectedMusicVolumePercent: Int = 70,
    val reelsFilterBoard: CurriculumBoard? = null,
    val reelsFilterLevel: EducationLevel? = null,
    val reelsFilterSubject: String? = null,
    val reelsFilterChapterId: String? = null,
    val reelsTopicQuery: String = "",
    val reelRuleConfig: ReelAccessRuleConfig = ReelAccessRuleConfig(),
    val selectedScholarshipState: String = "Bihar",
    val activeFormGuideScholarshipId: String? = null,
    val activeFormGuideStepIndex: Int = 0,
    val todayStudySession: TodayStudySession? = null,
    val nmmsPracticeResult: ChapterTestResult? = null,
    val inspectedCreatorProfile: CreatorPublicProfile? = null,
    val selectedVoiceGender: VoiceGenderOption = VoiceGenderOption.FEMALE,
    val selectedDigitalCategory: DigitalSkillCategory = DigitalSkillCategory.COMPUTER_FUNDAMENTALS,
    val selectedDigitalLevel: DigitalSkillLevel = DigitalSkillLevel.BEGINNER,
    val adminSessionUnlocked: Boolean = false,
    val isOwnerUnlimitedMode: Boolean = false,
    val secretCodeFeedback: Pair<Boolean, String>? = null,
    val isGyaanParentTalkMode: Boolean = false,
    val gyaanNoteVariationIndex: Int = 0,
    val authError: String? = null,
    val statusMessage: String? = null
)

private data class AiAndScholarshipBundle(
    val savedAiNotes: List<SavedAiNote>,
    val gyaanChatSessions: List<GyaanChatSession>,
    val studyDisplayMode: StudyDisplayMode,
    val scholarshipReminders: List<ScholarshipReminderState>,
    val phase4To6: Phase4To6PersistedData
)

private data class SocialPersistenceBundle(
    val stories: List<StoryItem>,
    val likedStoryIds: Set<String>,
    val submittedReels: List<EducationalReel>,
    val likedReelIds: Set<String>,
    val bookmarkedReelIds: Set<String>,
    val blockedCreators: Set<String>,
    val pointTransactions: List<PointTransaction>,
    val reelUnlockSessions: List<ReelUnlockSession>,
    val savedAiNotes: List<SavedAiNote>,
    val gyaanChatSessions: List<GyaanChatSession>,
    val studyDisplayMode: StudyDisplayMode,
    val scholarshipReminders: List<ScholarshipReminderState>,
    val phase4To6: Phase4To6PersistedData
)

class SmartStudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SmartStudyRepository = LocalSmartStudyRepository(
        context = application,
        dao = SmartStudyDatabase.getInstance(application).smartStudyDao()
    )
    private val phase4To6Store = Phase4To6LocalStore(application)

    private val transientState = MutableStateFlow(InternalTransientState())

    private val aiNotesAndChatFlow = combine(
        repository.savedAiNotesFlow,
        repository.gyaanChatSessionsFlow,
        repository.studyDisplayModeFlow,
        repository.scholarshipRemindersFlow,
        phase4To6Store.stateFlow
    ) { savedNotes, chatSessions, displayMode, reminders, phase4To6 ->
        AiAndScholarshipBundle(
            savedAiNotes = savedNotes,
            gyaanChatSessions = chatSessions,
            studyDisplayMode = displayMode,
            scholarshipReminders = reminders,
            phase4To6 = phase4To6
        )
    }

    private val socialPersistenceFlow = combine(
        repository.storiesFlow,
        repository.likedStoryIdsFlow,
        repository.submittedReelsFlow,
        repository.likedReelIdsFlow,
        repository.bookmarkedReelIdsFlow,
        repository.blockedCreatorsFlow,
        repository.pointTransactionsFlow,
        repository.reelUnlockSessionsFlow,
        aiNotesAndChatFlow
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val aiBundle = values[8] as AiAndScholarshipBundle
        @Suppress("UNCHECKED_CAST")
        SocialPersistenceBundle(
            stories = values[0] as List<StoryItem>,
            likedStoryIds = values[1] as Set<String>,
            submittedReels = values[2] as List<EducationalReel>,
            likedReelIds = values[3] as Set<String>,
            bookmarkedReelIds = values[4] as Set<String>,
            blockedCreators = values[5] as Set<String>,
            pointTransactions = values[6] as List<PointTransaction>,
            reelUnlockSessions = values[7] as List<ReelUnlockSession>,
            savedAiNotes = aiBundle.savedAiNotes,
            gyaanChatSessions = aiBundle.gyaanChatSessions,
            studyDisplayMode = aiBundle.studyDisplayMode,
            scholarshipReminders = aiBundle.scholarshipReminders,
            phase4To6 = aiBundle.phase4To6
        )
    }

    val uiState: StateFlow<SmartStudyUiState> = combine(
        transientState,
        repository.selectedLanguageFlow,
        repository.bookmarkedNoteIdsFlow,
        repository.recentNoteIdsFlow,
        repository.completedChapterIdsFlow,
        repository.recentChapterIdsFlow,
        repository.studyTasksFlow,
        repository.uploadedChaptersFlow,
        repository.earnedPointsMapFlow,
        socialPersistenceFlow
    ) { values ->
        val transient = values[0] as InternalTransientState
        val language = values[1] as AppLanguage
        @Suppress("UNCHECKED_CAST")
        val bookmarks = values[2] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val recentNotes = values[3] as List<String>
        @Suppress("UNCHECKED_CAST")
        val completedChapters = values[4] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val recentChapters = values[5] as List<String>
        @Suppress("UNCHECKED_CAST")
        val tasks = values[6] as List<StudyTask>
        @Suppress("UNCHECKED_CAST")
        val uploaded = values[7] as List<SyllabusChapter>
        @Suppress("UNCHECKED_CAST")
        val pointsMap = values[8] as Map<String, Int>
        val social = values[9] as SocialPersistenceBundle

        val storiesWithLikes = social.stories.map { s ->
            val liked = s.id in social.likedStoryIds
            s.copy(
                isLikedByMe = liked,
                baseLikeCount = s.baseLikeCount + if (liked) 1 else 0
            )
        }

        val p46 = social.phase4To6
        val computedCertificates = Phase4To6LocalStore.computeCertificates(
            completedChapterCount = completedChapters.size,
            earnedChapterPointCount = pointsMap.size,
            completedDigitalSkillCount = p46.completedDigitalSkillIds.size,
            passedDigitalQuizCount = p46.digitalSkillQuizScores.count { it.value >= 60 },
            reviewedGuideCount = p46.reviewedGuideIds.size,
            nmmsScorePercent = transient.nmmsPracticeResult?.percentage
        )

        val notifications = buildSmartNotifications(
            tasks = tasks,
            weakTopics = p46.weakTopics,
            reminders = social.scholarshipReminders,
            prefs = p46.notificationPrefs,
            readIds = p46.readNotificationIds,
            unlockedCertificates = computedCertificates.filter { it.isUnlocked }
        )

        SmartStudyUiState(
            showSplash = transient.showSplash,
            isLoadingSession = transient.isLoadingSession,
            activeStudent = transient.activeStudent,
            currentLanguage = language,
            selectedBoard = transient.selectedBoard,
            selectedLevel = transient.selectedLevel,
            selectedLearningLevel = transient.selectedLearningLevel,
            selectedExamId = transient.selectedExamId,
            selectedSubject = transient.selectedSubject,
            selectedChapterId = transient.selectedChapterId,
            notesSearchQuery = transient.notesSearchQuery,
            selectedNoteCategory = transient.selectedNoteCategory,
            showBookmarkedOnly = transient.showBookmarkedOnly,
            bookmarkedNoteIds = bookmarks,
            recentNoteIds = recentNotes,
            completedChapterIds = completedChapters,
            recentChapterIds = recentChapters,
            studyTasks = tasks,
            uploadedChapters = uploaded,
            earnedPointsByChapter = pointsMap,
            gyaanMessages = transient.gyaanMessages,
            gyaanChatLanguage = transient.gyaanChatLanguage,
            gyaanChatSessions = social.gyaanChatSessions,
            activeGyaanSessionId = transient.activeGyaanSessionId,
            gyaanIsLoading = transient.gyaanIsLoading,
            gyaanErrorMessage = transient.gyaanErrorMessage,
            gyaanDraftPreview = transient.gyaanDraftPreview,
            gyaanDraftRequestedLabel = transient.gyaanDraftRequestedLabel,
            gyaanDraftNote = transient.gyaanDraftNote,
            savedAiNotes = social.savedAiNotes,
            lastTestResult = transient.lastTestResult,
            configuredRewardDuration = transient.configuredRewardDuration,
            activeRewardPass = transient.activeRewardPass,
            stories = storiesWithLikes,
            likedStoryIds = social.likedStoryIds,
            musicSearchQuery = transient.musicSearchQuery,
            selectedStoryMusic = transient.selectedStoryMusic,
            selectedMusicSegmentStartSec = transient.selectedMusicSegmentStartSec,
            selectedMusicVolumePercent = transient.selectedMusicVolumePercent,
            submittedReels = social.submittedReels,
            likedReelIds = social.likedReelIds,
            bookmarkedReelIds = social.bookmarkedReelIds,
            blockedCreators = social.blockedCreators,
            reelsFilterBoard = transient.reelsFilterBoard,
            reelsFilterLevel = transient.reelsFilterLevel,
            reelsFilterSubject = transient.reelsFilterSubject,
            reelsFilterChapterId = transient.reelsFilterChapterId,
            reelsTopicQuery = transient.reelsTopicQuery,
            pointTransactions = social.pointTransactions,
            reelUnlockSessions = social.reelUnlockSessions,
            reelRuleConfig = transient.reelRuleConfig,
            studyDisplayMode = social.studyDisplayMode,
            selectedScholarshipState = transient.selectedScholarshipState,
            scholarshipReminders = social.scholarshipReminders,
            activeFormGuideScholarshipId = transient.activeFormGuideScholarshipId,
            activeFormGuideStepIndex = transient.activeFormGuideStepIndex,
            todayStudySession = transient.todayStudySession,
            nmmsPracticeResult = transient.nmmsPracticeResult,
            inspectedCreatorProfile = transient.inspectedCreatorProfile,
            selectedVoiceGender = transient.selectedVoiceGender,
            selectedDigitalCategory = transient.selectedDigitalCategory,
            selectedDigitalLevel = transient.selectedDigitalLevel,
            completedDigitalSkillIds = p46.completedDigitalSkillIds,
            digitalSkillQuizScores = p46.digitalSkillQuizScores,
            lastDigitalLessonId = p46.lastDigitalLessonId,
            reviewedGuideIds = p46.reviewedGuideIds,
            checkedGuideDocKeys = p46.checkedGuideDocKeys,
            weakTopics = p46.weakTopics,
            learningHistory = p46.learningHistory,
            certificates = computedCertificates,
            cmsNotes = p46.cmsNotes,
            cmsMcqs = p46.cmsMcqs,
            notificationPrefs = p46.notificationPrefs,
            smartNotifications = notifications,
            adminPinConfigured = p46.adminPinConfigured,
            adminSessionUnlocked = transient.adminSessionUnlocked,
            ownerPinConfigured = p46.ownerPinConfigured,
            isOwnerUnlimitedMode = transient.isOwnerUnlimitedMode,
            redeemedSecretCodes = p46.redeemedSecretCodes,
            redeemedSecretCodeRecords = p46.redeemedSecretCodeRecords,
            ownerCustomSecretCodes = p46.ownerCustomSecretCodes,
            ownerWhatsappNumber = p46.ownerWhatsappNumber,
            secretCodeFeedback = transient.secretCodeFeedback,
            isGyaanParentTalkMode = transient.isGyaanParentTalkMode,
            gyaanNoteVariationIndex = transient.gyaanNoteVariationIndex,
            authError = transient.authError,
            statusMessage = transient.statusMessage
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SmartStudyUiState()
    )

    init {
        viewModelScope.launch {
            val restored = repository.restoreActiveStudent()
            transientState.update { state ->
                val resolvedState = restored?.state?.takeIf {
                    it.isNotBlank() && !it.contains("Demo", ignoreCase = true)
                } ?: state.selectedScholarshipState
                state.copy(
                    isLoadingSession = false,
                    activeStudent = restored,
                    selectedLevel = restored?.educationLevel ?: state.selectedLevel,
                    selectedSubject = restored?.subjects?.firstOrNull() ?: state.selectedSubject,
                    selectedScholarshipState = resolvedState
                )
            }
        }
        viewModelScope.launch {
            delay(2000)
            transientState.update { it.copy(showSplash = false) }
        }
    }

    fun dismissSplash() = transientState.update { it.copy(showSplash = false) }
    fun clearAuthError() = transientState.update { it.copy(authError = null) }
    fun clearStatusMessage() = transientState.update { it.copy(statusMessage = null) }
    fun postStatusMessage(message: String) = transientState.update { it.copy(statusMessage = message) }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch { repository.setLanguage(language) }
    }

    fun selectBoard(board: CurriculumBoard) {
        transientState.update { it.copy(selectedBoard = board) }
    }

    fun selectLearningLevel(level: LearningLevel) {
        transientState.update { it.copy(selectedLearningLevel = level) }
    }

    fun selectEducationLevel(level: EducationLevel) {
        val availableSubjects = SmartStudyCatalog.subjectsForLevel(level)
        transientState.update { state ->
            val nextSubject = if (state.selectedSubject in availableSubjects) state.selectedSubject else availableSubjects.first()
            state.copy(selectedLevel = level, selectedSubject = nextSubject)
        }
        viewModelScope.launch { repository.updateSelectedLevel(level) }
    }

    fun selectExam(examId: String) = transientState.update { it.copy(selectedExamId = examId) }
    fun selectSubject(subject: String) = transientState.update { it.copy(selectedSubject = subject) }

    fun openChapter(chapterId: String) {
        transientState.update { it.copy(selectedChapterId = chapterId) }
        viewModelScope.launch { repository.recordChapterOpened(chapterId) }
    }

    fun openNote(noteId: String) {
        viewModelScope.launch { repository.recordNoteOpened(noteId) }
    }

    fun updateNotesSearchQuery(query: String) = transientState.update { it.copy(notesSearchQuery = query) }
    fun selectNoteCategory(category: String) = transientState.update { it.copy(selectedNoteCategory = category) }
    fun toggleShowBookmarkedOnly() = transientState.update { it.copy(showBookmarkedOnly = !it.showBookmarkedOnly) }

    fun toggleBookmark(noteId: String) {
        val currentlyBookmarked = noteId in uiState.value.bookmarkedNoteIds
        viewModelScope.launch { repository.toggleBookmark(noteId, currentlyBookmarked) }
    }

    fun toggleChapterCompletion(chapterId: String) {
        val currentlyCompleted = chapterId in uiState.value.completedChapterIds
        viewModelScope.launch { repository.toggleChapterCompletion(chapterId, currentlyCompleted) }
    }

    fun uploadCustomChapter(payload: ChapterUploadPayload) {
        viewModelScope.launch {
            repository.uploadCustomChapter(payload)
            transientState.update {
                it.copy(statusMessage = "Original chapter \"${payload.titleEn}\" added to ${payload.board.label} library.")
            }
        }
    }

    fun deleteUploadedChapter(chapterId: String) {
        viewModelScope.launch {
            repository.deleteUploadedChapter(chapterId)
            transientState.update { it.copy(statusMessage = "Uploaded chapter removed.") }
        }
    }

    // --- STORIES & ONLINE MUSIC SEARCH ---
    fun createPhotoStory(payload: CreateStoryPayload) {
        if (payload.photoUri == null && payload.caption.isBlank()) {
            transientState.update { it.copy(statusMessage = "Add a photo or caption to share a Story.") }
            return
        }
        viewModelScope.launch {
            repository.createPhotoStory(uiState.value.activeStudent, payload)
            transientState.update {
                it.copy(
                    selectedStoryMusic = null,
                    selectedMusicSegmentStartSec = 0,
                    statusMessage = "Photo Story posted (automatically expires in 24 hours)."
                )
            }
        }
    }

    fun deleteOwnStory(storyId: String) {
        viewModelScope.launch {
            repository.deleteOwnStory(storyId)
            transientState.update { it.copy(statusMessage = "Story deleted.") }
        }
    }

    fun toggleStoryLike(storyId: String) {
        val liked = storyId in uiState.value.likedStoryIds
        viewModelScope.launch { repository.toggleStoryLike(storyId, liked) }
    }

    fun recordStoryView(storyId: String) {
        viewModelScope.launch { repository.recordStoryView(storyId) }
    }

    fun reportStory(storyId: String, reason: String) {
        viewModelScope.launch {
            repository.reportStory(storyId, reason)
            transientState.update { it.copy(statusMessage = "Story report logged for moderation review.") }
        }
    }

    fun purgeExpiredStories() {
        viewModelScope.launch { repository.purgeExpiredStories() }
    }

    fun updateMusicSearchQuery(query: String) {
        transientState.update { it.copy(musicSearchQuery = query) }
    }

    fun selectStoryMusic(track: MusicTrack) {
        transientState.update {
            it.copy(
                selectedStoryMusic = track,
                selectedMusicSegmentStartSec = 0,
                statusMessage = "Selected music: ${track.title} (Playback requires licensed provider integration)."
            )
        }
    }

    fun clearStoryMusic() {
        transientState.update { it.copy(selectedStoryMusic = null, selectedMusicSegmentStartSec = 0) }
    }

    fun updateMusicSegmentStart(startSec: Int) {
        transientState.update { it.copy(selectedMusicSegmentStartSec = startSec.coerceAtLeast(0)) }
    }

    fun updateMusicVolume(volumePercent: Int) {
        transientState.update { it.copy(selectedMusicVolumePercent = volumePercent.coerceIn(0, 100)) }
    }

    // --- EDUCATIONAL REELS, MODERATION & UNLOCKS ---
    fun setReelsFilters(
        board: CurriculumBoard?,
        level: EducationLevel?,
        subject: String?,
        chapterId: String?
    ) {
        transientState.update {
            it.copy(
                reelsFilterBoard = board,
                reelsFilterLevel = level,
                reelsFilterSubject = subject,
                reelsFilterChapterId = chapterId
            )
        }
    }

    fun updateReelsTopicQuery(query: String) {
        transientState.update { it.copy(reelsTopicQuery = query) }
    }

    fun submitEducationalReel(payload: SubmitReelPayload) {
        if (payload.title.isBlank() || payload.description.isBlank()) {
            transientState.update { it.copy(statusMessage = "Enter reel title and educational description.") }
            return
        }
        viewModelScope.launch {
            repository.submitEducationalReel(uiState.value.activeStudent, payload)
            transientState.update {
                it.copy(statusMessage = "Reel submitted! Status: Pending Moderation Review before public feed visibility.")
            }
        }
    }

    fun moderateReelStatus(reelId: String, status: ModerationStatus) {
        viewModelScope.launch {
            repository.moderateReelStatus(reelId, status)
            transientState.update { it.copy(statusMessage = "Moderation status updated to ${status.badgeText}.") }
        }
    }

    fun deleteSubmittedReel(reelId: String) {
        viewModelScope.launch {
            repository.deleteSubmittedReel(reelId)
            transientState.update { it.copy(statusMessage = "Submitted reel removed.") }
        }
    }

    fun toggleReelLike(reelId: String) {
        val liked = reelId in uiState.value.likedReelIds
        viewModelScope.launch { repository.toggleReelLike(reelId, liked) }
    }

    fun toggleReelBookmark(reelId: String) {
        val saved = reelId in uiState.value.bookmarkedReelIds
        viewModelScope.launch {
            repository.toggleReelBookmark(reelId, saved)
            transientState.update {
                it.copy(statusMessage = if (saved) "Removed from Saved Reels." else "Saved to My Saved Reels.")
            }
        }
    }

    fun reportReel(reelId: String, reason: String) {
        viewModelScope.launch {
            repository.reportReel(reelId, reason)
            transientState.update { it.copy(statusMessage = "Reel reported for moderation review.") }
        }
    }

    fun blockCreator(username: String) {
        viewModelScope.launch {
            repository.blockCreator(username)
            transientState.update { it.copy(statusMessage = "Blocked @$username. Their stories/reels are hidden.") }
        }
    }

    fun unblockCreator(username: String) {
        viewModelScope.launch {
            repository.unblockCreator(username)
            transientState.update { it.copy(statusMessage = "Unblocked @$username.") }
        }
    }

    fun openCreatorProfile(creatorUsername: String) {
        val currentStudent = uiState.value.activeStudent
        if (currentStudent != null && creatorUsername == currentStudent.username) {
            val myStories = uiState.value.stories.count { it.isOwnedByMe }
            val myReels = uiState.value.submittedReels.count { it.creatorUsername == currentStudent.username }
            val ach = SmartStudyCatalog.levelForPoints(uiState.value.totalEarnedPoints + uiState.value.quizPointBalance * 25)
            transientState.update {
                it.copy(
                    inspectedCreatorProfile = CreatorPublicProfile(
                        username = currentStudent.username,
                        displayName = currentStudent.displayName,
                        classLabel = if (currentStudent.showClassAndInterests) currentStudent.educationLevel.labelEn else "Hidden by privacy",
                        interests = if (currentStudent.showClassAndInterests) currentStudent.subjects.toList() else emptyList(),
                        achievementLevel = ach.titleEn,
                        points = uiState.value.quizPointBalance,
                        storyCount = myStories,
                        reelCount = myReels,
                        totalLikesReceived = uiState.value.stories.filter { it.isOwnedByMe }.sumOf { it.baseLikeCount },
                        isCurrentLearner = true,
                        isDemoCreator = currentStudent.isDemoMode
                    )
                )
            }
            return
        }

        val demoCreator = SocialReelsCatalog.demoCreatorProfiles.firstOrNull { it.username == creatorUsername }
            ?: CreatorPublicProfile(
                username = creatorUsername,
                displayName = "@$creatorUsername",
                classLabel = "Verified Student",
                interests = listOf("Science", "Mathematics"),
                achievementLevel = "Level 1 • Explorer",
                points = 0,
                storyCount = uiState.value.stories.count { it.authorUsername == creatorUsername },
                reelCount = uiState.value.allReelsCombined.count { it.creatorUsername == creatorUsername },
                totalLikesReceived = 0,
                isCurrentLearner = false,
                isDemoCreator = true
            )
        transientState.update { it.copy(inspectedCreatorProfile = demoCreator) }
    }

    fun closeCreatorProfile() {
        transientState.update { it.copy(inspectedCreatorProfile = null) }
    }

    // --- VERIFIED QUIZ WIN (+1 T POINT) & 2-T-PT = 10-MIN REEL UNLOCK ---
    fun recordVerifiedQuizMatchWin(matchId: String, chapterTitle: String, correctCount: Int, totalQuestions: Int) {
        val pts = uiState.value.reelRuleConfig.pointsPerQuizWin
        viewModelScope.launch {
            val credited = repository.awardVerifiedQuizWinPoints(
                matchId = matchId,
                points = pts,
                summary = "Quiz Win: $chapterTitle ($correctCount/$totalQuestions) (+$pts T Point)"
            )
            transientState.update {
                it.copy(
                    statusMessage = if (credited) {
                        "बधाई हो! क्विज़ जीत पर +$pts T Point जोड़ा गया।"
                    } else {
                        "डुप्लिकेट अंक अवरुद्ध: इस मैच ($matchId) के T Points पहले ही मिल चुके हैं।"
                    }
                )
            }
        }
    }

    fun tryUnlockLockedReel(reel: EducationalReel) {
        if (uiState.value.isOwnerUnlimitedMode) {
            transientState.update {
                it.copy(statusMessage = "Owner Unlimited Access सक्रिय: \"${reel.title}\" बिना T Points कटे अनलॉक है।")
            }
            return
        }
        val config = uiState.value.reelRuleConfig
        val cost = config.pointsPerLockedReel
        val durationMin = config.accessDurationMinutes
        viewModelScope.launch {
            when (repository.tryUnlockLockedReel(reel.id, reel.title, cost, durationMin)) {
                UnlockTransactionOutcome.SUCCESS -> transientState.update {
                    it.copy(statusMessage = "\"${reel.title}\" $durationMin मिनट के लिए अनलॉक (-$cost T Points)।")
                }
                UnlockTransactionOutcome.ALREADY_ACTIVE -> transientState.update {
                    it.copy(statusMessage = "अनलॉक सत्र पहले से सक्रिय है — दोबारा T Points नहीं काटे गए।")
                }
                UnlockTransactionOutcome.INSUFFICIENT_POINTS -> transientState.update {
                    it.copy(statusMessage = "अनलॉक के लिए $cost T Points चाहिए (आपका बैलेंस: ${uiState.value.quizPointBalance} T Pts)। कोई T Point नहीं कटा।")
                }
                UnlockTransactionOutcome.FAILED -> transientState.update {
                    it.copy(statusMessage = "अनलॉक सत्यापित नहीं हो सका — कोई T Point नहीं कटा।")
                }
            }
        }
    }

    fun updateAdminReelRuleConfig(pointsCost: Int, durationMinutes: Int) {
        transientState.update {
            it.copy(
                reelRuleConfig = it.reelRuleConfig.copy(
                    pointsPerLockedReel = pointsCost.coerceIn(1, 20),
                    accessDurationMinutes = durationMinutes.coerceIn(1, 60)
                ),
                statusMessage = "रील अनलॉक नियम अपडेट: $pointsCost T Points = 1 रील = $durationMinutes मिनट।"
            )
        }
    }

    // --- GYAAN AI TEACHER & NOTES GENERATOR ---
    fun setGyaanChatLanguage(language: AppLanguage) {
        transientState.update { it.copy(gyaanChatLanguage = language) }
    }

    fun dismissGyaanError() {
        transientState.update { it.copy(gyaanErrorMessage = null) }
    }

    fun startNewGyaanChat() {
        val lang = transientState.value.gyaanChatLanguage
        val welcome = when (lang) {
            AppLanguage.HINDI -> "नमस्ते! नई चर्चा शुरू हुई है। मैं GYAAN (ज्ञान) हूँ। कृपया अपना प्रश्न हिंदी या अंग्रेजी में पूछें।\n\nस्थिति: लाइव AI API अभी कनेक्ट नहीं है — यह लोकल पाठ्यक्रम पूर्वावलोकन दिखाएगा।"
            AppLanguage.ENGLISH -> "Hello! Started a new chat session. Ask any school or concept question calmly—step by step.\n\nStatus: Live AI API is not connected yet; responses below preview your local curriculum guidance."
            AppLanguage.BILINGUAL -> "नमस्ते! New chat started. Ask GYAAN (ज्ञान) in Hindi or English.\n\nStatus: Live AI API not connected yet; answers preview your local Smart Study curriculum."
        }
        transientState.update {
            it.copy(
                activeGyaanSessionId = "session_${System.currentTimeMillis()}",
                gyaanMessages = listOf(
                    GyaanChatMessage(
                        id = "gyaan_new_${System.currentTimeMillis()}",
                        isFromStudent = false,
                        text = welcome,
                        isSystemNotice = true
                    )
                ),
                gyaanErrorMessage = null
            )
        }
    }

    fun selectGyaanSession(session: GyaanChatSession) {
        transientState.update {
            it.copy(
                activeGyaanSessionId = session.id,
                gyaanChatLanguage = session.language,
                gyaanMessages = session.messages,
                gyaanErrorMessage = null
            )
        }
    }

    fun deleteGyaanSession(sessionId: String) {
        viewModelScope.launch {
            repository.deleteGyaanChatSession(sessionId)
            if (transientState.value.activeGyaanSessionId == sessionId) {
                startNewGyaanChat()
            }
        }
    }

    fun toggleGyaanParentTalkMode() {
        val next = !transientState.value.isGyaanParentTalkMode
        transientState.update {
            it.copy(
                isGyaanParentTalkMode = next,
                statusMessage = if (next) {
                    "अभिभावक संवाद मोड (Parent Talk Mode) सक्रिय — GYAAN अब मम्मी-पापा से सम्मानपूर्वक बात करेगा।"
                } else {
                    "सामान्य विद्यार्थी ट्यूटर मोड सक्रिय।"
                }
            )
        }
        if (next) {
            sendGyaanQuestion("मम्मी-पापा से बात करें — पढ़ाई की प्रगति बताएं (Talk to Parents)")
        }
    }

    fun sendGyaanQuestion(questionText: String) {
        val clean = questionText.trim()
        if (clean.isBlank()) {
            transientState.update { it.copy(gyaanErrorMessage = "कृपया भेजने से पहले हिंदी या अंग्रेजी में अपना प्रश्न लिखें।") }
            return
        }
        val studentMsg = GyaanChatMessage(
            id = "u_${System.currentTimeMillis()}",
            isFromStudent = true,
            text = clean
        )
        transientState.update { state ->
            state.copy(
                gyaanMessages = state.gyaanMessages + studentMsg,
                gyaanIsLoading = true,
                gyaanErrorMessage = null
            )
        }

        viewModelScope.launch {
            delay(180)
            val currentState = uiState.value
            val chatLang = transientState.value.gyaanChatLanguage
            val matchedChapter = findBestMatchingChapter(clean, currentState.allAvailableChapters)
                ?: currentState.activeChapter
            val levelMaterial = matchedChapter.levelMaterials[currentState.selectedLearningLevel]
                ?: matchedChapter.levelMaterials.values.firstOrNull()

            val replyText = buildStructuredTutorPreview(
                question = clean,
                lang = chatLang,
                chapter = matchedChapter,
                material = levelMaterial,
                learningLevel = currentState.selectedLearningLevel,
                followUpMode = null,
                snapshot = currentState
            )
            val replyMsg = GyaanChatMessage(
                id = "g_${System.currentTimeMillis() + 1}",
                isFromStudent = false,
                text = replyText,
                isSystemNotice = true
            )
            val updatedMessages = transientState.value.gyaanMessages + replyMsg
            val sessionId = transientState.value.activeGyaanSessionId
            val title = updatedMessages.firstOrNull { it.isFromStudent }?.text?.take(36) ?: "Study Session"
            val session = GyaanChatSession(
                id = sessionId,
                title = title,
                language = chatLang,
                messages = updatedMessages,
                updatedAtMillis = System.currentTimeMillis()
            )
            repository.upsertGyaanChatSession(session)
            transientState.update { state ->
                state.copy(
                    gyaanMessages = updatedMessages,
                    gyaanIsLoading = false
                )
            }
        }
    }

    fun sendGyaanFollowUp(followUpType: String) {
        val lastStudentQ = transientState.value.gyaanMessages.lastOrNull { it.isFromStudent }?.text
        val chatLang = transientState.value.gyaanChatLanguage
        val followPrompt = when (followUpType) {
            "SIMPLER" -> if (chatLang == AppLanguage.HINDI) "इसे और भी सरल भाषा में समझाइए।" else "Explain this even more simply."
            "EXAMPLES" -> if (chatLang == AppLanguage.HINDI) "इसके 2 दैनिक जीवन के उदाहरण दीजिए।" else "Give 2 clear everyday examples for this."
            else -> if (chatLang == AppLanguage.HINDI) "मुख्य बिंदु और परीक्षा टिप्स संक्षेप में बताइए।" else "Summarize the key points and exam tips."
        }
        val studentMsg = GyaanChatMessage(
            id = "u_fu_${System.currentTimeMillis()}",
            isFromStudent = true,
            text = followPrompt
        )
        transientState.update {
            it.copy(
                gyaanMessages = it.gyaanMessages + studentMsg,
                gyaanIsLoading = true,
                gyaanErrorMessage = null
            )
        }
        viewModelScope.launch {
            delay(200)
            val currentState = uiState.value
            val matchedChapter = if (lastStudentQ != null) {
                findBestMatchingChapter(lastStudentQ, currentState.allAvailableChapters) ?: currentState.activeChapter
            } else {
                currentState.activeChapter
            }
            val levelMaterial = matchedChapter.levelMaterials[currentState.selectedLearningLevel]
                ?: matchedChapter.levelMaterials.values.firstOrNull()
            val replyText = buildStructuredTutorPreview(
                question = lastStudentQ ?: matchedChapter.titleEn,
                lang = chatLang,
                chapter = matchedChapter,
                material = levelMaterial,
                learningLevel = currentState.selectedLearningLevel,
                followUpMode = followUpType,
                snapshot = currentState
            )
            val replyMsg = GyaanChatMessage(
                id = "g_fu_${System.currentTimeMillis() + 1}",
                isFromStudent = false,
                text = replyText,
                isSystemNotice = true
            )
            val updatedMessages = transientState.value.gyaanMessages + replyMsg
            val session = GyaanChatSession(
                id = transientState.value.activeGyaanSessionId,
                title = updatedMessages.firstOrNull { it.isFromStudent }?.text?.take(36) ?: "Study Session",
                language = chatLang,
                messages = updatedMessages,
                updatedAtMillis = System.currentTimeMillis()
            )
            repository.upsertGyaanChatSession(session)
            transientState.update { it.copy(gyaanMessages = updatedMessages, gyaanIsLoading = false) }
        }
    }

    private fun findBestMatchingChapter(query: String, chapters: List<SyllabusChapter>): SyllabusChapter? {
        val q = query.lowercase()
        return chapters.firstOrNull { ch ->
            q.contains(ch.titleEn.lowercase()) ||
                q.contains(ch.titleHi.lowercase()) ||
                ch.topics.any { t -> q.contains(t.titleEn.lowercase().substringBefore(" ")) } ||
                (q.contains("force") || q.contains("pressure") || q.contains("बल") || q.contains("दाब")) && ch.id == "ch_sci_force" ||
                (q.contains("light") || q.contains("reflection") || q.contains("eye") || q.contains("प्रकाश")) && ch.id == "ch_sci_light" ||
                (q.contains("quadratic") || q.contains("discriminant") || q.contains("trig") || q.contains("द्विघात")) && ch.id == "ch_math_quad" ||
                (q.contains("cyclone") || q.contains("wind") || q.contains("चक्रवात")) && ch.id == "ch_sci_weather_7" ||
                (q.contains("heat") || q.contains("conduction") || q.contains("convection") || q.contains("ऊष्मा")) && ch.id == "ch_sci_nutrition_7" ||
                (q.contains("linear") || q.contains("rational") || q.contains("रैखिक")) && ch.id == "ch_math_linear" ||
                (q.contains("constitution") || q.contains("preamble") || q.contains("संविधान")) && ch.id == "ch_sst_constitution"
        }
    }

    private fun buildStructuredTutorPreview(
        question: String,
        lang: AppLanguage,
        chapter: SyllabusChapter,
        material: com.example.data.model.ChapterLevelMaterial?,
        learningLevel: LearningLevel,
        followUpMode: String?,
        snapshot: SmartStudyUiState
    ): String {
        val qLower = question.lowercase()
        val parentRequested = snapshot.isGyaanParentTalkMode || (
            followUpMode == null && (
                qLower.contains("mummy") || qLower.contains("papa") || qLower.contains("parent") ||
                    qLower.contains("mother") || qLower.contains("father") || qLower.contains("guardian") ||
                    qLower.contains("मम्मी") || qLower.contains("पापा") || qLower.contains("माता") ||
                    qLower.contains("पिता") || qLower.contains("अभिभावक") || qLower.contains("माँ")
                )
            )
        if (parentRequested) {
            return buildParentTalkReply(snapshot = snapshot, lang = lang)
        }

        val isScholarshipQuery = followUpMode == null && (
            qLower.contains("scholarship") ||
                qLower.contains("nmms") ||
                qLower.contains("bihar") ||
                qLower.contains("form") ||
                qLower.contains("protsahan") ||
                qLower.contains("medhasoft") ||
                qLower.contains("छात्रवृत्ति") ||
                qLower.contains("बिहार") ||
                qLower.contains("फॉर्म") ||
                qLower.contains("योजना")
            )
        if (isScholarshipQuery) {
            return buildScholarshipTutorReply(question, lang)
        }

        val matchedDigitalLesson = if (followUpMode == null) DigitalSkillsCatalog.findBestLessonForQuery(question) else null
        if (matchedDigitalLesson != null && (
                qLower.contains("word") || qLower.contains("excel") || qLower.contains("powerpoint") ||
                    qLower.contains("laptop") || qLower.contains("computer") || qLower.contains("keyboard") ||
                    qLower.contains("mouse") || qLower.contains("windows") || qLower.contains("email") ||
                    qLower.contains("browser") || qLower.contains("cyber") || qLower.contains("cloud") ||
                    qLower.contains("folder") || qLower.contains("coding") || qLower.contains("कंप्यूटर") ||
                    qLower.contains("लैपटॉप") || qLower.contains("एक्सेल") || qLower.contains("वर्ड") ||
                    qLower.contains("ईमेल") || qLower.contains("साइबर") || qLower.contains("फ़ोल्डर")
                )
        ) {
            return buildString {
                appendLine("[GYAAN डिजिटल मित्र • सरल व्याख्या]")
                appendLine("शाबाश! आपने बहुत उपयोगी डिजिटल कौशल पूछा है — \"${matchedDigitalLesson.titleHi}\"। आइए इसे आसान भाषा में सीखते हैं:")
                appendLine()
                appendLine("आसान समझ:")
                appendLine(matchedDigitalLesson.easyExplanationHi)
                appendLine()
                appendLine("चरण-दर-चरण अभ्यास:")
                matchedDigitalLesson.stepByStepHi.forEach { appendLine("• $it") }
                appendLine()
                appendLine("दैनिक उदाहरण: ${matchedDigitalLesson.practicalExamplesHi.firstOrNull().orEmpty()}")
                appendLine("टिप: अगर चाहें तो 'Gyaan Notes Generator' से आप इसके PDF, Excel या PPT नोट्स भी बना सकते हैं!")
            }.trim()
        }

        val qas = SmartStudyCatalog.qaForChapter(chapter.id)
        val firstQa = qas.firstOrNull()
        val header = when (lang) {
            AppLanguage.HINDI -> "[GYAAN दोस्ताना शिक्षक • लोकल पाठ्यक्रम (Live Cloud AI API सक्रिय नहीं)]\nशाबाश! बहुत बढ़िया सवाल पूछा है। बिल्कुल चिंता न करें — आइए इसे एक दोस्त की तरह आसान और शांत तरीके से समझते हैं:"
            AppLanguage.ENGLISH -> "[GYAAN Friendly Tutor • Local Curriculum (Live Cloud AI API Not Connected)]\nGreat question! Don't worry at all — let's understand this together step-by-step like a friendly study buddy:"
            AppLanguage.BILINGUAL -> "[GYAAN Friendly Tutor • लोकल पाठ्यक्रम (Live Cloud AI API सक्रिय नहीं)]\nबहुत बढ़िया सवाल! Let's understand this calmly with an easy real-life approach:"
        }

        val body = when (followUpMode) {
            "SIMPLER" -> buildString {
                appendLine("आसान भाषा में पहला कदम (${learningLevel.titleEn}):")
                appendLine(material?.simpleExplanation ?: chapter.introductionEn)
                if (lang != AppLanguage.ENGLISH) {
                    appendLine("\nदिल से समझिए: ${chapter.introductionHi}")
                }
                appendLine("\nछोटा उदाहरण: ${material?.examples?.firstOrNull() ?: chapter.topics.firstOrNull()?.summaryEn.orEmpty()}")
            }
            "EXAMPLES" -> buildString {
                appendLine("रोज़मर्रा के मज़ेदार उदाहरण (${chapter.titleEn}):")
                (material?.examples ?: listOf(chapter.introductionEn)).forEachIndexed { idx, ex ->
                    appendLine("${idx + 1}. $ex")
                }
                if (firstQa != null && lang != AppLanguage.ENGLISH) {
                    appendLine("\nपरीक्षा में कैसे लिखें: ${firstQa.answerHi}")
                }
            }
            "KEY_POINTS" -> buildString {
                appendLine("याद रखने लायक मुख्य बिंदु (Quick Revision Points):")
                (material?.importantPoints ?: chapter.learningObjectives).forEach { pt ->
                    appendLine("• $pt")
                }
                if (material?.definitionsAndRules?.isNotEmpty() == true) {
                    appendLine("\nगोल्डन रूल: ${material.definitionsAndRules.first()}")
                }
            }
            else -> buildString {
                appendLine("अध्याय संदर्भ: ${chapter.titleHi} / ${chapter.titleEn} • ${learningLevel.titleEn}")
                appendLine()
                appendLine("1. मुख्य बात सरल शब्दों में:")
                appendLine(material?.simpleExplanation ?: chapter.introductionEn)
                if (lang != AppLanguage.ENGLISH) {
                    appendLine("सरल हिंदी सार: ${chapter.introductionHi}")
                }
                appendLine()
                appendLine("2. ज़रूरी नियम व रोज़मर्रा का उदाहरण:")
                appendLine("• मुख्य नियम: ${material?.definitionsAndRules?.firstOrNull() ?: chapter.studyMaterialSections.firstOrNull().orEmpty()}")
                appendLine("• आसान उदाहरण: ${material?.examples?.firstOrNull() ?: chapter.topics.firstOrNull()?.summaryEn.orEmpty()}")
                if (firstQa != null) {
                    appendLine()
                    appendLine("3. खुद को जांचें (छोटा अभ्यास):")
                    appendLine(if (lang == AppLanguage.HINDI) firstQa.questionHi else firstQa.questionEn)
                }
                appendLine()
                appendLine("आपका प्रश्न: \"$question\"")
                appendLine("अतिरिक्त सुझाव: नीचे दिए 'Explain Simpler', 'Give Examples', या 'Notes Generator (PDF / Excel / PPT)' का नि:शुल्क उपयोग करें!")
            }
        }
        return "$header\n\n$body".trim()
    }

    fun buildParentTalkReply(snapshot: SmartStudyUiState, lang: AppLanguage): String {
        val studentLabel = snapshot.activeStudent?.displayName?.ifBlank { "विद्यार्थी" } ?: "विद्यार्थी"
        val classLabel = snapshot.activeStudent?.educationLevel?.labelHi ?: snapshot.selectedLevel.labelHi
        val chaptersDone = snapshot.completedChapterIds.size
        val skillsDone = snapshot.completedDigitalSkillIds.size
        val tasksDone = snapshot.studyTasks.count { it.isCompleted }
        val tasksPending = snapshot.studyTasks.count { !it.isCompleted }
        val weakTopicSummary = snapshot.weakTopics.take(3).joinToString(", ") { it.topicTag }
            .ifBlank { "अभी कोई कमज़ोर विषय दर्ज नहीं — नियमित अभ्यास अच्छा चल रहा है" }
        val pointsText = if (snapshot.isOwnerUnlimitedMode) {
            "Owner Unlimited Mode (∞)"
        } else {
            "${snapshot.quizPointBalance} T Points (अभ्यास स्कोर: ${snapshot.totalEarnedPoints} XP)"
        }

        return if (lang == AppLanguage.ENGLISH) {
            buildString {
                appendLine("[GYAAN Parent Connect • Respectful Progress Briefing]")
                appendLine("Namaste Respected Parents Ji! I am GYAAN, $studentLabel's study companion on Smart Study.")
                appendLine()
                appendLine("Here is an honest summary of $studentLabel's learning on this device ($classLabel):")
                appendLine("• Chapters Completed: $chaptersDone")
                appendLine("• T Points & Study Score: $pointsText")
                appendLine("• Digital Skills Finished: $skillsDone lessons")
                appendLine("• Study Planner Tasks: $tasksDone completed, $tasksPending pending")
                appendLine("• Focus Areas for Gentle Revision: $weakTopicSummary")
                appendLine()
                appendLine("Guidance for Home Support: Please encourage $studentLabel with praise for effort rather than marks pressure, and review 1 short topic together for 15–20 minutes daily.")
                appendLine("(Privacy Note: Account passwords, phone/contact info, and private details are never shared here.)")
            }.trim()
        } else {
            buildString {
                appendLine("[GYAAN अभिभावक संवाद (Parent Talk Mode) • विनम्र प्रगति विवरण]")
                appendLine("आदरणीय माता-पिता जी, सादर नमस्ते! मैं GYAAN (ज्ञान), Smart Study ऐप में $studentLabel का अध्ययन साथी हूँ।")
                appendLine()
                appendLine("$classLabel के लिए इस डिवाइस पर $studentLabel की पढ़ाई की वर्तमान स्थिति:")
                appendLine("• पूर्ण किए गए अध्याय: $chaptersDone")
                appendLine("• अर्जित T Points एवं अभ्यास अंक: $pointsText")
                appendLine("• पूर्ण डिजिटल कौशल पाठ: $skillsDone")
                appendLine("• स्टडी प्लानर कार्य: $tasksDone पूर्ण, $tasksPending शेष")
                appendLine("• दोहराने योग्य मुख्य विषय: $weakTopicSummary")
                appendLine()
                appendLine("अभिभावकों के लिए स्नेहपूर्ण सुझाव:")
                appendLine("• कृपया अंकों के दबाव के बिना बच्चों के रोज़ाना प्रयास की सराहना करें।")
                appendLine("• रोज़ 15–20 मिनट एक छोटा अध्याय या क्विज़ साथ बैठकर सुनना आत्मविश्वास बढ़ाता है।")
                appendLine("(गोपनीयता सुरक्षा: यहाँ पासवर्ड, मोबाइल नंबर या कोई निजी खाता विवरण साझा नहीं किया जाता।)")
            }.trim()
        }
    }

    private fun buildScholarshipTutorReply(question: String, lang: AppLanguage): String {
        val currentState = uiState.value
        val qLower = question.lowercase()
        val matchedState = SmartStudyCatalog.indianStates.firstOrNull { st ->
            qLower.contains(st.lowercase())
        } ?: currentState.selectedScholarshipState
        val level = when {
            qLower.contains("class 8") || qLower.contains("8th") || qLower.contains("कक्षा 8") || qLower.contains("nmms") -> EducationLevel.CLASS_8
            qLower.contains("class 10") || qLower.contains("10th") || qLower.contains("matric") || qLower.contains("कक्षा 10") -> EducationLevel.CLASS_10
            qLower.contains("class 12") || qLower.contains("12th") || qLower.contains("inter") || qLower.contains("कक्षा 12") -> EducationLevel.CLASS_12
            qLower.contains("college") || qLower.contains("ug") || qLower.contains("pg") || qLower.contains("स्नातक") -> EducationLevel.COLLEGE_UG
            else -> currentState.selectedLevel
        }
        val items = AdvanceLearningCatalog.filterScholarships(matchedState, level)
        return buildString {
            if (lang == AppLanguage.HINDI) {
                appendLine("[ज्ञान छात्रवृत्ति मार्गदर्शन • सटीक तिथियाँ आधिकारिक पोर्टल पर देखें]")
                appendLine("$matchedState (${level.labelHi}) के लिए प्रमुख छात्रवृत्ति और परीक्षा जानकारी:")
            } else {
                appendLine("[GYAAN Scholarship Guide • Check Official Portals for Final Dates]")
                appendLine("Upcoming & annual scholarship cycles for $matchedState (${level.labelEn}):")
            }
            appendLine()
            items.take(3).forEachIndexed { idx, s ->
                appendLine("${idx + 1}. ${s.titleEn} (${s.titleHi})")
                appendLine("   • Status: ${s.statusBadge}")
                appendLine("   • Cycle: ${if (lang == AppLanguage.HINDI) s.expectedWindowHi else s.expectedWindowEn}")
                appendLine("   • Docs Needed: ${s.requiredDocuments.take(3).joinToString(", ")}")
                appendLine("   • Official Portal: ${s.officialPortalUrl}")
                appendLine()
            }
            appendLine("Important Honesty & Safety Note:")
            appendLine("• Exact official closing dates are NOT finalized until published on the government portal above.")
            appendLine("• Open 'Scholarships & Forms' to set an opt-in gentle reminder or launch the calm Step-by-Step Form Filling Guide.")
            appendLine("• Never share passwords, OTPs, or private Aadhaar/bank info in chat.")
        }.trim()
    }

    fun clearGyaanChat() {
        startNewGyaanChat()
    }

    fun submitGyaanNotesRequest(
        methodLabel: String,
        promptText: String,
        board: CurriculumBoard,
        level: EducationLevel,
        examName: String,
        subject: String,
        chapterId: String,
        chapterTitle: String,
        topic: String,
        learningLevel: LearningLevel,
        language: AppLanguage,
        contentType: GyaanContentType,
        regenerateVariation: Boolean = false
    ) {
        val nextVariation = if (regenerateVariation) transientState.value.gyaanNoteVariationIndex + 1 else 0
        val cleanPrompt = promptText.trim()
        val effectiveTopic = topic.trim().ifBlank { "Core Concepts" }
        val resolvedChapter = uiState.value.allAvailableChapters.firstOrNull {
            it.id == chapterId || it.titleEn.equals(chapterTitle.trim(), ignoreCase = true)
        }
        val levelMat = resolvedChapter?.levelMaterials?.get(learningLevel)
            ?: resolvedChapter?.levelMaterials?.values?.firstOrNull()
        val chapterQas = resolvedChapter?.let { SmartStudyCatalog.qaForChapter(it.id) }.orEmpty()

        val variationStyleLabel = when (nextVariation % 3) {
            1 -> if (language == AppLanguage.HINDI) "दैनिक उदाहरण आधारित संस्करण #${nextVariation + 1}" else "Real-Life Focus Variation #${nextVariation + 1}"
            2 -> if (language == AppLanguage.HINDI) "त्वरित परीक्षा स्मरण संस्करण #${nextVariation + 1}" else "Quick Memory & Exam Formula Edition #${nextVariation + 1}"
            else -> ""
        }

        val introText = when {
            resolvedChapter != null && language == AppLanguage.HINDI ->
                "${resolvedChapter.introductionHi}\n(अनुरोध: ${cleanPrompt.ifBlank { effectiveTopic }}${if (variationStyleLabel.isNotBlank()) " • $variationStyleLabel" else ""})"
            resolvedChapter != null ->
                "${resolvedChapter.introductionEn}\nFocus Request: ${cleanPrompt.ifBlank { effectiveTopic }} ($methodLabel${if (variationStyleLabel.isNotBlank()) " • $variationStyleLabel" else ""})"
            else ->
                "Structured study note draft for ${board.label} • ${level.labelEn} • $examName • $subject ($chapterTitle — $effectiveTopic). Focus: ${cleanPrompt.ifBlank { contentType.labelEn }}."
        }

        val simpleExp = when {
            levelMat != null && language == AppLanguage.HINDI ->
                "${levelMat.simpleExplanation}\nसरल हिंदी मार्गदर्शन (${learningLevel.titleHi}): ${resolvedChapter?.titleHi ?: chapterTitle} के मूल विचार को रोज़मर्रा के उदाहरण से समझें।${if (nextVariation > 0) " (संस्करण ${nextVariation + 1}: पहले कारण पूछें, फिर उदाहरण से नियम जोड़ें)" else ""}"
            levelMat != null ->
                levelMat.simpleExplanation + if (nextVariation > 0) " (Variation ${nextVariation + 1}: Connect concept -> formula -> real-world check)" else ""
            else -> "${learningLevel.titleEn}: Break $effectiveTopic into simple cause-and-effect steps first, then link formal terms and formulas."
        }

        val definitions = (levelMat?.definitionsAndRules ?: listOf("$effectiveTopic: Write standard definition cleanly with units/conditions."))
            .let { list -> if (nextVariation % 2 == 1 && list.size > 1) list.reversed() else list }
            .take(3)
        val rules = resolvedChapter?.studyMaterialSections
            ?: listOf("Identify given data, state the governing rule clearly, and verify units/sign.")
        val examples = (levelMat?.examples ?: listOf("Worked example for $effectiveTopic (${learningLevel.titleEn})."))
            .let { list -> if (nextVariation > 0 && list.size > 1) list.drop(1) + list.first() else list }
        val importantPts = levelMat?.importantPoints
            ?: listOf("Revise key terms before taking the Chapter Test.")
        val qaPairs = if (chapterQas.isNotEmpty()) {
            val rotated = if (nextVariation > 0 && chapterQas.size > 2) chapterQas.drop(nextVariation % chapterQas.size) + chapterQas.take(nextVariation % chapterQas.size) else chapterQas
            rotated.take(3).map { qa ->
                val q = if (language == AppLanguage.HINDI) "प्र: ${qa.questionHi}" else "Q: ${qa.questionEn}"
                val a = if (language == AppLanguage.HINDI) "उ: ${qa.answerHi}" else "A: ${qa.answerEn}"
                q to a
            }
        } else {
            levelMat?.questionsAndAnswers ?: listOf("Q: Summarize $effectiveTopic in 2 lines." to simpleExp)
        }
        val practice = levelMat?.practicePrompts
            ?: listOf("Solve 3 MCQs and 1 short-answer question on $effectiveTopic.")

        val noteTitle = "${contentType.labelEn}: ${chapterTitle.ifBlank { subject }} ($effectiveTopic)" +
            if (nextVariation > 0) " [v${nextVariation + 1}]" else ""
        val structuredNote = SavedAiNote(
            id = "ainote_${UUID.randomUUID().toString().take(8)}",
            title = noteTitle,
            board = board,
            educationLevel = level,
            examName = examName,
            subject = subject,
            chapterId = resolvedChapter?.id ?: chapterId,
            chapterTitle = chapterTitle.ifBlank { resolvedChapter?.titleEn ?: subject },
            topic = effectiveTopic,
            learningLevel = learningLevel,
            language = language,
            contentType = contentType,
            introSection = introText,
            simpleExplanation = simpleExp,
            definitionsSection = definitions,
            rulesAndFactsSection = rules,
            examplesSection = examples,
            importantPointsSection = importantPts,
            qaSection = qaPairs,
            practiceSection = practice,
            isBookmarked = false,
            isDemoPreview = true,
            createdAtMillis = System.currentTimeMillis()
        )

        transientState.update {
            it.copy(
                gyaanNoteVariationIndex = nextVariation,
                gyaanDraftRequestedLabel = "${contentType.labelEn} • ${board.label} ${level.labelEn} • ${learningLevel.titleEn} (Unlimited Free)",
                gyaanDraftNote = structuredNote,
                gyaanDraftPreview = structuredNote.toFormattedText(),
                statusMessage = if (regenerateVariation) {
                    "नया नोट संस्करण #${nextVariation + 1} तैयार! बिना किसी सीमा के PDF / Excel / PPT निर्यात करें।"
                } else {
                    "असीमित निःशुल्क नोट्स तैयार (${learningLevel.titleEn})। Save, PDF, Excel या PPT निर्यात करें।"
                }
            )
        }
    }

    fun saveCurrentGyaanNote(bookmarked: Boolean = false) {
        val current = transientState.value.gyaanDraftNote
        val editedText = transientState.value.gyaanDraftPreview
        if (current == null && editedText.isBlank()) {
            transientState.update { it.copy(statusMessage = "Prepare or write notes first before saving.") }
            return
        }
        val toSave = (current ?: SavedAiNote(
            id = "ainote_${UUID.randomUUID().toString().take(8)}",
            title = transientState.value.gyaanDraftRequestedLabel.ifBlank { "Custom Study Note" },
            board = uiState.value.selectedBoard,
            educationLevel = uiState.value.selectedLevel,
            examName = "School & Board Exams",
            subject = uiState.value.selectedSubject,
            chapterId = uiState.value.activeChapter.id,
            chapterTitle = uiState.value.activeChapter.titleEn,
            topic = "Custom Notes",
            learningLevel = uiState.value.selectedLearningLevel,
            language = uiState.value.currentLanguage,
            contentType = GyaanContentType.CHAPTER_NOTES,
            introSection = editedText,
            simpleExplanation = editedText,
            definitionsSection = emptyList(),
            rulesAndFactsSection = emptyList(),
            examplesSection = emptyList(),
            importantPointsSection = emptyList(),
            qaSection = emptyList(),
            practiceSection = emptyList(),
            isBookmarked = bookmarked,
            isDemoPreview = true
        )).let { base ->
            if (bookmarked) base.copy(isBookmarked = true) else base
        }

        viewModelScope.launch {
            repository.saveAiNote(toSave)
            transientState.update {
                it.copy(
                    gyaanDraftNote = toSave,
                    statusMessage = if (bookmarked) "Note saved & bookmarked locally!" else "Note saved locally to Notes Library."
                )
            }
        }
    }

    fun toggleSavedAiNoteBookmark(noteId: String) {
        viewModelScope.launch {
            repository.toggleSavedAiNoteBookmark(noteId)
            val currentDraft = transientState.value.gyaanDraftNote
            if (currentDraft?.id == noteId) {
                transientState.update { it.copy(gyaanDraftNote = currentDraft.copy(isBookmarked = !currentDraft.isBookmarked)) }
            }
        }
    }

    fun deleteSavedAiNote(noteId: String) {
        viewModelScope.launch {
            repository.deleteSavedAiNote(noteId)
            transientState.update { it.copy(statusMessage = "Saved note removed.") }
        }
    }

    fun updateGyaanDraftText(updated: String) {
        transientState.update { it.copy(gyaanDraftPreview = updated) }
    }

    fun exportGyaanDraftPdf(onReady: (File?) -> Unit) {
        val text = transientState.value.gyaanDraftPreview
        if (text.isBlank()) {
            transientState.update { it.copy(statusMessage = "Generate or write a draft preview first before exporting PDF.") }
            onReady(null)
            return
        }
        val cleanText = if (uiState.value.studyDisplayMode == StudyDisplayMode.BLACK_AND_WHITE) {
            text
        } else {
            text
        }
        viewModelScope.launch {
            val file = withContext(Dispatchers.IO) {
                try {
                    val doc = PdfDocument()
                    val titlePaint = Paint().apply {
                        textSize = 15f
                        isFakeBoldText = true
                        color = android.graphics.Color.BLACK
                    }
                    val bodyPaint = Paint().apply {
                        textSize = 10.5f
                        color = android.graphics.Color.BLACK
                    }
                    var pageNum = 1
                    var page = doc.startPage(PdfDocument.PageInfo.Builder(595, 842, pageNum).create())
                    var canvas = page.canvas
                    var y = 48f
                    canvas.drawText("Smart Study — Study Sheet (${uiState.value.studyDisplayMode.labelEn})", 40f, y, titlePaint)
                    y += 26f

                    val wrappedLines = cleanText.lines().flatMap { line ->
                        if (line.length <= 78) listOf(line) else line.chunked(78)
                    }
                    wrappedLines.forEach { line ->
                        if (y > 795f) {
                            doc.finishPage(page)
                            pageNum += 1
                            page = doc.startPage(PdfDocument.PageInfo.Builder(595, 842, pageNum).create())
                            canvas = page.canvas
                            y = 48f
                        }
                        canvas.drawText(line, 40f, y, bodyPaint)
                        y += 16f
                    }
                    doc.finishPage(page)
                    val outDir = File(getApplication<Application>().cacheDir, "pdfs").apply { mkdirs() }
                    val outFile = File(outDir, "smart_study_gyaan_notes.pdf")
                    FileOutputStream(outFile).use { stream -> doc.writeTo(stream) }
                    doc.close()
                    outFile
                } catch (_: Exception) {
                    null
                }
            }
            transientState.update {
                it.copy(
                    statusMessage = if (file != null) {
                        "Ink-ready PDF saved locally: ${file.name}"
                    } else {
                        "Could not create PDF file."
                    }
                )
            }
            onReady(file)
        }
    }

    fun exportGyaanExcelCsv(onReady: (File?) -> Unit) {
        val note = transientState.value.gyaanDraftNote
        val text = transientState.value.gyaanDraftPreview
        val slides = transientState.value.todayStudySession?.slides.orEmpty()
        if (note == null && text.isBlank() && slides.isEmpty()) {
            transientState.update { it.copy(statusMessage = "Excel शीट बनाने से पहले कृपया नोट्स तैयार करें।") }
            onReady(null)
            return
        }
        viewModelScope.launch {
            val file = withContext(Dispatchers.IO) {
                try {
                    val outDir = File(getApplication<Application>().cacheDir, "exports")
                    GyaanDocumentExporter.writeExcelCsvFile(
                        outDir = outDir,
                        filePrefix = "smart_study_notes",
                        note = note,
                        fallbackDraftText = text,
                        slides = slides
                    )
                } catch (_: Exception) {
                    null
                }
            }
            transientState.update {
                it.copy(
                    statusMessage = if (file != null) {
                        "Excel शीट (.csv) तैयार: ${file.name}"
                    } else {
                        "Excel फ़ाइल बनाने में समस्या हुई।"
                    }
                )
            }
            onReady(file)
        }
    }

    fun exportGyaanPptx(onReady: (File?) -> Unit) {
        val note = transientState.value.gyaanDraftNote
        val text = transientState.value.gyaanDraftPreview
        val slides = transientState.value.todayStudySession?.slides.orEmpty()
        if (note == null && text.isBlank() && slides.isEmpty()) {
            transientState.update { it.copy(statusMessage = "PPT स्लाइड्स बनाने से पहले कृपया नोट्स या स्लाइड्स तैयार करें।") }
            onReady(null)
            return
        }
        viewModelScope.launch {
            val file = withContext(Dispatchers.IO) {
                try {
                    val outDir = File(getApplication<Application>().cacheDir, "exports")
                    GyaanDocumentExporter.writePptxFile(
                        outDir = outDir,
                        filePrefix = "smart_study_deck",
                        note = note,
                        fallbackDraftText = text,
                        existingSlides = slides
                    )
                } catch (_: Exception) {
                    null
                }
            }
            transientState.update {
                it.copy(
                    statusMessage = if (file != null) {
                        "PowerPoint प्रेजेंटेशन (.pptx) तैयार: ${file.name}"
                    } else {
                        "PPT फ़ाइल बनाने में समस्या हुई।"
                    }
                )
            }
            onReady(file)
        }
    }

    // --- BLACK & WHITE / COLORFUL STUDY DISPLAY MODE ---
    fun setStudyDisplayMode(mode: StudyDisplayMode) {
        viewModelScope.launch {
            repository.setStudyDisplayMode(mode)
            transientState.update {
                it.copy(statusMessage = "${mode.labelEn} (${mode.labelHi}) enabled.")
            }
        }
    }

    // --- TODAY'S STUDY GENERATOR (QUIZ OR CHAPTER NOTES + PPT SLIDES) ---
    fun generateTodayStudyPlan(userQuery: String, requestKind: TodayGoalRequestKind) {
        val clean = userQuery.trim().ifBlank { "Science: Force and Pressure Chapter + Slides" }
        val qLower = clean.lowercase()
        val resolvedKind = when (requestKind) {
            TodayGoalRequestKind.AUTO -> {
                val wantsQuiz = qLower.contains("quiz") || qLower.contains("test") || qLower.contains("mcq") ||
                    qLower.contains("nmms") || qLower.contains("reasoning") || qLower.contains("mat") ||
                    qLower.contains("sat") || qLower.contains("क्विज़") || qLower.contains("टेस्ट") ||
                    qLower.contains("गणित") || qLower.contains("अभ्यास")
                if (wantsQuiz) TodayGoalRequestKind.QUIZ_TEST else TodayGoalRequestKind.CHAPTER_NOTES_AND_PPT
            }
            else -> requestKind
        }

        val currentState = uiState.value
        val matchedChapter = findBestMatchingChapter(clean, currentState.allAvailableChapters)
            ?: currentState.activeChapter

        if (resolvedKind == TodayGoalRequestKind.QUIZ_TEST) {
            val isNmmsReasoning = qLower.contains("nmms") || qLower.contains("reasoning") || qLower.contains("mat") || qLower.contains("तर्क")
            val isMath = qLower.contains("math") || qLower.contains("equation") || qLower.contains("quadratic") || qLower.contains("गणित")
            val quizQuestions: List<McqQuestion> = when {
                isNmmsReasoning -> AdvanceLearningCatalog.nmmsQuestionBank
                    .filter { it.paperSection == com.example.data.model.NmmsPaperSection.MAT }
                    .map { it.question }
                isMath -> {
                    val mathChapters = currentState.allAvailableChapters.filter { it.subject.equals("Mathematics", ignoreCase = true) }
                    mathChapters.flatMap { SmartStudyCatalog.questionsForChapter(it.id) }.ifEmpty {
                        SmartStudyCatalog.questionsForChapter("ch_math_linear")
                    }
                }
                else -> SmartStudyCatalog.questionsForChapter(matchedChapter.id)
            }
            val titleEn = when {
                isNmmsReasoning -> "NMMS Reasoning (MAT) Interactive Quiz"
                isMath -> "Mathematics Practice Quiz (${matchedChapter.titleEn})"
                else -> "Interactive Quiz: ${matchedChapter.titleEn}"
            }
            val titleHi = when {
                isNmmsReasoning -> "NMMS मानसिक योग्यता (Reasoning) क्विज़"
                isMath -> "गणित अभ्यास क्विज़"
                else -> "इंटरैक्टिव क्विज़: ${matchedChapter.titleHi}"
            }
            val session = TodayStudySession(
                id = "today_${UUID.randomUUID().toString().take(8)}",
                userQuery = clean,
                resolvedKind = TodayGoalRequestKind.QUIZ_TEST,
                titleEn = titleEn,
                titleHi = titleHi,
                subject = if (isNmmsReasoning) "NMMS MAT" else if (isMath) "Mathematics" else matchedChapter.subject,
                quizQuestions = quizQuestions
            )
            transientState.update {
                it.copy(
                    todayStudySession = session,
                    statusMessage = "Today's interactive quiz is ready inside Smart Study!"
                )
            }
        } else {
            val level = currentState.selectedLearningLevel
            val levelMat = matchedChapter.levelMaterials[level] ?: matchedChapter.levelMaterials.values.firstOrNull()
            val qas = SmartStudyCatalog.qaForChapter(matchedChapter.id).take(2).map { qa ->
                val q = if (currentState.currentLanguage == AppLanguage.HINDI) "प्र: ${qa.questionHi}" else "Q: ${qa.questionEn}"
                val a = if (currentState.currentLanguage == AppLanguage.HINDI) "उ: ${qa.answerHi}" else "A: ${qa.answerEn}"
                q to a
            }
            val generatedNote = SavedAiNote(
                id = "today_note_${UUID.randomUUID().toString().take(8)}",
                title = "Today's Study Notes: ${matchedChapter.titleEn}",
                board = matchedChapter.board,
                educationLevel = currentState.selectedLevel,
                examName = "Today's Study Goal",
                subject = matchedChapter.subject,
                chapterId = matchedChapter.id,
                chapterTitle = matchedChapter.titleEn,
                topic = clean.take(40),
                learningLevel = level,
                language = currentState.currentLanguage,
                contentType = GyaanContentType.CHAPTER_NOTES,
                introSection = if (currentState.currentLanguage == AppLanguage.HINDI) matchedChapter.introductionHi else matchedChapter.introductionEn,
                simpleExplanation = levelMat?.simpleExplanation ?: matchedChapter.introductionEn,
                definitionsSection = levelMat?.definitionsAndRules ?: matchedChapter.studyMaterialSections,
                rulesAndFactsSection = matchedChapter.studyMaterialSections,
                examplesSection = levelMat?.examples ?: matchedChapter.topics.map { "${it.titleEn}: ${it.summaryEn}" },
                importantPointsSection = levelMat?.importantPoints ?: matchedChapter.learningObjectives,
                qaSection = qas,
                practiceSection = levelMat?.practicePrompts ?: listOf("Revise key points and try the chapter test.")
            )
            val slides = AdvanceLearningCatalog.buildSlidesForChapter(matchedChapter, clean, currentState.currentLanguage)
            val session = TodayStudySession(
                id = "today_${UUID.randomUUID().toString().take(8)}",
                userQuery = clean,
                resolvedKind = TodayGoalRequestKind.CHAPTER_NOTES_AND_PPT,
                titleEn = "${matchedChapter.titleEn} — Notes & Slide Deck",
                titleHi = "${matchedChapter.titleHi} — नोट्स एवं PPT स्लाइड्स",
                subject = matchedChapter.subject,
                summaryNote = generatedNote,
                slides = slides
            )
            transientState.update {
                it.copy(
                    todayStudySession = session,
                    gyaanDraftNote = generatedNote,
                    gyaanDraftPreview = generatedNote.toFormattedText(),
                    gyaanDraftRequestedLabel = "Today's Study • ${matchedChapter.subject}",
                    statusMessage = "Structured Notes & ${slides.size}-Slide PPT Deck ready!"
                )
            }
        }
    }

    fun submitTodayStudyQuiz(answers: Map<String, Int>) {
        val session = transientState.value.todayStudySession ?: return
        val total = session.quizQuestions.size
        val correct = session.quizQuestions.count { q -> answers[q.id] == q.correctOptionIndex }
        val wrongTopics = session.quizQuestions.filter { q -> answers[q.id] != q.correctOptionIndex }.map { it.topicTag }.distinct()
        val pct = if (total > 0) (correct * 100) / total else 0
        viewModelScope.launch {
            phase4To6Store.recordTestOutcome(
                sourceModule = "Today's Study Quiz",
                titleHi = session.titleHi,
                titleEn = session.titleEn,
                scorePercent = pct,
                wrongTopics = wrongTopics
            )
            var tPointCredited = false
            if (pct >= 60) {
                val uniqueKey = "today_quiz_${session.userQuery.lowercase().trim().hashCode()}"
                tPointCredited = repository.awardVerifiedQuizWinPoints(
                    matchId = uniqueKey,
                    points = 1,
                    summary = "Today's Study Quiz Win (${session.titleEn}: $correct/$total) (+1 T Point)"
                )
            }
            transientState.update {
                it.copy(
                    todayStudySession = session.copy(submittedAnswers = answers),
                    statusMessage = if (tPointCredited) {
                        "आज का क्विज़ जांचा गया: $correct / $total ($pct%) • +1 T Point जोड़ा गया!"
                    } else {
                        "आज का क्विज़ जांचा गया: $correct / $total ($pct%)।"
                    }
                )
            }
        }
    }

    fun clearTodayStudySession() {
        transientState.update { it.copy(todayStudySession = null) }
    }

    // --- SCHOLARSHIPS, REMINDERS & GYAN AI FORM GUIDE ---
    fun setSelectedScholarshipState(stateName: String) {
        transientState.update { it.copy(selectedScholarshipState = stateName) }
    }

    fun toggleScholarshipReminder(scholarship: ScholarshipOpportunity) {
        viewModelScope.launch {
            repository.toggleScholarshipReminder(scholarship.id, scholarship.titleEn)
            val currentlyOpted = uiState.value.scholarshipReminders.firstOrNull { it.scholarshipId == scholarship.id }?.isOptedIn ?: false
            transientState.update {
                it.copy(
                    statusMessage = if (!currentlyOpted) {
                        "Daily gentle reminder enabled for ${scholarship.titleEn}."
                    } else {
                        "Daily reminder paused for ${scholarship.titleEn}."
                    }
                )
            }
        }
    }

    fun markScholarshipFormCompleted(scholarship: ScholarshipOpportunity, completed: Boolean) {
        viewModelScope.launch {
            repository.markScholarshipFormCompleted(scholarship.id, scholarship.titleEn, completed)
            transientState.update {
                it.copy(
                    statusMessage = if (completed) {
                        "Marked ${scholarship.titleEn} form completed! Gentle reminders paused."
                    } else {
                        "Re-opened checklist for ${scholarship.titleEn}."
                    }
                )
            }
        }
    }

    fun launchGyaanFormGuide(scholarship: ScholarshipOpportunity) {
        val guideNotice = GyaanChatMessage(
            id = "guide_intro_${System.currentTimeMillis()}",
            isFromStudent = false,
            text = "Step-by-Step Form Filling Guide Ready: ${scholarship.titleEn} (${scholarship.titleHi})\n" +
                "Take it slowly, step by step. Remember: NEVER share passwords, OTPs, or personal Aadhaar numbers in chat. " +
                "You always submit your own form on ${scholarship.officialPortalUrl}.",
            isSystemNotice = true
        )
        transientState.update {
            it.copy(
                activeFormGuideScholarshipId = scholarship.id,
                activeFormGuideStepIndex = 0,
                gyaanMessages = it.gyaanMessages + guideNotice,
                statusMessage = "Calm Step-by-Step Form Guide opened inside GYAAN."
            )
        }
    }

    fun setFormGuideStep(stepIndex: Int) {
        transientState.update { it.copy(activeFormGuideStepIndex = stepIndex.coerceAtLeast(0)) }
    }

    fun closeFormGuide() {
        transientState.update { it.copy(activeFormGuideScholarshipId = null, activeFormGuideStepIndex = 0) }
    }

    // --- NMMS MAT + SAT PRACTICE & ROUTINE BUILDER ---
    fun submitNmmsPractice(sectionTitle: String, questions: List<McqQuestion>, selectedAnswers: Map<String, Int>) {
        val reviews = questions.map { q ->
            val picked = selectedAnswers[q.id]
            QuestionReviewItem(
                question = q,
                selectedIndex = picked,
                isCorrect = picked != null && picked == q.correctOptionIndex
            )
        }
        val correctCount = reviews.count { it.isCorrect }
        val unansweredCount = reviews.count { it.selectedIndex == null }
        val incorrectCount = reviews.count { it.selectedIndex != null && !it.isCorrect }
        val total = questions.size
        val percentage = if (total > 0) (correctCount * 100) / total else 0
        val weakAreas = reviews.filter { !it.isCorrect }.map { it.question.topicTag }.distinct()

        viewModelScope.launch {
            phase4To6Store.recordTestOutcome(
                sourceModule = "NMMS Practice",
                titleHi = sectionTitle,
                titleEn = sectionTitle,
                scorePercent = percentage,
                wrongTopics = weakAreas
            )
        }

        transientState.update {
            it.copy(
                nmmsPracticeResult = ChapterTestResult(
                    chapterId = "nmms_practice",
                    chapterTitle = sectionTitle,
                    totalQuestions = total,
                    correctCount = correctCount,
                    incorrectCount = incorrectCount,
                    unansweredCount = unansweredCount,
                    scoreMarks = correctCount,
                    maxMarks = total,
                    percentage = percentage,
                    pointsAwarded = 0,
                    duplicateSubmissionBlocked = false,
                    questionReviews = reviews,
                    revisionAreas = weakAreas
                ),
                statusMessage = "NMMS अभ्यास परिणाम: $correctCount / $total ($percentage%)।"
            )
        }
    }

    fun clearNmmsPracticeResult() {
        transientState.update { it.copy(nmmsPracticeResult = null) }
    }

    fun addRoutineBlocksToPlanner(blocks: List<RoutineBlock>) {
        viewModelScope.launch {
            blocks.filter { !it.isRestOrBreak && !it.categoryTag.equals("School", ignoreCase = true) }
                .forEach { b ->
                    repository.addStudyTask(
                        title = b.titleEn,
                        subject = b.categoryTag,
                        chapterTitle = b.titleHi,
                        goalType = TaskGoalType.DAILY,
                        slot = b.timeSlot,
                        durationMinutes = b.durationMinutes
                    )
                }
            transientState.update {
                it.copy(statusMessage = "Supportive routine study blocks added to your Study Planner!")
            }
        }
    }

    // --- CHAPTER TEST ---
    fun submitChapterTest(chapter: SyllabusChapter, selectedAnswers: Map<String, Int>) {
        val questions = SmartStudyCatalog.questionsForChapter(chapter.id)
        val reviews = questions.map { q ->
            val picked = selectedAnswers[q.id]
            QuestionReviewItem(
                question = q,
                selectedIndex = picked,
                isCorrect = picked != null && picked == q.correctOptionIndex
            )
        }
        val correctCount = reviews.count { it.isCorrect }
        val unansweredCount = reviews.count { it.selectedIndex == null }
        val incorrectCount = reviews.count { it.selectedIndex != null && !it.isCorrect }
        val total = questions.size
        val percentage = if (total > 0) (correctCount * 100) / total else 0
        val earnedCandidate = (correctCount * 10) + if (percentage >= 80) 20 else 0
        val revisionTopics = reviews.filter { !it.isCorrect }.map { it.question.topicTag }.distinct()

        viewModelScope.launch {
            val firstAttemptAwarded = repository.recordTestPointsIfFirstAttempt(
                chapterId = chapter.id,
                points = earnedCandidate,
                percentage = percentage
            )
            var quizReelPtCredited = false
            if (firstAttemptAwarded && percentage >= 60) {
                quizReelPtCredited = repository.awardVerifiedQuizWinPoints(
                    matchId = "chapter_quiz_${chapter.id}",
                    points = transientState.value.reelRuleConfig.pointsPerQuizWin,
                    summary = "Verified Chapter Quiz Pass (${chapter.titleEn}: $correctCount/$total)"
                )
            }
            val result = ChapterTestResult(
                chapterId = chapter.id,
                chapterTitle = "${chapter.titleEn} (${chapter.titleHi})",
                totalQuestions = total,
                correctCount = correctCount,
                incorrectCount = incorrectCount,
                unansweredCount = unansweredCount,
                scoreMarks = correctCount * 10,
                maxMarks = total * 10,
                percentage = percentage,
                pointsAwarded = if (firstAttemptAwarded) earnedCandidate else 0,
                duplicateSubmissionBlocked = !firstAttemptAwarded,
                questionReviews = reviews,
                revisionAreas = revisionTopics
            )
            phase4To6Store.recordTestOutcome(
                sourceModule = "Chapter Test",
                titleHi = chapter.titleHi,
                titleEn = chapter.titleEn,
                scorePercent = percentage,
                wrongTopics = revisionTopics
            )
            transientState.update {
                it.copy(
                    lastTestResult = result,
                    statusMessage = when {
                        firstAttemptAwarded && quizReelPtCredited ->
                            "टेस्ट सत्यापित! +$earnedCandidate अभ्यास XP और +1 T Point जोड़ा गया।"
                        firstAttemptAwarded ->
                            "टेस्ट सबमिट! +$earnedCandidate अभ्यास XP जोड़ा गया (≥60% स्कोर पर +1 T Point मिलता है)।"
                        else ->
                            "टेस्ट सबमिट! डुप्लिकेट इनाम अवरुद्ध (इस अध्याय के अंक पहले ही मिल चुके हैं)।"
                    }
                )
            }
        }
    }

    fun clearLastTestResult() {
        transientState.update { it.copy(lastTestResult = null) }
    }

    // --- PREMIUM REWARDS ---
    fun setConfiguredRewardDuration(option: RewardDurationOption) {
        transientState.update { it.copy(configuredRewardDuration = option) }
    }

    fun previewTemporaryRewardPass(courseId: String, courseTitle: String) {
        val current = transientState.value.activeRewardPass
        val now = System.currentTimeMillis()
        if (!transientState.value.isOwnerUnlimitedMode && current != null && current.expiresAtMillis > now) {
            transientState.update {
                it.copy(statusMessage = "डुप्लिकेट पास अवरुद्ध: एक सक्रिय पूर्वावलोकन पास पहले से चल रहा है।")
            }
            return
        }
        val duration = transientState.value.configuredRewardDuration
        val expiresAt = now + duration.hours * 3600_000L
        transientState.update {
            it.copy(
                activeRewardPass = ActiveRewardPass(
                    courseId = courseId,
                    courseTitle = courseTitle,
                    durationHours = duration.hours,
                    startedAtMillis = now,
                    expiresAtMillis = expiresAt
                ),
                statusMessage = if (transientState.value.isOwnerUnlimitedMode) {
                    "Owner Unlimited Access: \"$courseTitle\" बिना T Point कटौती के अनलॉक!"
                } else {
                    "Preview timer started (${duration.label}). Live premium unlock requires backend verification."
                }
            )
        }
    }

    // --- PLANNER ---
    fun addStudyTask(
        title: String,
        subject: String,
        chapterTitle: String,
        goalType: TaskGoalType,
        slot: String,
        durationMinutes: Int
    ) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.addStudyTask(title, subject, chapterTitle, goalType, slot, durationMinutes)
            transientState.update { it.copy(statusMessage = "Study goal added to planner.") }
        }
    }

    fun updateStudyTask(
        taskId: Long,
        title: String,
        subject: String,
        chapterTitle: String,
        goalType: TaskGoalType,
        slot: String,
        durationMinutes: Int
    ) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.updateStudyTask(taskId, title, subject, chapterTitle, goalType, slot, durationMinutes)
            transientState.update { it.copy(statusMessage = "Study goal updated.") }
        }
    }

    fun toggleTaskCompletion(taskId: Long, completed: Boolean) {
        viewModelScope.launch { repository.toggleTaskCompletion(taskId, completed) }
    }

    fun deleteStudyTask(taskId: Long) {
        viewModelScope.launch { repository.deleteStudyTask(taskId) }
    }

    // --- AUTH & PROFILE ---
    fun login(contact: String, password: String, onSuccess: () -> Unit) {
        if (contact.isBlank() || password.isBlank()) {
            transientState.update { it.copy(authError = "Please enter both email/mobile and password.") }
            return
        }
        viewModelScope.launch {
            when (val result = repository.loginStudent(contact, password)) {
                is AuthResult.Success -> {
                    transientState.update {
                        it.copy(
                            activeStudent = result.student,
                            selectedLevel = result.student.educationLevel,
                            selectedSubject = result.student.subjects.firstOrNull() ?: "Science",
                            authError = null,
                            statusMessage = "Signed in locally."
                        )
                    }
                    onSuccess()
                }
                is AuthResult.Error -> transientState.update { it.copy(authError = result.message) }
            }
        }
    }

    fun register(payload: RegistrationPayload, onSuccess: () -> Unit) {
        viewModelScope.launch {
            when (val result = repository.registerStudent(payload)) {
                is AuthResult.Success -> {
                    transientState.update {
                        it.copy(
                            activeStudent = result.student,
                            selectedLevel = result.student.educationLevel,
                            selectedSubject = result.student.subjects.firstOrNull() ?: "Science",
                            authError = null,
                            statusMessage = "Local student profile created (@${result.student.username})."
                        )
                    }
                    onSuccess()
                }
                is AuthResult.Error -> transientState.update { it.copy(authError = result.message) }
            }
        }
    }

    fun updateProfile(payload: ProfileUpdatePayload, onComplete: (Boolean) -> Unit = {}) {
        viewModelScope.launch {
            when (val result = repository.updateProfile(payload)) {
                is AuthResult.Success -> {
                    transientState.update {
                        it.copy(
                            activeStudent = result.student,
                            selectedLevel = result.student.educationLevel,
                            statusMessage = "Student profile & privacy settings saved."
                        )
                    }
                    onComplete(true)
                }
                is AuthResult.Error -> {
                    transientState.update { it.copy(statusMessage = result.message) }
                    onComplete(false)
                }
            }
        }
    }

    fun enterDemoWorkspace(onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.enterDemoSession()
            val demoProfile = repository.restoreActiveStudent() ?: LocalSmartStudyRepository.demoWorkspaceProfile(
                level = transientState.value.selectedLevel,
                language = uiState.value.currentLanguage
            )
            transientState.update {
                it.copy(
                    activeStudent = demoProfile,
                    authError = null,
                    statusMessage = "Demo Workspace active — clearly marked sample data."
                )
            }
            onSuccess()
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            repository.logout()
            transientState.update {
                it.copy(activeStudent = null, authError = null, statusMessage = "Signed out.")
            }
            onLoggedOut()
        }
    }

    fun clearLocalStudyProgress() {
        viewModelScope.launch {
            repository.clearAllLocalStudyProgress()
            phase4To6Store.clearProgressOnly()
            transientState.update {
                it.copy(
                    lastTestResult = null,
                    activeRewardPass = null,
                    gyaanDraftNote = null,
                    gyaanDraftPreview = "",
                    gyaanDraftRequestedLabel = "",
                    activeFormGuideScholarshipId = null,
                    activeFormGuideStepIndex = 0,
                    todayStudySession = null,
                    nmmsPracticeResult = null,
                    adminSessionUnlocked = false,
                    statusMessage = "स्थानीय अध्ययन प्रगति, सेव नोट्स, चैट, इतिहास, कमज़ोर विषय और क्विज़ अंक साफ़ कर दिए गए।"
                )
            }
        }
    }

    // --- PHASE 4-6 ACTIONS: VOICE GENDER, DIGITAL SKILLS, APPLICATION GUIDE, REVISION, NOTIFICATIONS, ADMIN CMS ---
    fun setVoiceGender(gender: VoiceGenderOption) {
        transientState.update {
            it.copy(
                selectedVoiceGender = gender,
                statusMessage = "चयनित आवाज़ प्राथमिकता: ${gender.labelHi}"
            )
        }
    }

    fun selectDigitalSkill(category: DigitalSkillCategory, level: DigitalSkillLevel) {
        val lesson = DigitalSkillsCatalog.lessonFor(category, level)
        transientState.update {
            it.copy(selectedDigitalCategory = category, selectedDigitalLevel = level)
        }
        viewModelScope.launch { phase4To6Store.setLastDigitalLesson(lesson.id) }
    }

    fun toggleDigitalSkillCompleted(category: DigitalSkillCategory, level: DigitalSkillLevel) {
        val lesson = DigitalSkillsCatalog.lessonFor(category, level)
        viewModelScope.launch {
            val nowDone = phase4To6Store.toggleDigitalLessonCompleted(lesson.id, lesson.titleHi, lesson.titleEn)
            transientState.update {
                it.copy(
                    statusMessage = if (nowDone) "पाठ पूर्ण चिह्नित: ${lesson.titleHi}" else "पाठ अपूर्ण चिह्नित: ${lesson.titleHi}"
                )
            }
        }
    }

    fun submitDigitalSkillQuiz(
        lessonId: String,
        titleHi: String,
        titleEn: String,
        scorePercent: Int,
        wrongTopics: List<String>
    ) {
        viewModelScope.launch {
            phase4To6Store.recordDigitalQuizResult(lessonId, titleHi, titleEn, scorePercent, wrongTopics)
            transientState.update {
                it.copy(
                    statusMessage = if (scorePercent >= 60) {
                        "बधाई हो! डिजिटल कौशल क्विज़ में $scorePercent% अंक प्राप्त हुए — पाठ पूर्ण चिह्नित।"
                    } else {
                        "डिजिटल कौशल क्विज़ स्कोर: $scorePercent%। कृपया पुनरावृत्ति करें और पुनः प्रयास करें।"
                    }
                )
            }
        }
    }

    fun markApplicationGuideReviewed(guideId: String, titleHi: String) {
        viewModelScope.launch {
            phase4To6Store.markGuideReviewed(guideId, titleHi)
            transientState.update { it.copy(statusMessage = "आवेदन गाइड समीक्षा दर्ज की गई: $titleHi") }
        }
    }

    fun toggleGuideDocumentChecked(docKey: String) {
        viewModelScope.launch { phase4To6Store.toggleGuideDocChecked(docKey) }
    }

    fun markWeakTopicRevised(topicTag: String) {
        viewModelScope.launch {
            phase4To6Store.markWeakTopicRevised(topicTag)
            transientState.update { it.copy(statusMessage = "विषय की पुनरावृत्ति पूर्ण चिह्नित: $topicTag") }
        }
    }

    fun updateNotificationPreferences(prefs: NotificationPreferences) {
        viewModelScope.launch {
            phase4To6Store.updateNotificationPreferences(prefs)
            transientState.update { it.copy(statusMessage = "सूचना प्राथमिकताएँ सहेजी गईं।") }
        }
    }

    fun markNotificationRead(notifId: String) {
        viewModelScope.launch { phase4To6Store.markNotificationRead(notifId) }
    }

    fun setupLocalAdminPin(pin: String) {
        viewModelScope.launch {
            val ok = phase4To6Store.setupLocalAdminPin(pin)
            transientState.update {
                if (ok) {
                    it.copy(
                        adminSessionUnlocked = true,
                        statusMessage = "लोकल एडमिन पिन सुरक्षित रूप से सेट हो गया (केवल इस डिवाइस हेतु डेमो एडमिन मोड)।"
                    )
                } else {
                    it.copy(statusMessage = "कृपया कम से कम 6 अक्षरों/अंकों का सुरक्षित एडमिन पिन चुनें।")
                }
            }
        }
    }

    fun unlockLocalAdminSession(pin: String) {
        viewModelScope.launch {
            val verified = phase4To6Store.verifyLocalAdminPin(pin)
            transientState.update {
                if (verified) {
                    it.copy(adminSessionUnlocked = true, statusMessage = "एडमिन डैशबोर्ड सत्र अनलॉक हुआ (Local Demo)।")
                } else {
                    it.copy(statusMessage = "गलत एडमिन पिन। अनधिकृत प्रवेश अवरुद्ध है।")
                }
            }
        }
    }

    fun lockLocalAdminSession() {
        transientState.update {
            it.copy(adminSessionUnlocked = false, statusMessage = "एडमिन सत्र लॉक किया गया।")
        }
    }

    // --- PHASE 7: OWNER UNLIMITED ACCESS, SECRET CODES SHOP & WHATSAPP SUPPORT ---
    fun setupOwnerPin(pin: String) {
        viewModelScope.launch {
            val ok = phase4To6Store.setupOwnerPin(pin)
            transientState.update {
                if (ok) {
                    it.copy(
                        isOwnerUnlimitedMode = true,
                        statusMessage = "ओनर अनलिमिटेड एक्सेस पिन सेट व अनलॉक हो गया (∞ T Points सक्रिय)।"
                    )
                } else {
                    it.copy(statusMessage = "कृपया कम से कम 6 अक्षरों/अंकों का सुरक्षित ओनर पिन सेट करें।")
                }
            }
        }
    }

    fun unlockOwnerMode(pin: String) {
        viewModelScope.launch {
            val ok = phase4To6Store.verifyOwnerPin(pin)
            transientState.update {
                if (ok) {
                    it.copy(
                        isOwnerUnlimitedMode = true,
                        statusMessage = "Owner Unlimited Access अनलॉक! असीमित T Points और सभी टूल्स सक्रिय हैं।"
                    )
                } else {
                    it.copy(statusMessage = "गलत ओनर पिन — अनलिमिटेड एक्सेस केवल ऐप ओनर के लिए सुरक्षित है।")
                }
            }
        }
    }

    fun lockOwnerMode() {
        transientState.update {
            it.copy(
                isOwnerUnlimitedMode = false,
                statusMessage = "ओनर मोड लॉक किया गया — अब सामान्य विद्यार्थी T Points नियम सक्रिय हैं।"
            )
        }
    }

    fun redeemSecretCode(rawCode: String) {
        val normalized = TPointShopCatalog.normalizeCode(rawCode)
        if (normalized.isBlank()) {
            val invalidMsg = "अमान्य कोड (Invalid code)."
            transientState.update {
                it.copy(
                    secretCodeFeedback = false to invalidMsg,
                    statusMessage = invalidMsg
                )
            }
            return
        }
        val currentState = uiState.value
        val matched = TPointShopCatalog.findCode(normalized, currentState.ownerCustomSecretCodes)
        if (matched == null) {
            val invalidMsg = "अमान्य कोड (Invalid code)."
            transientState.update {
                it.copy(
                    secretCodeFeedback = false to invalidMsg,
                    statusMessage = invalidMsg
                )
            }
            return
        }
        if (normalized in currentState.redeemedSecretCodes || normalized in currentState.redeemedSecretCodeRecords) {
            val alreadyUsedMsg = "यह कोड पहले ही इस्तेमाल किया जा चुका है (Code already used)."
            transientState.update {
                it.copy(
                    secretCodeFeedback = false to alreadyUsedMsg,
                    statusMessage = alreadyUsedMsg
                )
            }
            return
        }
        val redeemedBy = currentState.activeStudent?.let {
            val name = it.displayName.ifBlank { "Student" }
            val handle = it.username.trim()
            if (handle.isNotBlank()) "$name (@$handle)" else name
        } ?: "Local Student"

        viewModelScope.launch {
            val marked = phase4To6Store.markSecretCodeRedeemed(
                normalizedCode = normalized,
                redeemedBy = redeemedBy,
                redeemedAtMillis = System.currentTimeMillis()
            )
            if (!marked) {
                val alreadyUsedMsg = "यह कोड पहले ही इस्तेमाल किया जा चुका है (Code already used)."
                transientState.update {
                    it.copy(
                        secretCodeFeedback = false to alreadyUsedMsg,
                        statusMessage = alreadyUsedMsg
                    )
                }
                return@launch
            }
            // Strict rule: every Secret/Cheap Code grants strictly 20 T Points (not more, not less)
            val fixedPoints = TPointShopCatalog.SECRET_CODE_T_POINTS
            val credited = repository.awardVerifiedQuizWinPoints(
                matchId = "secret_code_$normalized",
                points = fixedPoints,
                summary = "Secret Code Redeemed: $normalized (+$fixedPoints T Points • $redeemedBy)"
            )
            transientState.update {
                if (credited) {
                    val okMsg = "कोड $normalized लागू! +$fixedPoints T Points आपके खाते में जुड़ गए।"
                    it.copy(
                        secretCodeFeedback = true to okMsg,
                        statusMessage = okMsg
                    )
                } else {
                    val alreadyUsedMsg = "यह कोड पहले ही इस्तेमाल किया जा चुका है (Code already used)."
                    it.copy(
                        secretCodeFeedback = false to alreadyUsedMsg,
                        statusMessage = alreadyUsedMsg
                    )
                }
            }
        }
    }

    private fun nextUniqueSmartCode(existingCodes: Set<String>): String {
        val alphabet = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
        while (true) {
            val suffix = buildString(6) {
                repeat(6) {
                    val idx = (Math.random() * alphabet.length).toInt().coerceIn(0, alphabet.length - 1)
                    append(alphabet[idx])
                }
            }
            val candidate = "SMART-$suffix"
            if (candidate !in existingCodes) return candidate
        }
    }

    fun createCustomOwnerSecretCode(rawCode: String, @Suppress("UNUSED_PARAMETER") tPoints: Int, @Suppress("UNUSED_PARAMETER") isZeroPaymentGift: Boolean) {
        if (!transientState.value.isOwnerUnlimitedMode) {
            transientState.update { it.copy(statusMessage = "केवल ओनर एक्सेस अनलॉक होने पर ही नया कोड बनाया जा सकता है।") }
            return
        }
        val existingSet = (
            TPointShopCatalog.builtInSecretCodes.map { it.code.uppercase() } +
                uiState.value.ownerCustomSecretCodes.map { it.code.uppercase() }
            ).toMutableSet()
        val normalized = TPointShopCatalog.normalizeCode(rawCode).ifBlank {
            nextUniqueSmartCode(existingSet)
        }
        if (normalized in existingSet) {
            transientState.update {
                it.copy(statusMessage = "कोड $normalized पहले से मौजूद है — कृपया दूसरा कोड दर्ज करें या स्वतः जनरेट करें।")
            }
            return
        }
        val fixedPoints = TPointShopCatalog.SECRET_CODE_T_POINTS
        val entry = SecretCodeEntry(
            code = normalized,
            tPointsBonus = fixedPoints,
            isZeroPaymentGift = true,
            packLabelHi = "ओनर सीक्रेट कोड (+$fixedPoints T Points • 1 बार उपयोग)",
            isCustomOwnerCode = true
        )
        viewModelScope.launch {
            val added = phase4To6Store.addOwnerCustomSecretCode(entry)
            transientState.update {
                it.copy(
                    statusMessage = if (added) {
                        "नया सीक्रेट कोड सहेजा गया: $normalized (+$fixedPoints T Points • 1 बार उपयोग)"
                    } else {
                        "कोड $normalized पहले से मौजूद है।"
                    }
                )
            }
        }
    }

    fun generateAdditionalOwnerCodes(count: Int) {
        if (!transientState.value.isOwnerUnlimitedMode) {
            transientState.update { it.copy(statusMessage = "केवल ओनर एक्सेस अनलॉक होने पर ही अतिरिक्त कोड बनाए जा सकते हैं।") }
            return
        }
        val safeCount = count.coerceIn(1, 25)
        val existingSet = (
            TPointShopCatalog.builtInSecretCodes.map { it.code.uppercase() } +
                uiState.value.ownerCustomSecretCodes.map { it.code.uppercase() }
            ).toMutableSet()
        val fixedPoints = TPointShopCatalog.SECRET_CODE_T_POINTS
        val created = mutableListOf<SecretCodeEntry>()
        repeat(safeCount) {
            val code = nextUniqueSmartCode(existingSet)
            existingSet.add(code)
            created.add(
                SecretCodeEntry(
                    code = code,
                    tPointsBonus = fixedPoints,
                    isZeroPaymentGift = true,
                    packLabelHi = "ओनर सीक्रेट कोड (+$fixedPoints T Points • 1 बार उपयोग)",
                    isCustomOwnerCode = true
                )
            )
        }
        viewModelScope.launch {
            created.asReversed().forEach { phase4To6Store.addOwnerCustomSecretCode(it) }
            transientState.update {
                it.copy(
                    statusMessage = "${created.size} नए सीक्रेट कोड (प्रत्येक +$fixedPoints T Points • 1 बार उपयोग) सफलतापूर्वक बनाए गए!"
                )
            }
        }
    }

    fun updateOwnerWhatsappNumber(rawNumber: String) {
        if (!transientState.value.isOwnerUnlimitedMode && !transientState.value.adminSessionUnlocked) {
            transientState.update { it.copy(statusMessage = "केवल ओनर या एडमिन ही WhatsApp सहायता नंबर बदल सकते हैं।") }
            return
        }
        viewModelScope.launch {
            phase4To6Store.updateOwnerWhatsappNumber(rawNumber)
            transientState.update {
                it.copy(statusMessage = "WhatsApp सहायता नंबर स्थानीय रूप से सहेजा गया।")
            }
        }
    }

    fun upsertCmsNote(note: CustomCmsNote) {
        if (!transientState.value.adminSessionUnlocked) {
            transientState.update { it.copy(statusMessage = "केवल अधिकृत एडमिन ही सामग्री संपादित कर सकते हैं।") }
            return
        }
        viewModelScope.launch {
            phase4To6Store.upsertCmsNote(note)
            transientState.update { it.copy(statusMessage = "CMS नोट सहेजा गया (${note.status.labelHi})।") }
        }
    }

    fun deleteCmsNote(noteId: String) {
        if (!transientState.value.adminSessionUnlocked) return
        viewModelScope.launch {
            phase4To6Store.deleteCmsNote(noteId)
            transientState.update { it.copy(statusMessage = "CMS नोट हटाया गया।") }
        }
    }

    fun upsertCmsMcq(mcq: CustomCmsMcq) {
        if (!transientState.value.adminSessionUnlocked) {
            transientState.update { it.copy(statusMessage = "केवल अधिकृत एडमिन ही प्रश्न बैंक संपादित कर सकते हैं।") }
            return
        }
        viewModelScope.launch {
            phase4To6Store.upsertCmsMcq(mcq)
            transientState.update { it.copy(statusMessage = "CMS प्रश्न सहेजा गया (${mcq.status.labelHi})।") }
        }
    }

    fun deleteCmsMcq(mcqId: String) {
        if (!transientState.value.adminSessionUnlocked) return
        viewModelScope.launch {
            phase4To6Store.deleteCmsMcq(mcqId)
            transientState.update { it.copy(statusMessage = "CMS प्रश्न हटाया गया।") }
        }
    }

    fun exportTextAsPdf(
        fileNamePrefix: String,
        titleLine: String,
        contentText: String,
        onReady: (File?) -> Unit
    ) {
        if (contentText.isBlank()) {
            onReady(null)
            return
        }
        viewModelScope.launch {
            val file = withContext(Dispatchers.IO) {
                try {
                    val doc = PdfDocument()
                    val titlePaint = Paint().apply {
                        textSize = 15f
                        isFakeBoldText = true
                        color = android.graphics.Color.BLACK
                    }
                    val bodyPaint = Paint().apply {
                        textSize = 11f
                        color = android.graphics.Color.BLACK
                    }
                    var pageNum = 1
                    var page = doc.startPage(PdfDocument.PageInfo.Builder(595, 842, pageNum).create())
                    var canvas = page.canvas
                    var y = 52f
                    canvas.drawText(titleLine, 40f, y, titlePaint)
                    y += 28f

                    val wrapped = contentText.lines().flatMap { line ->
                        if (line.length <= 76) listOf(line) else line.chunked(76)
                    }
                    wrapped.forEach { line ->
                        if (y > 795f) {
                            doc.finishPage(page)
                            pageNum += 1
                            page = doc.startPage(PdfDocument.PageInfo.Builder(595, 842, pageNum).create())
                            canvas = page.canvas
                            y = 52f
                        }
                        canvas.drawText(line, 40f, y, bodyPaint)
                        y += 17f
                    }
                    doc.finishPage(page)
                    val outDir = File(getApplication<Application>().cacheDir, "pdfs").apply { mkdirs() }
                    val outFile = File(outDir, "${fileNamePrefix}_${System.currentTimeMillis()}.pdf")
                    FileOutputStream(outFile).use { stream -> doc.writeTo(stream) }
                    doc.close()
                    outFile
                } catch (_: Exception) {
                    null
                }
            }
            transientState.update {
                it.copy(
                    statusMessage = if (file != null) {
                        "PDF सुरक्षित रूप से तैयार: ${file.name}"
                    } else {
                        "PDF तैयार करने में त्रुटि हुई।"
                    }
                )
            }
            onReady(file)
        }
    }

    private fun buildSmartNotifications(
        tasks: List<StudyTask>,
        weakTopics: List<WeakTopicRecord>,
        reminders: List<ScholarshipReminderState>,
        prefs: NotificationPreferences,
        readIds: Set<String>,
        unlockedCertificates: List<CertificateRequirementProgress>
    ): List<SmartNotificationItem> {
        val list = mutableListOf<SmartNotificationItem>()
        val now = System.currentTimeMillis()
        if (prefs.studyRemindersEnabled) {
            tasks.filter { !it.isCompleted }.take(3).forEach { task ->
                val id = "notif_task_${task.id}"
                list.add(
                    SmartNotificationItem(
                        id = id,
                        categoryHi = "अध्ययन कार्य (Study Task)",
                        titleHi = task.title,
                        messageHi = "${task.subject} • ${task.scheduledSlot} (${task.durationMinutes} मिनट)",
                        isTentative = false,
                        timestampMillis = now,
                        isRead = id in readIds
                    )
                )
            }
        }
        if (prefs.revisionRemindersEnabled) {
            weakTopics.take(3).forEach { wt ->
                val id = "notif_weak_${wt.topicTag.hashCode()}"
                list.add(
                    SmartNotificationItem(
                        id = id,
                        categoryHi = "स्मार्ट पुनरावृत्ति (Revision)",
                        titleHi = "पुनरावृत्ति सुझाव: ${wt.topicTag}",
                        messageHi = "स्रोत: ${wt.sourceModule} (${wt.incorrectCount} बार अभ्यास आवश्यक)",
                        isTentative = false,
                        timestampMillis = wt.lastAttemptMillis,
                        isRead = id in readIds
                    )
                )
            }
        }
        if (prefs.scholarshipAlertsEnabled) {
            reminders.filter { it.isOptedIn && !it.isFormCompleted }.forEach { rem ->
                val id = "notif_sch_${rem.scholarshipId}"
                list.add(
                    SmartNotificationItem(
                        id = id,
                        categoryHi = "छात्रवृत्ति अलर्ट (Scholarship)",
                        titleHi = rem.scholarshipTitle,
                        messageHi = "दस्तावेज़ व आधिकारिक पोर्टल समीक्षा के लिए विनम्र रिमाइंडर (आधिकारिक तिथियाँ पोर्टल पर जांचें)।",
                        isTentative = true,
                        timestampMillis = rem.updatedAtMillis,
                        isRead = id in readIds
                    )
                )
            }
        }
        if (prefs.examAlertsEnabled) {
            ApplicationGuideCatalog.guides.filter { it.isDatesTentative }.take(2).forEach { guide ->
                val id = "notif_exam_${guide.id}"
                list.add(
                    SmartNotificationItem(
                        id = id,
                        categoryHi = "परीक्षा अलर्ट (Exam Watch)",
                        titleHi = guide.titleHi,
                        messageHi = "तिथियाँ संभावित (Tentative) हैं — सत्यापित स्रोत: ${guide.officialWebsiteUrl}",
                        isTentative = true,
                        timestampMillis = now,
                        isRead = id in readIds
                    )
                )
            }
        }
        unlockedCertificates.forEach { cert ->
            val id = "notif_cert_${cert.id}"
            list.add(
                SmartNotificationItem(
                    id = id,
                    categoryHi = "उपलब्धि प्रमाणपत्र (Achievement)",
                    titleHi = "अनलॉक: ${cert.titleHi}",
                    messageHi = "आपने इस प्रमाणपत्र की सभी वास्तविक शर्तें पूरी कर ली हैं!",
                    isTentative = false,
                    timestampMillis = now,
                    isRead = id in readIds
                )
            )
        }
        return list
    }
}
