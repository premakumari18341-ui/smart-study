package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.SmartStudyUiState
import com.example.ui.SmartStudyViewModel
import com.example.ui.screens.AboutSmartStudyScreen
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.ApplicationGuideScreen
import com.example.ui.screens.CertificatesScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ChapterQaScreen
import com.example.ui.screens.ChapterTestScreen
import com.example.ui.screens.ClassesAndExamsScreen
import com.example.ui.screens.ContactHelpScreen
import com.example.ui.screens.CreateReelScreen
import com.example.ui.screens.CreateStoryScreen
import com.example.ui.screens.CreatorProfileDialog
import com.example.ui.screens.CurriculumLibraryScreen
import com.example.ui.screens.DashboardHomeScreen
import com.example.ui.screens.DashboardSection
import com.example.ui.screens.DashboardShell
import com.example.ui.screens.DigitalSkillsScreen
import com.example.ui.screens.GyaanAiTeacherScreen
import com.example.ui.screens.GyaanNotesGeneratorScreen
import com.example.ui.screens.HomeLandingScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.NmmsRevisionAndRoutineScreen
import com.example.ui.screens.NotesLibraryScreen
import com.example.ui.screens.NotificationCenterScreen
import com.example.ui.screens.OpeningScreen
import com.example.ui.screens.OwnerAccessScreen
import com.example.ui.screens.PointsLeaderboardScreen
import com.example.ui.screens.PointsShopScreen
import com.example.ui.screens.PracticeQuestionsScreen
import com.example.ui.screens.PremiumRewardsScreen
import com.example.ui.screens.ProgressOverviewScreen
import com.example.ui.screens.QuizChallengeScreen
import com.example.ui.screens.ReelUnlockHistoryScreen
import com.example.ui.screens.ReelsViewMode
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.ScholarshipAndExamHubScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SmartRevisionHistoryScreen
import com.example.ui.screens.SmartStudyReelsScreen
import com.example.ui.screens.StoriesFeedScreen
import com.example.ui.screens.StoryMusicSearchScreen
import com.example.ui.screens.StudentProfileScreen
import com.example.ui.screens.StudyPlannerScreen
import com.example.ui.screens.SyllabusScreen
import com.example.ui.screens.TodayStudyScreen
import com.example.ui.theme.SmartStudyTheme

object SmartStudyRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_LOGIN = "login"
    const val ROUTE_REGISTER = "register"
    const val ROUTE_DASHBOARD = "dashboard"
    const val ROUTE_ABOUT = "about"
    const val ROUTE_CONTACT = "contact"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmartStudyTheme {
                SmartStudyApp()
            }
        }
    }
}

