package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.DeviceType
import com.example.data.model.EducationLevel
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.LanguageSelectorDropdown
import com.example.ui.components.PlannedBadge
import com.example.ui.components.localized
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
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun StudentProfileScreen(
    uiState: SmartStudyUiState,
    onUpdateProfile: (
        fullName: String,
        level: EducationLevel,
        state: String,
        district: String,
        language: AppLanguage,
        subjects: Set<String>,
        exams: Set<String>,
        device: DeviceType
    ) -> Unit
) {
    val student = uiState.activeStudent
    var isEditing by remember { mutableStateOf(false) }

    var editName by remember(student) { mutableStateOf(student?.fullName ?: "") }
    var editLevel by remember(student) { mutableStateOf(student?.educationLevel ?: uiState.selectedLevel) }
    var editState by remember(student) { mutableStateOf(student?.state ?: SmartStudyCatalog.indianStates.first()) }
    var editDistrict by remember(student) { mutableStateOf(student?.district ?: "") }
    var editLanguage by remember(student) { mutableStateOf(student?.preferredLanguage ?: uiState.currentLanguage) }
    var editSubjects by remember(student) { mutableStateOf(student?.subjects ?: setOf("Science", "Mathematics")) }
    var editExams by remember(student) { mutableStateOf(student?.examInterests ?: setOf("School & Board Exams")) }
    var editDevice by remember(student) { mutableStateOf(student?.availableDevice ?: DeviceType.SMARTPHONE) }

    var levelMenuOpen by remember { mutableStateOf(false) }
    var stateMenuOpen by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 880.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = localized(uiState.currentLanguage, "मेरी प्रोफ़ाइल (My Profile)", "Student Profile"),
                    style = MaterialTheme.typography.headlineLarge,
                    color = RoyalBlueDeep
                )
                Button(
                    onClick = { isEditing = !isEditing },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isEditing) PurplePrimary else WarmYellow,
                        contentColor = if (isEditing) PureWhite else InkPrimary
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("profile_edit_toggle")
                ) {
                    Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isEditing) "Cancel Edit" else "Edit Profile", fontWeight = FontWeight.Bold)
                }
            }

            Surface(
                color = SkyBlueSoft,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Lock, contentDescription = null, tint = RoyalBlueDeep)
                    Text(
                        text = "Privacy Notice: Your profile stays private on this device in Phase 1. Contact details are never shown publicly.",
                        style = MaterialTheme.typography.bodySmall,
                        color = RoyalBlueDeep
                    )
                }
            }

            if (!isEditing) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(58.dp)
                                    .clip(CircleShape)
                                    .background(RoyalBlueDeep),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = (student?.fullName?.firstOrNull() ?: 'S').uppercase(),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = WarmYellow
                                )
                            }
                            Column {
                                Text(
                                    text = student?.fullName ?: "Student (Demo Mode)",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = RoyalBlueDeep
                                )
                                Text(
                                    text = if (student?.isDemoMode == true) "Demo Workspace (No personal info entered)" else "Local Phase 1 Student Profile",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                        }

                        HorizontalDivider(color = DividerSubtle)

                        ProfileRow("Education Level & Class", "${student?.educationLevel?.labelEn ?: uiState.selectedLevel.labelEn}")
                        ProfileRow("Preferred Language", student?.preferredLanguage?.label ?: uiState.currentLanguage.label)
                        ProfileRow("State & District", "${student?.state ?: "Not provided"}, ${student?.district ?: "Not provided"}")
                        ProfileRow("Available Device", student?.availableDevice?.label ?: "Smartphone")
                        ProfileRow("Guardian Consent", if (student?.guardianConsentConfirmed == true) "Confirmed / Age-appropriate" else "Standard")

                        Text("Selected Subjects", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            (student?.subjects ?: emptySet()).forEach { s ->
                                Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                    Text(s, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), style = MaterialTheme.typography.labelMedium, color = RoyalBlueDeep)
                                }
                            }
                        }

                        Text("Examination Interests", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            (student?.examInterests ?: emptySet()).forEach { e ->
                                Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                    Text(e, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), style = MaterialTheme.typography.labelMedium, color = PurpleDeep)
                                }
                            }
                        }
                    }
                }
            } else {
                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Edit Student Information", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        if (student?.isDemoMode != true) {
                            OutlinedTextField(
                                value = editName,
                                onValueChange = { editName = it },
                                label = { Text("Student Name") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        ExposedDropdownMenuBox(
                            expanded = levelMenuOpen,
                            onExpandedChange = { levelMenuOpen = !levelMenuOpen }
                        ) {
                            OutlinedTextField(
                                value = "${editLevel.labelEn} (${editLevel.labelHi})",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Education Level & Class") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = levelMenuOpen) },
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = levelMenuOpen,
                                onDismissRequest = { levelMenuOpen = false }
                            ) {
                                EducationLevel.entries.forEach { lvl ->
                                    DropdownMenuItem(
                                        text = { Text("${lvl.labelEn} (${lvl.labelHi})") },
                                        onClick = {
                                            editLevel = lvl
                                            levelMenuOpen = false
                                        }
                                    )
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            ExposedDropdownMenuBox(
                                expanded = stateMenuOpen,
                                onExpandedChange = { stateMenuOpen = !stateMenuOpen },
                                modifier = Modifier.weight(1f)
                            ) {
                                OutlinedTextField(
                                    value = editState,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("State") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = stateMenuOpen) },
                                    modifier = Modifier
                                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = stateMenuOpen,
                                    onDismissRequest = { stateMenuOpen = false }
                                ) {
                                    SmartStudyCatalog.indianStates.forEach { st ->
                                        DropdownMenuItem(
                                            text = { Text(st) },
                                            onClick = {
                                                editState = st
                                                stateMenuOpen = false
                                            }
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = editDistrict,
                                onValueChange = { editDistrict = it },
                                label = { Text("District") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Text("Preferred Language", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AppLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = editLanguage == lang,
                                    onClick = { editLanguage = lang },
                                    label = { Text(lang.label) }
                                )
                            }
                        }

                        Text("Subjects", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            SmartStudyCatalog.allSubjects.forEach { subject ->
                                val selected = subject in editSubjects
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        editSubjects = if (selected && editSubjects.size > 1) editSubjects - subject else editSubjects + subject
                                    },
                                    label = { Text(subject) }
                                )
                            }
                        }

                        Text("Examination Interests", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            SmartStudyCatalog.examOptions.forEach { exam ->
                                val selected = exam.nameEn in editExams
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        editExams = if (selected) editExams - exam.nameEn else editExams + exam.nameEn
                                    },
                                    label = { Text(exam.nameEn) }
                                )
                            }
                        }

                        Text("Available Device", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            DeviceType.entries.forEach { device ->
                                FilterChip(
                                    selected = editDevice == device,
                                    onClick = { editDevice = device },
                                    label = { Text(device.label) }
                                )
                            }
                        }

                        Button(
                            onClick = {
                                onUpdateProfile(
                                    editName.ifBlank { student?.fullName ?: "Student" },
                                    editLevel,
                                    editState,
                                    editDistrict.ifBlank { "Not specified" },
                                    editLanguage,
                                    editSubjects,
                                    editExams.ifEmpty { setOf("School & Board Exams") },
                                    editDevice
                                )
                                isEditing = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("profile_save_button")
                        ) {
                            Text("Save Profile Changes", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ProfileRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
        Text(value, style = MaterialTheme.typography.titleMedium, color = InkPrimary)
    }
}

@Composable
fun ProgressOverviewScreen(
    uiState: SmartStudyUiState,
    onOpenChapter: (String) -> Unit
) {
    val chapters = SmartStudyCatalog.syllabusChapters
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
            Text(
                text = localized(uiState.currentLanguage, "मेरी प्रगति (My Progress)", "Progress Overview"),
                style = MaterialTheme.typography.headlineLarge,
                color = RoyalBlueDeep
            )
            Text(
                text = "Tracks your own completed chapters, study tasks, and reading history—at your own pace.",
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary
            )

            // Overall Progress Card
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Syllabus Chapter Completion", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        Text("${completedChapters.size} / ${chapters.size} chapters", style = MaterialTheme.typography.titleMedium, color = RoyalBlue)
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
                        Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.weight(1f)) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("Your Study Tasks", style = MaterialTheme.typography.labelMedium, color = SuccessGreen)
                                Text("${studentTasks.count { it.isCompleted }} / ${studentTasks.size} completed", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                            }
                        }
                        Surface(color = WarmYellowSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.weight(1f)) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("Demo Seed Tasks", style = MaterialTheme.typography.labelMedium, color = InkPrimary)
                                Text("${demoSeedTasks.count { it.isCompleted }} / ${demoSeedTasks.size} sample", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                            }
                        }
                    }
                }
            }

            // Completed vs Pending Chapters
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Completed Chapters (${completedChapters.size})", style = MaterialTheme.typography.titleLarge, color = SuccessGreen)
                    if (completedChapters.isEmpty()) {
                        Text("Mark any chapter complete inside Syllabus to see it listed here.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    } else {
                        completedChapters.forEach { ch ->
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                Text("${ch.subject}: ${ch.titleEn}", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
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
            }

            // Learning History (Recently Opened Chapters & Notes + Completed Tasks)
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
            Card(
                colors = CardDefaults.cardColors(containerColor = PurpleDeep),
                shape = RoundedCornerShape(24.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        PlannedBadge("Planned • Phases 2–6")
                        Text(
                            text = highlightTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            color = PureWhite
                        )
                        Text(
                            text = "These capabilities belong to future Smart Study phases and are intentionally displayed as Planned / Coming Soon until real AI, testing, and verified scholarship APIs are connected.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = PureWhite.copy(alpha = 0.9f)
                        )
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

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartStudyCatalog.plannedFutureFeatures.forEach { feature ->
                    Card(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .widthIn(min = 270.dp, max = 480.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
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
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun SettingsScreen(
    uiState: SmartStudyUiState,
    onLanguageSelected: (AppLanguage) -> Unit,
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
            Text(
                text = localized(uiState.currentLanguage, "सेटिंग्स (Settings)", "Settings"),
                style = MaterialTheme.typography.headlineLarge,
                color = RoyalBlueDeep
            )

            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
                        Column {
                            Text("Student Safety & Privacy", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                            Text(
                                "Public student messaging is disabled in Phase 1. Data is stored locally on-device only until cloud sync is configured.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                    }
                }
            }

            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
            }

            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Local Storage Management", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                    Text(
                        "Reset local bookmarks, chapter progress, and study planner tasks stored on this device.",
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
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (confirmClear) {
        AlertDialog(
            onDismissRequest = { confirmClear = false },
            title = { Text("Clear Local Study Data?") },
            text = { Text("This will remove your local bookmarks, completed chapters, and study planner tasks on this device.") },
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
