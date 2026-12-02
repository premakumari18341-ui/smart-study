package com.example.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.local.ChapterCompletionEntity
import com.example.data.local.EarnedTestPointEntity
import com.example.data.local.LocalStudentEntity
import com.example.data.local.NoteBookmarkEntity
import com.example.data.local.RecentChapterEntity
import com.example.data.local.RecentNoteEntity
import com.example.data.local.SmartStudyDao
import com.example.data.local.StudyTaskEntity
import com.example.data.local.UploadedChapterEntity
import com.example.data.model.AppLanguage
import com.example.data.model.ChapterLevelMaterial
import com.example.data.model.ContentOrigin
import com.example.data.model.CurriculumBoard
import com.example.data.model.DeviceType
import com.example.data.model.EducationLevel
import com.example.data.model.LearningLevel
import com.example.data.model.StudentProfile
import com.example.data.model.StudyTask
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusTopic
import com.example.data.model.TaskGoalType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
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

    suspend fun ensureDemoTasksSeeded()
    suspend fun restoreActiveStudent(): StudentProfile?
    suspend fun registerStudent(payload: RegistrationPayload): AuthResult
    suspend fun loginStudent(contact: String, rawPassword: String): AuthResult
    suspend fun updateProfile(payload: ProfileUpdatePayload): StudentProfile?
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
    }

    override val activeStudentIdFlow: Flow<Long?> =
        context.smartStudyDataStore.data.map { prefs -> prefs[PrefKeys.ACTIVE_STUDENT_ID] }

    override val isDemoModeFlow: Flow<Boolean> =
        context.smartStudyDataStore.data.map { prefs -> prefs[PrefKeys.IS_DEMO_MODE] ?: false }

    override val selectedLanguageFlow: Flow<AppLanguage> =
        context.smartStudyDataStore.data.map { prefs ->
            prefs[PrefKeys.LANGUAGE]?.let { name ->
                AppLanguage.entries.firstOrNull { it.name == name }
            } ?: AppLanguage.BILINGUAL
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

    override suspend fun restoreActiveStudent(): StudentProfile? {
        val prefs = context.smartStudyDataStore.data.first()
        val isDemo = prefs[PrefKeys.IS_DEMO_MODE] ?: false
        if (isDemo) {
            val level = prefs[PrefKeys.SELECTED_LEVEL]?.let { id ->
                EducationLevel.entries.firstOrNull { it.id == id }
            } ?: EducationLevel.CLASS_8
            return demoWorkspaceProfile(level, selectedLanguageFlow.first())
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
            guardianConsentConfirmed = payload.guardianConsentConfirmed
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

    override suspend fun updateProfile(payload: ProfileUpdatePayload): StudentProfile? {
        val activeId = activeStudentIdFlow.first()
        if (activeId == null) {
            context.smartStudyDataStore.edit { prefs ->
                prefs[PrefKeys.LANGUAGE] = payload.preferredLanguage.name
                prefs[PrefKeys.SELECTED_LEVEL] = payload.educationLevel.id
            }
            return demoWorkspaceProfile(payload.educationLevel, payload.preferredLanguage).copy(
                subjects = payload.subjects,
                examInterests = payload.examInterests,
                state = payload.state,
                district = payload.district,
                availableDevice = payload.availableDevice
            )
        }
        dao.updateStudentProfile(
            id = activeId,
            fullName = payload.fullName.trim(),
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
        return dao.findStudentById(activeId)?.toModel()
    }

    override suspend fun enterDemoSession() {
        ensureDemoTasksSeeded()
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
            return false // Duplicate reward blocked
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

    override suspend fun clearAllLocalStudyProgress() {
        dao.clearBookmarks()
        dao.clearRecentNotes()
        dao.clearCompletions()
        dao.clearRecentChapters()
        dao.clearStudyTasks()
        dao.clearEarnedPoints()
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
            language: AppLanguage = AppLanguage.BILINGUAL
        ): StudentProfile = StudentProfile(
            id = -1L,
            fullName = "Student (Demo Mode)",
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
            isDemoMode = true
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
        isDemoMode = false
    )
}
