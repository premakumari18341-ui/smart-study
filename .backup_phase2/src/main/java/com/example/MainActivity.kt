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
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ChapterTestScreen
import com.example.ui.screens.ClassesAndExamsScreen
import com.example.ui.screens.ContactHelpScreen
import com.example.ui.screens.CurriculumLibraryScreen
import com.example.ui.screens.DashboardHomeScreen
import com.example.ui.screens.DashboardSection
import com.example.ui.screens.DashboardShell
import com.example.ui.screens.GyaanAiTeacherScreen
import com.example.ui.screens.GyaanNotesGeneratorScreen
import com.example.ui.screens.HomeLandingScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.NotesLibraryScreen
import com.example.ui.screens.OpeningScreen
import com.example.ui.screens.PlannedFeaturesScreen
import com.example.ui.screens.PointsLeaderboardScreen
import com.example.ui.screens.PremiumRewardsScreen
import com.example.ui.screens.ProgressOverviewScreen
import com.example.ui.screens.QuizChallengeScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StudentProfileScreen
import com.example.ui.screens.StudyPlannerScreen
import com.example.ui.screens.SyllabusScreen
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
                onSelectSection = { section ->
                    dashboardSection = section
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
                            DashboardSection.PROFILE -> StudentProfileScreen(
                                uiState = uiState,
                                onUpdateProfile = { name, level, state, district, lang, subjects, exams, device ->
                                    viewModel.updateProfile(name, level, state, district, lang, subjects, exams, device)
                                }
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
                                onNoteOpened = { viewModel.openNote(it) }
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
                                onClearChat = { viewModel.clearGyaanChat() },
                                onOpenNotesGenerator = { dashboardSection = DashboardSection.GYAAN_NOTES },
                                onOpenPractice = { dashboardSection = DashboardSection.CURRICULUM_LEVELS },
                                onOpenQuiz = { dashboardSection = DashboardSection.CHAPTER_TESTS }
                            )
                            DashboardSection.GYAAN_NOTES -> GyaanNotesGeneratorScreen(
                                uiState = uiState,
                                onSubmitRequest = { method, prompt, board, level, subject, chapterTitle, lang, contentType ->
                                    viewModel.submitGyaanNotesRequest(
                                        methodLabel = method,
                                        promptText = prompt,
                                        board = board,
                                        level = level,
                                        subject = subject,
                                        chapterTitle = chapterTitle,
                                        language = lang,
                                        contentType = contentType
                                    )
                                },
                                onUpdateDraft = { viewModel.updateGyaanDraftText(it) },
                                onExportPdf = { onReady -> viewModel.exportGyaanDraftPdf(onReady) }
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
                                onStartChapterTest = { chapterId ->
                                    viewModel.openChapter(chapterId)
                                    dashboardSection = DashboardSection.CHAPTER_TESTS
                                }
                            )
                            DashboardSection.CHAPTER_TESTS -> ChapterTestScreen(
                                uiState = uiState,
                                onSelectChapter = { viewModel.openChapter(it) },
                                onSubmitTest = { chapter, answers ->
                                    viewModel.submitChapterTest(chapter, answers)
                                },
                                onClearResult = { viewModel.clearLastTestResult() },
                                onGoToPoints = { dashboardSection = DashboardSection.POINTS_LEADERBOARD }
                            )
                            DashboardSection.POINTS_LEADERBOARD -> PointsLeaderboardScreen(
                                uiState = uiState,
                                onTakeChapterTest = { dashboardSection = DashboardSection.CHAPTER_TESTS }
                            )
                            DashboardSection.QUIZ_CHALLENGE -> QuizChallengeScreen(
                                onOpenRewards = { dashboardSection = DashboardSection.PREMIUM_REWARDS }
                            )
                            DashboardSection.PREMIUM_REWARDS -> PremiumRewardsScreen(
                                uiState = uiState,
                                onSelectDuration = { viewModel.setConfiguredRewardDuration(it) },
                                onPreviewRewardPass = { id, title ->
                                    viewModel.previewTemporaryRewardPass(id, title)
                                }
                            )
                            DashboardSection.SCHOLARSHIPS -> PlannedFeaturesScreen(
                                highlightTitle = "Scholarship Alerts & Future Learning Arena"
                            )
                            DashboardSection.SETTINGS -> SettingsScreen(
                                uiState = uiState,
                                onLanguageSelected = { viewModel.setLanguage(it) },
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