@Composable
fun SmartStudyApp(
    viewModel: SmartStudyViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.statusMessage) {
        val msg = uiState.statusMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { _ ->
        AnimatedContent(
            targetState = uiState.showSplash,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "splashTransition"
        ) { showingSplash ->
            if (showingSplash) {
                OpeningScreen(
                    onContinue = { viewModel.dismissSplash() }
                )
            } else {
                SmartStudyNavGraph(
                    uiState = uiState,
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
private fun SmartStudyNavGraph(
    uiState: SmartStudyUiState,
    viewModel: SmartStudyViewModel
) {
    val navController = rememberNavController()
    var dashboardSection by rememberSaveable { mutableStateOf(DashboardSection.DASHBOARD) }
    var viewingChapterDetail by rememberSaveable { mutableStateOf(false) }

    NavHost(
        navController = navController,
        startDestination = SmartStudyRoutes.ROUTE_HOME
    ) {
        composable(SmartStudyRoutes.ROUTE_HOME) {
            HomeLandingScreen(
                currentLanguage = uiState.currentLanguage,
                isSignedInOrDemo = uiState.isAuthenticatedOrDemo,
                onLanguageSelected = { viewModel.setLanguage(it) },
                onNavigateLogin = {
                    viewModel.clearAuthError()
                    navController.navigate(SmartStudyRoutes.ROUTE_LOGIN)
                },
                onNavigateRegister = {
                    viewModel.clearAuthError()
                    navController.navigate(SmartStudyRoutes.ROUTE_REGISTER)
                },
                onNavigateDashboard = {
                    dashboardSection = DashboardSection.DASHBOARD
                    viewingChapterDetail = false
                    navController.navigate(SmartStudyRoutes.ROUTE_DASHBOARD)
                },
                onNavigateDemoWorkspace = {
                    viewModel.enterDemoWorkspace {
                        dashboardSection = DashboardSection.DASHBOARD
                        viewingChapterDetail = false
                        navController.navigate(SmartStudyRoutes.ROUTE_DASHBOARD)
                    }
                },
                onNavigateDemoSection = { targetSection ->
                    viewModel.enterDemoWorkspace {
                        dashboardSection = targetSection
                        viewingChapterDetail = false
                        navController.navigate(SmartStudyRoutes.ROUTE_DASHBOARD)
                    }
                },
                onNavigateAbout = { navController.navigate(SmartStudyRoutes.ROUTE_ABOUT) },
                onNavigateContact = { navController.navigate(SmartStudyRoutes.ROUTE_CONTACT) }
            )
        }

        composable(SmartStudyRoutes.ROUTE_LOGIN) {
            LoginScreen(
                authError = uiState.authError,
                onClearError = { viewModel.clearAuthError() },
                onLoginSubmit = { contact, password ->
                    viewModel.login(contact, password) {
                        dashboardSection = DashboardSection.DASHBOARD
                        viewingChapterDetail = false
                        navController.navigate(SmartStudyRoutes.ROUTE_DASHBOARD) {
                            popUpTo(SmartStudyRoutes.ROUTE_HOME)
                        }
                    }
                },
                onEnterDemoMode = {
                    viewModel.enterDemoWorkspace {
                        dashboardSection = DashboardSection.DASHBOARD
                        viewingChapterDetail = false
                        navController.navigate(SmartStudyRoutes.ROUTE_DASHBOARD) {
                            popUpTo(SmartStudyRoutes.ROUTE_HOME)
                        }
                    }
                },
                onNavigateRegister = {
                    viewModel.clearAuthError()
                    navController.navigate(SmartStudyRoutes.ROUTE_REGISTER)
                },
                onBackHome = { navController.popBackStack() }
            )
        }

        composable(SmartStudyRoutes.ROUTE_REGISTER) {
            RegisterScreen(
                authError = uiState.authError,
                onClearError = { viewModel.clearAuthError() },
                onRegisterSubmit = { payload ->
                    viewModel.register(payload) {
                        dashboardSection = DashboardSection.DASHBOARD
                        viewingChapterDetail = false
                        navController.navigate(SmartStudyRoutes.ROUTE_DASHBOARD) {
                            popUpTo(SmartStudyRoutes.ROUTE_HOME)
                        }
                    }
                },
                onNavigateLogin = {
                    viewModel.clearAuthError()
                    navController.navigate(SmartStudyRoutes.ROUTE_LOGIN)
                },
                onBackHome = { navController.popBackStack() }
            )
        }

        composable(SmartStudyRoutes.ROUTE_DASHBOARD) {
            BackHandler(enabled = viewingChapterDetail || dashboardSection != DashboardSection.DASHBOARD) {
                if (viewingChapterDetail) {
                    viewingChapterDetail = false
                } else {
                    dashboardSection = DashboardSection.DASHBOARD
                }
            }

            DashboardShell(
                currentSection = dashboardSection,
                currentLanguage = uiState.currentLanguage,
                student = uiState.activeStudent,
                pendingTaskCount = uiState.studyTasks.count { !it.isCompleted },
                earnedPoints = uiState.totalEarnedPoints,
                quizPoints = uiState.quizPointBalance,
                isOwnerUnlimitedMode = uiState.isOwnerUnlimitedMode,
                notifications = uiState.smartNotifications,
                onSelectSection = { section ->
                    dashboardSection = section
                    viewingChapterDetail = false
                },
                onOpenNotificationCenter = {
                    dashboardSection = DashboardSection.NOTIFICATIONS
                    viewingChapterDetail = false
                },
                onLanguageSelected = { viewModel.setLanguage(it) },
                onLogout = {
                    viewModel.logout {
                        navController.navigate(SmartStudyRoutes.ROUTE_HOME) {
                            popUpTo(SmartStudyRoutes.ROUTE_HOME) { inclusive = true }
                        }
                    }
                },
                onBackToLanding = {
                    navController.navigate(SmartStudyRoutes.ROUTE_HOME) {
                        popUpTo(SmartStudyRoutes.ROUTE_HOME) { inclusive = true }
                    }
                }
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (viewingChapterDetail) {
                        ChapterDetailScreen(
                            uiState = uiState,
                            onBackToSyllabus = {
                                viewingChapterDetail = false
                                dashboardSection = DashboardSection.SYLLABUS
                            },
                            onToggleComplete = { viewModel.toggleChapterCompletion(it) },
                            onGoToNotes = {
                                viewingChapterDetail = false
                                dashboardSection = DashboardSection.NOTES
                            },
                            onOpenChapterQa = {
                                viewingChapterDetail = false
                                dashboardSection = DashboardSection.CHAPTER_QA
                            },
                            onOpenPractice = {
                                viewingChapterDetail = false
                                dashboardSection = DashboardSection.PRACTICE_QUESTIONS
                            },
                            onOpenChapterTest = {
                                viewingChapterDetail = false
                                dashboardSection = DashboardSection.CHAPTER_TESTS
                            }
                        )
                    } else {
                        when (dashboardSection) {
                            DashboardSection.DASHBOARD -> DashboardHomeScreen(
                                uiState = uiState,
                                onNavigateSection = { dashboardSection = it },
                                onOpenChapter = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.SYLLABUS
                                    viewingChapterDetail = true
                                }
                            )
                            DashboardSection.TODAY_STUDY -> TodayStudyScreen(
                                uiState = uiState,
                                onGenerateTodayPlan = { query, kind ->
                                    viewModel.generateTodayStudyPlan(query, kind)
                                },
                                onSubmitQuiz = { answers ->
                                    viewModel.submitTodayStudyQuiz(answers)
                                },
                                onClearTodaySession = { viewModel.clearTodayStudySession() },
                                onChangeDisplayMode = { viewModel.setStudyDisplayMode(it) },
                                onSaveGeneratedNote = { bookmarked ->
                                    viewModel.saveCurrentGyaanNote(bookmarked)
                                },
                                onOpenGyaanNotes = { dashboardSection = DashboardSection.GYAAN_NOTES },
                                onOpenNmmsRevision = { dashboardSection = DashboardSection.NMMS_REVISION },
                                onExportExcelCsv = { onReady -> viewModel.exportGyaanExcelCsv(onReady) },
                                onExportPptx = { onReady -> viewModel.exportGyaanPptx(onReady) },
                                onNotifyMessage = { viewModel.postStatusMessage(it) },
                                onNotifyCopied = { viewModel.postStatusMessage("Study sheet copied to clipboard.") }
                            )
                            DashboardSection.PROFILE -> StudentProfileScreen(
                                uiState = uiState,
                                onUpdateProfile = { payload, onDone ->
                                    viewModel.updateProfile(payload, onDone)
                                },
                                onOpenStories = { dashboardSection = DashboardSection.STORIES },
                                onOpenCreateStory = { dashboardSection = DashboardSection.CREATE_STORY },
                                onOpenReels = { dashboardSection = DashboardSection.REELS_FEED },
                                onOpenPoints = { dashboardSection = DashboardSection.POINTS_LEADERBOARD }
                            )
                            DashboardSection.STORIES -> StoriesFeedScreen(
                                uiState = uiState,
                                onNavigateCreateStory = { dashboardSection = DashboardSection.CREATE_STORY },
                                onNavigateMusicSearch = { dashboardSection = DashboardSection.STORY_MUSIC },
                                onToggleStoryLike = { viewModel.toggleStoryLike(it) },
                                onRecordStoryView = { viewModel.recordStoryView(it) },
                                onReportStory = { id, reason -> viewModel.reportStory(id, reason) },
                                onDeleteOwnStory = { viewModel.deleteOwnStory(it) },
                                onBlockCreator = { viewModel.blockCreator(it) },
                                onOpenCreatorProfile = { viewModel.openCreatorProfile(it) },
                                onPurgeExpired = { viewModel.purgeExpiredStories() }
                            )
                            DashboardSection.CREATE_STORY -> CreateStoryScreen(
                                uiState = uiState,
                                onPickMusic = { dashboardSection = DashboardSection.STORY_MUSIC },
                                onClearMusic = { viewModel.clearStoryMusic() },
                                onUpdateSegmentStart = { viewModel.updateMusicSegmentStart(it) },
                                onUpdateVolume = { viewModel.updateMusicVolume(it) },
                                onCreateStory = { viewModel.createPhotoStory(it) },
                                onBackToStories = { dashboardSection = DashboardSection.STORIES }
                            )
                            DashboardSection.STORY_MUSIC -> StoryMusicSearchScreen(
                                uiState = uiState,
                                onSearchQueryChange = { viewModel.updateMusicSearchQuery(it) },
                                onSelectTrack = { viewModel.selectStoryMusic(it) },
                                onClearTrack = { viewModel.clearStoryMusic() },
                                onUpdateSegmentStart = { viewModel.updateMusicSegmentStart(it) },
                                onUpdateVolume = { viewModel.updateMusicVolume(it) },
                                onDoneToCreateStory = { dashboardSection = DashboardSection.CREATE_STORY }
                            )
                            DashboardSection.REELS_FEED,
                            DashboardSection.CLASS_WISE_REELS,
                            DashboardSection.CHAPTER_WISE_REELS,
                            DashboardSection.SAVED_REELS -> {
                                val mode = when (dashboardSection) {
                                    DashboardSection.CLASS_WISE_REELS -> ReelsViewMode.CLASS_WISE
                                    DashboardSection.CHAPTER_WISE_REELS -> ReelsViewMode.CHAPTER_WISE
                                    DashboardSection.SAVED_REELS -> ReelsViewMode.SAVED
                                    else -> ReelsViewMode.ALL
                                }
                                SmartStudyReelsScreen(
                                    uiState = uiState,
                                    initialMode = mode,
                                    onSetFilters = { b, l, s, ch -> viewModel.setReelsFilters(b, l, s, ch) },
                                    onTopicQueryChange = { viewModel.updateReelsTopicQuery(it) },
                                    onUnlockReel = { viewModel.tryUnlockLockedReel(it) },
                                    onToggleBookmark = { viewModel.toggleReelBookmark(it) },
                                    onReportReel = { id, reason -> viewModel.reportReel(id, reason) },
                                    onOpenCreatorProfile = { viewModel.openCreatorProfile(it) },
                                    onNavigateCreateReel = { dashboardSection = DashboardSection.CREATE_REEL },
                                    onNavigateQuizChallenge = { dashboardSection = DashboardSection.QUIZ_CHALLENGE },
                                    onNavigateHistory = { dashboardSection = DashboardSection.REEL_UNLOCK_HISTORY },
                                    onBackToDashboard = { dashboardSection = DashboardSection.DASHBOARD },
                                    onNotifyMessage = { viewModel.postStatusMessage(it) }
                                )
                            }
                            DashboardSection.CREATE_REEL -> CreateReelScreen(
                                uiState = uiState,
                                onSubmitReel = { viewModel.submitEducationalReel(it) },
                                onModerateReel = { id, status -> viewModel.moderateReelStatus(id, status) },
                                onDeleteReel = { viewModel.deleteSubmittedReel(it) },
                                onBackToReels = { dashboardSection = DashboardSection.REELS_FEED }
                            )
                            DashboardSection.REEL_UNLOCK_HISTORY -> ReelUnlockHistoryScreen(
                                uiState = uiState,
                                onUpdateRuleConfig = { pts, mins -> viewModel.updateAdminReelRuleConfig(pts, mins) },
                                onOpenReels = { dashboardSection = DashboardSection.REELS_FEED },
                                onOpenQuizChallenge = { dashboardSection = DashboardSection.QUIZ_CHALLENGE }
                            )
                            DashboardSection.CLASSES_EXAMS -> ClassesAndExamsScreen(
                                uiState = uiState,
                                onSelectLevel = { viewModel.selectEducationLevel(it) },
                                onSelectExam = { viewModel.selectExam(it) },
                                onSelectSubject = { viewModel.selectSubject(it) },
                                onOpenChapter = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.SYLLABUS
                                    viewingChapterDetail = true
                                },
                                onGoToSyllabus = { dashboardSection = DashboardSection.SYLLABUS },
                                onGoToNotes = { dashboardSection = DashboardSection.NOTES }
                            )
                            DashboardSection.SYLLABUS -> SyllabusScreen(
                                uiState = uiState,
                                onSelectSubject = { viewModel.selectSubject(it) },
                                onToggleChapterComplete = { viewModel.toggleChapterCompletion(it) },
                                onOpenChapterDetail = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    viewingChapterDetail = true
                                }
                            )
                            DashboardSection.NOTES -> NotesLibraryScreen(
                                uiState = uiState,
                                onSearchChange = { viewModel.updateNotesSearchQuery(it) },
                                onSelectCategory = { viewModel.selectNoteCategory(it) },
                                onToggleBookmarkedOnly = { viewModel.toggleShowBookmarkedOnly() },
                                onToggleBookmark = { viewModel.toggleBookmark(it) },
                                onNoteOpened = { viewModel.openNote(it) },
                                onOpenGyaanNotes = { dashboardSection = DashboardSection.GYAAN_NOTES },
                                onToggleSavedAiBookmark = { viewModel.toggleSavedAiNoteBookmark(it) },
                                onDeleteSavedAiNote = { viewModel.deleteSavedAiNote(it) },
                                onCopySuccess = { viewModel.postStatusMessage("Saved note copied to clipboard.") }
                            )
                            DashboardSection.PLANNER -> StudyPlannerScreen(
                                uiState = uiState,
                                onAddTask = { title, subject, ch, goalType, slot, duration ->
                                    viewModel.addStudyTask(title, subject, ch, goalType, slot, duration)
                                },
                                onUpdateTask = { id, title, subject, ch, goalType, slot, duration ->
                                    viewModel.updateStudyTask(id, title, subject, ch, goalType, slot, duration)
                                },
                                onToggleTask = { id, completed ->
                                    viewModel.toggleTaskCompletion(id, completed)
                                },
                                onDeleteTask = { id ->
                                    viewModel.deleteStudyTask(id)
                                }
                            )
                            DashboardSection.PROGRESS -> ProgressOverviewScreen(
                                uiState = uiState,
                                onOpenChapter = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.SYLLABUS
                                    viewingChapterDetail = true
                                }
                            )
                            DashboardSection.GYAAN_TEACHER -> GyaanAiTeacherScreen(
                                uiState = uiState,
                                onSendQuestion = { viewModel.sendGyaanQuestion(it) },
                                onSendFollowUp = { viewModel.sendGyaanFollowUp(it) },
                                onStartNewChat = { viewModel.startNewGyaanChat() },
                                onSelectChatSession = { viewModel.selectGyaanSession(it) },
                                onDeleteChatSession = { viewModel.deleteGyaanSession(it) },
                                onSelectChatLanguage = { viewModel.setGyaanChatLanguage(it) },
                                onSelectVoiceGender = { viewModel.setVoiceGender(it) },
                                onDismissError = { viewModel.dismissGyaanError() },
                                onSelectFormGuideStep = { viewModel.setFormGuideStep(it) },
                                onCloseFormGuide = { viewModel.closeFormGuide() },
                                onToggleParentTalk = { viewModel.toggleGyaanParentTalkMode() },
                                onOpenNotesGenerator = { dashboardSection = DashboardSection.GYAAN_NOTES },
                                onOpenPractice = { dashboardSection = DashboardSection.PRACTICE_QUESTIONS },
                                onOpenChapterQa = { dashboardSection = DashboardSection.CHAPTER_QA },
                                onOpenQuiz = { dashboardSection = DashboardSection.CHAPTER_TESTS },
                                onOpenDigitalSkills = { dashboardSection = DashboardSection.DIGITAL_SKILLS },
                                onNotifyMessage = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.GYAAN_NOTES -> GyaanNotesGeneratorScreen(
                                uiState = uiState,
                                onSubmitRequest = { method, prompt, board, level, examName, subject, chapterId, chapterTitle, topic, learningLevel, lang, contentType, regenerate ->
                                    viewModel.submitGyaanNotesRequest(
                                        methodLabel = method,
                                        promptText = prompt,
                                        board = board,
                                        level = level,
                                        examName = examName,
                                        subject = subject,
                                        chapterId = chapterId,
                                        chapterTitle = chapterTitle,
                                        topic = topic,
                                        learningLevel = learningLevel,
                                        language = lang,
                                        contentType = contentType,
                                        regenerateVariation = regenerate
                                    )
                                },
                                onUpdateDraft = { viewModel.updateGyaanDraftText(it) },
                                onSaveNote = { bookmarked -> viewModel.saveCurrentGyaanNote(bookmarked) },
                                onToggleSavedNoteBookmark = { viewModel.toggleSavedAiNoteBookmark(it) },
                                onDeleteSavedNote = { viewModel.deleteSavedAiNote(it) },
                                onExportPdf = { onReady -> viewModel.exportGyaanDraftPdf(onReady) },
                                onExportExcelCsv = { onReady -> viewModel.exportGyaanExcelCsv(onReady) },
                                onExportPptx = { onReady -> viewModel.exportGyaanPptx(onReady) },
                                onChangeDisplayMode = { viewModel.setStudyDisplayMode(it) },
                                onNotifyCopied = { viewModel.postStatusMessage("Notes copied to clipboard.") },
                                onNotifyMessage = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.CURRICULUM_LEVELS -> CurriculumLibraryScreen(
                                uiState = uiState,
                                onSelectBoard = { viewModel.selectBoard(it) },
                                onSelectEducationLevel = { viewModel.selectEducationLevel(it) },
                                onSelectLearningLevel = { viewModel.selectLearningLevel(it) },
                                onSelectSubject = { viewModel.selectSubject(it) },
                                onOpenChapterDetail = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    viewingChapterDetail = true
                                },
                                onUploadChapter = { viewModel.uploadCustomChapter(it) },
                                onDeleteUploadedChapter = { viewModel.deleteUploadedChapter(it) },
                                onOpenChapterQa = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.CHAPTER_QA
                                },
                                onOpenPractice = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.PRACTICE_QUESTIONS
                                },
                                onStartChapterTest = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.CHAPTER_TESTS
                                }
                            )
                            DashboardSection.CHAPTER_QA -> ChapterQaScreen(
                                uiState = uiState,
                                onSelectEducationLevel = { viewModel.selectEducationLevel(it) },
                                onSelectSubject = { viewModel.selectSubject(it) },
                                onSelectChapter = { viewModel.openChapter(it) },
                                onLanguageSelected = { viewModel.setLanguage(it) },
                                onChangeDisplayMode = { viewModel.setStudyDisplayMode(it) },
                                onOpenPractice = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.PRACTICE_QUESTIONS
                                },
                                onStartTest = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.CHAPTER_TESTS
                                }
                            )
                            DashboardSection.PRACTICE_QUESTIONS -> PracticeQuestionsScreen(
                                uiState = uiState,
                                onSelectEducationLevel = { viewModel.selectEducationLevel(it) },
                                onSelectSubject = { viewModel.selectSubject(it) },
                                onSelectChapter = { viewModel.openChapter(it) },
                                onSelectLearningLevel = { viewModel.selectLearningLevel(it) },
                                onChangeDisplayMode = { viewModel.setStudyDisplayMode(it) },
                                onOpenChapterTest = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.CHAPTER_TESTS
                                }
                            )
                            DashboardSection.CHAPTER_TESTS -> ChapterTestScreen(
                                uiState = uiState,
                                onSelectEducationLevel = { viewModel.selectEducationLevel(it) },
                                onSelectSubject = { viewModel.selectSubject(it) },
                                onSelectChapter = { viewModel.openChapter(it) },
                                onSubmitTest = { chapter, answers ->
                                    viewModel.submitChapterTest(chapter, answers)
                                },
                                onClearResult = { viewModel.clearLastTestResult() },
                                onChangeDisplayMode = { viewModel.setStudyDisplayMode(it) },
                                onGoToPoints = { dashboardSection = DashboardSection.POINTS_LEADERBOARD }
                            )
                            DashboardSection.NMMS_REVISION -> NmmsRevisionAndRoutineScreen(
                                uiState = uiState,
                                onChangeDisplayMode = { viewModel.setStudyDisplayMode(it) },
                                onSubmitNmmsPractice = { title, qs, answers ->
                                    viewModel.submitNmmsPractice(title, qs, answers)
                                },
                                onClearNmmsResult = { viewModel.clearNmmsPracticeResult() },
                                onAddRoutineToPlanner = { blocks ->
                                    viewModel.addRoutineBlocksToPlanner(blocks)
                                },
                                onOpenPlanner = { dashboardSection = DashboardSection.PLANNER }
                            )
                            DashboardSection.POINTS_LEADERBOARD -> PointsLeaderboardScreen(
                                uiState = uiState,
                                onTakeChapterTest = { dashboardSection = DashboardSection.CHAPTER_TESTS },
                                onOpenReels = { dashboardSection = DashboardSection.REELS_FEED },
                                onOpenUnlockHistory = { dashboardSection = DashboardSection.REEL_UNLOCK_HISTORY },
                                onOpenQuizChallenge = { dashboardSection = DashboardSection.QUIZ_CHALLENGE },
                                onOpenPointsShop = { dashboardSection = DashboardSection.POINTS_SHOP }
                            )
                            DashboardSection.POINTS_SHOP -> PointsShopScreen(
                                uiState = uiState,
                                onRedeemSecretCode = { viewModel.redeemSecretCode(it) },
                                onOpenQuizChallenge = { dashboardSection = DashboardSection.QUIZ_CHALLENGE },
                                onOpenOwnerAccess = { dashboardSection = DashboardSection.OWNER_ACCESS },
                                onNotifyMessage = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.OWNER_ACCESS -> OwnerAccessScreen(
                                uiState = uiState,
                                onSetupOwnerPin = { viewModel.setupOwnerPin(it) },
                                onUnlockOwnerMode = { viewModel.unlockOwnerMode(it) },
                                onLockOwnerMode = { viewModel.lockOwnerMode() },
                                onCreateCustomCode = { code, pts, isGift ->
                                    viewModel.createCustomOwnerSecretCode(code, pts, isGift)
                                },
                                onGenerateAdditionalCodes = { count ->
                                    viewModel.generateAdditionalOwnerCodes(count)
                                },
                                onUpdateWhatsappNumber = { viewModel.updateOwnerWhatsappNumber(it) },
                                onNotifyMessage = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.QUIZ_CHALLENGE -> QuizChallengeScreen(
                                uiState = uiState,
                                onVerifiedQuizWin = { matchId, chapterTitle, correctCount, total ->
                                    viewModel.recordVerifiedQuizMatchWin(matchId, chapterTitle, correctCount, total)
                                },
                                onOpenReels = { dashboardSection = DashboardSection.REELS_FEED },
                                onOpenRewards = { dashboardSection = DashboardSection.PREMIUM_REWARDS },
                                onOpenPointsShop = { dashboardSection = DashboardSection.POINTS_SHOP }
                            )
                            DashboardSection.PREMIUM_REWARDS -> PremiumRewardsScreen(
                                uiState = uiState,
                                onSelectDuration = { viewModel.setConfiguredRewardDuration(it) },
                                onPreviewRewardPass = { id, title ->
                                    viewModel.previewTemporaryRewardPass(id, title)
                                }
                            )
                            DashboardSection.SCHOLARSHIPS -> ScholarshipAndExamHubScreen(
                                uiState = uiState,
                                onSelectState = { viewModel.setSelectedScholarshipState(it) },
                                onSelectLevel = { viewModel.selectEducationLevel(it) },
                                onToggleReminder = { viewModel.toggleScholarshipReminder(it) },
                                onMarkCompleted = { opp, done ->
                                    viewModel.markScholarshipFormCompleted(opp, done)
                                },
                                onLaunchFormGuide = { opp ->
                                    viewModel.launchGyaanFormGuide(opp)
                                    dashboardSection = DashboardSection.GYAAN_TEACHER
                                },
                                onAskGyaanScholarship = { query ->
                                    viewModel.sendGyaanQuestion(query)
                                    dashboardSection = DashboardSection.GYAAN_TEACHER
                                },
                                onOpenNmmsRevision = { dashboardSection = DashboardSection.NMMS_REVISION },
                                onPortalOpenFailed = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.DIGITAL_SKILLS -> DigitalSkillsScreen(
                                uiState = uiState,
                                onSelectSkill = { cat, lvl -> viewModel.selectDigitalSkill(cat, lvl) },
                                onToggleCompleted = { cat, lvl -> viewModel.toggleDigitalSkillCompleted(cat, lvl) },
                                onSubmitQuiz = { lessonId, titleHi, titleEn, scorePercent, wrongTopics ->
                                    viewModel.submitDigitalSkillQuiz(lessonId, titleHi, titleEn, scorePercent, wrongTopics)
                                },
                                onAskGyaanDigitalSkill = { prompt ->
                                    viewModel.sendGyaanQuestion(prompt)
                                    dashboardSection = DashboardSection.GYAAN_TEACHER
                                }
                            )
                            DashboardSection.APPLICATION_GUIDE -> ApplicationGuideScreen(
                                uiState = uiState,
                                onMarkReviewed = { guideId, titleHi ->
                                    viewModel.markApplicationGuideReviewed(guideId, titleHi)
                                },
                                onToggleDocChecked = { docKey ->
                                    viewModel.toggleGuideDocumentChecked(docKey)
                                },
                                onPortalOpenFailed = { msg -> viewModel.postStatusMessage(msg) }
                            )
                            DashboardSection.SMART_REVISION_HISTORY -> SmartRevisionHistoryScreen(
                                uiState = uiState,
                                onMarkWeakTopicRevised = { topic -> viewModel.markWeakTopicRevised(topic) },
                                onOpenDigitalSkill = { cat, lvl ->
                                    viewModel.selectDigitalSkill(cat, lvl)
                                    dashboardSection = DashboardSection.DIGITAL_SKILLS
                                },
                                onOpenChapter = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.SYLLABUS
                                    viewingChapterDetail = true
                                },
                                onOpenTodayStudy = { dashboardSection = DashboardSection.TODAY_STUDY }
                            )
                            DashboardSection.CERTIFICATES -> CertificatesScreen(
                                uiState = uiState,
                                onExportPdf = { prefix, title, body, onReady ->
                                    viewModel.exportTextAsPdf(prefix, title, body, onReady)
                                },
                                onNotifyMessage = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.NOTIFICATIONS -> NotificationCenterScreen(
                                uiState = uiState,
                                onUpdatePreferences = { viewModel.updateNotificationPreferences(it) },
                                onMarkNotificationRead = { viewModel.markNotificationRead(it) }
                            )
                            DashboardSection.ADMIN_CMS -> AdminDashboardScreen(
                                uiState = uiState,
                                onSetupAdminPin = { viewModel.setupLocalAdminPin(it) },
                                onUnlockAdminSession = { viewModel.unlockLocalAdminSession(it) },
                                onLockAdminSession = { viewModel.lockLocalAdminSession() },
                                onUpsertCmsNote = { viewModel.upsertCmsNote(it) },
                                onDeleteCmsNote = { viewModel.deleteCmsNote(it) },
                                onUpsertCmsMcq = { viewModel.upsertCmsMcq(it) },
                                onDeleteCmsMcq = { viewModel.deleteCmsMcq(it) },
                                onUploadChapter = { viewModel.uploadCustomChapter(it) },
                                onDeleteUploadedChapter = { viewModel.deleteUploadedChapter(it) },
                                onUpdateReelRuleConfig = { pts, mins -> viewModel.updateAdminReelRuleConfig(pts, mins) },
                                onExportPdf = { prefix, title, body, onReady ->
                                    viewModel.exportTextAsPdf(prefix, title, body, onReady)
                                },
                                onClearLocalProgress = { viewModel.clearLocalStudyProgress() },
                                onNotifyMessage = { viewModel.postStatusMessage(it) }
                            )
                            DashboardSection.SETTINGS -> SettingsScreen(
                                uiState = uiState,
                                onLanguageSelected = { viewModel.setLanguage(it) },
                                onUnblockCreator = { viewModel.unblockCreator(it) },
                                onOpenProfilePrivacy = { dashboardSection = DashboardSection.PROFILE },
                                onClearProgress = { viewModel.clearLocalStudyProgress() },
                                onNavigateAbout = { navController.navigate(SmartStudyRoutes.ROUTE_ABOUT) },
                                onNavigateContact = { navController.navigate(SmartStudyRoutes.ROUTE_CONTACT) },
                                onLogout = {
                                    viewModel.logout {
                                        navController.navigate(SmartStudyRoutes.ROUTE_HOME) {
                                            popUpTo(SmartStudyRoutes.ROUTE_HOME) { inclusive = true }
                                        }
                                    }
                                }
                            )
                        }
                    }

                    uiState.inspectedCreatorProfile?.let { creator ->
                        CreatorProfileDialog(
                            creator = creator,
                            onDismiss = { viewModel.closeCreatorProfile() },
                            onBlockCreator = { username ->
                                viewModel.blockCreator(username)
                                viewModel.closeCreatorProfile()
                            }
                        )
                    }
                }
            }
        }

        composable(SmartStudyRoutes.ROUTE_ABOUT) {
            AboutSmartStudyScreen(onBack = { navController.popBackStack() })
        }

        composable(SmartStudyRoutes.ROUTE_CONTACT) {
            ContactHelpScreen(onBack = { navController.popBackStack() })
        }
    }
}
