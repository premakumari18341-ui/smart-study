package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Class
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Leaderboard
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Topic
import androidx.compose.material.icons.rounded.VideoCall
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarPreset
import com.example.data.model.SmartNotificationItem
import com.example.data.model.StudentProfile
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.components.LanguageSelectorDropdown
import com.example.ui.components.SmartStudyLogoEmblem
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudyWordmark
import com.example.ui.components.StudentAvatarVisual
import com.example.ui.theme.AmberCoinSoft
import com.example.ui.theme.AmberCoinText
import com.example.ui.theme.CoralStreakText
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SidebarIndigoBottom
import com.example.ui.theme.SidebarIndigoDark
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SurfaceBackground
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft
import kotlinx.coroutines.launch

enum class SidebarGroup(val labelEn: String, val labelHi: String) {
    OVERVIEW("Overview", "मुख्य विवरण"),
    REELS("Smart Study Reels", "शैक्षणिक रील्स"),
    SOCIAL_STORIES("Social & Stories", "स्टोरीज़ एवं संगीत"),
    GYAAN("GYAAN (ज्ञान) Suite", "GYAAN (ज्ञान) सूट"),
    LEARNING("Curriculum & Tests", "पाठ्यक्रम एवं टेस्ट"),
    REWARDS("Points & Challenges", "अंक एवं पुरस्कार"),
    ACCOUNT("Account & Info", "खाता एवं सेटिंग्स")
}

