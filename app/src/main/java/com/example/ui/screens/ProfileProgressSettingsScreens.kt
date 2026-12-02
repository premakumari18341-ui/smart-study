package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.TaskAlt
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.LanguageSelectorDropdown
import com.example.ui.components.PlannedBadge
import com.example.ui.components.SmartStudyCalendarStreakCard
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyKpiStatCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.localized
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProgressOverviewScreen(
    uiState: SmartStudyUiState,
    onOpenChapter: (String) -> Unit
) {
    val chapters = uiState.allAvailableChapters
    val completedChapters = chapters.filter { it.id in uiState.completedChapterIds }
    val pendingChapters = chapters.filter { it.id !in uiState.completedChapterIds }
    val completionRatio = if (chapters.isNotEmpty()) completedChapters.size.toFloat() / chapters.size else 0f

    val studentTasks = uiState.studyTasks.filter { !it.isDemoSeed }
    val demoSeedTasks = uiState.studyTasks.filter { it.isDemoSeed }
    val completedTasksCount = uiState.studyTasks.count { it.isCompleted }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 980.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "PROGRESS TRACKER",
                title = localized(uiState.currentLanguage, "मेरी प्रगति (My Progress)", "Progress Overview"),
                subtitle = "Tracks your own completed chapters, study tasks, and reading history—at your own pace.",
                icon = Icons.Rounded.CheckCircle
            )

            // KPI Strip
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartStudyKpiStatCard(
                    label = "Syllabus Done",
                    valueText = "${completedChapters.size}/${chapters.size}",
                    subtitle = "${(completionRatio * 100).toInt()}% chapters completed",
                    icon = Icons.Rounded.MenuBook,
                    iconTint = RoyalBlue,
                    iconContainerColor = SkyBlueSoft,
                    modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
                )
                SmartStudyKpiStatCard(
                    label = "Tasks Completed",
                    valueText = "$completedTasksCount",
                    subtitle = "${studentTasks.count { it.isCompleted }}/${studentTasks.size} personal goals",
                    icon = Icons.Rounded.TaskAlt,
                    iconTint = SuccessGreen,
                    iconContainerColor = SuccessGreenSoft,
                    modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
                )
                SmartStudyKpiStatCard(
                    label = "Saved Notes",
                    valueText = "${uiState.bookmarkedNoteIds.size}",
                    subtitle = "${uiState.recentNotes.size} notes opened",
                    icon = Icons.Rounded.Bookmark,
                    iconTint = WarmYellowDeep,
                    iconContainerColor = WarmYellowSoft,
                    modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
                )
            }

            // Reference Image 3 Monthly Streak Calendar Card
            SmartStudyCalendarStreakCard(
                activeDaysCount = (completedChapters.size + completedTasksCount + uiState.recentChapters.size).coerceAtLeast(1),
                completedUnits = completedChapters.size + completedTasksCount
            )

            // Overall Progress Card
            SmartStudySurfaceCard(cornerRadius = 22.dp, contentPadding = PaddingValues(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Syllabus Chapter Completion", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    Text("${completedChapters.size} / ${chapters.size} chapters", style = MaterialTheme.typography.titleMedium, color = RoyalBlue, fontWeight = FontWeight.Bold)
                }
                LinearProgressIndicator(
                    progress = { completionRatio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50)),
                    color = SuccessGreen,
                    trackColor = SkyBlueSoft
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        color = SuccessGreenSoft,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.25f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Your Study Tasks", style = MaterialTheme.typography.labelMedium, color = SuccessGreen)
                            Text("${studentTasks.count { it.isCompleted }} / ${studentTasks.size} completed", style = MaterialTheme.typography.titleMedium, color = InkPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                    Surface(
                        color = WarmYellowSoft,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, WarmYellow.copy(alpha = 0.4f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Demo Seed Tasks", style = MaterialTheme.typography.labelMedium, color = InkPrimary)
                            Text("${demoSeedTasks.count { it.isCompleted }} / ${demoSeedTasks.size} sample", style = MaterialTheme.typography.titleMedium, color = InkPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Completed vs Pending Chapters
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("Completed Chapters (${completedChapters.size})", style = MaterialTheme.typography.titleLarge, color = SuccessGreen)
                if (completedChapters.isEmpty()) {
                    Text("Mark any chapter complete inside Syllabus to see it listed here.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                } else {
                    completedChapters.forEach { ch ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onOpenChapter(ch.id) }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                Text("${ch.subject}: ${ch.titleEn}", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                            }
                            TextButton(onClick = { onOpenChapter(ch.id) }) {
                                Text("खोलें (Open)")
                            }
                        }
                    }
                }
                HorizontalDivider(color = DividerSubtle)
                Text("Pending Chapters (${pendingChapters.size})", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                pendingChapters.take(5).forEach { ch ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("${ch.subject}: ${ch.titleEn}", style = MaterialTheme.typography.bodyMedium, color = InkSecondary, modifier = Modifier.weight(1f))
                        TextButton(onClick = { onOpenChapter(ch.id) }) {
                            Text("Open")
                        }
                    }
                }
            }

            // Learning History (Recently Opened Chapters & Notes + Completed Tasks)
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("Learning History & Weekly Activity", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                Text(
                    text = "• Chapters opened locally: ${uiState.recentChapters.size}\n" +
                        "• Notes opened locally: ${uiState.recentNotes.size}\n" +
                        "• Bookmarked notes saved: ${uiState.bookmarkedNoteIds.size}\n" +
                        "• Total completed tasks (including demo): $completedTasksCount",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkPrimary
                )
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlannedFeaturesScreen(
    highlightTitle: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "ROADMAP PREVIEW",
                title = highlightTitle,
                subtitle = "These capabilities belong to future Smart Study phases and are intentionally displayed as Planned / Coming Soon until real AI, testing, and verified scholarship APIs are connected.",
                icon = Icons.Rounded.AutoAwesome,
                gradientColors = listOf(PurpleDeep, RoyalBlueDeep, RoyalBlue),
                trailingContent = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        PlannedBadge("Planned • Phases 2–6")
                        Image(
                            painter = painterResource(id = R.drawable.img_ai_teacher_preview),
                            contentDescription = stringResource(id = R.string.cd_ai_preview),
                            modifier = Modifier
                                .size(78.dp)
                                .clip(RoundedCornerShape(18.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartStudyCatalog.plannedFutureFeatures.forEach { feature ->
                    SmartStudySurfaceCard(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .widthIn(min = 270.dp, max = 480.dp),
                        cornerRadius = 20.dp,
                        contentPadding = PaddingValues(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = feature.phaseLabel,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PurpleDeep
                                )
                            }
                            PlannedBadge(feature.statusBadge)
                        }
                        Text(feature.titleEn, style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        Text(feature.titleHi, style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                        Text(feature.description, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun SettingsScreen(
    uiState: SmartStudyUiState,
    onLanguageSelected: (AppLanguage) -> Unit,
    onUnblockCreator: (String) -> Unit,
    onOpenProfilePrivacy: () -> Unit,
    onClearProgress: () -> Unit,
    onNavigateAbout: () -> Unit,
    onNavigateContact: () -> Unit,
    onLogout: () -> Unit
) {
    var confirmClear by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 860.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "APP PREFERENCES",
                title = localized(uiState.currentLanguage, "सेटिंग्स (Settings)", "Settings"),
                subtitle = "Manage language, student safety & privacy, blocked creators, and local device storage.",
                icon = Icons.Rounded.Settings
            )

            val isDemo = uiState.activeStudent?.isDemoMode == true
            SmartStudyCalloutBanner(
                text = if (isDemo) {
                    "सत्र स्थिति: डेमो मोड (Demo Mode — स्थानीय प्रीव्यू) • प्रगति व नोट्स केवल इसी डिवाइस के लोकल स्टोरेज में रहते हैं।"
                } else {
                    "सत्र स्थिति: स्थानीय छात्र खाता (${uiState.activeStudent?.displayName ?: "Student"}) • आपका खाता, प्रगति, प्रमाणपत्र और नोट्स इसी डिवाइस के सुरक्षित लोकल स्टोरेज (Room + DataStore) में सहेजे जाते हैं (क्लाउड सिंक सक्रिय नहीं है)।"
                },
                icon = Icons.Rounded.Info,
                backgroundColor = if (isDemo) WarmYellowSoft else SkyBlueSoft,
                borderColor = if (isDemo) WarmYellow.copy(alpha = 0.5f) else RoyalBlue.copy(alpha = 0.25f),
                contentColor = if (isDemo) InkPrimary else RoyalBlueDeep
            )

            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("App Language", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                        Text("Switch between हिंदी, English, or Bilingual mode.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    }
                    LanguageSelectorDropdown(
                        currentLanguage = uiState.currentLanguage,
                        onLanguageSelected = onLanguageSelected,
                        darkSurface = false
                    )
                }
                HorizontalDivider(color = DividerSubtle)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.Security, contentDescription = null, tint = RoyalBlue)
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Student Safety & Privacy", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                        Text(
                            "Public student messaging and open stranger chats are strictly disabled. Phone numbers, emails, passwords, and exact locations are never shown publicly.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }
                OutlinedButton(onClick = onOpenProfilePrivacy, shape = RoundedCornerShape(50)) {
                    Text("Manage Profile & Story Privacy")
                }
            }

            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.Block, contentDescription = null, tint = PurplePrimary)
                    Text("Safety, Privacy & Blocked Creators", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                }
                if (uiState.blockedCreators.isEmpty()) {
                    Text(
                        "No creators are currently blocked. You can report or block any creator from Stories or Reels moderation controls.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                } else {
                    uiState.blockedCreators.forEach { creator ->
                        Surface(
                            color = SkyBlueSoft.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, CardBorderSubtle)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("@$creator", style = MaterialTheme.typography.labelLarge, color = InkPrimary)
                                TextButton(onClick = { onUnblockCreator(creator) }) {
                                    Text("Unblock")
                                }
                            }
                        }
                    }
                }
            }

            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("Information & Support", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = onNavigateAbout, shape = RoundedCornerShape(50)) {
                        Icon(Icons.Rounded.Info, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("About Smart Study")
                    }
                    OutlinedButton(onClick = onNavigateContact, shape = RoundedCornerShape(50)) {
                        Icon(Icons.Rounded.HelpOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Contact / Help")
                    }
                }
            }

            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("Local Storage Management", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                Text(
                    "Reset local bookmarks, chapter progress, study planner tasks, Quiz Challenge points, and Reel unlock history stored on this device.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = { confirmClear = true },
                        shape = RoundedCornerShape(50)
                    ) {
                        Icon(Icons.Rounded.DeleteSweep, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Clear Local Progress", color = ErrorRed)
                    }
                    Button(
                        onClick = onLogout,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text("Sign Out")
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Clear Local Study Data?") },
            text = { Text("This will remove your local bookmarks, completed chapters, study planner tasks, verified Quiz Challenge points, and Reel unlock sessions on this device.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearProgress()
                        confirmClear = false
                    }
                ) {
                    Text("Clear", color = ErrorRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmClear = false }) { Text("Cancel") }
            }
        )
    }
}
