package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.dp
import com.example.data.model.EducationGroup
import com.example.data.model.EducationLevel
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
fun ClassesAndExamsScreen(
    uiState: SmartStudyUiState,
    onSelectLevel: (EducationLevel) -> Unit,
    onSelectExam: (String) -> Unit,
    onSelectSubject: (String) -> Unit,
    onOpenChapter: (String) -> Unit,
    onGoToSyllabus: () -> Unit,
    onGoToNotes: () -> Unit
) {
    val lang = uiState.currentLanguage
    var selectedGroup by remember(uiState.selectedLevel) { mutableStateOf(uiState.selectedLevel.group) }

    val availableExams = SmartStudyCatalog.examOptions.filter {
        selectedGroup in it.applicableGroups
    }
    val availableSubjects = SmartStudyCatalog.subjectsForLevel(uiState.selectedLevel)
    val matchingChapters = SmartStudyCatalog.syllabusChapters.filter {
        it.subject.equals(uiState.selectedSubject, ignoreCase = true)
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
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                text = localized(lang, "कक्षा एवं परीक्षा चयन", "Classes & Examinations"),
                style = MaterialTheme.typography.headlineLarge,
                color = RoyalBlueDeep
            )
            Text(
                text = "Education Level → Class / Course → Examination → Subject → Chapter (Expandable Phase 1 structure)",
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary
            )

            // Step 1: Education Level Group
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "1. Select Education Level",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        EducationGroup.entries.forEach { group ->
                            FilterChip(
                                selected = selectedGroup == group,
                                onClick = {
                                    selectedGroup = group
                                    val first = EducationLevel.entries.first { it.group == group }
                                    onSelectLevel(first)
                                },
                                label = { Text(group.labelEn) }
                            )
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)
                    Text(
                        text = "2. Select Class / Course",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        EducationLevel.entries
                            .filter { it.group == selectedGroup }
                            .forEach { level ->
                                FilterChip(
                                    selected = uiState.selectedLevel == level,
                                    onClick = { onSelectLevel(level) },
                                    label = { Text("${level.labelEn} (${level.labelHi})") }
                                )
                            }
                    }
                }
            }

            // Step 3: Examination Selection
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "3. Select Examination Track",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        (availableExams.ifEmpty { SmartStudyCatalog.examOptions }).forEach { exam ->
                            val selected = uiState.selectedExamId == exam.id
                            Surface(
                                modifier = Modifier
                                    .widthIn(min = 240.dp, max = 320.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onSelectExam(exam.id) },
                                color = if (selected) RoyalBlue else SkyBlueSoft.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Surface(
                                        color = if (selected) WarmYellow else PureWhite,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = exam.categoryTag,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = InkPrimary
                                        )
                                    }
                                    Text(
                                        text = exam.nameEn,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (selected) PureWhite else RoyalBlueDeep
                                    )
                                    Text(
                                        text = exam.tagline,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (selected) PureWhite.copy(alpha = 0.85f) else InkSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Step 4: Subject & Step 5: Chapter Shortcuts
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "4. Select Subject (${uiState.selectedLevel.labelEn})",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        availableSubjects.forEach { subject ->
                            FilterChip(
                                selected = uiState.selectedSubject == subject,
                                onClick = { onSelectSubject(subject) },
                                label = { Text(subject) }
                            )
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)
                    Text(
                        text = "5. Available Sample Chapters (${uiState.selectedSubject})",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    if (matchingChapters.isEmpty()) {
                        Text(
                            text = "Sample chapters for ${uiState.selectedSubject} will expand as verified syllabus packs are added.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                    } else {
                        matchingChapters.forEach { ch ->
                            Surface(
                                color = SkyBlueSoft.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onOpenChapter(ch.id) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Chapter ${ch.chapterNumber}: ${ch.titleEn} (${ch.titleHi})",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = RoyalBlueDeep
                                        )
                                        Text(
                                            text = "${ch.topics.size} topics • Demo Sample",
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

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            onClick = onGoToSyllabus,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalBlue,
                                contentColor = PureWhite
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("classes_open_syllabus")
                        ) {
                            Text("Browse Full Syllabus")
                        }
                        OutlinedButton(
                            onClick = onGoToNotes,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("classes_open_notes")
                        ) {
                            Text("Open Subject Notes")
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SyllabusScreen(
    uiState: SmartStudyUiState,
    onSelectSubject: (String) -> Unit,
    onToggleChapterComplete: (String) -> Unit,
    onOpenChapterDetail: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    var searchQuery by remember { mutableStateOf("") }
    var subjectFilter by remember(uiState.selectedSubject) { mutableStateOf("All") }
    var expandedChapterIds by remember { mutableStateOf(setOf("ch_sci_force")) }

    val subjects = listOf("All") + SmartStudyCatalog.allSubjects
    val filteredChapters = SmartStudyCatalog.syllabusChapters.filter { chapter ->
        val matchesSubject = subjectFilter == "All" || chapter.subject.equals(subjectFilter, ignoreCase = true)
        val matchesQuery = searchQuery.isBlank() ||
            chapter.titleEn.contains(searchQuery, ignoreCase = true) ||
            chapter.titleHi.contains(searchQuery, ignoreCase = true) ||
            chapter.subject.contains(searchQuery, ignoreCase = true) ||
            chapter.topics.any { it.titleEn.contains(searchQuery, ignoreCase = true) }
        matchesSubject && matchesQuery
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
                        text = localized(lang, "संपूर्ण सिलेबस एवं अध्याय", "Complete Syllabus & Chapters"),
                        style = MaterialTheme.typography.headlineLarge,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "Education Level → Class → Exam → Subject → Chapter → Topic → Learning Material",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
                DemoDataBadge("Sample / Demo Syllabus")
            }

            Surface(
                color = WarmYellowSoft,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Notice: Chapters below are clearly labeled Sample/Demo content for Phase 1 structure verification until official board syllabuses are connected.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkPrimary,
                    modifier = Modifier.padding(12.dp)
                )
            }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search chapters or topics") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("syllabus_search_input")
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                subjects.forEach { subject ->
                    FilterChip(
                        selected = subjectFilter == subject,
                        onClick = {
                            subjectFilter = subject
                            if (subject != "All") onSelectSubject(subject)
                        },
                        label = { Text(subject) }
                    )
                }
            }

            filteredChapters.forEach { chapter ->
                val isExpanded = chapter.id in expandedChapterIds
                val isCompleted = chapter.id in uiState.completedChapterIds

                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    expandedChapterIds = if (isExpanded) {
                                        expandedChapterIds - chapter.id
                                    } else {
                                        expandedChapterIds + chapter.id
                                    }
                                },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Checkbox(
                                    checked = isCompleted,
                                    onCheckedChange = { onToggleChapterComplete(chapter.id) }
                                )
                                Column {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Surface(
                                            color = SkyBlueSoft,
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Text(
                                                text = chapter.subject,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = RoyalBlueDeep
                                            )
                                        }
                                        if (isCompleted) {
                                            Surface(
                                                color = SuccessGreenSoft,
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Text(
                                                    text = "Completed",
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = SuccessGreen
                                                )
                                            }
                                        }
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "Ch ${chapter.chapterNumber}: ${chapter.titleEn}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = RoyalBlueDeep
                                    )
                                    Text(
                                        text = chapter.titleHi,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PurplePrimary
                                    )
                                }
                            }
                            IconButton(
                                onClick = {
                                    expandedChapterIds = if (isExpanded) {
                                        expandedChapterIds - chapter.id
                                    } else {
                                        expandedChapterIds + chapter.id
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = "Expand chapter topics"
                                )
                            }
                        }

                        AnimatedVisibility(visible = isExpanded) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                HorizontalDivider(color = DividerSubtle)
                                Text(
                                    text = chapter.introductionEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                                chapter.topics.forEach { topic ->
                                    Surface(
                                        color = SkyBlueSoft.copy(alpha = 0.4f),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(10.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = topic.titleEn,
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = InkPrimary
                                                )
                                                Text(
                                                    text = "${topic.titleHi} • ${topic.summaryEn}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = InkSecondary
                                                )
                                            }
                                            Text(
                                                text = "${topic.estimatedMinutes} min",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = RoyalBlue
                                            )
                                        }
                                    }
                                }
                                Button(
                                    onClick = { onOpenChapterDetail(chapter.id) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = RoyalBlue,
                                        contentColor = PureWhite
                                    ),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.testTag("open_chapter_${chapter.id}")
                                ) {
                                    Text("Open Chapter Structure & Material")
                                    Spacer(Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun ChapterDetailScreen(
    uiState: SmartStudyUiState,
    onBackToSyllabus: () -> Unit,
    onToggleComplete: (String) -> Unit,
    onGoToNotes: () -> Unit
) {
    val chapter = uiState.activeChapter
    val isCompleted = chapter.id in uiState.completedChapterIds

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 960.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onBackToSyllabus,
                    shape = RoundedCornerShape(50)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Back to Syllabus")
                }
                DemoDataBadge("Sample Chapter Structure")
            }

            // Chapter Header Card
            Card(
                colors = CardDefaults.cardColors(containerColor = RoyalBlueDeep),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "${chapter.subject} • Chapter ${chapter.chapterNumber}",
                        style = MaterialTheme.typography.labelLarge,
                        color = WarmYellow
                    )
                    Text(
                        text = chapter.titleEn,
                        style = MaterialTheme.typography.headlineLarge,
                        color = PureWhite
                    )
                    Text(
                        text = chapter.titleHi,
                        style = MaterialTheme.typography.titleMedium,
                        color = SkyBlueSoft
                    )
                    Button(
                        onClick = { onToggleComplete(chapter.id) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCompleted) SuccessGreen else WarmYellow,
                            contentColor = if (isCompleted) PureWhite else InkPrimary
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("chapter_toggle_complete")
                    ) {
                        Icon(
                            imageVector = if (isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = if (isCompleted) "Chapter Completed (Local)" else "Mark Chapter Complete",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Chapter Introduction
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Chapter Introduction", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    Text(chapter.introductionEn, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                    Text(chapter.introductionHi, style = MaterialTheme.typography.bodyMedium, color = PurplePrimary)
                }
            }

            // Learning Objectives
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Learning Objectives", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    chapter.learningObjectives.forEach { obj ->
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Rounded.TaskAlt, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                            Text(obj, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                        }
                    }
                }
            }

            // Important Topics
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Important Topics", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    chapter.topics.forEach { topic ->
                        Surface(color = SkyBlueSoft.copy(alpha = 0.5f), shape = RoundedCornerShape(14.dp)) {
                            Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                                Text("${topic.titleEn} (${topic.titleHi})", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                                Text("${topic.summaryEn} • Est. ${topic.estimatedMinutes} min", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                    }
                }
            }

            // Study Material + Notes Section
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Study Material (Demo Sample)", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    chapter.studyMaterialSections.forEach { line ->
                        Text(line, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                    }
                    HorizontalDivider(color = DividerSubtle)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Notes Section", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                            Text("Read organized chapter notes and bookmark for quick revision.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                        }
                        Button(
                            onClick = onGoToNotes,
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Open Notes")
                        }
                    }
                }
            }

            // Practice & Test Section Placeholders (Part 7 & Part 12)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Rounded.School, contentDescription = null, tint = PurpleDeep)
                            PlannedBadge("Coming Soon")
                        }
                        Text("Practice Section", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                        Text("Interactive concept exercises planned for Phase 2.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    }
                }
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, tint = PurpleDeep)
                            PlannedBadge("Coming Soon")
                        }
                        Text("Test & MCQ Section", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                        Text("Chapter MCQs & instant scoring planned for Phase 2.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
