package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Class
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Topic
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AvatarPreset
import com.example.data.repository.DigitalSkillsCatalog
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PlannedBadge
import com.example.ui.components.PodiumSpot
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyKpiStatCard
import com.example.ui.components.SmartStudyMissionRowCard
import com.example.ui.components.SmartStudyPodiumRow
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.SmartStudyTierBadgeEmblem
import com.example.ui.components.StudentAvatarVisual
import com.example.ui.components.localized
import com.example.ui.theme.AmberCoinSoft
import com.example.ui.theme.AmberCoinText
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.CoralStreakSoft
import com.example.ui.theme.CoralStreakText
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldMedalBg
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SidebarIndigoDark
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardHomeScreen(
    uiState: SmartStudyUiState,
    onNavigateSection: (DashboardSection) -> Unit,
    onOpenChapter: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    val student = uiState.activeStudent
    val displayName = student?.displayName?.ifBlank { student.fullName } ?: "Student (Demo)"
    val allChapters = uiState.allAvailableChapters
    val totalChapters = allChapters.size
    val completedCount = uiState.completedChapterIds.size
    val progressPercent = if (totalChapters > 0) (completedCount * 100) / totalChapters else 0

    val totalTasks = uiState.studyTasks.size
    val completedTasks = uiState.studyTasks.count { it.isCompleted }
    val pendingTasks = uiState.studyTasks.filter { !it.isCompleted }
    val activeChapter = uiState.activeChapter

    val totalWeightedXp = uiState.totalEarnedPoints + uiState.quizPointBalance * 25
    val currentAchievement = SmartStudyCatalog.levelForPoints(totalWeightedXp)
    val xpSpan = (currentAchievement.nextLevelPoints - currentAchievement.minPoints).coerceAtLeast(1)
    val levelProgress = ((totalWeightedXp - currentAchievement.minPoints).toFloat() / xpSpan).coerceIn(0.08f, 1f)
    val unlockedCerts = uiState.certificates.count { it.isUnlocked }
    val activeStreakDays = (completedCount + completedTasks + uiState.learningHistory.size).coerceAtLeast(1)

    val selectedExamName = SmartStudyCatalog.examOptions
        .firstOrNull { it.id == uiState.selectedExamId }?.nameEn ?: "School & Board Exams"

    val safeAlias = student?.displayName
        ?.split(" ")?.firstOrNull()
        ?.let { "$it (You)" } ?: "You (Local)"
    val topThreeLeaderboard = (
        SmartStudyCatalog.demoLeaderboardAliases + com.example.data.model.LeaderboardEntry(
            rank = 0,
            safeDisplayName = safeAlias,
            classLabel = uiState.selectedLevel.labelEn,
            points = uiState.totalEarnedPoints,
            levelTitle = currentAchievement.titleEn,
            isCurrentLearner = true,
            isDemoEntry = false
        )
        ).sortedByDescending { it.points }
        .take(3)
        .mapIndexed { idx, entry ->
            PodiumSpot(
                rank = idx + 1,
                name = entry.safeDisplayName,
                pointsLabel = "${entry.points} pts",
                subtitle = entry.classLabel,
                badges = listOf(entry.levelTitle),
                isCurrentLearner = entry.isCurrentLearner
            )
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1100.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            if (student?.isDemoMode == true) {
                SmartStudyCalloutBanner(
                    text = "डेमो मोड सक्रिय: सैंपल सामग्री पर Demo लेबल दिखता है। व्यक्तिगत डेटा इस डिवाइस पर सुरक्षित रखने के लिए लोकल खाता बनाएँ।",
                    icon = Icons.Rounded.AutoAwesome,
                    backgroundColor = WarmYellowSoft,
                    borderColor = WarmYellow,
                    contentColor = InkPrimary,
                    trailingAction = { DemoDataBadge("Demo Mode") }
                )
            } else {
                SmartStudyCalloutBanner(
                    text = "लोकल खाता मोड: आपकी प्रगति, डिजिटल कौशल पाठ, प्रमाणपत्र और इतिहास इसी डिवाइस पर सुरक्षित सहेजे जा रहे हैं।",
                    icon = Icons.Rounded.CheckCircle,
                    backgroundColor = SkyBlueSoft.copy(alpha = 0.6f),
                    borderColor = RoyalBlue.copy(alpha = 0.25f),
                    contentColor = RoyalBlueDeep
                )
            }

            // 1. HERO GREETING & LEVEL PROGRESS + DAILY GOAL BANNER (Reference Image 7)
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(SidebarIndigoDark, RoyalBlueDeep, RoyalBlue, PurplePrimary)))
                ) {
                    Canvas(modifier = Modifier.matchParentSize()) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.06f),
                            radius = size.height * 0.65f,
                            center = Offset(size.width * 0.90f, size.height * 0.15f)
                        )
                        drawCircle(
                            color = WarmYellow.copy(alpha = 0.08f),
                            radius = size.height * 0.45f,
                            center = Offset(size.width * 0.07f, size.height * 0.92f)
                        )
                    }

                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        val isWideHero = maxWidth >= 660.dp

                        val leftGreetingBlock: @Composable () -> Unit = {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(CircleShape)
                                            .border(2.5.dp, WarmYellow, CircleShape)
                                    ) {
                                        StudentAvatarVisual(
                                            photoUri = student?.profilePhotoUri,
                                            avatarPresetId = student?.avatarPresetId ?: AvatarPreset.BOOK_LIGHT.id,
                                            displayName = displayName,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = "${currentAchievement.titleEn} • ${uiState.selectedBoard.label}",
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InkPrimary,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                        Text(
                                            text = localized(lang, "नमस्ते, $displayName!", "Welcome back, $displayName!"),
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = PureWhite,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }

                                Text(
                                    text = "${uiState.selectedLevel.labelEn} • ${uiState.selectedSubject} • $selectedExamName",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SkyBlueSoft
                                )

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    SmartStudyStatPillChip(
                                        label = if (uiState.isOwnerUnlimitedMode) "∞ T Points (Owner)" else "${uiState.quizPointBalance} T Points",
                                        icon = Icons.Rounded.MonetizationOn,
                                        backgroundColor = PureWhite.copy(alpha = 0.16f),
                                        contentColor = WarmYellow,
                                        onClick = { onNavigateSection(DashboardSection.POINTS_SHOP) }
                                    )
                                    SmartStudyStatPillChip(
                                        label = "${activeStreakDays}d Study Activity",
                                        icon = Icons.Rounded.LocalFireDepartment,
                                        backgroundColor = PureWhite.copy(alpha = 0.16f),
                                        contentColor = PureWhite,
                                        onClick = { onNavigateSection(DashboardSection.PROGRESS) }
                                    )
                                    SmartStudyStatPillChip(
                                        label = "Track Change",
                                        icon = Icons.Rounded.School,
                                        backgroundColor = PureWhite.copy(alpha = 0.16f),
                                        contentColor = SkyBlueSoft,
                                        onClick = { onNavigateSection(DashboardSection.CLASSES_EXAMS) }
                                    )
                                }
                            }
                        }

                        val rightFrostedPanels: @Composable () -> Unit = {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                // Frosted Level Progress Card
                                Surface(
                                    color = PureWhite.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(18.dp),
                                    border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "Level Progress",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = PureWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "$totalWeightedXp / ${currentAchievement.nextLevelPoints} XP",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = WarmYellow,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        LinearProgressIndicator(
                                            progress = { levelProgress },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(8.dp)
                                                .clip(RoundedCornerShape(50)),
                                            color = WarmYellow,
                                            trackColor = PureWhite.copy(alpha = 0.22f)
                                        )
                                    }
                                }

                                // Frosted Daily Goal Checklist Card
                                Surface(
                                    color = PureWhite.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(18.dp),
                                    border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "Daily Goal",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = PureWhite,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            DailyGoalTile(
                                                label = "Chapters",
                                                done = completedCount > 0,
                                                modifier = Modifier.weight(1f)
                                            )
                                            DailyGoalTile(
                                                label = "Quizzes",
                                                done = uiState.quizPointBalance > 0 || uiState.lastTestResult != null,
                                                modifier = Modifier.weight(1f)
                                            )
                                            DailyGoalTile(
                                                label = "Tasks",
                                                done = completedTasks > 0,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (isWideHero) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(modifier = Modifier.weight(1.25f)) { leftGreetingBlock() }
                                Box(modifier = Modifier.weight(0.95f)) { rightFrostedPanels() }
                            }
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                leftGreetingBlock()
                                rightFrostedPanels()
                            }
                        }
                    }
                }
            }

            // 2. 4-COLUMN CRISP WHITE KPI STAT STRIP (Reference Image 7)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartStudyKpiStatCard(
                    label = localized(lang, "कुल अभ्यास XP व T Points", "Practice XP & T Points"),
                    valueText = "${uiState.totalEarnedPoints}",
                    subtitle = if (uiState.isOwnerUnlimitedMode) "∞ T Points (Owner Unlimited)" else "${uiState.quizPointBalance} T Points",
                    icon = Icons.Rounded.Bolt,
                    iconTint = PurpleDeep,
                    iconContainerColor = PurpleSoft,
                    modifier = Modifier.weight(1f, fill = false).widthIn(min = 165.dp, max = 265.dp),
                    onClick = { onNavigateSection(DashboardSection.POINTS_SHOP) }
                )
                SmartStudyKpiStatCard(
                    label = localized(lang, "पूर्ण अध्याय", "Lessons & Chapters"),
                    valueText = "$completedCount/$totalChapters",
                    subtitle = "${uiState.uploadedChapters.size} uploaded locally",
                    icon = Icons.Rounded.CheckCircle,
                    iconTint = SuccessGreen,
                    iconContainerColor = SuccessGreenSoft,
                    modifier = Modifier.weight(1f, fill = false).widthIn(min = 165.dp, max = 265.dp),
                    onClick = { onNavigateSection(DashboardSection.CURRICULUM_LEVELS) }
                )
                SmartStudyKpiStatCard(
                    label = localized(lang, "अध्ययन कार्य", "Planner Tasks"),
                    valueText = "$completedTasks/$totalTasks",
                    subtitle = "${pendingTasks.size} pending today",
                    icon = Icons.Rounded.CalendarMonth,
                    iconTint = RoyalBlue,
                    iconContainerColor = SkyBlueSoft,
                    modifier = Modifier.weight(1f, fill = false).widthIn(min = 165.dp, max = 265.dp),
                    onClick = { onNavigateSection(DashboardSection.PLANNER) }
                )
                SmartStudyKpiStatCard(
                    label = localized(lang, "नोट्स एवं प्रमाणपत्र", "Notes & Certificates"),
                    valueText = "$unlockedCerts/${uiState.certificates.size}",
                    subtitle = "${uiState.bookmarkedNoteIds.size} saved notes",
                    icon = Icons.Rounded.WorkspacePremium,
                    iconTint = AmberCoinText,
                    iconContainerColor = AmberCoinSoft,
                    modifier = Modifier.weight(1f, fill = false).widthIn(min = 165.dp, max = 265.dp),
                    onClick = { onNavigateSection(DashboardSection.CERTIFICATES) }
                )
            }

            // 3. PROMINENT BILINGUAL CARD: "आज मैं क्या पढ़ने वाला हूं / What am I going to study today?"
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.5.dp, RoyalBlue.copy(alpha = 0.35f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onNavigateSection(DashboardSection.TODAY_STUDY) }
                    .testTag("dashboard_today_study_card")
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                    val stackButton = maxWidth < 520.dp
                    val headerRow: @Composable () -> Unit = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Brush.linearGradient(listOf(RoyalBlue, PurplePrimary))),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = "What am I going to study today",
                                    tint = WarmYellow,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "आज मैं क्या पढ़ने वाला हूं",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = RoyalBlueDeep,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "What am I going to study today?",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PurplePrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "NMMS Reasoning / Math क्विज़ या किसी अध्याय के नोट्स + PPT स्लाइड चुनें (Black & White / Colorful मोड सहित)।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                        }
                    }
                    if (stackButton) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            headerRow()
                            Button(
                                onClick = { onNavigateSection(DashboardSection.TODAY_STUDY) },
                                colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.fillMaxWidth().testTag("dashboard_today_study_button")
                            ) {
                                Text("शुरू करें (Open)", fontWeight = FontWeight.Bold)
                            }
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(modifier = Modifier.weight(1f)) { headerRow() }
                            Button(
                                onClick = { onNavigateSection(DashboardSection.TODAY_STUDY) },
                                colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("dashboard_today_study_button")
                            ) {
                                Text("Open", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // 4. 2-COLUMN DAILY MISSIONS + TOP LEARNERS PODIUM & BADGES EARNED (Reference Image 7)
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val twoCol = maxWidth >= 780.dp

                val missionsCard: @Composable (Modifier) -> Unit = { mod ->
                    SmartStudySurfaceCard(modifier = mod) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = localized(lang, "दैनिक मिशन (Daily Missions)", "Daily Missions"),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = RoyalBlueDeep,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Complete learning goals to boost your level",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                            SmartStudyStatPillChip(
                                label = "Missions",
                                icon = Icons.Rounded.EmojiEvents,
                                backgroundColor = AmberCoinSoft,
                                contentColor = AmberCoinText
                            )
                        }

                        SmartStudyMissionRowCard(
                            title = "आज मैं क्या पढ़ने वाला हूं",
                            subtitle = "Pick topic or quiz for today",
                            progressRatio = if (uiState.todayStudySession != null) 1f else 0.25f,
                            xpLabel = "+15 XP",
                            icon = Icons.Rounded.AutoAwesome,
                            iconTint = RoyalBlue,
                            iconBg = SkyBlueSoft,
                            isCompleted = uiState.todayStudySession != null,
                            actionLabel = "Go",
                            onActionClick = { onNavigateSection(DashboardSection.TODAY_STUDY) }
                        )
                        SmartStudyMissionRowCard(
                            title = "Verified Chapter Test (+1 T Point)",
                            subtitle = "Score ≥ 60% in any chapter quiz",
                            progressRatio = if (uiState.quizPointBalance > 0) 1f else 0.3f,
                            xpLabel = "+1 T Pt",
                            icon = Icons.Rounded.Quiz,
                            iconTint = PurplePrimary,
                            iconBg = PurpleSoft,
                            isCompleted = uiState.quizPointBalance > 0,
                            actionLabel = "Test",
                            onActionClick = { onNavigateSection(DashboardSection.CHAPTER_TESTS) }
                        )
                        SmartStudyMissionRowCard(
                            title = "Digital Skills Lesson",
                            subtitle = "${uiState.completedDigitalSkillIds.size} of ${DigitalSkillsCatalog.allLessons.size} completed",
                            progressRatio = (uiState.completedDigitalSkillIds.size / 3f).coerceIn(0.15f, 1f),
                            xpLabel = "+20 XP",
                            icon = Icons.Rounded.Computer,
                            iconTint = CoralStreakText,
                            iconBg = CoralStreakSoft,
                            isCompleted = uiState.completedDigitalSkillIds.isNotEmpty(),
                            actionLabel = "Learn",
                            onActionClick = { onNavigateSection(DashboardSection.DIGITAL_SKILLS) }
                        )
                        SmartStudyMissionRowCard(
                            title = "Complete Planner Goals",
                            subtitle = "$completedTasks / $totalTasks tasks checked",
                            progressRatio = if (totalTasks > 0) completedTasks.toFloat() / totalTasks else 0.1f,
                            xpLabel = "+10 XP",
                            icon = Icons.Rounded.CalendarMonth,
                            iconTint = SuccessGreen,
                            iconBg = SuccessGreenSoft,
                            isCompleted = completedTasks > 0 && pendingTasks.isEmpty(),
                            actionLabel = "Plan",
                            onActionClick = { onNavigateSection(DashboardSection.PLANNER) }
                        )
                    }
                }

                val podiumAndBadgesColumn: @Composable (Modifier) -> Unit = { mod ->
                    Column(modifier = mod, verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        SmartStudySurfaceCard {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = localized(lang, "शीर्ष शिक्षार्थी (Top Learners)", "Top Learners"),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = RoyalBlueDeep,
                                    fontWeight = FontWeight.Bold
                                )
                                TextButton(onClick = { onNavigateSection(DashboardSection.POINTS_LEADERBOARD) }) {
                                    Text("View All")
                                }
                            }
                            SmartStudyPodiumRow(topThree = topThreeLeaderboard)
                        }

                        SmartStudySurfaceCard {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = localized(lang, "अर्जित बैज (Badges Earned)", "Badges Earned"),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = RoyalBlueDeep,
                                    fontWeight = FontWeight.Bold
                                )
                                TextButton(onClick = { onNavigateSection(DashboardSection.CERTIFICATES) }) {
                                    Text("Certificates")
                                }
                            }
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                SmartStudyTierBadgeEmblem(
                                    title = "Scholar",
                                    tierLabel = if (completedCount > 0) "Unlocked" else "Next",
                                    accentColor = RoyalBlue,
                                    softBg = SkyBlueSoft,
                                    isUnlocked = completedCount > 0,
                                    icon = Icons.Rounded.School,
                                    modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                                )
                                SmartStudyTierBadgeEmblem(
                                    title = "Quiz Ace",
                                    tierLabel = if (uiState.quizPointBalance > 0) "Rare" else "Locked",
                                    accentColor = PurplePrimary,
                                    softBg = PurpleSoft,
                                    isUnlocked = uiState.quizPointBalance > 0,
                                    icon = Icons.Rounded.SportsEsports,
                                    modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                                )
                                SmartStudyTierBadgeEmblem(
                                    title = "Digital Pro",
                                    tierLabel = if (uiState.completedDigitalSkillIds.isNotEmpty()) "Active" else "Next",
                                    accentColor = GoldAccent,
                                    softBg = GoldMedalBg,
                                    isUnlocked = uiState.completedDigitalSkillIds.isNotEmpty(),
                                    icon = Icons.Rounded.Computer,
                                    modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                                )
                                SmartStudyTierBadgeEmblem(
                                    title = "Certified",
                                    tierLabel = if (unlockedCerts > 0) "Verified" else "Progress",
                                    accentColor = SuccessGreen,
                                    softBg = SuccessGreenSoft,
                                    isUnlocked = unlockedCerts > 0,
                                    icon = Icons.Rounded.WorkspacePremium,
                                    modifier = Modifier.weight(1f).widthIn(min = 120.dp)
                                )
                            }
                        }
                    }
                }

                if (twoCol) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        missionsCard(Modifier.weight(1.05f))
                        podiumAndBadgesColumn(Modifier.weight(0.95f))
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        missionsCard(Modifier.fillMaxWidth())
                        podiumAndBadgesColumn(Modifier.fillMaxWidth())
                    }
                }
            }

            // Resume Learning Banner (Last Digital Skill or Chapter)
            val resumeLesson = uiState.lastDigitalLessonId?.let { id ->
                DigitalSkillsCatalog.allLessons.firstOrNull { it.id == id }
            }
            if (resumeLesson != null || uiState.recentChapters.isNotEmpty()) {
                SmartStudyCalloutBanner(
                    text = resumeLesson?.let { "पढ़ाई जारी रखें — डिजिटल कौशल: ${it.titleHi} (${it.level.labelHi})" }
                        ?: "पढ़ाई जारी रखें — अध्याय: ${uiState.recentChapters.first().titleEn}",
                    icon = Icons.Rounded.HistoryEdu,
                    backgroundColor = SkyBlueSoft.copy(alpha = 0.65f),
                    borderColor = RoyalBlue.copy(alpha = 0.25f),
                    contentColor = RoyalBlueDeep,
                    trailingAction = {
                        Button(
                            onClick = {
                                if (resumeLesson != null) onNavigateSection(DashboardSection.DIGITAL_SKILLS)
                                else onOpenChapter(uiState.recentChapters.first().id)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text("जारी रखें")
                        }
                    }
                )
            }

            // Gentle Opt-in Scholarship Reminder Banner
            val activeReminders = uiState.scholarshipReminders.filter { it.isOptedIn && !it.isFormCompleted }
            if (activeReminders.isNotEmpty()) {
                SmartStudyCalloutBanner(
                    text = "Gentle Scholarship Reminder (${activeReminders.size} active): ${activeReminders.first().scholarshipTitle}",
                    icon = Icons.Rounded.NotificationsActive,
                    backgroundColor = PurpleSoft.copy(alpha = 0.72f),
                    borderColor = PurplePrimary.copy(alpha = 0.35f),
                    contentColor = PurpleDeep,
                    trailingAction = {
                        OutlinedButton(
                            onClick = { onNavigateSection(DashboardSection.SCHOLARSHIPS) },
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("View Guide")
                        }
                    }
                )
            }

            // Smart Study Reels & 24h Photo Stories Highlights
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 290.dp, max = 560.dp),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(RoyalBlueDeep, RoyalBlue)))
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Smart Study Reels (9:16)", style = MaterialTheme.typography.titleLarge, color = WarmYellow)
                                Surface(color = PureWhite.copy(alpha = 0.16f), shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "${uiState.approvedReels.size} Verified",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite
                                    )
                                }
                            }
                            Text(
                                text = "Class & Chapter-wise 60–90s Hindi/English educational reels. Earn Quiz Points (2 pts = 10-min locked reel access) with zero social clutter.",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.9f)
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { onNavigateSection(DashboardSection.REELS_FEED) },
                                    colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text("Open Reels", fontWeight = FontWeight.Bold)
                                }
                                OutlinedButton(
                                    onClick = { onNavigateSection(DashboardSection.CHAPTER_WISE_REELS) },
                                    border = BorderStroke(1.dp, PureWhite),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text("Chapter-wise")
                                }
                            }
                        }
                    }
                }

                SmartStudySurfaceCard(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 290.dp, max = 560.dp)
                ) {
                    Text("Student Profile & 24h Photo Stories", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    Text(
                        text = "Share temporary 24-hour study photo cards, search royalty-free study music, and manage your public learning profile & privacy.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onNavigateSection(DashboardSection.STORIES) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Stories (${uiState.stories.size})")
                        }
                        OutlinedButton(
                            onClick = { onNavigateSection(DashboardSection.PROFILE) },
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("My Profile")
                        }
                    }
                }
            }

            // Today's Study Continue Learning + GYAAN (ज्ञान) AI Teacher Hero Pair
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                SmartStudySurfaceCard(
                    modifier = Modifier
                        .weight(1.1f, fill = false)
                        .widthIn(min = 290.dp, max = 560.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = CoralStreakText
                        )
                        Text(
                            text = localized(lang, "आज का अध्ययन • जारी रखें", "Today's Study • Continue Learning"),
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                    }

                    Text(
                        text = "${activeChapter.board.label} • ${activeChapter.subject}: ${activeChapter.titleEn} (${activeChapter.titleHi})",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkPrimary
                    )

                    LinearProgressIndicator(
                        progress = { (progressPercent.coerceAtLeast(10)) / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50)),
                        color = SuccessGreen,
                        trackColor = SkyBlueSoft
                    )

                    Text(
                        text = "${activeChapter.topics.size} topics • Level 1–4 Ready • ${if (activeChapter.id in uiState.completedChapterIds) "Completed" else "In Progress"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onOpenChapter(activeChapter.id) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalBlue,
                                contentColor = PureWhite
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("dashboard_continue_learning")
                        ) {
                            Text(localized(lang, "अध्ययन जारी रखें", "Continue Learning"))
                            Spacer(Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        OutlinedButton(
                            onClick = { onNavigateSection(DashboardSection.CHAPTER_TESTS) },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("dashboard_take_test_button")
                        ) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Chapter Test")
                        }
                    }
                }

                // Official AI Teacher — GYAAN (ज्ञान) Card
                Card(
                    modifier = Modifier
                        .weight(1.1f, fill = false)
                        .widthIn(min = 290.dp, max = 560.dp),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(PurpleDeep, PurplePrimary, RoyalBlueBright)
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = WarmYellow,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "GYAAN (ज्ञान) • Voice + Chat",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = localized(lang, "GYAAN (ज्ञान) AI शिक्षक", "GYAAN (ज्ञान) AI Teacher"),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PureWhite
                                )
                                Text(
                                    text = "Ask Gyaan in Hindi & English, or open Gyaan Notes Generator for 10 study formats + PDF export.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.92f)
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { onNavigateSection(DashboardSection.GYAAN_TEACHER) },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = WarmYellow,
                                            contentColor = InkPrimary
                                        ),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("dashboard_ask_gyaan_button")
                                    ) {
                                        Text("Ask Gyaan", fontWeight = FontWeight.Bold)
                                    }
                                    OutlinedButton(
                                        onClick = { onNavigateSection(DashboardSection.GYAAN_NOTES) },
                                        border = BorderStroke(1.dp, PureWhite),
                                        colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("dashboard_gyaan_notes_button")
                                    ) {
                                        Text("Notes Generator")
                                    }
                                }
                            }
                            Image(
                                painter = painterResource(id = R.drawable.img_ai_teacher_preview),
                                contentDescription = stringResource(id = R.string.cd_ai_preview),
                                modifier = Modifier
                                    .size(92.dp)
                                    .clip(RoundedCornerShape(18.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }

            // Upcoming Study Tasks + Recently Opened Chapters
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                SmartStudySurfaceCard(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 280.dp, max = 525.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = localized(lang, "आगामी अध्ययन कार्य", "Upcoming Study Tasks"),
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                        TextButton(onClick = { onNavigateSection(DashboardSection.PLANNER) }) {
                            Text("Open Planner")
                        }
                    }
                    if (pendingTasks.isEmpty()) {
                        Text(
                            text = "All current study goals are completed! Add a new goal whenever you're ready.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                    } else {
                        pendingTasks.take(3).forEach { task ->
                            Surface(
                                color = SkyBlueSoft.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, CardBorderSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = RoyalBlue
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = task.title,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = InkPrimary
                                        )
                                        Text(
                                            text = "${task.subject} • ${task.scheduledSlot}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = InkSecondary
                                        )
                                    }
                                    if (task.isDemoSeed) {
                                        DemoDataBadge("Demo")
                                    }
                                }
                            }
                        }
                    }
                }

                SmartStudySurfaceCard(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 280.dp, max = 525.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = localized(lang, "सिलेबस अध्याय", "Curriculum Chapters"),
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                        TextButton(onClick = { onNavigateSection(DashboardSection.SYLLABUS) }) {
                            Text("All Chapters")
                        }
                    }
                    allChapters.take(3).forEach { ch ->
                        Surface(
                            color = PureWhite,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, DividerSubtle),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onOpenChapter(ch.id) }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${ch.titleEn} (${ch.titleHi})",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = RoyalBlueDeep
                                    )
                                    Text(
                                        text = "${ch.board.label} • ${ch.subject} • ${ch.topics.size} topics",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = "Open chapter",
                                    tint = RoyalBlue
                                )
                            }
                        }
                    }
                }
            }

            // Quick Access Grid
            Text(
                text = localized(lang, "स्मार्ट अध्ययन मॉड्यूल (Quick Access)", "Smart Study Modules & Quick Access"),
                style = MaterialTheme.typography.titleLarge,
                color = RoyalBlueDeep
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickAccessTile(
                    title = "आज मैं क्या पढ़ने वाला हूं",
                    subtitle = "What am I going to study today?",
                    icon = Icons.Rounded.AutoAwesome,
                    onClick = { onNavigateSection(DashboardSection.TODAY_STUDY) }
                )
                QuickAccessTile(
                    title = "Scholarships & Forms",
                    subtitle = "Advance alerts & step guide",
                    icon = Icons.Rounded.EmojiEvents,
                    onClick = { onNavigateSection(DashboardSection.SCHOLARSHIPS) }
                )
                QuickAccessTile(
                    title = "NMMS MAT+SAT & Routine",
                    subtitle = "Reasoning, SAT & routine",
                    icon = Icons.Rounded.Schedule,
                    onClick = { onNavigateSection(DashboardSection.NMMS_REVISION) }
                )
                QuickAccessTile(
                    title = "NCERT / SCERT / CBSE",
                    subtitle = "Level 1–4 + Upload",
                    icon = Icons.Rounded.Layers,
                    onClick = { onNavigateSection(DashboardSection.CURRICULUM_LEVELS) }
                )
                QuickAccessTile(
                    title = "Gyaan Notes Generator",
                    subtitle = "Unlimited Free • PDF, Excel & PPT",
                    icon = Icons.Rounded.Description,
                    badgeText = "Free",
                    onClick = { onNavigateSection(DashboardSection.GYAAN_NOTES) }
                )
                QuickAccessTile(
                    title = "T Points Shop & Secret Codes",
                    subtitle = "20/50/100 T Pts • कोड रिडीम व WhatsApp",
                    icon = Icons.Rounded.Storefront,
                    badgeText = "T Pts",
                    onClick = { onNavigateSection(DashboardSection.POINTS_SHOP) }
                )
                QuickAccessTile(
                    title = "Owner Special Access",
                    subtitle = "PIN सुरक्षित ∞ T Points व 180+ कोड मैनेजर",
                    icon = Icons.Rounded.VerifiedUser,
                    badgeText = "Owner",
                    onClick = { onNavigateSection(DashboardSection.OWNER_ACCESS) }
                )
                QuickAccessTile(
                    title = "Chapter Q&A",
                    subtitle = "Important, short & long Q&As",
                    icon = Icons.AutoMirrored.Rounded.HelpOutline,
                    onClick = { onNavigateSection(DashboardSection.CHAPTER_QA) }
                )
                QuickAccessTile(
                    title = "Practice Questions",
                    subtitle = "Topic & level practice + tips",
                    icon = Icons.Rounded.Psychology,
                    onClick = { onNavigateSection(DashboardSection.PRACTICE_QUESTIONS) }
                )
                QuickAccessTile(
                    title = "Chapter Tests",
                    subtitle = "4-option MCQs (+1 T Point)",
                    icon = Icons.Rounded.Quiz,
                    onClick = { onNavigateSection(DashboardSection.CHAPTER_TESTS) }
                )
                QuickAccessTile(
                    title = "Class-wise Reels",
                    subtitle = "Class 7–10 study shorts",
                    icon = Icons.Rounded.Class,
                    onClick = { onNavigateSection(DashboardSection.CLASS_WISE_REELS) }
                )
                QuickAccessTile(
                    title = "Verified Quiz Challenge",
                    subtitle = "Win matches (+1 T Point / Win)",
                    icon = Icons.Rounded.SportsEsports,
                    onClick = { onNavigateSection(DashboardSection.QUIZ_CHALLENGE) }
                )
                QuickAccessTile(
                    title = "Reel Unlock History",
                    subtitle = "10-min passes & ledger",
                    icon = Icons.Rounded.History,
                    onClick = { onNavigateSection(DashboardSection.REEL_UNLOCK_HISTORY) }
                )
                QuickAccessTile(
                    title = "My Profile",
                    subtitle = "@username & privacy",
                    icon = Icons.Rounded.AccountCircle,
                    onClick = { onNavigateSection(DashboardSection.PROFILE) }
                )
                QuickAccessTile(
                    title = "Notes Library",
                    subtitle = "Search & bookmark notes",
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    onClick = { onNavigateSection(DashboardSection.NOTES) }
                )
                QuickAccessTile(
                    title = "Classes & Exams",
                    subtitle = "Level & exam selector",
                    icon = Icons.Rounded.School,
                    onClick = { onNavigateSection(DashboardSection.CLASSES_EXAMS) }
                )
                QuickAccessTile(
                    title = "डिजिटल कौशल शिक्षक",
                    subtitle = "16 श्रेणियाँ • 3 स्तर • क्विज़",
                    icon = Icons.Rounded.Computer,
                    onClick = { onNavigateSection(DashboardSection.DIGITAL_SKILLS) }
                )
                QuickAccessTile(
                    title = "स्मार्ट आवेदन गाइड",
                    subtitle = "6 श्रेणियाँ • 12 चरण व दस्तावेज़",
                    icon = Icons.Rounded.Assignment,
                    onClick = { onNavigateSection(DashboardSection.APPLICATION_GUIDE) }
                )
                QuickAccessTile(
                    title = "पुनरावृत्ति व इतिहास",
                    subtitle = "कमज़ोर विषय व समयरेखा",
                    icon = Icons.Rounded.HistoryEdu,
                    onClick = { onNavigateSection(DashboardSection.SMART_REVISION_HISTORY) }
                )
                QuickAccessTile(
                    title = "प्रमाणपत्र एवं बैज",
                    subtitle = "वास्तविक प्रगति आधारित PDF",
                    icon = Icons.Rounded.WorkspacePremium,
                    onClick = { onNavigateSection(DashboardSection.CERTIFICATES) }
                )
                QuickAccessTile(
                    title = "सूचना एवं रिमाइंडर केंद्र",
                    subtitle = "अलर्ट व प्राथमिकताएँ",
                    icon = Icons.Rounded.NotificationsActive,
                    onClick = { onNavigateSection(DashboardSection.NOTIFICATIONS) }
                )
                QuickAccessTile(
                    title = "Admin & Content CMS",
                    subtitle = "PIN सुरक्षित सामग्री प्रबंधन",
                    icon = Icons.Rounded.AdminPanelSettings,
                    badgeText = "Local PIN",
                    onClick = { onNavigateSection(DashboardSection.ADMIN_CMS) }
                )
                QuickAccessTile(
                    title = "Complete Syllabus",
                    subtitle = "Expandable chapters",
                    icon = Icons.Rounded.Topic,
                    onClick = { onNavigateSection(DashboardSection.SYLLABUS) }
                )
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun DailyGoalTile(
    label: String,
    done: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = if (done) EmeraldMint.copy(alpha = 0.28f) else PureWhite.copy(alpha = 0.10f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, if (done) EmeraldMint else PureWhite.copy(alpha = 0.22f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = label,
                tint = if (done) WarmYellow else PureWhite.copy(alpha = 0.55f),
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = PureWhite,
                fontWeight = if (done) FontWeight.Bold else FontWeight.Normal,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickAccessTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeText: String? = null,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .widthIn(min = 168.dp, max = 250.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, DividerSubtle)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SkyBlueSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = title, tint = RoyalBlue, modifier = Modifier.size(20.dp))
                }
                if (badgeText != null) {
                    PlannedBadge(badgeText)
                }
            }
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = InkPrimary, fontWeight = FontWeight.Bold)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = InkSecondary)
        }
    }
}