enum class DashboardSection(
    val titleEn: String,
    val titleHi: String,
    val icon: ImageVector,
    val group: SidebarGroup,
    val statusBadge: String? = null
) {
    DASHBOARD("Dashboard", "डैशबोर्ड", Icons.Rounded.Dashboard, SidebarGroup.OVERVIEW),
    TODAY_STUDY("What to Study Today", "आज मैं क्या पढ़ने वाला हूं", Icons.Rounded.AutoAwesome, SidebarGroup.OVERVIEW),
    PLANNER("Study Planner", "स्टडी प्लानर", Icons.Rounded.CalendarMonth, SidebarGroup.OVERVIEW),
    PROGRESS("My Progress", "मेरी प्रगति", Icons.Rounded.Insights, SidebarGroup.OVERVIEW),
    SMART_REVISION_HISTORY("Revision & History", "स्मार्ट पुनरावृत्ति व इतिहास", Icons.Rounded.HistoryEdu, SidebarGroup.OVERVIEW),
    NOTIFICATIONS("Notifications Center", "सूचना एवं रिमाइंडर केंद्र", Icons.Rounded.NotificationsActive, SidebarGroup.OVERVIEW),

    REELS_FEED("Smart Study Reels", "स्मार्ट स्टडी रील्स", Icons.Rounded.PlayCircle, SidebarGroup.REELS),
    CLASS_WISE_REELS("Class-wise Reels", "कक्षा अनुसार रील्स", Icons.Rounded.Class, SidebarGroup.REELS),
    CHAPTER_WISE_REELS("Chapter-wise Reels", "अध्याय अनुसार रील्स", Icons.Rounded.MenuBook, SidebarGroup.REELS),
    CREATE_REEL("Create / Submit Reel", "रील अपलोड / समीक्षा", Icons.Rounded.VideoCall, SidebarGroup.REELS),
    SAVED_REELS("My Saved Reels", "सहेजी गई रील्स", Icons.Rounded.Bookmark, SidebarGroup.REELS),
    REEL_UNLOCK_HISTORY("Reel Unlock History", "रील अनलॉक इतिहास", Icons.Rounded.History, SidebarGroup.REELS),

    STORIES("Stories", "स्टोरीज़ (24h)", Icons.Rounded.AutoStories, SidebarGroup.SOCIAL_STORIES),
    CREATE_STORY("Create Story", "स्टोरी बनाएँ", Icons.Rounded.AddPhotoAlternate, SidebarGroup.SOCIAL_STORIES),
    STORY_MUSIC("Story Music", "स्टोरी संगीत", Icons.Rounded.LibraryMusic, SidebarGroup.SOCIAL_STORIES, "Demo"),

    GYAAN_TEACHER("Gyaan AI Teacher", "GYAAN (ज्ञान) वॉइस शिक्षक", Icons.Rounded.SmartToy, SidebarGroup.GYAAN, "Voice+Chat"),
    GYAAN_NOTES("Gyaan Notes Generator", "ज्ञान नोट्स जनरेटर", Icons.Rounded.Description, SidebarGroup.GYAAN, "PDF"),

    CURRICULUM_LEVELS("NCERT/SCERT/CBSE • L1–4", "बोर्ड एवं स्तर 1–4", Icons.Rounded.Layers, SidebarGroup.LEARNING),
    DIGITAL_SKILLS("Digital Skills Teacher", "डिजिटल कौशल शिक्षक", Icons.Rounded.Computer, SidebarGroup.LEARNING),
    APPLICATION_GUIDE("Smart Application Guide", "स्मार्ट आवेदन गाइड", Icons.Rounded.Assignment, SidebarGroup.LEARNING),
    CHAPTER_QA("Chapter Q&A", "अध्याय प्रश्नोत्तर", Icons.AutoMirrored.Rounded.HelpOutline, SidebarGroup.LEARNING),
    PRACTICE_QUESTIONS("Practice Questions", "अभ्यास प्रश्न", Icons.Rounded.Psychology, SidebarGroup.LEARNING),
    CHAPTER_TESTS("Chapter Tests & Results", "अध्याय टेस्ट व परिणाम", Icons.Rounded.Quiz, SidebarGroup.LEARNING),
    NMMS_REVISION("NMMS MAT+SAT & Routine", "NMMS अभ्यास व रूटीन", Icons.Rounded.Schedule, SidebarGroup.LEARNING),
    SCHOLARSHIPS("Scholarships & Forms", "छात्रवृत्ति व फॉर्म", Icons.Rounded.EmojiEvents, SidebarGroup.LEARNING),
    CLASSES_EXAMS("Classes & Exams", "कक्षा एवं परीक्षा", Icons.Rounded.School, SidebarGroup.LEARNING),
    SYLLABUS("Complete Syllabus", "संपूर्ण सिलेबस", Icons.Rounded.Topic, SidebarGroup.LEARNING),
    NOTES("Notes Library", "नोट्स लाइब्रेरी", Icons.AutoMirrored.Rounded.MenuBook, SidebarGroup.LEARNING),

    POINTS_LEADERBOARD("My T Points & Rank", "मेरे T Points व लीडरबोर्ड", Icons.Rounded.Leaderboard, SidebarGroup.REWARDS),
    POINTS_SHOP("T Points Shop", "टी पॉइंट्स शॉप", Icons.Rounded.Storefront, SidebarGroup.REWARDS, "Shop"),
    CERTIFICATES("Certificates & Badges", "प्रमाणपत्र एवं उपलब्धियाँ", Icons.Rounded.WorkspacePremium, SidebarGroup.REWARDS),
    QUIZ_CHALLENGE("Quiz Challenge (+1 T Pt)", "क्विज़ चैलेंज (+1 T Pt)", Icons.Rounded.SportsEsports, SidebarGroup.REWARDS),
    PREMIUM_REWARDS("Premium Course Rewards", "प्रीमियम इनाम", Icons.Rounded.CardGiftcard, SidebarGroup.REWARDS, "Backend Req"),

    PROFILE("My Profile", "मेरी प्रोफ़ाइल", Icons.Rounded.AccountCircle, SidebarGroup.ACCOUNT),
    SETTINGS("Settings", "सेटिंग्स", Icons.Rounded.Settings, SidebarGroup.ACCOUNT),
    OWNER_ACCESS("Owner Special Access", "ओनर विशेष एक्सेस व कोड्स", Icons.Rounded.AllInclusive, SidebarGroup.ACCOUNT, "Owner PIN"),
    ADMIN_CMS("Admin & Content CMS", "एडमिन एवं सामग्री प्रबंधन", Icons.Rounded.AdminPanelSettings, SidebarGroup.ACCOUNT, "Local PIN")
}

