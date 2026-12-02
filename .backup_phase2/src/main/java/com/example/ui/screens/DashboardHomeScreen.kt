package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Leaderboard
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Topic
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PlannedBadge
import com.example.ui.components.localized
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleCardBg
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueCardBg
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowCardBg
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardHomeScreen(
    uiState: SmartStudyUiState,
    onNavigateSection: (DashboardSection) -> Unit,
    onOpenChapter: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    val allChapters = uiState.allAvailableChapters
    val totalChapters = allChapters.size
    val completedCount = uiState.completedChapterIds.size
    val progressPercent = if (totalChapters > 0) (completedCount * 100) / totalChapters else 0

    val totalTasks = uiState.studyTasks.size
    val completedTasks = uiState.studyTasks.count { it.isCompleted }
    val pendingTasks = uiState.studyTasks.filter { !it.isCompleted }
    val activeChapter = uiState.activeChapter
    val currentAchievement = SmartStudyCatalog.levelForPoints(uiState.totalEarnedPoints)

    val selectedExamName = SmartStudyCatalog.examOptions
        .firstOrNull { it.id == uiState.selectedExamId }?.nameEn ?: "School & Board Exams"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1080.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            if (uiState.activeStudent?.isDemoMode == true) {
                Surface(
                    color = WarmYellowSoft,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, WarmYellow),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Demo Workspace Active: Sample content is clearly labeled Demo. Register locally to save your own student profile.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(8.dp))
                        DemoDataBadge("Demo Mode")
                    }
                }
            }

            // Active Learning Track + Achievement Summary Card
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                border = BorderStroke(1.dp, DividerSubtle)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = localized(lang, "आपकी चयनित शिक्षा प्रोफ़ाइल", "Your Active Learning Track"),
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlueDeep
                            )
                            Text(
                                text = "Board: ${uiState.selectedBoard.label} • ${uiState.selectedLearningLevel.titleEn}",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                        TextButton(onClick = { onNavigateSection(DashboardSection.CLASSES_EXAMS) }) {
                            Text("Change Track")
                        }
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TrackPill(
                            label = "Board: ${uiState.selectedBoard.label}",
                            bg = SkyBlueSoft,
                            fg = RoyalBlueDeep
                        )
                        TrackPill(
                            label = "Class: ${uiState.selectedLevel.labelEn}",
                            bg = SkyBlueSoft,
                            fg = RoyalBlueDeep
                        )
                        TrackPill(
                            label = "Subject: ${uiState.selectedSubject}",
                            bg = PurpleSoft,
                            fg = PurpleDeep
                        )
                        TrackPill(
                            label = "Exam: $selectedExamName",
                            bg = WarmYellowSoft,
                            fg = InkPrimary
                        )
                        TrackPill(
                            label = "${currentAchievement.titleEn} • ${uiState.totalEarnedPoints} pts",
                            bg = WarmYellow,
                            fg = InkPrimary
                        )
                    }
                }
            }

            // 4 Elevated Phase 2 Stat Cards
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DashboardStatCard(
                    title = localized(lang, "नोट्स लाइब्रेरी", "Notes Library"),
                    valueText = "${SmartStudyCatalog.demoNotes.size} Demo",
                    subtitle = "${uiState.bookmarkedNoteIds.size} bookmarked",
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    containerColor = SkyBlueCardBg,
                    iconBg = RoyalBlue,
                    iconTint = PureWhite,
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 155.dp, max = 255.dp),
                    onClick = { onNavigateSection(DashboardSection.NOTES) }
                )
                DashboardStatCard(
                    title = localized(lang, "पूर्ण अध्याय", "Chapters & L1–4"),
                    valueText = "$completedCount / $totalChapters",
                    subtitle = "${uiState.uploadedChapters.size} uploaded locally",
                    icon = Icons.Rounded.CheckCircle,
                    containerColor = PurpleCardBg,
                    iconBg = PurplePrimary,
                    iconTint = PureWhite,
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 155.dp, max = 255.dp),
                    onClick = { onNavigateSection(DashboardSection.CURRICULUM_LEVELS) }
                )
                DashboardStatCard(
                    title = localized(lang, "अध्ययन कार्य", "Study Tasks"),
                    valueText = "$completedTasks / $totalTasks",
                    subtitle = "${pendingTasks.size} pending",
                    icon = Icons.Rounded.CalendarMonth,
                    containerColor = WarmYellowCardBg,
                    iconBg = InkPrimary,
                    iconTint = WarmYellow,
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 155.dp, max = 255.dp),
                    onClick = { onNavigateSection(DashboardSection.PLANNER) }
                )
                DashboardStatCard(
                    title = localized(lang, "अंक एवं स्तर", "Points & Level"),
                    valueText = "${uiState.totalEarnedPoints} pts",
                    subtitle = currentAchievement.titleEn,
                    icon = Icons.Rounded.Leaderboard,
                    containerColor = SkyBlueSoft,
                    iconBg = RoyalBlueDeep,
                    iconTint = WarmYellow,
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 155.dp, max = 255.dp),
                    onClick = { onNavigateSection(DashboardSection.POINTS_LEADERBOARD) }
                )
            }

            // Today's Study + GYAAN (ज्ञान) AI Teacher Hero Pair
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1.1f, fill = false)
                        .widthIn(min = 290.dp, max = 560.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    border = BorderStroke(1.dp, DividerSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = Color(0xFFF97316)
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
                                        text = "GYAAN (ज्ञान) • Needs AI API",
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
                Card(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 280.dp, max = 525.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    border = BorderStroke(1.dp, DividerSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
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
                                    shape = RoundedCornerShape(12.dp),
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
                }

                Card(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .widthIn(min = 280.dp, max = 525.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    border = BorderStroke(1.dp, DividerSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = localized(lang, "हाल में खोले गए अध्याय", "Recently Opened Chapters"),
                                style = MaterialTheme.typography.titleLarge,
                                color = RoyalBlueDeep
                            )
                            TextButton(onClick = { onNavigateSection(DashboardSection.SYLLABUS) }) {
                                Text("All Chapters")
                            }
                        }
                        if (uiState.recentChapters.isEmpty()) {
                            Text(
                                text = "No chapters opened yet in this session. Open any chapter in Curriculum or Syllabus to track it here.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkSecondary
                            )
                        } else {
                            uiState.recentChapters.take(3).forEach { ch ->
                                Surface(
                                    color = SkyBlueSoft.copy(alpha = 0.55f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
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
                }
            }

            // Phase 2 Modules & Quick Access Grid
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
                    title = "NCERT / SCERT / CBSE",
                    subtitle = "Level 1–4 + Upload",
                    icon = Icons.Rounded.Layers,
                    onClick = { onNavigateSection(DashboardSection.CURRICULUM_LEVELS) }
                )
                QuickAccessTile(
                    title = "Gyaan Notes Generator",
                    subtitle = "10 formats + PDF export",
                    icon = Icons.Rounded.Description,
                    badgeText = "Needs AI API",
                    onClick = { onNavigateSection(DashboardSection.GYAAN_NOTES) }
                )
                QuickAccessTile(
                    title = "Chapter Tests",
                    subtitle = "4-option MCQs & review",
                    icon = Icons.Rounded.Quiz,
                    onClick = { onNavigateSection(DashboardSection.CHAPTER_TESTS) }
                )
                QuickAccessTile(
                    title = "1-to-1 Quiz Challenge",
                    subtitle = "Rules & fair play arena",
                    icon = Icons.Rounded.SportsEsports,
                    badgeText = "Coming Soon",
                    onClick = { onNavigateSection(DashboardSection.QUIZ_CHALLENGE) }
                )
                QuickAccessTile(
                    title = "Premium Course Rewards",
                    subtitle = "1h / 2h / 5h / 6h passes",
                    icon = Icons.Rounded.CardGiftcard,
                    badgeText = "Backend Req",
                    onClick = { onNavigateSection(DashboardSection.PREMIUM_REWARDS) }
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
                    title = "Complete Syllabus",
                    subtitle = "Expandable chapters",
                    icon = Icons.Rounded.Topic,
                    onClick = { onNavigateSection(DashboardSection.SYLLABUS) }
                )
                QuickAccessTile(
                    title = "Scholarships & Roadmap",
                    subtitle = "Upcoming Phase 3+ alerts",
                    icon = Icons.Rounded.EmojiEvents,
                    badgeText = "Planned",
                    onClick = { onNavigateSection(DashboardSection.SCHOLARSHIPS) }
                )
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun TrackPill(label: String, bg: Color, fg: Color) {
    Surface(color = bg, shape = RoundedCornerShape(50)) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelMedium,
            color = fg,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun DashboardStatCard(
    title: String,
    valueText: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    iconBg: Color,
    iconTint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        color = containerColor,
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = InkPrimary
            )
            Text(
                text = valueText,
                style = MaterialTheme.typography.headlineMedium,
                color = RoyalBlueDeep,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary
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
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        shape = RoundedCornerShape(18.dp),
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
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(SkyBlueSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = title, tint = RoyalBlue, modifier = Modifier.size(20.dp))
                }
                if (badgeText != null) {
                    PlannedBadge(badgeText)
                }
            }
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = InkPrimary)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = InkSecondary)
        }
    }
}
