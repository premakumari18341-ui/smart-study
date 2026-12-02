package com.example.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.local.BlockedCreatorEntity
import com.example.data.local.ChapterCompletionEntity
import com.example.data.local.EarnedTestPointEntity
import com.example.data.local.LocalStudentEntity
import com.example.data.local.NoteBookmarkEntity
import com.example.data.local.PointTransactionEntity
import com.example.data.local.RecentChapterEntity
import com.example.data.local.RecentNoteEntity
import com.example.data.local.ReelBookmarkEntity
import com.example.data.local.ReelLikeEntity
import com.example.data.local.ReelReportEntity
import com.example.data.local.SmartStudyDao
import com.example.data.local.StoryEntity
import com.example.data.local.StoryLikeEntity
import com.example.data.local.StoryReportEntity
import com.example.data.local.StudyTaskEntity
import com.example.data.local.SubmittedReelEntity
import com.example.data.local.UnlockTransactionOutcome
import com.example.data.local.UploadedChapterEntity
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarPreset
import com.example.data.model.ChapterLevelMaterial
import com.example.data.model.ContentOrigin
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
import com.example.data.model.ReelCategory
import com.example.data.model.ReelUnlockSession
import com.example.data.model.SavedAiNote
import com.example.data.model.ScholarshipReminderState
import com.example.data.model.StoryItem
import com.example.data.model.StoryStylePreset
import com.example.data.model.StudentProfile
import com.example.data.model.StudyDisplayMode
import com.example.data.model.StudyTask
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusTopic
import com.example.data.model.TaskGoalType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Base64
import java.util.UUID

private val Context.smartStudyDataStore by preferencesDataStore(name = "smart_study_prefs")

data class RegistrationPayload(
    val fullName: String,
    val age: Int,
    val contact: String,
    val rawPassword: String,
    val educationLevel: EducationLevel,
    val state: String,
    val district: String,
    val preferredLanguage: AppLanguage,
    val subjects: Set<String>,
    val examInterests: Set<String>,
    val availableDevice: DeviceType,
    val guardianConsentConfirmed: Boolean
)

data class ProfileUpdatePayload(
    val fullName: String,
    val displayName: String,
    val username: String,
    val profilePhotoUri: String?,
    val avatarPresetId: String,
    val bio: String,
    val showClassAndInterests: Boolean,
    val profileVisibility: ProfileVisibility,
    val storyVisibility: ProfileVisibility,
    val allowStoryViewCounts: Boolean,
    val educationLevel: EducationLevel,
    val state: String,
    val district: String,
    val preferredLanguage: AppLanguage,
    val subjects: Set<String>,
    val examInterests: Set<String>,
    val availableDevice: DeviceType
)

data class ChapterUploadPayload(
    val board: CurriculumBoard,
    val level: EducationLevel,
    val subject: String,
    val chapterNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val topicTitle: String,
    val simpleExplanation: String,
    val definitions: String,
    val examples: String,
    val importantPoints: String
)

data class CreateStoryPayload(
    val photoUri: String?,
    val caption: String,
    val stylePreset: StoryStylePreset,
    val musicTrack: MusicTrack?,
    val musicSegmentStartSec: Int,
    val musicVolumePercent: Int,
    val visibility: ProfileVisibility
)

data class SubmitReelPayload(
    val title: String,
    val description: String,
    val category: ReelCategory,
    val board: CurriculumBoard,
    val educationLevel: EducationLevel,
    val subject: String,
    val chapterId: String,
    val chapterTitle: String,
    val topic: String,
    val videoUri: String?,
    val subtitlesPreview: String,
    val sourceReference: String
)

sealed interface AuthResult {
    data class Success(val student: StudentProfile) : AuthResult
    data class Error(val message: String) : AuthResult
}

interface SmartStudyRepository {
    val activeStudentIdFlow: Flow<Long?>
    val isDemoModeFlow: Flow<Boolean>
    val selectedLanguageFlow: Flow<AppLanguage>
    val bookmarkedNoteIdsFlow: Flow<Set<String>>
    val recentNoteIdsFlow: Flow<List<String>>
    val completedChapterIdsFlow: Flow<Set<String>>
    val recentChapterIdsFlow: Flow<List<String>>
    val studyTasksFlow: Flow<List<StudyTask>>
    val uploadedChaptersFlow: Flow<List<SyllabusChapter>>
    val earnedPointsMapFlow: Flow<Map<String, Int>>
    val storiesFlow: Flow<List<StoryItem>>
    val likedStoryIdsFlow: Flow<Set<String>>
    val submittedReelsFlow: Flow<List<EducationalReel>>
    val likedReelIdsFlow: Flow<Set<String>>
    val bookmarkedReelIdsFlow: Flow<Set<String>>
    val blockedCreatorsFlow: Flow<Set<String>>
    val pointTransactionsFlow: Flow<List<PointTransaction>>
    val reelUnlockSessionsFlow: Flow<List<ReelUnlockSession>>
    val savedAiNotesFlow: Flow<List<SavedAiNote>>
    val gyaanChatSessionsFlow: Flow<List<GyaanChatSession>>
    val studyDisplayModeFlow: Flow<StudyDisplayMode>
    val scholarshipRemindersFlow: Flow<List<ScholarshipReminderState>>

    suspend fun setStudyDisplayMode(mode: StudyDisplayMode)
    suspend fun toggleScholarshipReminder(scholarshipId: String, title: String)
    suspend fun markScholarshipFormCompleted(scholarshipId: String, title: String, completed: Boolean)
    suspend fun saveAiNote(note: SavedAiNote)
    suspend fun toggleSavedAiNoteBookmark(noteId: String)
    suspend fun deleteSavedAiNote(noteId: String)
    suspend fun upsertGyaanChatSession(session: GyaanChatSession)
    suspend fun deleteGyaanChatSession(sessionId: String)

    suspend fun ensureDemoTasksSeeded()
    suspend fun ensureDemoStoriesSeeded()
    suspend fun purgeExpiredStories(nowMillis: Long = System.currentTimeMillis())
    suspend fun restoreActiveStudent(): StudentProfile?
    suspend fun registerStudent(payload: RegistrationPayload): AuthResult
    suspend fun loginStudent(contact: String, rawPassword: String): AuthResult
    suspend fun updateProfile(payload: ProfileUpdatePayload): AuthResult
    suspend fun enterDemoSession()
    suspend fun logout()
    suspend fun setLanguage(language: AppLanguage)
    suspend fun updateSelectedLevel(level: EducationLevel)
    suspend fun toggleBookmark(noteId: String, currentlyBookmarked: Boolean)
    suspend fun recordNoteOpened(noteId: String)
    suspend fun toggleChapterCompletion(chapterId: String, currentlyCompleted: Boolean)
    suspend fun recordChapterOpened(chapterId: String)
    suspend fun addStudyTask(
        title: String,
        subject: String,
        chapterTitle: String,
        goalType: TaskGoalType,
        slot: String,
        durationMinutes: Int
    )
    suspend fun updateStudyTask(
        taskId: Long,
        title: String,
        subject: String,
        chapterTitle: String,
        goalType: TaskGoalType,
        slot: String,
        durationMinutes: Int
    )
    suspend fun toggleTaskCompletion(taskId: Long, completed: Boolean)
    suspend fun deleteStudyTask(taskId: Long)
    suspend fun uploadCustomChapter(payload: ChapterUploadPayload)
    suspend fun deleteUploadedChapter(chapterId: String)
    suspend fun recordTestPointsIfFirstAttempt(chapterId: String, points: Int, percentage: Int): Boolean

