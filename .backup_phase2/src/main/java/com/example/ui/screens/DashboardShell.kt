package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Leaderboard
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Topic
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.StudentProfile
import com.example.ui.components.LanguageSelectorDropdown
import com.example.ui.components.SmartStudyLogoEmblem
import com.example.ui.components.SmartStudyWordmark
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SurfaceBackground
import com.example.ui.theme.WarmYellow
import kotlinx.coroutines.launch

enum class SidebarGroup(val labelEn: String, val labelHi: String) {
    OVERVIEW("Overview", "मुख्य विवरण"),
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
    PLANNER("Study Planner", "स्टडी प्लानर", Icons.Rounded.CalendarMonth, SidebarGroup.OVERVIEW),
    PROGRESS("My Progress", "मेरी प्रगति", Icons.Rounded.Insights, SidebarGroup.OVERVIEW),

    GYAAN_TEACHER("Gyaan AI Teacher", "GYAAN (ज्ञान) शिक्षक", Icons.Rounded.SmartToy, SidebarGroup.GYAAN, "API Needed"),
    GYAAN_NOTES("Gyaan Notes Generator", "ज्ञान नोट्स जनरेटर", Icons.Rounded.Description, SidebarGroup.GYAAN, "API Needed"),

    CURRICULUM_LEVELS("NCERT/SCERT/CBSE • L1–4", "बोर्ड एवं स्तर 1–4", Icons.Rounded.Layers, SidebarGroup.LEARNING),
    CHAPTER_TESTS("Chapter Tests & Results", "अध्याय टेस्ट व परिणाम", Icons.Rounded.Quiz, SidebarGroup.LEARNING),
    CLASSES_EXAMS("Classes & Exams", "कक्षा एवं परीक्षा", Icons.Rounded.School, SidebarGroup.LEARNING),
    SYLLABUS("Complete Syllabus", "संपूर्ण सिलेबस", Icons.Rounded.Topic, SidebarGroup.LEARNING),
    NOTES("Notes Library", "नोट्स लाइब्रेरी", Icons.AutoMirrored.Rounded.MenuBook, SidebarGroup.LEARNING),

    POINTS_LEADERBOARD("Points & Leaderboard", "अंक एवं लीडरबोर्ड", Icons.Rounded.Leaderboard, SidebarGroup.REWARDS),
    QUIZ_CHALLENGE("1-to-1 Quiz Challenge", "1-बनाम-1 क्विज़", Icons.Rounded.SportsEsports, SidebarGroup.REWARDS, "Coming Soon"),
    PREMIUM_REWARDS("Premium Course Rewards", "प्रीमियम इनाम", Icons.Rounded.CardGiftcard, SidebarGroup.REWARDS, "Backend Req"),

    PROFILE("My Profile", "मेरी प्रोफ़ाइल", Icons.Rounded.AccountCircle, SidebarGroup.ACCOUNT),
    SCHOLARSHIPS("Scholarships & Roadmap", "छात्रवृत्ति व रोडमैप", Icons.Rounded.EmojiEvents, SidebarGroup.ACCOUNT, "Planned"),
    SETTINGS("Settings", "सेटिंग्स", Icons.Rounded.Settings, SidebarGroup.ACCOUNT)
}