@Composable
fun DashboardShell(
    currentSection: DashboardSection,
    currentLanguage: AppLanguage,
    student: StudentProfile?,
    pendingTaskCount: Int,
    earnedPoints: Int,
    quizPoints: Int,
    isOwnerUnlimitedMode: Boolean = false,
    notifications: List<SmartNotificationItem>,
    onSelectSection: (DashboardSection) -> Unit,
    onOpenNotificationCenter: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onLogout: () -> Unit,
    onBackToLanding: () -> Unit,
    content: @Composable () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showNotificationsDialog by remember { mutableStateOf(false) }
    val unreadNotifCount = notifications.count { !it.isRead }
    val alertCount = unreadNotifCount + pendingTaskCount

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(SidebarIndigoDark)
    ) {
        val isTabletOrWide = maxWidth >= 780.dp

        if (isTabletOrWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                RoyalBlueSidebarContent(
                    currentSection = currentSection,
                    currentLanguage = currentLanguage,
                    student = student,
                    earnedPoints = earnedPoints,
                    quizPoints = quizPoints,
                    onSelectSection = onSelectSection,
                    onLogout = onLogout,
                    onBackToLanding = onBackToLanding,
                    modifier = Modifier
                        .width(276.dp)
                        .fillMaxHeight()
                )

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(top = 8.dp, end = 8.dp, bottom = 8.dp),
                    color = SurfaceBackground,
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        DashboardTopBar(
                            currentSection = currentSection,
                            student = student,
                            currentLanguage = currentLanguage,
                            showMenuButton = false,
                            isWide = true,
                            pendingTaskCount = alertCount,
                            earnedPoints = earnedPoints,
                            quizPoints = quizPoints,
                            isOwnerUnlimitedMode = isOwnerUnlimitedMode,
                            onMenuClick = {},
                            onNotificationsClick = { showNotificationsDialog = true },
                            onPointsClick = { onSelectSection(DashboardSection.POINTS_SHOP) },
                            onLanguageSelected = onLanguageSelected,
                            onProfileClick = { onSelectSection(DashboardSection.PROFILE) }
                        )
                        HorizontalDivider(color = DividerSubtle)
                        Box(modifier = Modifier.weight(1f)) {
                            content()
                        }
                    }
                }
            }
        } else {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(
                        drawerContainerColor = SidebarIndigoDark,
                        modifier = Modifier.width(296.dp)
                    ) {
                        RoyalBlueSidebarContent(
                            currentSection = currentSection,
                            currentLanguage = currentLanguage,
                            student = student,
                            earnedPoints = earnedPoints,
                            quizPoints = quizPoints,
                            onSelectSection = { section ->
                                scope.launch { drawerState.close() }
                                onSelectSection(section)
                            },
                            onLogout = {
                                scope.launch { drawerState.close() }
                                onLogout()
                            },
                            onBackToLanding = {
                                scope.launch { drawerState.close() }
                                onBackToLanding()
                            },
                            modifier = Modifier
                                .fillMaxHeight()
                                .statusBarsPadding()
                                .navigationBarsPadding()
                        )
                    }
                }
            ) {
                Scaffold(
                    containerColor = SurfaceBackground,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        Surface(
                            color = PureWhite,
                            shadowElevation = 2.dp
                        ) {
                            Column(modifier = Modifier.statusBarsPadding()) {
                                DashboardTopBar(
                                    currentSection = currentSection,
                                    student = student,
                                    currentLanguage = currentLanguage,
                                    showMenuButton = true,
                                    isWide = false,
                                    pendingTaskCount = alertCount,
                                    earnedPoints = earnedPoints,
                                    quizPoints = quizPoints,
                                    isOwnerUnlimitedMode = isOwnerUnlimitedMode,
                                    onMenuClick = { scope.launch { drawerState.open() } },
                                    onNotificationsClick = { showNotificationsDialog = true },
                                    onPointsClick = { onSelectSection(DashboardSection.POINTS_SHOP) },
                                    onLanguageSelected = onLanguageSelected,
                                    onProfileClick = { onSelectSection(DashboardSection.PROFILE) }
                                )
                                HorizontalDivider(color = DividerSubtle)
                            }
                        }
                    },
                    bottomBar = {
                        Surface(
                            color = PureWhite,
                            shadowElevation = 8.dp,
                            border = BorderStroke(1.dp, DividerSubtle)
                        ) {
                            NavigationBar(
                                containerColor = PureWhite,
                                tonalElevation = 0.dp,
                                modifier = Modifier.navigationBarsPadding()
                            ) {
                                val bottomTabs = listOf(
                                    DashboardSection.DASHBOARD,
                                    DashboardSection.REELS_FEED,
                                    DashboardSection.GYAAN_TEACHER,
                                    DashboardSection.POINTS_SHOP,
                                    DashboardSection.POINTS_LEADERBOARD
                                )
                                bottomTabs.forEach { section ->
                                    val selected = currentSection == section
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { onSelectSection(section) },
                                        icon = {
                                            Icon(
                                                imageVector = section.icon,
                                                contentDescription = section.titleEn
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = when (section) {
                                                    DashboardSection.DASHBOARD -> "Home"
                                                    DashboardSection.REELS_FEED -> "Reels"
                                                    DashboardSection.GYAAN_TEACHER -> "Gyaan"
                                                    DashboardSection.POINTS_SHOP -> "Shop"
                                                    DashboardSection.POINTS_LEADERBOARD -> "T Pts"
                                                    else -> section.titleEn
                                                },
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = RoyalBlueDeep,
                                            selectedTextColor = RoyalBlueDeep,
                                            unselectedIconColor = InkSecondary,
                                            unselectedTextColor = InkSecondary,
                                            indicatorColor = WarmYellowSoft
                                        )
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        content()
                    }
                }
            }
        }
    }

    if (showNotificationsDialog) {
        AlertDialog(
            onDismissRequest = { showNotificationsDialog = false },
            title = { Text("अध्ययन अलर्ट एवं सूचनाएँ (Alerts)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "• स्टडी प्लानर में लंबित कार्य: $pendingTaskCount",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = if (isOwnerUnlimitedMode) {
                            "• ओनर अनलिमिटेड एक्सेस: ∞ T Points (अभ्यास XP: $earnedPoints)"
                        } else {
                            "• T Points बैलेंस: $quizPoints T Pts (अभ्यास स्कोर: $earnedPoints XP)"
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    notifications.take(4).forEach { notif ->
                        Surface(
                            color = SkyBlueSoft.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text(notif.titleHi, style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep, modifier = Modifier.weight(1f))
                                    if (notif.isTentative) {
                                        Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                            Text("संभावित", modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall, color = InkPrimary)
                                        }
                                    }
                                }
                                Text(notif.messageHi, style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showNotificationsDialog = false
                        onOpenNotificationCenter()
                    }
                ) {
                    Text("सूचना केंद्र खोलें")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNotificationsDialog = false }) {
                    Text("बंद करें")
                }
            }
        )
    }
}

