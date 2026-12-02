package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.model.StudyNote
import com.example.data.model.StudyTask
import com.example.data.model.TaskGoalType
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PlannedBadge
import com.example.ui.components.localized
import com.example.ui.theme.DividerSubtle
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NotesLibraryScreen(
    uiState: SmartStudyUiState,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (String) -> Unit,
    onToggleBookmarkedOnly: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onNoteOpened: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    var selectedNoteForReader by remember { mutableStateOf<StudyNote?>(null) }
    var subjectFilter by remember { mutableStateOf("All") }

    val categories = listOf("All", "Concept Notes", "Formulas", "Revision")
    val subjects = listOf("All") + SmartStudyCatalog.allSubjects

    val filteredNotes = SmartStudyCatalog.demoNotes.filter { note ->
        val matchesCategory = uiState.selectedNoteCategory == "All" || note.category == uiState.selectedNoteCategory
        val matchesSubject = subjectFilter == "All" || note.subject.equals(subjectFilter, ignoreCase = true)
        val matchesBookmark = !uiState.showBookmarkedOnly || note.id in uiState.bookmarkedNoteIds
        val matchesSearch = uiState.notesSearchQuery.isBlank() ||
            note.titleEn.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.titleHi.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.subject.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.chapterTitle.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.summary.contains(uiState.notesSearchQuery, ignoreCase = true)
        matchesCategory && matchesSubject && matchesBookmark && matchesSearch
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1040.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = localized(lang, "नोट्स लाइब्रेरी", "Notes Library"),
                        style = MaterialTheme.typography.headlineLarge,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "Class-wise, subject-wise, and chapter-wise notes with search & bookmarks.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
                DemoDataBadge("Sample Demo Notes")
            }

            // AI Notes Generator Planned Banner (Part 8)
            Surface(
                color = PurpleSoft.copy(alpha = 0.6f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = PurpleDeep)
                        Column {
                            Text("AI Notes Generator", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                            Text(
                                "Custom AI-generated chapter summaries will launch in Phase 2. Browse verified demo notes below.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkPrimary
                            )
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                    PlannedBadge("Planned")
                }
            }

            OutlinedTextField(
                value = uiState.notesSearchQuery,
                onValueChange = onSearchChange,
                label = { Text("Search notes by title, subject, or chapter") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("notes_search_input")
            )

            // Category & Saved Filter
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                categories.forEach { cat ->
                    FilterChip(
                        selected = uiState.selectedNoteCategory == cat,
                        onClick = { onSelectCategory(cat) },
                        label = { Text(cat) }
                    )
                }
                FilterChip(
                    selected = uiState.showBookmarkedOnly,
                    onClick = onToggleBookmarkedOnly,
                    leadingIcon = {
                        Icon(
                            imageVector = if (uiState.showBookmarkedOnly) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("Saved (${uiState.bookmarkedNoteIds.size})") },
                    modifier = Modifier.testTag("notes_saved_filter")
                )
            }

            // Subject Filter
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                subjects.forEach { sub ->
                    FilterChip(
                        selected = subjectFilter == sub,
                        onClick = { subjectFilter = sub },
                        label = { Text(sub) }
                    )
                }
            }

            // Recently Viewed Notes strip
            if (uiState.recentNotes.isNotEmpty()) {
                Text(
                    text = "Recently Viewed Notes",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    uiState.recentNotes.take(4).forEach { note ->
                        Surface(
                            color = SkyBlueSoft,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .width(220.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    onNoteOpened(note.id)
                                    selectedNoteForReader = note
                                }
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(note.subject, style = MaterialTheme.typography.labelSmall, color = RoyalBlue)
                                Text(note.titleEn, style = MaterialTheme.typography.labelLarge, color = InkPrimary, maxLines = 1)
                            }
                        }
                    }
                }
            }

            if (filteredNotes.isEmpty()) {
                Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(18.dp)) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("No notes match this filter.", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                        Text("Try clearing search or toggling Saved Notes.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    }
                }
            } else {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    filteredNotes.forEach { note ->
                        val isBookmarked = note.id in uiState.bookmarkedNoteIds
                        Card(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .widthIn(min = 270.dp, max = 480.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    onNoteOpened(note.id)
                                    selectedNoteForReader = note
                                },
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            shape = RoundedCornerShape(20.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = "${note.subject} • ${note.levelLabel}",
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = RoyalBlueDeep
                                            )
                                        }
                                        Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = note.category,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = PurpleDeep
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = { onToggleBookmark(note.id) },
                                        modifier = Modifier.testTag("bookmark_${note.id}")
                                    ) {
                                        Icon(
                                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                            contentDescription = "Bookmark note",
                                            tint = if (isBookmarked) WarmYellow else InkSecondary
                                        )
                                    }
                                }
                                Text(
                                    text = note.titleEn,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = RoyalBlueDeep
                                )
                                Text(
                                    text = "${note.titleHi} • Ch: ${note.chapterTitle}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PurplePrimary
                                )
                                Text(
                                    text = note.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${note.readingMinutes} min read",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = RoyalBlue
                                    )
                                    DemoDataBadge("Demo")
                                }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    selectedNoteForReader?.let { note ->
        val isBookmarked = note.id in uiState.bookmarkedNoteIds
        AlertDialog(
            onDismissRequest = { selectedNoteForReader = null },
            title = {
                Column {
                    Text(note.titleEn, color = RoyalBlueDeep)
                    Text("${note.titleHi} (${note.subject} • ${note.levelLabel})", style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                }
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DemoDataBadge("Sample Demo Note")
                    Text(note.summary, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                    HorizontalDivider(color = DividerSubtle)
                    Text("Key Points", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                    note.keyPoints.forEachIndexed { idx, point ->
                        Text("${idx + 1}. $point", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedNoteForReader = null }) {
                    Text("Close Reader")
                }
            },
            dismissButton = {
                TextButton(onClick = { onToggleBookmark(note.id) }) {
                    Text(if (isBookmarked) "Remove Bookmark" else "Bookmark Note")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyPlannerScreen(
    uiState: SmartStudyUiState,
    onAddTask: (title: String, subject: String, chapterTitle: String, goalType: TaskGoalType, slot: String, durationMinutes: Int) -> Unit,
    onUpdateTask: (id: Long, title: String, subject: String, chapterTitle: String, goalType: TaskGoalType, slot: String, durationMinutes: Int) -> Unit,
    onToggleTask: (Long, Boolean) -> Unit,
    onDeleteTask: (Long) -> Unit
) {
    val lang = uiState.currentLanguage
    var selectedTab by remember { mutableStateOf(0) }
    var showTaskDialog by remember { mutableStateOf(false) }
    var editingTask by remember { mutableStateOf<StudyTask?>(null) }

    val targetType = if (selectedTab == 0) TaskGoalType.DAILY else TaskGoalType.WEEKLY
    val filteredTasks = uiState.studyTasks.filter { it.goalType == targetType }
    val completedTasks = filteredTasks.filter { it.isCompleted }
    val pendingTasks = filteredTasks.filter { !it.isCompleted }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 980.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = localized(lang, "अध्ययन योजना (Study Planner)", "Study Planner"),
                        style = MaterialTheme.typography.headlineLarge,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "Plan calmly at your own pace—you can add, edit, or adjust goals anytime.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
                Button(
                    onClick = {
                        editingTask = null
                        showTaskDialog = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WarmYellow,
                        contentColor = InkPrimary
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("planner_add_button")
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Add Goal", fontWeight = FontWeight.Bold)
                }
            }

            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Daily Planner") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Weekly Planner") }
                )
            }

            // Summary strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = SkyBlueSoft,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Pending", style = MaterialTheme.typography.labelMedium, color = RoyalBlueDeep)
                        Text("${pendingTasks.size} tasks", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    }
                }
                Surface(
                    color = SuccessGreenSoft,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Completed", style = MaterialTheme.typography.labelMedium, color = SuccessGreen)
                        Text("${completedTasks.size} tasks", style = MaterialTheme.typography.titleLarge, color = SuccessGreen)
                    }
                }
            }

            if (filteredTasks.isEmpty()) {
                Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(18.dp)) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "No ${targetType.labelEn.lowercase()} items yet.",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkPrimary
                        )
                        Text(
                            text = "Tap \"Add Goal\" to schedule a gentle, achievable study session.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }
            } else {
                filteredTasks.forEach { task ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = task.isCompleted,
                                onCheckedChange = { checked -> onToggleTask(task.id, checked) },
                                modifier = Modifier.testTag("task_checkbox_${task.id}")
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = task.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (task.isCompleted) InkSecondary else InkPrimary,
                                        textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                                    )
                                    if (task.isDemoSeed) {
                                        DemoDataBadge("Demo")
                                    }
                                }
                                val chapterInfo = if (task.chapterTitle.isNotBlank()) " • ${task.chapterTitle}" else ""
                                Text(
                                    text = "${task.subject}$chapterInfo • ${task.scheduledSlot} (${task.durationMinutes} min)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                            IconButton(
                                onClick = {
                                    editingTask = task
                                    showTaskDialog = true
                                },
                                modifier = Modifier.testTag("edit_task_${task.id}")
                            ) {
                                Icon(Icons.Rounded.Edit, contentDescription = "Edit task", tint = RoyalBlue)
                            }
                            IconButton(
                                onClick = { onDeleteTask(task.id) },
                                modifier = Modifier.testTag("delete_task_${task.id}")
                            ) {
                                Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete task", tint = InkSecondary)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (showTaskDialog) {
        StudyTaskEditorDialog(
            initialTask = editingTask,
            defaultGoalType = targetType,
            onDismiss = { showTaskDialog = false },
            onSave = { title, subject, chapter, goalType, slot, duration ->
                val existing = editingTask
                if (existing == null) {
                    onAddTask(title, subject, chapter, goalType, slot, duration)
                } else {
                    onUpdateTask(existing.id, title, subject, chapter, goalType, slot, duration)
                }
                showTaskDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StudyTaskEditorDialog(
    initialTask: StudyTask?,
    defaultGoalType: TaskGoalType,
    onDismiss: () -> Unit,
    onSave: (title: String, subject: String, chapterTitle: String, goalType: TaskGoalType, slot: String, durationMinutes: Int) -> Unit
) {
    var title by remember(initialTask) { mutableStateOf(initialTask?.title ?: "") }
    var subject by remember(initialTask) { mutableStateOf(initialTask?.subject ?: SmartStudyCatalog.allSubjects.first()) }
    var chapterTitle by remember(initialTask) { mutableStateOf(initialTask?.chapterTitle ?: "") }
    var goalType by remember(initialTask) { mutableStateOf(initialTask?.goalType ?: defaultGoalType) }
    var slot by remember(initialTask) { mutableStateOf(initialTask?.scheduledSlot ?: "05:00 PM – 05:45 PM") }
    var durationText by remember(initialTask) { mutableStateOf((initialTask?.durationMinutes ?: 45).toString()) }

    var subjectMenuOpen by remember { mutableStateOf(false) }
    var chapterMenuOpen by remember { mutableStateOf(false) }
    val chapterOptions = SmartStudyCatalog.syllabusChapters
        .filter { it.subject.equals(subject, ignoreCase = true) }
        .map { it.titleEn }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialTask == null) "Add Study Goal" else "Edit Study Goal") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Study Goal Title *") },
                    placeholder = { Text("e.g. Practice Force & Pressure notes") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                ExposedDropdownMenuBox(
                    expanded = subjectMenuOpen,
                    onExpandedChange = { subjectMenuOpen = !subjectMenuOpen }
                ) {
                    OutlinedTextField(
                        value = subject,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Subject") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = subjectMenuOpen) },
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = subjectMenuOpen,
                        onDismissRequest = { subjectMenuOpen = false }
                    ) {
                        SmartStudyCatalog.allSubjects.forEach { s ->
                            DropdownMenuItem(
                                text = { Text(s) },
                                onClick = {
                                    subject = s
                                    subjectMenuOpen = false
                                }
                            )
                        }
                    }
                }

                ExposedDropdownMenuBox(
                    expanded = chapterMenuOpen,
                    onExpandedChange = { chapterMenuOpen = !chapterMenuOpen }
                ) {
                    OutlinedTextField(
                        value = chapterTitle,
                        onValueChange = { chapterTitle = it },
                        label = { Text("Chapter (Optional)") },
                        placeholder = { Text("Select or type chapter") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = chapterMenuOpen) },
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryEditable)
                            .fillMaxWidth()
                    )
                    if (chapterOptions.isNotEmpty()) {
                        ExposedDropdownMenu(
                            expanded = chapterMenuOpen,
                            onDismissRequest = { chapterMenuOpen = false }
                        ) {
                            chapterOptions.forEach { ch ->
                                DropdownMenuItem(
                                    text = { Text(ch) },
                                    onClick = {
                                        chapterTitle = ch
                                        chapterMenuOpen = false
                                    }
                                )
                            }
                        }
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TaskGoalType.entries.forEach { type ->
                        FilterChip(
                            selected = goalType == type,
                            onClick = { goalType = type },
                            label = { Text(type.labelEn) }
                        )
                    }
                }

                OutlinedTextField(
                    value = slot,
                    onValueChange = { slot = it },
                    label = { Text("Time Slot / Day") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = durationText,
                    onValueChange = { if (it.all { ch -> ch.isDigit() }) durationText = it },
                    label = { Text("Duration (minutes)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onSave(
                            title,
                            subject,
                            chapterTitle,
                            goalType,
                            slot,
                            durationText.toIntOrNull() ?: 45
                        )
                    }
                }
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
