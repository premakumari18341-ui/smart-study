package com.example.ui

import android.app.Application
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.SmartStudyDatabase
import com.example.data.model.ActiveRewardPass
import com.example.data.model.AppLanguage
import com.example.data.model.ChapterTestResult
import com.example.data.model.CurriculumBoard
import com.example.data.model.DeviceType
import com.example.data.model.EducationLevel
import com.example.data.model.GyaanChatMessage
import com.example.data.model.GyaanContentType
import com.example.data.model.LearningLevel
import com.example.data.model.QuestionReviewItem
import com.example.data.model.RewardDurationOption
import com.example.data.model.StudentProfile
import com.example.data.model.StudyNote
import com.example.data.model.StudyTask
import com.example.data.model.SyllabusChapter
import com.example.data.model.TaskGoalType
import com.example.data.repository.AuthResult
import com.example.data.repository.ChapterUploadPayload
import com.example.data.repository.LocalSmartStudyRepository
import com.example.data.repository.ProfileUpdatePayload
import com.example.data.repository.RegistrationPayload
import com.example.data.repository.SmartStudyCatalog
import com.example.data.repository.SmartStudyRepository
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

data class SmartStudyUiState(
    val showSplash: Boolean = true,
    val isLoadingSession: Boolean = true,
    val activeStudent: StudentProfile? = null,
    val currentLanguage: AppLanguage = AppLanguage.BILINGUAL,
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
    val gyaanDraftPreview: String = "",
    val gyaanDraftRequestedLabel: String = "",
    val lastTestResult: ChapterTestResult? = null,
    val configuredRewardDuration: RewardDurationOption = RewardDurationOption.TWO_HOURS,
    val activeRewardPass: ActiveRewardPass? = null,
    val authError: String? = null,
    val statusMessage: String? = null
) {
    val isAuthenticatedOrDemo: Boolean
        get() = activeStudent != null

    val allAvailableChapters: List<SyllabusChapter>
        get() = uploadedChapters + SmartStudyCatalog.syllabusChapters

    val totalEarnedPoints: Int
        get() = earnedPointsByChapter.values.sum()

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
            text = "नमस्ते! I am GYAAN (ज्ञान), your Smart Study AI Teacher.\n\n" +
                "Status: Live AI responses require AI API integration (not yet connected in this offline Phase 2 build). " +
                "You can type Hindi or English questions here to preview the chat workflow, or launch Gyaan Practice & Gyaan Quiz below.",
            isSystemNotice = true
        )
    ),
    val gyaanDraftPreview: String = "",
    val gyaanDraftRequestedLabel: String = "",
    val lastTestResult: ChapterTestResult? = null,
    val configuredRewardDuration: RewardDurationOption = RewardDurationOption.TWO_HOURS,
    val activeRewardPass: ActiveRewardPass? = null,
    val authError: String? = null,
    val statusMessage: String? = null
)

class SmartStudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SmartStudyRepository = LocalSmartStudyRepository(
        context = application,
        dao = SmartStudyDatabase.getInstance(application).smartStudyDao()
    )

    private val transientState = MutableStateFlow(InternalTransientState())

    val uiState: StateFlow<SmartStudyUiState> = combine(
        transientState,
        repository.selectedLanguageFlow,
        repository.bookmarkedNoteIdsFlow,
        repository.recentNoteIdsFlow,
        repository.completedChapterIdsFlow,
        repository.recentChapterIdsFlow,
        repository.studyTasksFlow,
        repository.uploadedChaptersFlow,
        repository.earnedPointsMapFlow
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
            gyaanDraftPreview = transient.gyaanDraftPreview,
            gyaanDraftRequestedLabel = transient.gyaanDraftRequestedLabel,
            lastTestResult = transient.lastTestResult,
            configuredRewardDuration = transient.configuredRewardDuration,
            activeRewardPass = transient.activeRewardPass,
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
                state.copy(
                    isLoadingSession = false,
                    activeStudent = restored,
                    selectedLevel = restored?.educationLevel ?: state.selectedLevel,
                    selectedSubject = restored?.subjects?.firstOrNull() ?: state.selectedSubject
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

    // GYAAN AI Teacher (UI & Honest Integration Status — No Fake AI Output)
    fun sendGyaanQuestion(questionText: String) {
        val clean = questionText.trim()
        if (clean.isBlank()) return
        val studentMsg = GyaanChatMessage(
            id = "u_${System.currentTimeMillis()}",
            isFromStudent = true,
            text = clean
        )
        val honestStatusMsg = GyaanChatMessage(
            id = "g_${System.currentTimeMillis() + 1}",
            isFromStudent = false,
            text = "GYAAN AI API Not Connected Yet: Your question (\"$clean\") is saved in this local session preview.\n\n" +
                "Once the Gemini / AI API is approved and connected, GYAAN (ज्ञान) will respond step-by-step in Hindi & English with examples, follow-ups, and clear honesty when uncertain.",
            isSystemNotice = true
        )
        transientState.update { state ->
            state.copy(gyaanMessages = state.gyaanMessages + studentMsg + honestStatusMsg)
        }
    }

    fun clearGyaanChat() {
        transientState.update { state ->
            state.copy(
                gyaanMessages = listOf(
                    GyaanChatMessage(
                        id = "gyaan_reset",
                        isFromStudent = false,
                        text = "Chat cleared. Ask GYAAN (ज्ञान) a question anytime—AI integration will connect in the approved backend step.",
                        isSystemNotice = true
                    )
                )
            )
        }
    }

    // GYAAN Notes Generator (Explicit Request Only — Never Auto-Generates on Open)
    fun submitGyaanNotesRequest(
        methodLabel: String,
        promptText: String,
        board: CurriculumBoard,
        level: EducationLevel,
        subject: String,
        chapterTitle: String,
        language: AppLanguage,
        contentType: GyaanContentType
    ) {
        val cleanPrompt = promptText.trim()
        if (cleanPrompt.isBlank()) {
            transientState.update { it.copy(statusMessage = "Please enter a prompt or natural-language request first.") }
            return
        }
        val structuredOutline = buildString {
            appendLine("=== GYAAN (ज्ञान) NOTES REQUEST PREVIEW ===")
            appendLine("Status: Requires AI API Integration (Not Auto-Generated / No Fake AI Claims)")
            appendLine("Method: $methodLabel")
            appendLine("Request: $cleanPrompt")
            appendLine("Selection: ${board.label} • ${level.labelEn} • $subject • $chapterTitle")
            appendLine("Language: ${language.label} | Content Type: ${contentType.labelEn} (${contentType.labelHi})")
            appendLine()
            appendLine("Editable Draft Structure Ready for AI Output / Student Notes:")
            appendLine("1. Key Concept Overview (${contentType.labelEn})")
            appendLine("2. Important Definitions & Rules")
            appendLine("3. Solved Examples & Key Points")
            appendLine("4. Practice Questions / Self-Check")
        }
        transientState.update {
            it.copy(
                gyaanDraftRequestedLabel = "${contentType.labelEn} • ${board.label} ${level.labelEn} ($subject)",
                gyaanDraftPreview = structuredOutline,
                statusMessage = "Request prepared in preview editor. Connect AI API to generate full AI content."
            )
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
        viewModelScope.launch {
            val file = withContext(Dispatchers.IO) {
                try {
                    val doc = PdfDocument()
                    val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
                    val page = doc.startPage(pageInfo)
                    val canvas = page.canvas
                    val titlePaint = Paint().apply {
                        textSize = 16f
                        isFakeBoldText = true
                    }
                    val bodyPaint = Paint().apply {
                        textSize = 11f
                    }
                    var y = 48f
                    canvas.drawText("Smart Study — GYAAN Notes Draft", 40f, y, titlePaint)
                    y += 28f
                    text.lines().forEach { line ->
                        if (y < 800f) {
                            canvas.drawText(line.take(82), 40f, y, bodyPaint)
                            y += 18f
                        }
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
                        "PDF saved locally: ${file.name}"
                    } else {
                        "Could not create PDF file."
                    }
                )
            }
            onReady(file)
        }
    }

    // Chapter Test Submission (with local duplicate-reward guard)
    fun submitChapterTest(chapter: SyllabusChapter, selectedAnswers: Map<String, Int>) {
        val questions = SmartStudyCatalog.questionsForChapter(chapter.id)
        val reviews = questions.map { q ->
            val picked = selectedAnswers[q.id]
            QuestionReviewItem(
                question = q,
                selectedIndex = picked,
                isCorrect = picked == q.correctOptionIndex
            )
        }
        val correctCount = reviews.count { it.isCorrect }
        val total = questions.size
        val incorrectCount = total - correctCount
        val percentage = if (total > 0) (correctCount * 100) / total else 0
        val earnedCandidate = (correctCount * 10) + if (percentage >= 80) 20 else 0
        val revisionTopics = reviews.filter { !it.isCorrect }.map { it.question.topicTag }.distinct()

        viewModelScope.launch {
            val firstAttemptAwarded = repository.recordTestPointsIfFirstAttempt(
                chapterId = chapter.id,
                points = earnedCandidate,
                percentage = percentage
            )
            val result = ChapterTestResult(
                chapterId = chapter.id,
                chapterTitle = "${chapter.titleEn} (${chapter.titleHi})",
                totalQuestions = total,
                correctCount = correctCount,
                incorrectCount = incorrectCount,
                scoreMarks = correctCount * 10,
                maxMarks = total * 10,
                percentage = percentage,
                pointsAwarded = if (firstAttemptAwarded) earnedCandidate else 0,
                duplicateSubmissionBlocked = !firstAttemptAwarded,
                questionReviews = reviews,
                revisionAreas = revisionTopics
            )
            transientState.update {
                it.copy(
                    lastTestResult = result,
                    statusMessage = if (firstAttemptAwarded) {
                        "Test submitted! +$earnedCandidate practice points added locally."
                    } else {
                        "Test submitted! Duplicate reward prevented (points already awarded for this chapter)."
                    }
                )
            }
        }
    }

    fun clearLastTestResult() {
        transientState.update { it.copy(lastTestResult = null) }
    }

    // Reward Config & Temporary Access Preview (Requires Backend Verification)
    fun setConfiguredRewardDuration(option: RewardDurationOption) {
        transientState.update { it.copy(configuredRewardDuration = option) }
    }

    fun previewTemporaryRewardPass(courseId: String, courseTitle: String) {
        val current = transientState.value.activeRewardPass
        val now = System.currentTimeMillis()
        if (current != null && current.expiresAtMillis > now) {
            transientState.update {
                it.copy(statusMessage = "Duplicate reward blocked: an active preview pass is already running.")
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
                statusMessage = "Preview timer started (${duration.label}). Live premium unlock requires backend verification."
            )
        }
    }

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
                            statusMessage = "Signed in locally (Phase 2 local mode)."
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
                            statusMessage = "Local student profile created."
                        )
                    }
                    onSuccess()
                }
                is AuthResult.Error -> transientState.update { it.copy(authError = result.message) }
            }
        }
    }

    fun updateProfile(
        fullName: String,
        educationLevel: EducationLevel,
        state: String,
        district: String,
        preferredLanguage: AppLanguage,
        subjects: Set<String>,
        examInterests: Set<String>,
        availableDevice: DeviceType
    ) {
        viewModelScope.launch {
            val updated = repository.updateProfile(
                ProfileUpdatePayload(
                    fullName = fullName,
                    educationLevel = educationLevel,
                    state = state,
                    district = district,
                    preferredLanguage = preferredLanguage,
                    subjects = subjects,
                    examInterests = examInterests,
                    availableDevice = availableDevice
                )
            )
            if (updated != null) {
                transientState.update {
                    it.copy(
                        activeStudent = updated,
                        selectedLevel = updated.educationLevel,
                        statusMessage = "Profile updated locally."
                    )
                }
            }
        }
    }

    fun enterDemoWorkspace(onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.enterDemoSession()
            val demoProfile = LocalSmartStudyRepository.demoWorkspaceProfile(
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
            transientState.update {
                it.copy(
                    lastTestResult = null,
                    activeRewardPass = null,
                    statusMessage = "Local study progress and test points cleared."
                )
            }
        }
    }
}
