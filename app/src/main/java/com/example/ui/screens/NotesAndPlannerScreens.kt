package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PendingActions
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.model.ContentPublishStatus
import com.example.data.model.CustomCmsNote
import com.example.data.model.SavedAiNote
import com.example.data.model.StudyNote
import com.example.data.model.StudyTask
import com.example.data.model.TaskGoalType
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyDiscussionCard
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyFocusTimerCard
import com.example.ui.components.SmartStudyKpiStatCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.localized
import com.example.ui.theme.CardBorderSubtle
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
    onNoteOpened: (String) -> Unit,
    onOpenGyaanNotes: () -> Unit,
    onToggleSavedAiBookmark: (String) -> Unit,
    onDeleteSavedAiNote: (String) -> Unit,
    onCopySuccess: () -> Unit
) {
    val lang = uiState.currentLanguage
    val clipboard = LocalClipboardManager.current
    var selectedNoteForReader by remember { mutableStateOf<StudyNote?>(null) }
    var selectedAiNoteForReader by remember { mutableStateOf<SavedAiNote?>(null) }
    var selectedCmsNoteForReader by remember { mutableStateOf<CustomCmsNote?>(null) }
    var subjectFilter by remember { mutableStateOf("All") }

    val categories = listOf("All", "Concept Notes", "Formulas", "Revision")
    val subjects = listOf("All") + SmartStudyCatalog.allSubjects

    val filteredCmsNotes = uiState.cmsNotes.filter { note ->
        val isPublished = note.status == ContentPublishStatus.PUBLISHED
        val matchesSubject = subjectFilter == "All" || note.subject.equals(subjectFilter, ignoreCase = true)
        val matchesSearch = uiState.notesSearchQuery.isBlank() ||
            note.titleEn.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.titleHi.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.subject.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.bodyText.contains(uiState.notesSearchQuery, ignoreCase = true)
        isPublished && matchesSubject && matchesSearch
    }

    val filteredAiNotes = uiState.savedAiNotes.filter { note ->
        val matchesSubject = subjectFilter == "All" || note.subject.equals(subjectFilter, ignoreCase = true)
        val matchesBookmark = !uiState.showBookmarkedOnly || note.isBookmarked
        val matchesSearch = uiState.notesSearchQuery.isBlank() ||
            note.title.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.subject.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.chapterTitle.contains(uiState.notesSearchQuery, ignoreCase = true) ||
            note.topic.contains(uiState.notesSearchQuery, ignoreCase = true)
        matchesSubject && matchesBookmark && matchesSearch
    }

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

    val hasActiveFilter = uiState.notesSearchQuery.isNotBlank() ||
        uiState.selectedNoteCategory != "All" ||
        subjectFilter != "All" ||
        uiState.showBookmarkedOnly

    val clearAllFilters = {
        onSearchChange("")
        onSelectCategory("All")
        subjectFilter = "All"
        if (uiState.showBookmarkedOnly) onToggleBookmarkedOnly()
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
            SmartStudyPageHeroBanner(
                title = localized(lang, "नोट्स लाइब्रेरी", "Notes Library"),
                subtitle = localized(
                    lang,
                    "कक्षा, विषय और अध्याय के अनुसार व्यवस्थित नोट्स, सर्च और स्टार बुकमार्क्स के साथ।",
                    "Class-wise, subject-wise, and chapter-wise notes with quick search & star bookmarks."
                ),
                eyebrow = localized(lang, "स्मार्ट नोट्स हब", "SMART NOTES HUB"),
                icon = Icons.Rounded.MenuBook,
                trailingContent = {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SmartStudyStatPillChip(
                            label = "${uiState.bookmarkedNoteIds.size} Saved",
                            icon = Icons.Rounded.Bookmark,
                            backgroundColor = WarmYellowSoft,
                            contentColor = InkPrimary
                        )
                        DemoDataBadge("Sample Demo Notes")
                    }
                }
            )

            // AI Notes Studio Quick Launch Banner (Phase 2)
            SmartStudyCalloutBanner(
                text = localized(
                    lang,
                    "AI नोट्स स्टूडियो (GYAAN): कक्षा, परीक्षा, अध्याय व 10 प्रारूपों के अनुसार नोट्स बनाएँ और PDF एक्सपोर्ट करें।",
                    "AI-Assisted Notes Studio (GYAAN): Compose structured notes by Class, Exam, Chapter & 10 formats, then save or export PDF."
                ),
                icon = Icons.Rounded.AutoAwesome,
                backgroundColor = PurpleSoft.copy(alpha = 0.65f),
                borderColor = PurplePrimary.copy(alpha = 0.3f),
                contentColor = PurpleDeep,
                trailingAction = {
                    Button(
                        onClick = onOpenGyaanNotes,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("notes_open_gyaan_studio")
                    ) {
                        Text("Open Studio", fontWeight = FontWeight.Bold)
                    }
                }
            )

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
                if (hasActiveFilter) {
                    OutlinedButton(onClick = clearAllFilters, shape = RoundedCornerShape(50)) {
                        Text("फ़िल्टर साफ़ करें (Clear Filters)")
                    }
                }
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

            if (filteredAiNotes.isNotEmpty()) {
                Text(
                    text = "Saved AI-Assisted Notes (${filteredAiNotes.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = PurpleDeep
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    filteredAiNotes.forEach { savedNote ->
                        Card(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .widthIn(min = 270.dp, max = 480.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { selectedAiNoteForReader = savedNote },
                            colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.35f)),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(color = RoyalBlueDeep, shape = RoundedCornerShape(50)) {
                                        Text(
                                            text = "${savedNote.learningLevel.titleEn} • ${savedNote.contentType.labelEn}",
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite
                                        )
                                    }
                                    Row {
                                        IconButton(onClick = {
                                            clipboard.setText(AnnotatedString(savedNote.toFormattedText()))
                                            onCopySuccess()
                                        }) {
                                            Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy saved note", tint = RoyalBlueDeep)
                                        }
                                        IconButton(onClick = { onToggleSavedAiBookmark(savedNote.id) }) {
                                            Icon(
                                                imageVector = if (savedNote.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                                contentDescription = "Bookmark saved AI note",
                                                tint = if (savedNote.isBookmarked) WarmYellow else InkSecondary
                                            )
                                        }
                                        IconButton(onClick = { onDeleteSavedAiNote(savedNote.id) }) {
                                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete saved AI note", tint = InkSecondary)
                                        }
                                    }
                                }
                                Text(savedNote.title, style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                                Text(
                                    "${savedNote.board.label} • ${savedNote.educationLevel.labelEn} • ${savedNote.subject} • ${savedNote.topic}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PurplePrimary
                                )
                                Text(
                                    savedNote.simpleExplanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }
            }

            if (filteredCmsNotes.isNotEmpty() && !uiState.showBookmarkedOnly) {
                Text(
                    text = "प्रकाशित CMS नोट्स (${filteredCmsNotes.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    filteredCmsNotes.forEach { cmsNote ->
                        Card(
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .widthIn(min = 270.dp, max = 480.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { selectedCmsNoteForReader = cmsNote },
                            colors = CardDefaults.cardColors(containerColor = SuccessGreenSoft.copy(alpha = 0.45f)),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(color = SuccessGreen, shape = RoundedCornerShape(50)) {
                                        Text(
                                            text = "${cmsNote.subject} • ${cmsNote.classLabel}",
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite
                                        )
                                    }
                                    IconButton(onClick = {
                                        clipboard.setText(AnnotatedString("${cmsNote.titleHi}\n${cmsNote.titleEn}\n\n${cmsNote.bodyText}"))
                                        onCopySuccess()
                                    }) {
                                        Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy CMS note", tint = RoyalBlueDeep)
                                    }
                                }
                                Text(cmsNote.titleHi.ifBlank { cmsNote.titleEn }, style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                                if (cmsNote.titleEn.isNotBlank() && cmsNote.titleHi.isNotBlank()) {
                                    Text(cmsNote.titleEn, style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                                }
                                Text(cmsNote.bodyText, style = MaterialTheme.typography.bodySmall, color = InkPrimary, maxLines = 3)
                            }
                        }
                    }
                }
            }

            if (filteredNotes.isEmpty() && filteredAiNotes.isEmpty() && (filteredCmsNotes.isEmpty() || uiState.showBookmarkedOnly)) {
                SmartStudyEmptyStateCard(
                    title = "चुने गए फ़िल्टर से कोई नोट्स नहीं मिले।",
                    message = "खोज शब्द बदलें या सभी नोट्स देखने के लिए फ़िल्टर साफ़ करें।",
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें (Clear Filters)",
                    onActionClick = clearAllFilters
                )
            } else if (filteredNotes.isNotEmpty()) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    filteredNotes.forEach { note ->
                        val isBookmarked = note.id in uiState.bookmarkedNoteIds
                        SmartStudyDiscussionCard(
                            title = "${note.titleEn} • ${note.titleHi}",
                            previewText = "${note.chapterTitle} — ${note.summary}",
                            categoryLabel = "${note.subject} • ${note.levelLabel} • ${note.category}",
                            authorLabel = "Smart Study • Demo",
                            isBookmarked = isBookmarked,
                            onToggleBookmark = { onToggleBookmark(note.id) },
                            onClick = {
                                onNoteOpened(note.id)
                                selectedNoteForReader = note
                            },
                            metaCountLabel = "${note.readingMinutes} min read",
                            unreadHighlight = note.id !in uiState.recentNotes.map { it.id },
                            bookmarkTestTag = "bookmark_${note.id}",
                            modifier = Modifier
                                .weight(1f, fill = false)
                                .widthIn(min = 270.dp, max = 480.dp)
                        )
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

    selectedAiNoteForReader?.let { savedNote ->
        AlertDialog(
            onDismissRequest = { selectedAiNoteForReader = null },
            title = {
                Column {
                    Text(savedNote.title, color = RoyalBlueDeep)
                    Text(
                        "${savedNote.board.label} • ${savedNote.educationLevel.labelEn} • ${savedNote.learningLevel.titleEn}",
                        style = MaterialTheme.typography.bodySmall,
                        color = PurplePrimary
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DemoDataBadge(if (savedNote.isDemoPreview) "Local Structured Preview" else "Saved AI Note")
                    Text(savedNote.toFormattedText(), style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    clipboard.setText(AnnotatedString(savedNote.toFormattedText()))
                    onCopySuccess()
                    selectedAiNoteForReader = null
                }) {
                    Text("Copy & Close")
                }
            },
            dismissButton = {
                TextButton(onClick = { onToggleSavedAiBookmark(savedNote.id) }) {
                    Text(if (savedNote.isBookmarked) "Remove Bookmark" else "Bookmark")
                }
            }
        )
    }

    selectedCmsNoteForReader?.let { cmsNote ->
        AlertDialog(
            onDismissRequest = { selectedCmsNoteForReader = null },
            title = {
                Column {
                    Text(cmsNote.titleHi.ifBlank { cmsNote.titleEn }, color = RoyalBlueDeep)
                    Text("${cmsNote.subject} • ${cmsNote.classLabel} • Published CMS Note", style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                }
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (cmsNote.titleEn.isNotBlank()) {
                        Text(cmsNote.titleEn, style = MaterialTheme.typography.titleSmall, color = InkPrimary)
                    }
                    Text(cmsNote.bodyText, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    clipboard.setText(AnnotatedString("${cmsNote.titleHi}\n${cmsNote.titleEn}\n\n${cmsNote.bodyText}"))
                    onCopySuccess()
                    selectedCmsNoteForReader = null
                }) {
                    Text("कॉपी करें और बंद करें")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedCmsNoteForReader = null }) {
                    Text("बंद करें")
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
            SmartStudyPageHeroBanner(
                title = localized(lang, "अध्ययन योजना (Study Planner)", "Study Planner"),
                subtitle = localized(
                    lang,
                    "शांत और व्यवस्थित गति से अपनी दैनिक और साप्ताहिक पढ़ाई की योजना बनाएँ।",
                    "Plan calmly at your own pace—you can add, edit, or adjust goals anytime."
                ),
                eyebrow = localized(lang, "लक्ष्य एवं समय सारणी", "DAILY & WEEKLY PLANNER"),
                icon = Icons.Rounded.CalendarMonth,
                trailingContent = {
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
            )

            SmartStudyFocusTimerCard(
                titleHi = localized(lang, "पोमोडोरो फोकस टाइमर (25:00)", "Pomodoro Focus Session (25:00)")
            )

            SmartStudySegmentedTabs(
                tabs = listOf("Daily Planner", "Weekly Planner"),
                selectedIndex = selectedTab,
                onSelectTab = { selectedTab = it },
                testTagPrefix = "planner_tab"
            )

            // Summary strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartStudyKpiStatCard(
                    label = "Pending",
                    valueText = "${pendingTasks.size}",
                    subtitle = "${targetType.labelEn} tasks",
                    icon = Icons.Rounded.PendingActions,
                    iconTint = RoyalBlue,
                    iconContainerColor = SkyBlueSoft,
                    modifier = Modifier.weight(1f)
                )
                SmartStudyKpiStatCard(
                    label = "Completed",
                    valueText = "${completedTasks.size}",
                    subtitle = "Done this cycle",
                    icon = Icons.Rounded.CheckCircle,
                    iconTint = SuccessGreen,
                    iconContainerColor = SuccessGreenSoft,
                    modifier = Modifier.weight(1f)
                )
            }

            if (filteredTasks.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = "No ${targetType.labelEn.lowercase()} items yet.",
                    message = "Tap \"Add Goal\" to schedule a gentle, achievable study session.",
                    icon = Icons.Rounded.CalendarMonth,
                    actionLabel = "Add Goal",
                    onActionClick = {
                        editingTask = null
                        showTaskDialog = true
                    }
                )
            } else {
                filteredTasks.forEach { task ->
                    SmartStudySurfaceCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = if (task.isCompleted) SuccessGreen.copy(alpha = 0.4f) else CardBorderSubtle,
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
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
                                        fontWeight = FontWeight.Bold,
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
    var showTitleError by remember { mutableStateOf(false) }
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
                    onValueChange = {
                        title = it
                        if (it.isNotBlank()) showTitleError = false
                    },
                    isError = showTitleError,
                    supportingText = if (showTitleError) {
                        { Text("कृपया लक्ष्य का शीर्षक लिखें (Please enter a goal title)") }
                    } else null,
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
                    if (title.isBlank()) {
                        showTitleError = true
                    } else {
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