@Composable
private fun RoyalBlueSidebarContent(
    currentSection: DashboardSection,
    currentLanguage: AppLanguage,
    student: StudentProfile?,
    earnedPoints: Int,
    quizPoints: Int,
    onSelectSection: (DashboardSection) -> Unit,
    onLogout: () -> Unit,
    onBackToLanding: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalWeighted = earnedPoints + quizPoints * 25
    val currentLevel = SmartStudyCatalog.levelForPoints(totalWeighted)
    val span = (currentLevel.nextLevelPoints - currentLevel.minPoints).coerceAtLeast(1)
    val xpRatio = ((totalWeighted - currentLevel.minPoints).toFloat() / span).coerceIn(0.08f, 1f)
    val displayName = student?.displayName?.ifBlank { student.fullName } ?: "Student (Demo)"

    Column(
        modifier = modifier
            .background(
                brush = Brush.verticalGradient(listOf(SidebarIndigoDark, RoyalBlueDeep, SidebarIndigoBottom))
            )
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
        // Brand Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = onBackToLanding)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SmartStudyLogoEmblem(size = 42.dp)
            Column(modifier = Modifier.weight(1f)) {
                SmartStudyWordmark(darkSurface = true, fontSizeSp = 19)
                Text(
                    text = "पढ़ो • सीखो • आगे बढ़ो",
                    style = MaterialTheme.typography.labelSmall,
                    color = WarmYellow
                )
            }
        }

        Spacer(Modifier.height(6.dp))
        HorizontalDivider(color = PureWhite.copy(alpha = 0.12f))

        // Scrollable Grouped Nav Links
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            SidebarGroup.entries.forEach { group ->
                Text(
                    text = if (currentLanguage == AppLanguage.HINDI) group.labelHi else group.labelEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = SkyBlueSoft.copy(alpha = 0.72f),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 10.dp, top = 10.dp, bottom = 3.dp)
                )
                DashboardSection.entries
                    .filter { it.group == group }
                    .forEach { section ->
                        val selected = currentSection == section
                        val labelText = if (currentLanguage == AppLanguage.HINDI) section.titleHi else section.titleEn

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("sidebar_${section.name.lowercase()}")
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSelectSection(section) },
                            color = if (selected) PureWhite.copy(alpha = 0.16f) else Color.Transparent,
                            border = if (selected) BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f)) else null,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = section.icon,
                                    contentDescription = section.titleEn,
                                    tint = if (selected) WarmYellow else PureWhite.copy(alpha = 0.88f),
                                    modifier = Modifier.size(19.dp)
                                )
                                Text(
                                    text = labelText,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PureWhite,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                if (section.statusBadge != null) {
                                    Surface(
                                        color = if (selected) WarmYellow else PureWhite.copy(alpha = 0.14f),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = section.statusBadge,
                                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (selected) InkPrimary else WarmYellow,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                } else if (selected) {
                                    Icon(
                                        imageVector = Icons.Rounded.Star,
                                        contentDescription = null,
                                        tint = WarmYellow,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                    }
            }
        }

        HorizontalDivider(color = PureWhite.copy(alpha = 0.14f))
        Spacer(Modifier.height(8.dp))

        // Pinned Student Profile + Level Progress Card (Reference Image 7)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable { onSelectSection(DashboardSection.PROFILE) },
            color = PureWhite.copy(alpha = 0.10f),
            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.16f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, WarmYellow, CircleShape)
                    ) {
                        StudentAvatarVisual(
                            photoUri = student?.profilePhotoUri,
                            avatarPresetId = student?.avatarPresetId ?: AvatarPreset.BOOK_LIGHT.id,
                            displayName = displayName,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = displayName,
                            style = MaterialTheme.typography.labelLarge,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = currentLevel.titleEn.take(12),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkPrimary,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Text(
                                text = "$totalWeighted XP",
                                style = MaterialTheme.typography.labelSmall,
                                color = SkyBlueSoft
                            )
                        }
                    }
                }
                LinearProgressIndicator(
                    progress = { xpRatio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(50)),
                    color = WarmYellow,
                    trackColor = PureWhite.copy(alpha = 0.2f)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sidebar_logout")
                .clip(RoundedCornerShape(14.dp))
                .clickable(onClick = onLogout),
            color = PureWhite.copy(alpha = 0.08f),
            shape = RoundedCornerShape(14.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Logout,
                    contentDescription = "Logout",
                    tint = WarmYellow,
                    modifier = Modifier.size(19.dp)
                )
                Text(
                    text = if (currentLanguage == AppLanguage.HINDI) "लॉगआउट (Logout)" else "Logout",
                    style = MaterialTheme.typography.labelLarge,
                    color = PureWhite
                )
            }
        }
    }
}

