package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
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
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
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
import com.example.ui.theme.WarmYellowDeep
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
    var filterAllClasses by remember { mutableStateOf(false) }
    var selectedGroup by remember(uiState.selectedLevel) { mutableStateOf(uiState.selectedLevel.group) }
    var selectedExamCategory by remember { mutableStateOf("All") }
    var filterBySelectedExam by remember { mutableStateOf(false) }

    val availableExams = SmartStudyCatalog.filterExams(
        level = if (filterAllClasses) null else uiState.selectedLevel,
        category = selectedExamCategory
    )
    val availableSubjects = if (filterAllClasses) {
        listOf("All") + SmartStudyCatalog.allSubjects
    } else {
        listOf("All") + SmartStudyCatalog.subjectsForLevel(uiState.selectedLevel)
    }
    val matchingChapters = SmartStudyCatalog.filterChapters(
        chapters = uiState.allAvailableChapters,
        level = if (filterAllClasses) null else uiState.selectedLevel,
        examId = if (filterBySelectedExam) uiState.selectedExamId else null,
        subject = uiState.selectedSubject
    )

    val clearFilters = {
        filterAllClasses = true
        selectedExamCategory = "All"
        filterBySelectedExam = false
        onSelectSubject("All")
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
            SmartStudyPageHeroBanner(
                title = localized(lang, "कक्षा एवं परीक्षा चयन", "Classes & Examinations"),
                subtitle = localized(
                    lang,
                    "शिक्षा स्तर → कक्षा / कोर्स → परीक्षा → विषय → अध्याय चुनकर अपनी पढ़ाई व्यवस्थित करें।",
                    "Education Level → Class / Course → Examination → Subject → Chapter."
                ),
                eyebrow = localized(lang, "अध्ययन पथ चयनकर्ता", "LEARNING PATHWAY"),
                icon = Icons.Rounded.School
            )

            // Step 1: Education Level Group
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "1. Select Education Level",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep,
                    fontWeight = FontWeight.Bold
                )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        EducationGroup.entries.forEach { group ->
                            FilterChip(
                                selected = !filterAllClasses && selectedGroup == group,
                                onClick = {
                                    filterAllClasses = false
                                    selectedGroup = group
                                    val first = EducationLevel.entries.first { it.group == group }
                                    onSelectLevel(first)
                                },
                                label = { Text(group.labelEn) }
                            )
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "2. Select Class / Course",
                            style = MaterialTheme.typography.titleMedium,
                            color = RoyalBlueDeep
                        )
                        OutlinedButton(
                            onClick = clearFilters,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("classes_clear_filters")
                        ) {
                            Text("फ़िल्टर साफ़ करें (Clear Filters)")
                        }
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        FilterChip(
                            selected = filterAllClasses,
                            onClick = { filterAllClasses = !filterAllClasses },
                            label = { Text("All Classes (सभी कक्षाएँ)") }
                        )
                        EducationLevel.entries
                            .filter { filterAllClasses || it.group == selectedGroup }
                            .forEach { level ->
                                FilterChip(
                                    selected = !filterAllClasses && uiState.selectedLevel == level,
                                    onClick = {
                                        filterAllClasses = false
                                        onSelectLevel(level)
                                    },
                                    label = { Text("${level.labelEn} (${level.labelHi})") }
                                )
                            }
                    }
                }

            // Step 3: Examination Selection
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "3. Select Examination Track",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep,
                    fontWeight = FontWeight.Bold
                )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SmartStudyCatalog.examCategories.forEach { category ->
                            FilterChip(
                                selected = selectedExamCategory == category,
                                onClick = { selectedExamCategory = category },
                                label = { Text(category) }
                            )
                        }
                        if (filterBySelectedExam) {
                            FilterChip(
                                selected = true,
                                onClick = { filterBySelectedExam = false },
                                label = { Text("Track Filter Active ✕") }
                            )
                        }
                    }
                    if (availableExams.isEmpty()) {
                        Surface(
                            color = WarmYellowSoft,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "चुनी गई कक्षा व श्रेणी के लिए कोई परीक्षा ट्रैक नहीं मिला। (No exams match this Class + Category filter.)",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkPrimary
                                )
                                OutlinedButton(onClick = clearFilters, shape = RoundedCornerShape(50)) {
                                    Text("फ़िल्टर साफ़ करें (Clear Filters)")
                                }
                            }
                        }
                    } else {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            availableExams.forEach { exam ->
                                val selected = uiState.selectedExamId == exam.id
                                Surface(
                                    modifier = Modifier
                                        .widthIn(min = 240.dp, max = 320.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable {
                                            if (selected && filterBySelectedExam) {
                                                filterBySelectedExam = false
                                            } else {
                                                onSelectExam(exam.id)
                                                filterBySelectedExam = true
                                            }
                                        },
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
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = if (filterAllClasses) "4. Select Subject (All Classes)" else "4. Select Subject (${uiState.selectedLevel.labelEn})",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep,
                    fontWeight = FontWeight.Bold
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
                        text = "5. Available Sample Chapters (${matchingChapters.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    if (matchingChapters.isEmpty()) {
                        Surface(
                            color = WarmYellowSoft,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "चुने गए फ़िल्टर (${uiState.selectedLevel.labelEn} • ${uiState.selectedSubject}) के लिए अभी कोई सैंपल अध्याय उपलब्ध नहीं है।",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkPrimary
                                )
                                OutlinedButton(onClick = clearFilters, shape = RoundedCornerShape(50)) {
                                    Text("सभी फ़िल्टर हटाएँ (Clear Filters)")
                                }
                            }
                        }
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
    var filterAllClasses by remember { mutableStateOf(true) }
    var classFilter by remember { mutableStateOf(uiState.selectedLevel) }
    var subjectFilter by remember { mutableStateOf("All") }
    var expandedChapterIds by remember { mutableStateOf(setOf("ch_sci_force")) }

    val subjects = listOf("All") + SmartStudyCatalog.allSubjects
    val filteredChapters = uiState.allAvailableChapters.filter { chapter ->
        val matchesClass = filterAllClasses || chapter.levelId == classFilter.id
        val matchesSubject = subjectFilter == "All" || chapter.subject.equals(subjectFilter, ignoreCase = true)
        val matchesQuery = searchQuery.isBlank() ||
            chapter.titleEn.contains(searchQuery, ignoreCase = true) ||
            chapter.titleHi.contains(searchQuery, ignoreCase = true) ||
            chapter.subject.contains(searchQuery, ignoreCase = true) ||
            chapter.topics.any { it.titleEn.contains(searchQuery, ignoreCase = true) }
        matchesClass && matchesSubject && matchesQuery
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
                title = localized(lang, "संपूर्ण सिलेबस एवं अध्याय", "Complete Syllabus & Chapters"),
                subtitle = localized(
                    lang,
                    "शिक्षा स्तर → कक्षा → परीक्षा → विषय → अध्याय और सीखने की सामग्री।",
                    "Education Level → Class → Exam → Subject → Chapter → Topic → Learning Material"
                ),
                eyebrow = localized(lang, "सिलेबस रोडमैप", "CURRICULUM SYLLABUS"),
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                trailingContent = {
                    DemoDataBadge("Sample / Demo Syllabus")
                }
            )

            SmartStudyCalloutBanner(
                text = "Notice: Chapters below are clearly labeled Sample/Demo content for structure verification until official board syllabuses are connected.",
                icon = Icons.Rounded.Info,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellowDeep.copy(alpha = 0.45f),
                contentColor = InkPrimary
            )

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
                FilterChip(
                    selected = filterAllClasses,
                    onClick = { filterAllClasses = true },
                    label = { Text("All Classes") }
                )
                SmartStudyCatalog.curriculumFocusClasses.forEach { lvl ->
                    FilterChip(
                        selected = !filterAllClasses && classFilter == lvl,
                        onClick = {
                            filterAllClasses = false
                            classFilter = lvl
                        },
                        label = { Text("${lvl.labelEn} (${lvl.labelHi})") }
                    )
                }
                if (!filterAllClasses || subjectFilter != "All" || searchQuery.isNotBlank()) {
                    OutlinedButton(
                        onClick = {
                            filterAllClasses = true
                            subjectFilter = "All"
                            searchQuery = ""
                        },
                        shape = RoundedCornerShape(50)
                    ) {
                        Text("फ़िल्टर साफ़ करें (Clear Filters)")
                    }
                }
            }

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

            if (filteredChapters.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = "इस फ़िल्टर के अनुसार कोई अध्याय नहीं मिला।",
                    message = "कृपया खोज शब्द बदलें या 'All Classes' / 'All' विषय चुनें।",
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें (Clear Filters)",
                    onActionClick = {
                        filterAllClasses = true
                        subjectFilter = "All"
                        searchQuery = ""
                    }
                )
            }

            filteredChapters.forEach { chapter ->
                val isExpanded = chapter.id in expandedChapterIds
                val isCompleted = chapter.id in uiState.completedChapterIds

                SmartStudySurfaceCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = if (isCompleted) SuccessGreen.copy(alpha = 0.45f) else CardBorderSubtle,
                    contentPadding = PaddingValues(16.dp)
                ) {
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
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun ChapterDetailScreen(
    uiState: SmartStudyUiState,
    onBackToSyllabus: () -> Unit,
    onToggleComplete: (String) -> Unit,
    onGoToNotes: () -> Unit,
    onOpenChapterQa: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenChapterTest: () -> Unit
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

            // Chapter Hero Banner
            SmartStudyPageHeroBanner(
                title = chapter.titleEn,
                subtitle = chapter.titleHi,
                eyebrow = "${chapter.subject} • Chapter ${chapter.chapterNumber}",
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                trailingContent = {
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
            )

            // Chapter Introduction
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text("Chapter Introduction", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
                Text(chapter.introductionEn, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                Text(chapter.introductionHi, style = MaterialTheme.typography.bodyMedium, color = PurplePrimary)
            }

            // Learning Objectives
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text("Learning Objectives", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
                chapter.learningObjectives.forEach { obj ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Rounded.TaskAlt, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                        Text(obj, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                    }
                }
            }

            // Important Topics
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text("Important Topics", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
                chapter.topics.forEach { topic ->
                    Surface(
                        color = SkyBlueSoft.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, CardBorderSubtle),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                            Text("${topic.titleEn} (${topic.titleHi})", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
                            Text("${topic.summaryEn} • Est. ${topic.estimatedMinutes} min", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                        }
                    }
                }
            }

            // Study Material + Notes Section
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text("Study Material (Demo Sample)", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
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
                        Text("Notes Section", style = MaterialTheme.typography.titleMedium, color = InkPrimary, fontWeight = FontWeight.Bold)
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

            // Phase 2 Active Study Actions: Chapter Q&A, Practice Questions & Chapter Test
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isCompact = maxWidth < 600.dp
                if (isCompact) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenChapterQa)
                                .testTag("chapter_detail_open_qa"),
                            colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.7f)),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.AutoMirrored.Rounded.HelpOutline, contentDescription = "Chapter Q&A", tint = PurpleDeep)
                                Text("Chapter Q&A", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                                Text("Important, short, long & conceptual answers.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenPractice)
                                .testTag("chapter_detail_open_practice"),
                            colors = CardDefaults.cardColors(containerColor = SkyBlueSoft),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.School, contentDescription = "Practice Questions", tint = RoyalBlueDeep)
                                Text("Practice Questions", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                                Text("Attempt MCQs & short questions with full explanations.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenChapterTest)
                                .testTag("chapter_detail_open_test"),
                            colors = CardDefaults.cardColors(containerColor = WarmYellowSoft),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Quiz, contentDescription = "Chapter MCQ Test", tint = InkPrimary)
                                Text("Chapter Test", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                                Text("Start chapter MCQ test & view instant score review.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenChapterQa)
                                .testTag("chapter_detail_open_qa"),
                            colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.7f)),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.AutoMirrored.Rounded.HelpOutline, contentDescription = "Chapter Q&A", tint = PurpleDeep)
                                Text("Chapter Q&A", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                                Text("Important, short, long & conceptual answers.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenPractice)
                                .testTag("chapter_detail_open_practice"),
                            colors = CardDefaults.cardColors(containerColor = SkyBlueSoft),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.School, contentDescription = "Practice Questions", tint = RoyalBlueDeep)
                                Text("Practice Questions", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                                Text("Attempt MCQs & short questions with full explanations.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenChapterTest)
                                .testTag("chapter_detail_open_test"),
                            colors = CardDefaults.cardColors(containerColor = WarmYellowSoft),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Quiz, contentDescription = "Chapter MCQ Test", tint = InkPrimary)
                                Text("Chapter Test", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                                Text("Start chapter MCQ test & view instant score review.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