    suspend fun createPhotoStory(author: StudentProfile?, payload: CreateStoryPayload)
    suspend fun deleteOwnStory(storyId: String)
    suspend fun toggleStoryLike(storyId: String, currentlyLiked: Boolean)
    suspend fun recordStoryView(storyId: String)
    suspend fun reportStory(storyId: String, reason: String)

    suspend fun submitEducationalReel(author: StudentProfile?, payload: SubmitReelPayload)
    suspend fun moderateReelStatus(reelId: String, status: ModerationStatus)
    suspend fun deleteSubmittedReel(reelId: String)
    suspend fun toggleReelLike(reelId: String, currentlyLiked: Boolean)
    suspend fun toggleReelBookmark(reelId: String, currentlySaved: Boolean)
    suspend fun reportReel(reelId: String, reason: String)
    suspend fun blockCreator(username: String)
    suspend fun unblockCreator(username: String)

    suspend fun awardVerifiedQuizWinPoints(matchId: String, points: Int, summary: String): Boolean
    suspend fun tryUnlockLockedReel(
        reelId: String,
        reelTitle: String,
        pointCost: Int,
        durationMinutes: Int
    ): UnlockTransactionOutcome

    suspend fun clearAllLocalStudyProgress()
}

class LocalSmartStudyRepository(
    private val context: Context,
    private val dao: SmartStudyDao
) : SmartStudyRepository {

    private object PrefKeys {
        val ACTIVE_STUDENT_ID = longPreferencesKey("active_student_id")
        val IS_DEMO_MODE = booleanPreferencesKey("is_demo_mode")
        val LANGUAGE = stringPreferencesKey("app_language")
        val SELECTED_LEVEL = stringPreferencesKey("selected_level_id")
        val DEMO_DISPLAY_NAME = stringPreferencesKey("demo_display_name")
        val DEMO_USERNAME = stringPreferencesKey("demo_username")
        val DEMO_PHOTO_URI = stringPreferencesKey("demo_photo_uri")
        val DEMO_AVATAR_PRESET = stringPreferencesKey("demo_avatar_preset")
        val DEMO_BIO = stringPreferencesKey("demo_bio")
        val DEMO_SHOW_INTERESTS = booleanPreferencesKey("demo_show_interests")
        val DEMO_PROFILE_VIS = stringPreferencesKey("demo_profile_vis")
        val DEMO_STORY_VIS = stringPreferencesKey("demo_story_vis")
        val DEMO_STORY_VIEWS = booleanPreferencesKey("demo_story_views")
        val SAVED_AI_NOTES_JSON = stringPreferencesKey("saved_ai_notes_json")
        val GYAAN_CHAT_SESSIONS_JSON = stringPreferencesKey("gyaan_chat_sessions_json")
        val STUDY_DISPLAY_MODE = stringPreferencesKey("study_display_mode")
        val SCHOLARSHIP_REMINDERS_JSON = stringPreferencesKey("scholarship_reminders_json")
    }

    override val activeStudentIdFlow: Flow<Long?> =
        context.smartStudyDataStore.data.map { prefs -> prefs[PrefKeys.ACTIVE_STUDENT_ID] }

    override val isDemoModeFlow: Flow<Boolean> =
        context.smartStudyDataStore.data.map { prefs -> prefs[PrefKeys.IS_DEMO_MODE] ?: false }

    override val selectedLanguageFlow: Flow<AppLanguage> =
        context.smartStudyDataStore.data.map { prefs ->
            prefs[PrefKeys.LANGUAGE]?.let { name ->
                AppLanguage.entries.firstOrNull { it.name == name }
            } ?: AppLanguage.HINDI
        }

    override val savedAiNotesFlow: Flow<List<SavedAiNote>> =
        context.smartStudyDataStore.data.map { prefs ->
            decodeSavedAiNotes(prefs[PrefKeys.SAVED_AI_NOTES_JSON].orEmpty())
        }

    override val gyaanChatSessionsFlow: Flow<List<GyaanChatSession>> =
        context.smartStudyDataStore.data.map { prefs ->
            decodeChatSessions(prefs[PrefKeys.GYAAN_CHAT_SESSIONS_JSON].orEmpty())
        }

    override val studyDisplayModeFlow: Flow<StudyDisplayMode> =
        context.smartStudyDataStore.data.map { prefs ->
            StudyDisplayMode.entries.firstOrNull { it.name == prefs[PrefKeys.STUDY_DISPLAY_MODE] }
                ?: StudyDisplayMode.COLORFUL
        }

    override val scholarshipRemindersFlow: Flow<List<ScholarshipReminderState>> =
        context.smartStudyDataStore.data.map { prefs ->
            decodeScholarshipReminders(prefs[PrefKeys.SCHOLARSHIP_REMINDERS_JSON].orEmpty())
        }

    override val bookmarkedNoteIdsFlow: Flow<Set<String>> =
        dao.observeBookmarkedNoteIds().map { it.toSet() }

    override val recentNoteIdsFlow: Flow<List<String>> =
        dao.observeRecentNoteIds()

    override val completedChapterIdsFlow: Flow<Set<String>> =
        dao.observeCompletedChapterIds().map { it.toSet() }

    override val recentChapterIdsFlow: Flow<List<String>> =
        dao.observeRecentChapterIds()

    override val studyTasksFlow: Flow<List<StudyTask>> =
        dao.observeStudyTasks().map { list ->
            list.map { entity ->
                StudyTask(
                    id = entity.id,
                    title = entity.title,
                    subject = entity.subject,
                    chapterTitle = entity.chapterTitle,
                    goalType = TaskGoalType.entries.firstOrNull { it.name == entity.goalTypeName }
                        ?: TaskGoalType.DAILY,
                    scheduledSlot = entity.scheduledSlot,
                    durationMinutes = entity.durationMinutes,
                    isCompleted = entity.isCompleted,
                    isDemoSeed = entity.isDemoSeed
                )
            }
        }

    override val uploadedChaptersFlow: Flow<List<SyllabusChapter>> =
        dao.observeUploadedChapters().map { list ->
            list.map { entity -> entity.toSyllabusChapter() }
        }

    override val earnedPointsMapFlow: Flow<Map<String, Int>> =
        dao.observeEarnedTestPoints().map { list ->
            list.associate { it.chapterId to it.pointsAwarded }
        }

    override val storiesFlow: Flow<List<StoryItem>> =
        dao.observeAllStories().map { list ->
            val now = System.currentTimeMillis()
            val activeId = activeStudentIdFlow.first()
            list.filter { it.expiresAtMillis > now && it.moderationStatusName != ModerationStatus.REMOVED.name }
                .map { entity ->
                    StoryItem(
                        id = entity.id,
                        authorUsername = entity.authorUsername,
                        authorDisplayName = entity.authorDisplayName,
                        authorClassLabel = entity.authorClassLabel,
                        photoUri = entity.photoUri,
                        caption = entity.caption,
                        stylePreset = StoryStylePreset.entries.firstOrNull { it.name == entity.stylePresetName }
                            ?: StoryStylePreset.ROYAL_BLUE,
                        musicTrackId = entity.musicTrackId,
                        musicTrackTitle = entity.musicTrackTitle,
                        musicArtist = entity.musicArtist,
                        musicSegmentStartSec = entity.musicSegmentStartSec,
                        musicVolumePercent = entity.musicVolumePercent,
                        createdAtMillis = entity.createdAtMillis,
                        expiresAtMillis = entity.expiresAtMillis,
                        baseLikeCount = entity.baseLikeCount,
                        viewCount = entity.viewCount,
                        visibility = ProfileVisibility.entries.firstOrNull { it.name == entity.visibilityName }
                            ?: ProfileVisibility.PUBLIC_STUDENTS,
                        isOwnedByMe = !entity.isDemoContent && (entity.authorStudentId == (activeId ?: -1L)),
                        isDemoContent = entity.isDemoContent,
                        moderationStatus = ModerationStatus.entries.firstOrNull { it.name == entity.moderationStatusName }
                            ?: ModerationStatus.APPROVED
                    )
                }
        }

    override val likedStoryIdsFlow: Flow<Set<String>> =
        dao.observeLikedStoryIds().map { it.toSet() }

    override val submittedReelsFlow: Flow<List<EducationalReel>> =
        dao.observeSubmittedReels().map { list ->
            list.map { entity ->
                EducationalReel(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    category = ReelCategory.entries.firstOrNull { it.name == entity.categoryName }
                        ?: ReelCategory.SCIENCE_EXPLANATION,
                    board = CurriculumBoard.entries.firstOrNull { it.name == entity.boardName }
                        ?: CurriculumBoard.NCERT,
                    educationLevel = EducationLevel.entries.firstOrNull { it.id == entity.levelId }
                        ?: EducationLevel.CLASS_7,
                    subject = entity.subject,
                    chapterId = entity.chapterId,
                    chapterTitle = entity.chapterTitle,
                    topic = entity.topic,
                    durationSeconds = 45,
                    creatorUsername = entity.creatorUsername,
                    creatorDisplayName = entity.creatorDisplayName,
                    subtitlesPreview = entity.subtitlesPreview,
                    sourceReference = entity.sourceReference,
                    videoUri = entity.videoUri,
                    isLockedByPoints = false,
                    pointCost = 0,
                    baseLikeCount = entity.baseLikeCount,
                    viewCount = entity.viewCount,
                    moderationStatus = ModerationStatus.entries.firstOrNull { it.name == entity.moderationStatusName }
                        ?: ModerationStatus.PENDING_REVIEW,
                    isDemoContent = false,
                    isAiVideoPlaceholder = false
                )
            }
        }

    override val likedReelIdsFlow: Flow<Set<String>> =
        dao.observeLikedReelIds().map { it.toSet() }

    override val bookmarkedReelIdsFlow: Flow<Set<String>> =
        dao.observeBookmarkedReelIds().map { it.toSet() }

    override val blockedCreatorsFlow: Flow<Set<String>> =
        dao.observeBlockedCreators().map { it.toSet() }

    override val pointTransactionsFlow: Flow<List<PointTransaction>> =
        dao.observePointTransactions().map { list ->
            list.map {
                PointTransaction(
                    id = it.id,
                    referenceId = it.referenceId,
                    deltaPoints = it.deltaPoints,
                    description = it.description,
                    createdAtMillis = it.createdAtMillis
                )
            }
        }

    override val reelUnlockSessionsFlow: Flow<List<ReelUnlockSession>> =
        dao.observeReelUnlockSessions().map { list ->
            list.map {
                ReelUnlockSession(
                    id = it.id,
                    reelId = it.reelId,
                    reelTitle = it.reelTitle,
                    pointsSpent = it.pointsSpent,
                    durationMinutes = it.durationMinutes,
                    unlockedAtMillis = it.unlockedAtMillis,
                    expiresAtMillis = it.expiresAtMillis
                )
            }
        }

    override suspend fun ensureDemoTasksSeeded() {
        if (dao.countStudyTasks() == 0) {
            SmartStudyCatalog.defaultDemoStudyTasks.forEach { task ->
                dao.insertStudyTask(
                    StudyTaskEntity(
                        title = task.title,
                        subject = task.subject,
                        chapterTitle = task.chapterTitle,
                        goalTypeName = task.goalType.name,
                        scheduledSlot = task.scheduledSlot,
                        durationMinutes = task.durationMinutes,
                        isCompleted = task.isCompleted,
                        isDemoSeed = task.isDemoSeed
                    )
                )
            }
        }
    }

    override suspend fun ensureDemoStoriesSeeded() {
        val now = System.currentTimeMillis()
        dao.deleteExpiredStories(now)
        val existing = dao.observeAllStories().first()
        if (existing.none { it.isDemoContent }) {
            SocialReelsCatalog.buildDemoStories(now).forEach { story ->
                dao.insertStory(
                    StoryEntity(
                        id = story.id,
                        authorStudentId = -99L,
                        authorUsername = story.authorUsername,
                        authorDisplayName = story.authorDisplayName,
                        authorClassLabel = story.authorClassLabel,
                        photoUri = story.photoUri,
                        caption = story.caption,
                        stylePresetName = story.stylePreset.name,
                        musicTrackId = story.musicTrackId,
                        musicTrackTitle = story.musicTrackTitle,
                        musicArtist = story.musicArtist,
                        musicSegmentStartSec = story.musicSegmentStartSec,
                        musicVolumePercent = story.musicVolumePercent,
                        createdAtMillis = story.createdAtMillis,
                        expiresAtMillis = story.expiresAtMillis,
                        baseLikeCount = story.baseLikeCount,
                        viewCount = story.viewCount,
                        visibilityName = story.visibility.name,
                        isDemoContent = true,
                        moderationStatusName = ModerationStatus.APPROVED.name
                    )
                )
            }
        }
    }

    override suspend fun purgeExpiredStories(nowMillis: Long) {
        dao.deleteExpiredStories(nowMillis)
    }

    override suspend fun restoreActiveStudent(): StudentProfile? {
        ensureDemoStoriesSeeded()
        val prefs = context.smartStudyDataStore.data.first()
        val isDemo = prefs[PrefKeys.IS_DEMO_MODE] ?: false
        if (isDemo) {
            val level = prefs[PrefKeys.SELECTED_LEVEL]?.let { id ->
                EducationLevel.entries.firstOrNull { it.id == id }
            } ?: EducationLevel.CLASS_8
            return demoWorkspaceProfile(
                level = level,
                language = selectedLanguageFlow.first(),
                displayName = prefs[PrefKeys.DEMO_DISPLAY_NAME],
                username = prefs[PrefKeys.DEMO_USERNAME],
                photoUri = prefs[PrefKeys.DEMO_PHOTO_URI],
                avatarPresetId = prefs[PrefKeys.DEMO_AVATAR_PRESET],
                bio = prefs[PrefKeys.DEMO_BIO],
                showClassAndInterests = prefs[PrefKeys.DEMO_SHOW_INTERESTS] ?: true,
                profileVisibility = prefs[PrefKeys.DEMO_PROFILE_VIS]?.let { n ->
                    ProfileVisibility.entries.firstOrNull { it.name == n }
                } ?: ProfileVisibility.PUBLIC_STUDENTS,
                storyVisibility = prefs[PrefKeys.DEMO_STORY_VIS]?.let { n ->
                    ProfileVisibility.entries.firstOrNull { it.name == n }
                } ?: ProfileVisibility.PUBLIC_STUDENTS,
                allowStoryViewCounts = prefs[PrefKeys.DEMO_STORY_VIEWS] ?: true
            )
        }
        val studentId = prefs[PrefKeys.ACTIVE_STUDENT_ID] ?: return null
        return dao.findStudentById(studentId)?.toModel()
    }

    override suspend fun registerStudent(payload: RegistrationPayload): AuthResult {
        val cleanContact = payload.contact.trim()
        val existing = dao.findStudentByContact(cleanContact)
        if (existing != null) {
            return AuthResult.Error("An account with this email or mobile already exists in local storage.")
        }
        val salt = generateSalt()
        val hash = hashPassword(payload.rawPassword, salt)
        val sanitizedBase = payload.fullName.trim()
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "_")
            .trim('_')
            .ifBlank { "learner" }
        val generatedUsername = "${sanitizedBase}_${UUID.randomUUID().toString().take(4)}"
        val entity = LocalStudentEntity(
            fullName = payload.fullName.trim(),
            age = payload.age,
            contact = cleanContact,
            passwordHash = hash,
            passwordSalt = salt,
            educationLevelId = payload.educationLevel.id,
            state = payload.state,
            district = payload.district.trim(),
            preferredLanguageName = payload.preferredLanguage.name,
            subjectsCsv = payload.subjects.joinToString(","),
            examInterestsCsv = payload.examInterests.joinToString(","),
            availableDeviceName = payload.availableDevice.name,
            guardianConsentConfirmed = payload.guardianConsentConfirmed,
            username = generatedUsername,
            displayName = payload.fullName.trim(),
            avatarPresetId = AvatarPreset.BOOK_LIGHT.id
        )
        val newId = dao.insertStudent(entity)
        context.smartStudyDataStore.edit { prefs ->
            prefs[PrefKeys.ACTIVE_STUDENT_ID] = newId
            prefs[PrefKeys.IS_DEMO_MODE] = false
            prefs[PrefKeys.LANGUAGE] = payload.preferredLanguage.name
            prefs[PrefKeys.SELECTED_LEVEL] = payload.educationLevel.id
        }
        return AuthResult.Success(entity.copy(id = newId).toModel())
    }

    override suspend fun loginStudent(contact: String, rawPassword: String): AuthResult {
        val cleanContact = contact.trim()
        val found = dao.findStudentByContact(cleanContact)
            ?: return AuthResult.Error("No local account found for \"$cleanContact\". Create a new account or open Demo Mode.")
        val expectedHash = hashPassword(rawPassword, found.passwordSalt)
        if (expectedHash != found.passwordHash) {
            return AuthResult.Error("Incorrect password. Please check and try again.")
        }
        context.smartStudyDataStore.edit { prefs ->
            prefs[PrefKeys.ACTIVE_STUDENT_ID] = found.id
            prefs[PrefKeys.IS_DEMO_MODE] = false
            prefs[PrefKeys.LANGUAGE] = found.preferredLanguageName
            prefs[PrefKeys.SELECTED_LEVEL] = found.educationLevelId
        }
        return AuthResult.Success(found.toModel())
    }

    override suspend fun updateProfile(payload: ProfileUpdatePayload): AuthResult {
        val cleanUsername = payload.username.trim()
            .lowercase()
            .replace(Regex("[^a-z0-9_]+"), "")
        if (cleanUsername.length < 3) {
            return AuthResult.Error("Username must be at least 3 letters/numbers (a-z, 0-9, _).")
        }
        val activeId = activeStudentIdFlow.first()
        if (activeId == null) {
            context.smartStudyDataStore.edit { prefs ->
                prefs[PrefKeys.LANGUAGE] = payload.preferredLanguage.name
                prefs[PrefKeys.SELECTED_LEVEL] = payload.educationLevel.id
                prefs[PrefKeys.DEMO_DISPLAY_NAME] = payload.displayName.trim().ifBlank { "Student (Demo Mode)" }
                prefs[PrefKeys.DEMO_USERNAME] = cleanUsername
                if (payload.profilePhotoUri != null) {
                    prefs[PrefKeys.DEMO_PHOTO_URI] = payload.profilePhotoUri
                } else {
                    prefs.remove(PrefKeys.DEMO_PHOTO_URI)
                }
                prefs[PrefKeys.DEMO_AVATAR_PRESET] = payload.avatarPresetId
                prefs[PrefKeys.DEMO_BIO] = payload.bio.trim()
                prefs[PrefKeys.DEMO_SHOW_INTERESTS] = payload.showClassAndInterests
                prefs[PrefKeys.DEMO_PROFILE_VIS] = payload.profileVisibility.name
                prefs[PrefKeys.DEMO_STORY_VIS] = payload.storyVisibility.name
                prefs[PrefKeys.DEMO_STORY_VIEWS] = payload.allowStoryViewCounts
            }
            val demo = demoWorkspaceProfile(
                level = payload.educationLevel,
                language = payload.preferredLanguage,
                displayName = payload.displayName.trim().ifBlank { "Student (Demo Mode)" },
                username = cleanUsername,
                photoUri = payload.profilePhotoUri,
                avatarPresetId = payload.avatarPresetId,
                bio = payload.bio.trim(),
                showClassAndInterests = payload.showClassAndInterests,
                profileVisibility = payload.profileVisibility,
                storyVisibility = payload.storyVisibility,
                allowStoryViewCounts = payload.allowStoryViewCounts
            ).copy(
                subjects = payload.subjects,
                examInterests = payload.examInterests,
                state = payload.state,
                district = payload.district,
                availableDevice = payload.availableDevice
            )
            return AuthResult.Success(demo)
        }

        val duplicateUsername = dao.findOtherStudentByUsername(cleanUsername, activeId)
        if (duplicateUsername != null) {
            return AuthResult.Error("Username \"@$cleanUsername\" is already used by another local account.")
        }

        dao.updateStudentProfile(
            id = activeId,
            fullName = payload.fullName.trim(),
            displayName = payload.displayName.trim().ifBlank { payload.fullName.trim() },
            username = cleanUsername,
            profilePhotoUri = payload.profilePhotoUri,
            avatarPresetId = payload.avatarPresetId,
            bio = payload.bio.trim(),
            showClassAndInterests = payload.showClassAndInterests,
            profileVisibilityName = payload.profileVisibility.name,
            storyVisibilityName = payload.storyVisibility.name,
            allowStoryViewCounts = payload.allowStoryViewCounts,
            levelId = payload.educationLevel.id,
            state = payload.state,
            district = payload.district.trim(),
            languageName = payload.preferredLanguage.name,
            subjectsCsv = payload.subjects.joinToString(","),
            examInterestsCsv = payload.examInterests.joinToString(","),
            deviceName = payload.availableDevice.name
        )
        context.smartStudyDataStore.edit { prefs ->
            prefs[PrefKeys.LANGUAGE] = payload.preferredLanguage.name
            prefs[PrefKeys.SELECTED_LEVEL] = payload.educationLevel.id
        }
        val updated = dao.findStudentById(activeId)?.toModel()
            ?: return AuthResult.Error("Profile could not be reloaded.")
        return AuthResult.Success(updated)
    }

    override suspend fun enterDemoSession() {
        ensureDemoTasksSeeded()
        ensureDemoStoriesSeeded()
        context.smartStudyDataStore.edit { prefs ->
            prefs.remove(PrefKeys.ACTIVE_STUDENT_ID)
            prefs[PrefKeys.IS_DEMO_MODE] = true
        }
    }

    override suspend fun logout() {
        context.smartStudyDataStore.edit { prefs ->
            prefs.remove(PrefKeys.ACTIVE_STUDENT_ID)
            prefs[PrefKeys.IS_DEMO_MODE] = false
        }
    }

    override suspend fun setLanguage(language: AppLanguage) {
        context.smartStudyDataStore.edit { prefs ->
            prefs[PrefKeys.LANGUAGE] = language.name
        }
        val activeId = activeStudentIdFlow.first()
        if (activeId != null) {
            val student = dao.findStudentById(activeId)
            if (student != null) {
                dao.updateStudentPreferences(activeId, language.name, student.educationLevelId)
            }
        }
    }

    override suspend fun updateSelectedLevel(level: EducationLevel) {
        context.smartStudyDataStore.edit { prefs ->
            prefs[PrefKeys.SELECTED_LEVEL] = level.id
        }
        val activeId = activeStudentIdFlow.first()
        if (activeId != null) {
            val student = dao.findStudentById(activeId)
            if (student != null) {
                dao.updateStudentPreferences(activeId, student.preferredLanguageName, level.id)
            }
        }
    }

    override suspend fun toggleBookmark(noteId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            dao.removeBookmark(noteId)
        } else {
            dao.addBookmark(NoteBookmarkEntity(noteId = noteId))
        }
    }

    override suspend fun recordNoteOpened(noteId: String) {
        dao.upsertRecentNote(RecentNoteEntity(noteId = noteId))
    }

    override suspend fun toggleChapterCompletion(chapterId: String, currentlyCompleted: Boolean) {
        if (currentlyCompleted) {
            dao.markChapterIncomplete(chapterId)
        } else {
            dao.markChapterCompleted(ChapterCompletionEntity(chapterId = chapterId))
        }
    }

    override suspend fun recordChapterOpened(chapterId: String) {
        dao.upsertRecentChapter(RecentChapterEntity(chapterId = chapterId))
    }

    override suspend fun addStudyTask(
        title: String,
        subject: String,
        chapterTitle: String,
        goalType: TaskGoalType,
        slot: String,
        durationMinutes: Int
    ) {
        dao.insertStudyTask(
            StudyTaskEntity(
                title = title.trim(),
                subject = subject,
                chapterTitle = chapterTitle,
                goalTypeName = goalType.name,
                scheduledSlot = slot.ifBlank { "Flexible Slot" },
                durationMinutes = durationMinutes.coerceIn(10, 360),
                isCompleted = false,
                isDemoSeed = false
            )
        )
    }

    override suspend fun updateStudyTask(
        taskId: Long,
        title: String,
        subject: String,
        chapterTitle: String,
        goalType: TaskGoalType,
        slot: String,
        durationMinutes: Int
    ) {
        dao.updateStudyTaskDetails(
            taskId = taskId,
            title = title.trim(),
            subject = subject,
            chapterTitle = chapterTitle,
            goalTypeName = goalType.name,
            scheduledSlot = slot.ifBlank { "Flexible Slot" },
            durationMinutes = durationMinutes.coerceIn(10, 360)
        )
    }

    override suspend fun toggleTaskCompletion(taskId: Long, completed: Boolean) {
        dao.updateStudyTaskCompletion(taskId, completed)
    }

    override suspend fun deleteStudyTask(taskId: Long) {
        dao.deleteStudyTask(taskId)
    }

    override suspend fun uploadCustomChapter(payload: ChapterUploadPayload) {
        val id = "uploaded_${UUID.randomUUID().toString().take(8)}"
        dao.insertUploadedChapter(
            UploadedChapterEntity(
                id = id,
                boardName = payload.board.name,
                levelId = payload.level.id,
                subject = payload.subject,
                chapterNumber = payload.chapterNumber,
                titleEn = payload.titleEn.trim(),
                titleHi = payload.titleHi.trim().ifBlank { payload.titleEn.trim() },
                topicTitle = payload.topicTitle.trim().ifBlank { "Core Topic" },
                simpleExplanation = payload.simpleExplanation.trim(),
                definitions = payload.definitions.trim(),
                examples = payload.examples.trim(),
                importantPoints = payload.importantPoints.trim()
            )
        )
    }

    override suspend fun deleteUploadedChapter(chapterId: String) {
        dao.deleteUploadedChapter(chapterId)
    }

    override suspend fun recordTestPointsIfFirstAttempt(
        chapterId: String,
        points: Int,
        percentage: Int
    ): Boolean {
        val existing = dao.getEarnedPointsForChapter(chapterId)
        if (existing != null) {
            return false
        }
        val insertedRow = dao.insertEarnedTestPointIfAbsent(
            EarnedTestPointEntity(
                chapterId = chapterId,
                pointsAwarded = points,
                bestPercentage = percentage
            )
        )
        return insertedRow != -1L
    }

    override suspend fun createPhotoStory(author: StudentProfile?, payload: CreateStoryPayload) {
        val now = System.currentTimeMillis()
        val expiresAt = now + 24 * 3600_000L
        val activeId = activeStudentIdFlow.first() ?: -1L
        val username = author?.username?.ifBlank { "demo_student" } ?: "demo_student"
        val displayName = author?.displayName?.ifBlank { author.fullName } ?: "Student (Demo Mode)"
        val classLabel = author?.educationLevel?.labelEn ?: "Class 8"

        dao.insertStory(
            StoryEntity(
                id = "story_${UUID.randomUUID().toString().take(10)}",
                authorStudentId = activeId,
                authorUsername = username,
                authorDisplayName = displayName,
                authorClassLabel = classLabel,
                photoUri = payload.photoUri,
                caption = payload.caption.trim(),
                stylePresetName = payload.stylePreset.name,
                musicTrackId = payload.musicTrack?.id,
                musicTrackTitle = payload.musicTrack?.title,
                musicArtist = payload.musicTrack?.artist,
                musicSegmentStartSec = payload.musicSegmentStartSec,
                musicVolumePercent = payload.musicVolumePercent,
                createdAtMillis = now,
                expiresAtMillis = expiresAt,
                baseLikeCount = 0,
                viewCount = 1,
                visibilityName = payload.visibility.name,
                isDemoContent = false,
                moderationStatusName = ModerationStatus.APPROVED.name
            )
        )
    }

    override suspend fun deleteOwnStory(storyId: String) {
        dao.deleteStory(storyId)
        dao.deleteStoryLike(storyId)
    }

    override suspend fun toggleStoryLike(storyId: String, currentlyLiked: Boolean) {
        if (currentlyLiked) {
            dao.deleteStoryLike(storyId)
        } else {
            dao.insertStoryLike(StoryLikeEntity(storyId = storyId))
        }
    }

    override suspend fun recordStoryView(storyId: String) {
        dao.incrementStoryViewCount(storyId)
    }

    override suspend fun reportStory(storyId: String, reason: String) {
        dao.insertStoryReport(StoryReportEntity(storyId = storyId, reason = reason.trim()))
    }

    override suspend fun submitEducationalReel(author: StudentProfile?, payload: SubmitReelPayload) {
        val activeId = activeStudentIdFlow.first() ?: -1L
        val username = author?.username?.ifBlank { "demo_student" } ?: "demo_student"
        val displayName = author?.displayName?.ifBlank { author.fullName } ?: "Student (Demo Mode)"

        dao.insertSubmittedReel(
            SubmittedReelEntity(
                id = "reel_user_${UUID.randomUUID().toString().take(8)}",
                title = payload.title.trim(),
                description = payload.description.trim(),
                categoryName = payload.category.name,
                boardName = payload.board.name,
                levelId = payload.educationLevel.id,
                subject = payload.subject,
                chapterId = payload.chapterId,
                chapterTitle = payload.chapterTitle,
                topic = payload.topic.trim().ifBlank { "Core Concept" },
                videoUri = payload.videoUri,
                subtitlesPreview = payload.subtitlesPreview.trim(),
                sourceReference = payload.sourceReference.trim().ifBlank { "Student-submitted educational reference" },
                creatorStudentId = activeId,
                creatorUsername = username,
                creatorDisplayName = displayName,
                moderationStatusName = ModerationStatus.PENDING_REVIEW.name
            )
        )
    }

    override suspend fun moderateReelStatus(reelId: String, status: ModerationStatus) {
        dao.updateSubmittedReelStatus(reelId, status.name)
    }

    override suspend fun deleteSubmittedReel(reelId: String) {
        dao.deleteSubmittedReel(reelId)
        dao.deleteReelLike(reelId)
        dao.deleteReelBookmark(reelId)
    }

    override suspend fun toggleReelLike(reelId: String, currentlyLiked: Boolean) {
        if (currentlyLiked) {
            dao.deleteReelLike(reelId)
        } else {
            dao.insertReelLike(ReelLikeEntity(reelId = reelId))
        }
    }

    override suspend fun toggleReelBookmark(reelId: String, currentlySaved: Boolean) {
        if (currentlySaved) {
            dao.deleteReelBookmark(reelId)
        } else {
            dao.insertReelBookmark(ReelBookmarkEntity(reelId = reelId))
        }
    }

    override suspend fun reportReel(reelId: String, reason: String) {
        dao.insertReelReport(ReelReportEntity(reelId = reelId, reason = reason.trim()))
    }

    override suspend fun blockCreator(username: String) {
        dao.insertBlockedCreator(BlockedCreatorEntity(username = username))
    }

    override suspend fun unblockCreator(username: String) {
        dao.removeBlockedCreator(username)
    }

    override suspend fun awardVerifiedQuizWinPoints(
        matchId: String,
        points: Int,
        summary: String
    ): Boolean {
        val insertedId = dao.insertPointTransactionIfUnique(
            PointTransactionEntity(
                referenceId = "quiz_win_$matchId",
                deltaPoints = points,
                description = summary
            )
        )
        return insertedId != -1L
    }

    override suspend fun tryUnlockLockedReel(
        reelId: String,
        reelTitle: String,
        pointCost: Int,
        durationMinutes: Int
    ): UnlockTransactionOutcome {
        return dao.trySpendPointsToUnlockReel(
            reelId = reelId,
            reelTitle = reelTitle,
            pointCost = pointCost,
            durationMinutes = durationMinutes,
            nowMillis = System.currentTimeMillis()
        )
    }

    override suspend fun saveAiNote(note: SavedAiNote) {
        context.smartStudyDataStore.edit { prefs ->
            val current = decodeSavedAiNotes(prefs[PrefKeys.SAVED_AI_NOTES_JSON].orEmpty())
                .filterNot { it.id == note.id }
            prefs[PrefKeys.SAVED_AI_NOTES_JSON] = encodeSavedAiNotes(listOf(note) + current)
        }
    }

    override suspend fun toggleSavedAiNoteBookmark(noteId: String) {
        context.smartStudyDataStore.edit { prefs ->
            val current = decodeSavedAiNotes(prefs[PrefKeys.SAVED_AI_NOTES_JSON].orEmpty())
            val updated = current.map { n ->
                if (n.id == noteId) n.copy(isBookmarked = !n.isBookmarked) else n
            }
            prefs[PrefKeys.SAVED_AI_NOTES_JSON] = encodeSavedAiNotes(updated)
        }
    }

    override suspend fun deleteSavedAiNote(noteId: String) {
        context.smartStudyDataStore.edit { prefs ->
            val updated = decodeSavedAiNotes(prefs[PrefKeys.SAVED_AI_NOTES_JSON].orEmpty())
                .filterNot { it.id == noteId }
            prefs[PrefKeys.SAVED_AI_NOTES_JSON] = encodeSavedAiNotes(updated)
        }
    }

    override suspend fun upsertGyaanChatSession(session: GyaanChatSession) {
        context.smartStudyDataStore.edit { prefs ->
            val current = decodeChatSessions(prefs[PrefKeys.GYAAN_CHAT_SESSIONS_JSON].orEmpty())
                .filterNot { it.id == session.id }
            val next = (listOf(session) + current).take(15)
            prefs[PrefKeys.GYAAN_CHAT_SESSIONS_JSON] = encodeChatSessions(next)
        }
    }

    override suspend fun deleteGyaanChatSession(sessionId: String) {
        context.smartStudyDataStore.edit { prefs ->
            val updated = decodeChatSessions(prefs[PrefKeys.GYAAN_CHAT_SESSIONS_JSON].orEmpty())
                .filterNot { it.id == sessionId }
            prefs[PrefKeys.GYAAN_CHAT_SESSIONS_JSON] = encodeChatSessions(updated)
        }
    }

    override suspend fun setStudyDisplayMode(mode: StudyDisplayMode) {
        context.smartStudyDataStore.edit { prefs ->
            prefs[PrefKeys.STUDY_DISPLAY_MODE] = mode.name
        }
    }

    override suspend fun toggleScholarshipReminder(scholarshipId: String, title: String) {
        context.smartStudyDataStore.edit { prefs ->
            val current = decodeScholarshipReminders(prefs[PrefKeys.SCHOLARSHIP_REMINDERS_JSON].orEmpty())
            val existing = current.firstOrNull { it.scholarshipId == scholarshipId }
            val updated = if (existing == null) {
                current + ScholarshipReminderState(
                    scholarshipId = scholarshipId,
                    scholarshipTitle = title,
                    isOptedIn = true,
                    isFormCompleted = false,
                    updatedAtMillis = System.currentTimeMillis()
                )
            } else {
                current.map {
                    if (it.scholarshipId == scholarshipId) {
                        it.copy(
                            isOptedIn = !it.isOptedIn,
                            updatedAtMillis = System.currentTimeMillis()
                        )
                    } else it
                }
            }
            prefs[PrefKeys.SCHOLARSHIP_REMINDERS_JSON] = encodeScholarshipReminders(updated)
        }
    }

    override suspend fun markScholarshipFormCompleted(scholarshipId: String, title: String, completed: Boolean) {
        context.smartStudyDataStore.edit { prefs ->
            val current = decodeScholarshipReminders(prefs[PrefKeys.SCHOLARSHIP_REMINDERS_JSON].orEmpty())
            val existing = current.firstOrNull { it.scholarshipId == scholarshipId }
            val updated = if (existing == null) {
                current + ScholarshipReminderState(
                    scholarshipId = scholarshipId,
                    scholarshipTitle = title,
                    isOptedIn = false,
                    isFormCompleted = completed,
                    updatedAtMillis = System.currentTimeMillis()
                )
            } else {
                current.map {
                    if (it.scholarshipId == scholarshipId) {
                        it.copy(
                            isFormCompleted = completed,
                            isOptedIn = if (completed) false else it.isOptedIn,
                            updatedAtMillis = System.currentTimeMillis()
                        )
                    } else it
                }
            }
            prefs[PrefKeys.SCHOLARSHIP_REMINDERS_JSON] = encodeScholarshipReminders(updated)
        }
    }

    override suspend fun clearAllLocalStudyProgress() {
        dao.clearBookmarks()
        dao.clearRecentNotes()
        dao.clearCompletions()
        dao.clearRecentChapters()
        dao.clearStudyTasks()
        dao.clearEarnedPoints()
        dao.clearPointTransactions()
        dao.clearReelUnlockSessions()
        context.smartStudyDataStore.edit { prefs ->
            prefs.remove(PrefKeys.SAVED_AI_NOTES_JSON)
            prefs.remove(PrefKeys.GYAAN_CHAT_SESSIONS_JSON)
            prefs.remove(PrefKeys.SCHOLARSHIP_REMINDERS_JSON)
        }
    }

    private fun encodeSavedAiNotes(notes: List<SavedAiNote>): String {
        val arr = JSONArray()
        notes.forEach { n ->
            val obj = JSONObject().apply {
                put("id", n.id)
                put("title", n.title)
                put("board", n.board.name)
                put("educationLevel", n.educationLevel.id)
                put("examName", n.examName)
                put("subject", n.subject)
                put("chapterId", n.chapterId)
                put("chapterTitle", n.chapterTitle)
                put("topic", n.topic)
                put("learningLevel", n.learningLevel.name)
                put("language", n.language.name)
                put("contentType", n.contentType.name)
                put("introSection", n.introSection)
                put("simpleExplanation", n.simpleExplanation)
                put("definitionsSection", JSONArray(n.definitionsSection))
                put("rulesAndFactsSection", JSONArray(n.rulesAndFactsSection))
                put("examplesSection", JSONArray(n.examplesSection))
                put("importantPointsSection", JSONArray(n.importantPointsSection))
                val qaArr = JSONArray()
                n.qaSection.forEach { (q, a) ->
                    qaArr.put(JSONObject().apply { put("q", q); put("a", a) })
                }
                put("qaSection", qaArr)
                put("practiceSection", JSONArray(n.practiceSection))
                put("isBookmarked", n.isBookmarked)
                put("isDemoPreview", n.isDemoPreview)
                put("createdAtMillis", n.createdAtMillis)
            }
            arr.put(obj)
        }
        return arr.toString()
    }

    private fun decodeSavedAiNotes(raw: String): List<SavedAiNote> {
        if (raw.isBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                fun strList(key: String): List<String> {
                    val j = obj.optJSONArray(key) ?: return emptyList()
                    return (0 until j.length()).map { j.optString(it) }.filter { it.isNotBlank() }
                }
                val qaJ = obj.optJSONArray("qaSection")
                val qaList = if (qaJ != null) {
                    (0 until qaJ.length()).mapNotNull { qIdx ->
                        val item = qaJ.optJSONObject(qIdx) ?: return@mapNotNull null
                        item.optString("q") to item.optString("a")
                    }
                } else emptyList()

                SavedAiNote(
                    id = obj.optString("id"),
                    title = obj.optString("title"),
                    board = CurriculumBoard.entries.firstOrNull { it.name == obj.optString("board") } ?: CurriculumBoard.NCERT,
                    educationLevel = EducationLevel.entries.firstOrNull { it.id == obj.optString("educationLevel") } ?: EducationLevel.CLASS_8,
                    examName = obj.optString("examName", "School & Board Exams"),
                    subject = obj.optString("subject", "Science"),
                    chapterId = obj.optString("chapterId"),
                    chapterTitle = obj.optString("chapterTitle"),
                    topic = obj.optString("topic"),
                    learningLevel = LearningLevel.entries.firstOrNull { it.name == obj.optString("learningLevel") } ?: LearningLevel.LEVEL_1,
                    language = AppLanguage.entries.firstOrNull { it.name == obj.optString("language") } ?: AppLanguage.BILINGUAL,
                    contentType = GyaanContentType.entries.firstOrNull { it.name == obj.optString("contentType") } ?: GyaanContentType.CHAPTER_NOTES,
                    introSection = obj.optString("introSection"),
                    simpleExplanation = obj.optString("simpleExplanation"),
                    definitionsSection = strList("definitionsSection"),
                    rulesAndFactsSection = strList("rulesAndFactsSection"),
                    examplesSection = strList("examplesSection"),
                    importantPointsSection = strList("importantPointsSection"),
                    qaSection = qaList,
                    practiceSection = strList("practiceSection"),
                    isBookmarked = obj.optBoolean("isBookmarked", false),
                    isDemoPreview = obj.optBoolean("isDemoPreview", true),
                    createdAtMillis = obj.optLong("createdAtMillis", System.currentTimeMillis())
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeChatSessions(sessions: List<GyaanChatSession>): String {
        val arr = JSONArray()
        sessions.forEach { s ->
            val msgArr = JSONArray()
            s.messages.forEach { m ->
                msgArr.put(
                    JSONObject().apply {
                        put("id", m.id)
                        put("isFromStudent", m.isFromStudent)
                        put("text", m.text)
                        put("isSystemNotice", m.isSystemNotice)
                    }
                )
            }
            arr.put(
                JSONObject().apply {
                    put("id", s.id)
                    put("title", s.title)
                    put("language", s.language.name)
                    put("updatedAtMillis", s.updatedAtMillis)
                    put("messages", msgArr)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeChatSessions(raw: String): List<GyaanChatSession> {
        if (raw.isBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                val msgArr = obj.optJSONArray("messages") ?: JSONArray()
                val msgs = (0 until msgArr.length()).map { mIdx ->
                    val m = msgArr.getJSONObject(mIdx)
                    GyaanChatMessage(
                        id = m.optString("id"),
                        isFromStudent = m.optBoolean("isFromStudent", false),
                        text = m.optString("text"),
                        isSystemNotice = m.optBoolean("isSystemNotice", false)
                    )
                }
                GyaanChatSession(
                    id = obj.optString("id"),
                    title = obj.optString("title", "Study Chat"),
                    language = AppLanguage.entries.firstOrNull { it.name == obj.optString("language") } ?: AppLanguage.BILINGUAL,
                    messages = msgs,
                    updatedAtMillis = obj.optLong("updatedAtMillis", System.currentTimeMillis())
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeScholarshipReminders(items: List<ScholarshipReminderState>): String {
        val arr = JSONArray()
        items.forEach { r ->
            arr.put(
                JSONObject().apply {
                    put("scholarshipId", r.scholarshipId)
                    put("scholarshipTitle", r.scholarshipTitle)
                    put("isOptedIn", r.isOptedIn)
                    put("isFormCompleted", r.isFormCompleted)
                    put("updatedAtMillis", r.updatedAtMillis)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeScholarshipReminders(raw: String): List<ScholarshipReminderState> {
        if (raw.isBlank()) return emptyList()
        return try {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { idx ->
                val obj = arr.getJSONObject(idx)
                ScholarshipReminderState(
                    scholarshipId = obj.optString("scholarshipId"),
                    scholarshipTitle = obj.optString("scholarshipTitle"),
                    isOptedIn = obj.optBoolean("isOptedIn", false),
                    isFormCompleted = obj.optBoolean("isFormCompleted", false),
                    updatedAtMillis = obj.optLong("updatedAtMillis", System.currentTimeMillis())
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun generateSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return Base64.getEncoder().encodeToString(bytes)
    }

    private fun hashPassword(password: String, salt: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val bytes = digest.digest("$salt:$password".toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }

    companion object {
        fun demoWorkspaceProfile(
            level: EducationLevel = EducationLevel.CLASS_8,
            language: AppLanguage = AppLanguage.BILINGUAL,
            displayName: String? = null,
            username: String? = null,
            photoUri: String? = null,
            avatarPresetId: String? = null,
            bio: String? = null,
            showClassAndInterests: Boolean = true,
            profileVisibility: ProfileVisibility = ProfileVisibility.PUBLIC_STUDENTS,
            storyVisibility: ProfileVisibility = ProfileVisibility.PUBLIC_STUDENTS,
            allowStoryViewCounts: Boolean = true
        ): StudentProfile = StudentProfile(
            id = -1L,
            fullName = displayName ?: "Student (Demo Mode)",
            age = 0,
            contact = "Demo Workspace",
            educationLevel = level,
            state = "Not specified (Demo)",
            district = "Not specified",
            preferredLanguage = language,
            subjects = setOf("Science", "Mathematics", "English"),
            examInterests = setOf("School & Board Exams"),
            availableDevice = DeviceType.SMARTPHONE,
            guardianConsentConfirmed = true,
            isDemoMode = true,
            username = username ?: "demo_learner",
            displayName = displayName ?: "Student (Demo Mode)",
            profilePhotoUri = photoUri,
            avatarPresetId = avatarPresetId ?: AvatarPreset.BOOK_LIGHT.id,
            bio = bio ?: "Exploring Smart Study concepts safely.",
            showClassAndInterests = showClassAndInterests,
            profileVisibility = profileVisibility,
            storyVisibility = storyVisibility,
            allowStoryViewCounts = allowStoryViewCounts
        )
    }
}

private fun UploadedChapterEntity.toSyllabusChapter(): SyllabusChapter {
    val parsedBoard = CurriculumBoard.entries.firstOrNull { it.name == boardName } ?: CurriculumBoard.NCERT
    val defs = definitions.lines().filter { it.isNotBlank() }.ifEmpty { listOf("Original uploaded definition.") }
    val exs = examples.lines().filter { it.isNotBlank() }.ifEmpty { listOf("Original uploaded example.") }
    val pts = importantPoints.lines().filter { it.isNotBlank() }.ifEmpty { listOf("Review core explanation carefully.") }
    val material = ChapterLevelMaterial(
        simpleExplanation = simpleExplanation.ifBlank { "Uploaded study explanation for $titleEn." },
        definitionsAndRules = defs,
        examples = exs,
        importantPoints = pts,
        questionsAndAnswers = listOf("Q: Summarize $titleEn" to simpleExplanation.ifBlank { "Review uploaded notes." }),
        practicePrompts = listOf("Practice key ideas from $topicTitle.")
    )
    return SyllabusChapter(
        id = id,
        chapterNumber = chapterNumber,
        titleEn = titleEn,
        titleHi = titleHi,
        board = parsedBoard,
        subject = subject,
        levelId = levelId,
        examId = "school_board",
        introductionEn = simpleExplanation.ifBlank { "Uploaded chapter content under $boardName." },
        introductionHi = titleHi,
        learningObjectives = pts,
        studyMaterialSections = listOf(simpleExplanation) + defs,
        topics = listOf(
            SyllabusTopic(
                id = "${id}_t1",
                titleEn = topicTitle,
                titleHi = topicTitle,
                summaryEn = simpleExplanation.take(90),
                estimatedMinutes = 25
            )
        ),
        levelMaterials = LearningLevel.entries.associateWith { material },
        origin = ContentOrigin.UPLOADED_ORIGINAL,
        isDemoContent = false
    )
}

private fun LocalStudentEntity.toModel(): StudentProfile {
    val level = EducationLevel.entries.firstOrNull { it.id == educationLevelId } ?: EducationLevel.CLASS_8
    val language = AppLanguage.entries.firstOrNull { it.name == preferredLanguageName } ?: AppLanguage.BILINGUAL
    val device = DeviceType.entries.firstOrNull { it.name == availableDeviceName } ?: DeviceType.SMARTPHONE
    val resolvedUsername = username.ifBlank {
        fullName.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_').ifBlank { "learner_$id" }
    }
    return StudentProfile(
        id = id,
        fullName = fullName,
        age = age,
        contact = contact,
        educationLevel = level,
        state = state,
        district = district,
        preferredLanguage = language,
        subjects = subjectsCsv.split(",").filter { it.isNotBlank() }.toSet(),
        examInterests = examInterestsCsv.split(",").filter { it.isNotBlank() }.toSet(),
        availableDevice = device,
        guardianConsentConfirmed = guardianConsentConfirmed,
        isDemoMode = false,
        username = resolvedUsername,
        displayName = displayName.ifBlank { fullName },
        profilePhotoUri = profilePhotoUri,
        avatarPresetId = avatarPresetId.ifBlank { AvatarPreset.BOOK_LIGHT.id },
        bio = bio,
        showClassAndInterests = showClassAndInterests,
        profileVisibility = ProfileVisibility.entries.firstOrNull { it.name == profileVisibilityName }
            ?: ProfileVisibility.PUBLIC_STUDENTS,
        storyVisibility = ProfileVisibility.entries.firstOrNull { it.name == storyVisibilityName }
            ?: ProfileVisibility.PUBLIC_STUDENTS,
        allowStoryViewCounts = allowStoryViewCounts
    )
}