@Composable
private fun DashboardTopBar(
    currentSection: DashboardSection,
    student: StudentProfile?,
    currentLanguage: AppLanguage,
    showMenuButton: Boolean,
    isWide: Boolean,
    pendingTaskCount: Int,
    earnedPoints: Int,
    quizPoints: Int,
    isOwnerUnlimitedMode: Boolean,
    onMenuClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onPointsClick: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onProfileClick: () -> Unit
) {
    val displayName = student?.displayName?.ifBlank { student.fullName } ?: "Student (Demo Mode)"
    val sectionTitle = if (currentLanguage == AppLanguage.HINDI) currentSection.titleHi else currentSection.titleEn

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(PureWhite)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            if (showMenuButton) {
                IconButton(
                    onClick = onMenuClick,
                    modifier = Modifier.testTag("dashboard_menu_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Menu,
                        contentDescription = "Open navigation drawer",
                        tint = RoyalBlueDeep
                    )
                }
            }
            Column(modifier = Modifier.padding(start = if (showMenuButton) 4.dp else 6.dp)) {
                Text(
                    text = if (currentSection == DashboardSection.DASHBOARD) {
                        if (currentLanguage == AppLanguage.HINDI) "नमस्ते, $displayName" else "Welcome, $displayName"
                    } else {
                        sectionTitle
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (currentSection == DashboardSection.DASHBOARD) {
                        student?.educationLevel?.labelEn ?: "Smart Study Workspace"
                    } else {
                        "Smart Study • $displayName"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SmartStudyStatPillChip(
                label = if (isOwnerUnlimitedMode) "∞ T Pts" else "$quizPoints T Pts",
                icon = if (isOwnerUnlimitedMode) Icons.Rounded.AllInclusive else Icons.Rounded.MonetizationOn,
                backgroundColor = AmberCoinSoft,
                contentColor = AmberCoinText,
                onClick = onPointsClick
            )

            if (isWide) {
                SmartStudyStatPillChip(
                    label = "$earnedPoints XP",
                    icon = Icons.Rounded.Bolt,
                    backgroundColor = PurpleSoft,
                    contentColor = PurpleDeep,
                    onClick = onPointsClick
                )
            }

            Surface(
                color = SurfaceMuted,
                shape = CircleShape,
                modifier = Modifier.size(40.dp)
            ) {
                IconButton(
                    onClick = onNotificationsClick,
                    modifier = Modifier.testTag("dashboard_notifications_button")
                ) {
                    Box {
                        Icon(
                            imageVector = Icons.Rounded.Notifications,
                            contentDescription = "Notifications",
                            tint = RoyalBlueDeep,
                            modifier = Modifier.size(20.dp)
                        )
                        if (pendingTaskCount > 0) {
                            Box(
                                modifier = Modifier
                                    .size(9.dp)
                                    .clip(CircleShape)
                                    .background(CoralStreakText)
                                    .align(Alignment.TopEnd)
                            )
                        }
                    }
                }
            }

            LanguageSelectorDropdown(
                currentLanguage = currentLanguage,
                onLanguageSelected = onLanguageSelected,
                darkSurface = false
            )

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(listOf(RoyalBlue, PurplePrimary)),
                        shape = CircleShape
                    )
                    .clickable(onClick = onProfileClick)
                    .testTag("dashboard_avatar_button"),
                contentAlignment = Alignment.Center
            ) {
                StudentAvatarVisual(
                    photoUri = student?.profilePhotoUri,
                    avatarPresetId = student?.avatarPresetId ?: AvatarPreset.BOOK_LIGHT.id,
                    displayName = displayName,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