@Composable
fun DashboardShell(
    currentSection: DashboardSection,
    currentLanguage: AppLanguage,
    student: StudentProfile?,
    pendingTaskCount: Int,
    earnedPoints: Int,
    onSelectSection: (DashboardSection) -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onLogout: () -> Unit,
    onBackToLanding: () -> Unit,
    content: @Composable () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showNotificationsDialog by remember { mutableStateOf(false) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(RoyalBlueDeep)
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
                    onSelectSection = onSelectSection,
                    onLogout = onLogout,
                    onBackToLanding = onBackToLanding,
                    modifier = Modifier
                        .width(268.dp)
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
                            student = student,
                            currentLanguage = currentLanguage,
                            showMenuButton = false,
                            pendingTaskCount = pendingTaskCount,
                            earnedPoints = earnedPoints,
                            onMenuClick = {},
                            onNotificationsClick = { showNotificationsDialog = true },
                            onLanguageSelected = onLanguageSelected,
                            onProfileClick = { onSelectSection(DashboardSection.PROFILE) }
                        )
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
                        drawerContainerColor = RoyalBlueDeep,
                        modifier = Modifier.width(292.dp)
                    ) {
                        RoyalBlueSidebarContent(
                            currentSection = currentSection,
                            currentLanguage = currentLanguage,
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
                            Box(modifier = Modifier.statusBarsPadding()) {
                                DashboardTopBar(
                                    student = student,
                                    currentLanguage = currentLanguage,
                                    showMenuButton = true,
                                    pendingTaskCount = pendingTaskCount,
                                    earnedPoints = earnedPoints,
                                    onMenuClick = { scope.launch { drawerState.open() } },
                                    onNotificationsClick = { showNotificationsDialog = true },
                                    onLanguageSelected = onLanguageSelected,
                                    onProfileClick = { onSelectSection(DashboardSection.PROFILE) }
                                )
                            }
                        }
                    },
                    bottomBar = {
                        NavigationBar(
                            containerColor = PureWhite,
                            tonalElevation = 4.dp,
                            modifier = Modifier.navigationBarsPadding()
                        ) {
                            val bottomTabs = listOf(
                                DashboardSection.DASHBOARD,
                                DashboardSection.GYAAN_TEACHER,
                                DashboardSection.CURRICULUM_LEVELS,
                                DashboardSection.CHAPTER_TESTS,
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
                                                DashboardSection.GYAAN_TEACHER -> "Gyaan"
                                                DashboardSection.CURRICULUM_LEVELS -> "Learn"
                                                DashboardSection.CHAPTER_TESTS -> "Tests"
                                                DashboardSection.POINTS_LEADERBOARD -> "Rewards"
                                                else -> section.titleEn
                                            },
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = RoyalBlueDeep,
                                        selectedTextColor = RoyalBlueDeep,
                                        indicatorColor = WarmYellow
                                    )
                                )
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
            title = { Text("Study Alerts (Phase 2 Local)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "• Pending tasks in Study Planner: $pendingTaskCount",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "• Practice points earned locally: $earnedPoints pts",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "• GYAAN AI responses, multi-student leaderboard sync, and 1-to-1 Quiz matchmaking await backend/API approval.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showNotificationsDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun RoyalBlueSidebarContent(
    currentSection: DashboardSection,
    currentLanguage: AppLanguage,
    onSelectSection: (DashboardSection) -> Unit,
    onLogout: () -> Unit,
    onBackToLanding: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(
                brush = Brush.verticalGradient(listOf(RoyalBlueDeep, RoyalBlue))
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable(onClick = onBackToLanding)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SmartStudyLogoEmblem(size = 42.dp)
            Column {
                SmartStudyWordmark(darkSurface = true, fontSizeSp = 19)
                Text(
                    text = "पढ़ो • सीखो • आगे बढ़ो",
                    style = MaterialTheme.typography.labelSmall,
                    color = WarmYellow
                )
            }
        }

        Spacer(Modifier.height(6.dp))

        SidebarGroup.entries.forEach { group ->
            Text(
                text = if (currentLanguage == AppLanguage.HINDI) group.labelHi else group.labelEn,
                style = MaterialTheme.typography.labelSmall,
                color = WarmYellow.copy(alpha = 0.9f),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 10.dp, top = 8.dp, bottom = 3.dp)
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
                        color = if (selected) WarmYellow else PureWhite.copy(alpha = 0f),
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
                                tint = if (selected) InkPrimary else PureWhite,
                                modifier = Modifier.size(19.dp)
                            )
                            Text(
                                text = labelText,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) InkPrimary else PureWhite,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            if (section.statusBadge != null) {
                                Surface(
                                    color = if (selected) RoyalBlueDeep.copy(alpha = 0.14f) else PureWhite.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = section.statusBadge,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) InkPrimary else WarmYellow
                                    )
                                }
                            }
                        }
                    }
                }
        }

        Spacer(Modifier.height(10.dp))
        HorizontalDivider(color = PureWhite.copy(alpha = 0.2f))
        Spacer(Modifier.height(6.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sidebar_logout")
                .clip(RoundedCornerShape(14.dp))
                .clickable(onClick = onLogout),
            color = PureWhite.copy(alpha = 0.12f),
            shape = RoundedCornerShape(14.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Logout,
                    contentDescription = "Logout",
                    tint = WarmYellow,
                    modifier = Modifier.size(20.dp)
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
    student: StudentProfile?,
    currentLanguage: AppLanguage,
    showMenuButton: Boolean,
    pendingTaskCount: Int,
    earnedPoints: Int,
    onMenuClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onProfileClick: () -> Unit
) {
    val displayName = student?.fullName ?: "Student (Demo Mode)"
    val initials = displayName
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercaseChar().toString() }
        .ifBlank { "S" }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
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
                    text = if (currentLanguage == AppLanguage.HINDI) "नमस्ते, $displayName" else "Welcome, $displayName",
                    style = MaterialTheme.typography.titleLarge,
                    color = RoyalBlueDeep,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "पढ़ो • सीखो • आगे बढ़ो  |  $earnedPoints pts",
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
            IconButton(
                onClick = onNotificationsClick,
                modifier = Modifier.testTag("dashboard_notifications_button")
            ) {
                Box {
                    Icon(
                        imageVector = Icons.Rounded.Notifications,
                        contentDescription = "Notifications",
                        tint = RoyalBlueDeep
                    )
                    if (pendingTaskCount > 0) {
                        Box(
                            modifier = Modifier
                                .size(9.dp)
                                .clip(CircleShape)
                                .background(WarmYellow)
                                .align(Alignment.TopEnd)
                        )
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
                    .background(SkyBlueSoft)
                    .clickable(onClick = onProfileClick)
                    .testTag("dashboard_avatar_button"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    style = MaterialTheme.typography.labelLarge,
                    color = RoyalBlueDeep,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
