package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ContentOrigin
import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationLevel
import com.example.data.model.LearningLevel
import com.example.data.model.StudyDisplayMode
import com.example.data.model.SyllabusChapter
import com.example.data.repository.ChapterUploadPayload
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.StudyDisplayModeToggleBar
import com.example.ui.components.studySheetPaletteFor
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ErrorRedSoft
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
fun CurriculumLibraryScreen(
    uiState: SmartStudyUiState,
    onSelectBoard: (CurriculumBoard) -> Unit,
    onSelectEducationLevel: (EducationLevel) -> Unit,
    onSelectLearningLevel: (LearningLevel) -> Unit,
    onSelectSubject: (String) -> Unit,
    onOpenChapterDetail: (String) -> Unit,
    onUploadChapter: (ChapterUploadPayload) -> Unit,
    onDeleteUploadedChapter: (String) -> Unit,
    onOpenChapterQa: (String) -> Unit,
    onOpenPractice: (String) -> Unit,
    onStartChapterTest: (String) -> Unit
) {
    var showUploadDialog by remember { mutableStateOf(false) }
    var filterAllBoards by remember { mutableStateOf(true) }
    var filterAllClasses by remember { mutableStateOf(true) }

    val chapters = uiState.allAvailableChapters.filter { ch ->
        val boardMatch = filterAllBoards || ch.board == uiState.selectedBoard
        val levelMatch = filterAllClasses || ch.levelId == uiState.selectedLevel.id
        val subjectMatch = ch.subject.equals(uiState.selectedSubject, ignoreCase = true) || uiState.selectedSubject == "All"
        boardMatch && levelMatch && subjectMatch
    }

    val activeChapter = chapters.firstOrNull { it.id == uiState.selectedChapterId } ?: chapters.firstOrNull()
    val levelMaterial = activeChapter?.let { ch ->
        ch.levelMaterials[uiState.selectedLearningLevel] ?: ch.levelMaterials.values.firstOrNull()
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                title = "NCERT / SCERT / CBSE & Level 1–4 Learning",
                subtitle = "Board → Class (7, 8, 9, 10+) → Subject → Chapter → Topic → Level 1–4 Material",
                eyebrow = "CURRICULUM LIBRARY",
                icon = Icons.Rounded.MenuBook,
                trailingContent = {
                    Button(
                        onClick = { showUploadDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("curriculum_upload_button")
                    ) {
                        Icon(Icons.Rounded.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Add Chapter", fontWeight = FontWeight.Bold)
                    }
                }
            )

            // Integrity notice (never invent syllabuses or copy copyrighted books)
            SmartStudyCalloutBanner(
                text = "Content Transparency: Sample chapters are clearly marked 'Demo Sample'. Original notes/chapters added by you appear as 'Uploaded Content'. Full official board packs will be uploaded safely without copying copyrighted textbooks.",
                icon = Icons.Rounded.Info,
                backgroundColor = SkyBlueSoft,
                borderColor = RoyalBlue.copy(alpha = 0.25f),
                contentColor = RoyalBlueDeep
            )

            // Hierarchy Selectors
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Text("1. Board", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = filterAllBoards,
                            onClick = { filterAllBoards = true },
                            label = { Text("All Boards") }
                        )
                        CurriculumBoard.entries.forEach { board ->
                            FilterChip(
                                selected = !filterAllBoards && uiState.selectedBoard == board,
                                onClick = {
                                    filterAllBoards = false
                                    onSelectBoard(board)
                                },
                                label = { Text(board.label) }
                            )
                        }
                    }

                    Text("2. Class (Classes 7–10 Focus & Expandable)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = filterAllClasses,
                            onClick = { filterAllClasses = true },
                            label = { Text("All Classes") }
                        )
                        SmartStudyCatalog.curriculumFocusClasses.forEach { lvl ->
                            FilterChip(
                                selected = !filterAllClasses && uiState.selectedLevel == lvl,
                                onClick = {
                                    filterAllClasses = false
                                    onSelectEducationLevel(lvl)
                                },
                                label = { Text("${lvl.labelEn} (${lvl.labelHi})") }
                            )
                        }
                    }

                    Text("3. Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        (listOf("All") + SmartStudyCatalog.allSubjects).forEach { sub ->
                            FilterChip(
                                selected = uiState.selectedSubject == sub,
                                onClick = { onSelectSubject(sub) },
                                label = { Text(sub) }
                            )
                        }
                    }
                }

            // Chapter Selection List
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("4. Select Chapter (${chapters.size} available)", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                if (!filterAllBoards || !filterAllClasses || uiState.selectedSubject != "All") {
                    OutlinedButton(
                        onClick = {
                            filterAllBoards = true
                            filterAllClasses = true
                            onSelectSubject("All")
                        },
                        shape = RoundedCornerShape(50)
                    ) {
                        Text("फ़िल्टर साफ़ करें (Clear Filters)")
                    }
                }
            }
            if (chapters.isEmpty() || activeChapter == null) {
                SmartStudyEmptyStateCard(
                    title = "चुने गए बोर्ड, कक्षा और विषय के लिए कोई अध्याय नहीं मिला।",
                    message = "सभी उपलब्ध अध्याय देखने के लिए फ़िल्टर साफ़ करें।",
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें (Clear Filters)",
                    onActionClick = {
                        filterAllBoards = true
                        filterAllClasses = true
                        onSelectSubject("All")
                    }
                )
            } else {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                chapters.forEach { ch ->
                    val selected = ch.id == activeChapter.id
                    Surface(
                        color = if (selected) RoyalBlue else PureWhite,
                        shape = RoundedCornerShape(16.dp),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .widthIn(min = 250.dp, max = 330.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onOpenChapterDetail(ch.id) }
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = if (selected) WarmYellow else SkyBlueSoft,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "${ch.board.label} • ${ch.subject}",
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkPrimary
                                    )
                                }
                                if (ch.origin == ContentOrigin.UPLOADED_ORIGINAL) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = ch.origin.badgeText,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = SuccessGreen
                                            )
                                        }
                                        IconButton(
                                            onClick = { onDeleteUploadedChapter(ch.id) },
                                            modifier = Modifier.size(28.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.DeleteOutline,
                                                contentDescription = "Delete uploaded chapter",
                                                tint = if (selected) PureWhite else InkSecondary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                } else {
                                    DemoDataBadge(ch.origin.badgeText)
                                }
                            }
                            Text(
                                text = "Ch ${ch.chapterNumber}: ${ch.titleEn}",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (selected) PureWhite else RoyalBlueDeep
                            )
                            Text(
                                text = ch.titleHi,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (selected) SkyBlueSoft else PurplePrimary
                            )
                        }
                    }
                }
            }

            // LEVEL 1 TO LEVEL 4 LEARNING SYSTEM
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Layers, contentDescription = null, tint = PurplePrimary)
                        Text(
                            text = "Level 1 to Level 4 Learning: ${activeChapter.titleEn}",
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        LearningLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = uiState.selectedLearningLevel == lvl,
                                onClick = { onSelectLearningLevel(lvl) },
                                label = { Text("${lvl.titleEn}") },
                                modifier = Modifier.testTag("learning_level_${lvl.levelNumber}")
                            )
                        }
                    }

                    Text(
                        text = "${uiState.selectedLearningLevel.titleHi} — ${uiState.selectedLearningLevel.subtitle}",
                        style = MaterialTheme.typography.labelLarge,
                        color = PurpleDeep
                    )

                    HorizontalDivider(color = DividerSubtle)

                    if (levelMaterial != null) {
                        LevelSectionBlock("Simple Explanation", listOf(levelMaterial.simpleExplanation))
                        LevelSectionBlock("Definitions & Rules", levelMaterial.definitionsAndRules)
                        LevelSectionBlock("Examples", levelMaterial.examples)
                        LevelSectionBlock("Important Points", levelMaterial.importantPoints)
                        LevelSectionBlock(
                            "Questions & Answers",
                            levelMaterial.questionsAndAnswers.map { "${it.first}\n${it.second}" }
                        )
                        LevelSectionBlock("Practice Questions", levelMaterial.practicePrompts)
                    } else {
                        Text(
                            text = activeChapter.introductionEn,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkPrimary
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onStartChapterTest(activeChapter.id) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("curriculum_start_test")
                        ) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Chapter MCQ Test")
                        }
                        OutlinedButton(
                            onClick = { onOpenPractice(activeChapter.id) },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("curriculum_open_practice")
                        ) {
                            Icon(Icons.Rounded.School, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Practice Questions")
                        }
                        OutlinedButton(
                            onClick = { onOpenChapterQa(activeChapter.id) },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("curriculum_open_qa")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.HelpOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Chapter Q&A")
                        }
                    }
                }
            }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (showUploadDialog) {
        ChapterUploadDialog(
            defaultBoard = uiState.selectedBoard,
            defaultLevel = uiState.selectedLevel,
            defaultSubject = if (uiState.selectedSubject == "All") "Science" else uiState.selectedSubject,
            onDismiss = { showUploadDialog = false },
            onConfirmUpload = { payload ->
                onUploadChapter(payload)
                showUploadDialog = false
            }
        )
    }
}

@Composable
private fun LevelSectionBlock(heading: String, items: List<String>) {
    Surface(
        color = SkyBlueSoft.copy(alpha = 0.35f),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(heading, style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
            items.forEach { item ->
                Text("• $item", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChapterUploadDialog(
    defaultBoard: CurriculumBoard,
    defaultLevel: EducationLevel,
    defaultSubject: String,
    onDismiss: () -> Unit,
    onConfirmUpload: (ChapterUploadPayload) -> Unit
) {
    var board by remember { mutableStateOf(defaultBoard) }
    var level by remember { mutableStateOf(defaultLevel) }
    var subject by remember { mutableStateOf(defaultSubject) }
    var chapterNo by remember { mutableStateOf("1") }
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var topicTitle by remember { mutableStateOf("") }
    var explanation by remember { mutableStateOf("") }
    var definitions by remember { mutableStateOf("") }
    var examples by remember { mutableStateOf("") }
    var importantPoints by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Upload Original Chapter Content") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Add authorized original notes or permitted curriculum references locally.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    CurriculumBoard.entries.forEach { b ->
                        FilterChip(selected = board == b, onClick = { board = b }, label = { Text(b.label) })
                    }
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SmartStudyCatalog.curriculumFocusClasses.forEach { l ->
                        FilterChip(selected = level == l, onClick = { level = l }, label = { Text(l.labelEn) })
                    }
                }
                OutlinedTextField(value = subject, onValueChange = { subject = it }, label = { Text("Subject *") }, singleLine = true)
                OutlinedTextField(value = chapterNo, onValueChange = { if (it.all(Char::isDigit)) chapterNo = it }, label = { Text("Chapter Number") }, singleLine = true)
                OutlinedTextField(
                    value = titleEn,
                    onValueChange = { titleEn = it; validationError = null },
                    isError = validationError != null && titleEn.isBlank(),
                    label = { Text("Chapter Title (English) *") },
                    singleLine = true
                )
                OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Chapter Title (Hindi)") }, singleLine = true)
                OutlinedTextField(value = topicTitle, onValueChange = { topicTitle = it }, label = { Text("Main Topic") }, singleLine = true)
                OutlinedTextField(
                    value = explanation,
                    onValueChange = { explanation = it; validationError = null },
                    isError = validationError != null && explanation.isBlank(),
                    label = { Text("Simple Explanation *") },
                    minLines = 2
                )
                OutlinedTextField(value = definitions, onValueChange = { definitions = it }, label = { Text("Definitions & Rules (one per line)") }, minLines = 2)
                OutlinedTextField(value = examples, onValueChange = { examples = it }, label = { Text("Examples") }, minLines = 2)
                OutlinedTextField(value = importantPoints, onValueChange = { importantPoints = it }, label = { Text("Important Points") }, minLines = 2)
                if (validationError != null) {
                    Text(
                        text = validationError.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = ErrorRed
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (titleEn.isBlank() || explanation.isBlank()) {
                        validationError = "कृपया अध्याय का शीर्षक और सरल व्याख्या दोनों भरें।"
                    } else {
                        onConfirmUpload(
                            ChapterUploadPayload(
                                board = board,
                                level = level,
                                subject = subject.ifBlank { "Science" },
                                chapterNumber = chapterNo.toIntOrNull() ?: 1,
                                titleEn = titleEn,
                                titleHi = titleHi,
                                topicTitle = topicTitle,
                                simpleExplanation = explanation,
                                definitions = definitions,
                                examples = examples,
                                importantPoints = importantPoints
                            )
                        )
                    }
                }
            ) {
                Text("Save Chapter")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChapterTestScreen(
    uiState: SmartStudyUiState,
    onSelectEducationLevel: (EducationLevel) -> Unit,
    onSelectSubject: (String) -> Unit,
    onSelectChapter: (String) -> Unit,
    onSubmitTest: (SyllabusChapter, Map<String, Int>) -> Unit,
    onClearResult: () -> Unit,
    onChangeDisplayMode: (StudyDisplayMode) -> Unit,
    onGoToPoints: () -> Unit
) {
    val sheetPalette = studySheetPaletteFor(uiState.studyDisplayMode)
    var filterAllClasses by remember { mutableStateOf(true) }
    val chaptersForSubject = uiState.allAvailableChapters.filter { ch ->
        val levelMatch = filterAllClasses || ch.levelId == uiState.selectedLevel.id
        val subjectMatch = uiState.selectedSubject == "All" || ch.subject.equals(uiState.selectedSubject, ignoreCase = true)
        levelMatch && subjectMatch
    }

    val activeChapter = chaptersForSubject.firstOrNull { it.id == uiState.selectedChapterId }
        ?: chaptersForSubject.firstOrNull()

    val questions = activeChapter?.let { SmartStudyCatalog.questionsForChapter(it.id) }.orEmpty()
    val selectedAnswers = remember(activeChapter?.id) { mutableStateMapOf<String, Int>() }
    var testStarted by remember(activeChapter?.id) { mutableStateOf(false) }
    val result = uiState.lastTestResult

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
            SmartStudyPageHeroBanner(
                title = "Chapter Tests & Result System",
                subtitle = "Select Class → Subject → Chapter, start test, and review Correct, Incorrect, Unanswered & rich Explanations.",
                eyebrow = "INTERACTIVE ASSESSMENT",
                icon = Icons.Rounded.Quiz,
                trailingContent = {
                    DemoDataBadge("Sample MCQ Bank")
                }
            )

            StudyDisplayModeToggleBar(
                displayMode = uiState.studyDisplayMode,
                language = uiState.currentLanguage,
                onModeChange = onChangeDisplayMode
            )

            // Class -> Subject -> Chapter Picker
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                Text("1. Class / Education Level", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = filterAllClasses,
                            onClick = {
                                filterAllClasses = true
                                onClearResult()
                                testStarted = false
                            },
                            label = { Text("All Classes") }
                        )
                        SmartStudyCatalog.curriculumFocusClasses.forEach { lvl ->
                            FilterChip(
                                selected = !filterAllClasses && uiState.selectedLevel == lvl,
                                onClick = {
                                    filterAllClasses = false
                                    onClearResult()
                                    testStarted = false
                                    onSelectEducationLevel(lvl)
                                },
                                label = { Text("${lvl.labelEn} (${lvl.labelHi})") }
                            )
                        }
                    }

                    Text("2. Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        (listOf("All") + SmartStudyCatalog.allSubjects).forEach { sub ->
                            FilterChip(
                                selected = uiState.selectedSubject == sub,
                                onClick = {
                                    onClearResult()
                                    testStarted = false
                                    onSelectSubject(sub)
                                },
                                label = { Text(sub) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("3. Chapter (${chaptersForSubject.size} available)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        if (!filterAllClasses || uiState.selectedSubject != "All") {
                            OutlinedButton(
                                onClick = {
                                    filterAllClasses = true
                                    onSelectSubject("All")
                                    onClearResult()
                                    testStarted = false
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("फ़िल्टर साफ़ करें (Clear Filters)")
                            }
                        }
                    }
                    if (chaptersForSubject.isNotEmpty()) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            chaptersForSubject.forEach { ch ->
                                FilterChip(
                                    selected = ch.id == activeChapter?.id,
                                    onClick = {
                                        onClearResult()
                                        testStarted = false
                                        onSelectChapter(ch.id)
                                    },
                                    label = { Text("${ch.subject}: ${ch.titleEn}") }
                                )
                            }
                        }
                    }
                }

            if (activeChapter == null || questions.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = if (activeChapter == null) {
                        "चुनी गई कक्षा और विषय के लिए कोई अध्याय नहीं मिला।"
                    } else {
                        "इस अध्याय (${activeChapter.titleEn}) के लिए अभी MCQ टेस्ट प्रश्न जोड़े जा रहे हैं।"
                    },
                    message = "सभी उपलब्ध अध्याय टेस्ट देखने के लिए फ़िल्टर साफ़ करें।",
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें (Clear Filters)",
                    onActionClick = {
                        filterAllClasses = true
                        onSelectSubject("All")
                        onClearResult()
                        testStarted = false
                    }
                )
            } else if (result != null && result.chapterId == activeChapter.id) {
                // RESULT VIEW
                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Test Result — ${result.chapterTitle}", style = MaterialTheme.typography.headlineMedium, color = RoyalBlueDeep)
                        LinearProgressIndicator(
                            progress = { result.percentage / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = SuccessGreen,
                            trackColor = SkyBlueSoft
                        )
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ResultMetricPill("Total", "${result.totalQuestions}", SkyBlueSoft, RoyalBlueDeep, Modifier.weight(1f).widthIn(min = 95.dp))
                            ResultMetricPill("Correct", "${result.correctCount}", SuccessGreenSoft, SuccessGreen, Modifier.weight(1f).widthIn(min = 95.dp))
                            ResultMetricPill("Incorrect", "${result.incorrectCount}", ErrorRedSoft, ErrorRed, Modifier.weight(1f).widthIn(min = 95.dp))
                            ResultMetricPill("Unanswered", "${result.unansweredCount}", PurpleSoft, PurpleDeep, Modifier.weight(1f).widthIn(min = 95.dp))
                            ResultMetricPill("Score", "${result.scoreMarks}/${result.maxMarks} (${result.percentage}%)", WarmYellowSoft, InkPrimary, Modifier.weight(1.3f).widthIn(min = 125.dp))
                        }

                        Surface(
                            color = if (result.duplicateSubmissionBlocked) WarmYellowSoft else SuccessGreenSoft,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = if (result.duplicateSubmissionBlocked) {
                                    "Duplicate Reward Guard: Points for this chapter were already earned earlier. Results are stored locally only (cloud sync requires database backend)."
                                } else {
                                    "Earned +${result.pointsAwarded} practice points locally! Cloud test history sync is not enabled (no backend connected)."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = InkPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        if (result.revisionAreas.isNotEmpty()) {
                            Surface(color = PurpleSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text("Areas That Need Revision", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                                    result.revisionAreas.forEach { area ->
                                        Text("• Review topic: $area", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                                    }
                                }
                            }
                        }

                        HorizontalDivider(color = DividerSubtle)
                        Text("Answer Key & Detailed Explanations", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)

                        result.questionReviews.forEachIndexed { idx, review ->
                            val wasUnanswered = review.selectedIndex == null
                            val cardBg = when {
                                review.isCorrect -> SuccessGreenSoft.copy(alpha = 0.45f)
                                wasUnanswered -> PurpleSoft.copy(alpha = 0.45f)
                                else -> ErrorRedSoft.copy(alpha = 0.45f)
                            }
                            Surface(
                                color = cardBg,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(
                                            imageVector = if (review.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                            contentDescription = null,
                                            tint = when {
                                                review.isCorrect -> SuccessGreen
                                                wasUnanswered -> PurpleDeep
                                                else -> ErrorRed
                                            },
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "Q${idx + 1}. ${review.question.questionEn}" +
                                                if (wasUnanswered) " (Unanswered)" else "",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = InkPrimary
                                        )
                                    }
                                    if (review.selectedIndex != null && !review.isCorrect) {
                                        val yourLetter = ('A' + review.selectedIndex).toString()
                                        Text(
                                            text = "Your Answer: $yourLetter. ${review.question.options.getOrNull(review.selectedIndex).orEmpty()}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = ErrorRed
                                        )
                                    }
                    Section9ExplanationCard(
                        question = review.question,
                        learningLevel = uiState.selectedLearningLevel,
                        palette = sheetPalette
                    )
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    selectedAnswers.clear()
                                    testStarted = true
                                    onClearResult()
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("Retake Chapter Test")
                            }
                            OutlinedButton(onClick = onGoToPoints, shape = RoundedCornerShape(50)) {
                                Text("View Points & Levels")
                            }
                        }
                    }
                }
            } else if (!testStarted) {
                // EXPLICIT START CHAPTER TEST GATE
                Card(
                    colors = CardDefaults.cardColors(containerColor = sheetPalette.cardBg),
                    border = BorderStroke(1.dp, sheetPalette.borderColor),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Ready: ${activeChapter.titleEn} (${activeChapter.titleHi})",
                            style = MaterialTheme.typography.headlineSmall,
                            color = sheetPalette.headingInk
                        )
                        Text(
                            text = "${activeChapter.board.label} • ${activeChapter.subject} • ${questions.size} MCQs (${questions.size * 10} Marks)",
                            style = MaterialTheme.typography.labelLarge,
                            color = sheetPalette.mutedInk
                        )
                        Text(
                            text = "Test Guide: Choose A, B, C, or D for each question (or leave skipped as Unanswered). After submitting, you will see Total, Correct, Incorrect, Unanswered, Score, Percentage, and full 4-part explanations.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = sheetPalette.bodyInk
                        )
                        Button(
                            onClick = {
                                selectedAnswers.clear()
                                testStarted = true
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (sheetPalette.isBlackAndWhite) sheetPalette.buttonPrimaryBg else WarmYellow,
                                contentColor = if (sheetPalette.isBlackAndWhite) sheetPalette.buttonPrimaryFg else InkPrimary
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("start_chapter_test_button")
                        ) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Start Chapter Test", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            } else {
                // QUIZ RUNNER
                questions.forEachIndexed { index, question ->
                    val picked = selectedAnswers[question.id]
                    Card(
                        colors = CardDefaults.cardColors(containerColor = sheetPalette.cardBg),
                        border = BorderStroke(1.dp, sheetPalette.borderColor),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Question ${index + 1} of ${questions.size} • ${question.topicTag}", style = MaterialTheme.typography.labelMedium, color = sheetPalette.mutedInk)
                            Text(question.questionEn, style = MaterialTheme.typography.titleMedium, color = sheetPalette.headingInk)
                            Text(question.questionHi, style = MaterialTheme.typography.bodySmall, color = sheetPalette.mutedInk)

                            question.options.forEachIndexed { optIdx, optionText ->
                                val isSelected = picked == optIdx
                                val letter = ('A' + optIdx).toString()
                                Surface(
                                    color = when {
                                        sheetPalette.isBlackAndWhite && isSelected -> Color(0xFFE2E8F0)
                                        sheetPalette.isBlackAndWhite -> sheetPalette.cardBg
                                        isSelected -> SkyBlueSoft
                                        else -> PureWhite
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(
                                        if (isSelected) 1.6.dp else 1.dp,
                                        when {
                                            sheetPalette.isBlackAndWhite && isSelected -> Color.Black
                                            sheetPalette.isBlackAndWhite -> Color(0xFF64748B)
                                            isSelected -> RoyalBlue
                                            else -> DividerSubtle
                                        }
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedAnswers[question.id] = optIdx }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = isSelected,
                                            onClick = { selectedAnswers[question.id] = optIdx }
                                        )
                                        Text("$letter. $optionText", style = MaterialTheme.typography.bodyMedium, color = sheetPalette.bodyInk)
                                    }
                                }
                            }
                        }
                    }
                }

                Button(
                    onClick = { onSubmitTest(activeChapter, selectedAnswers.toMap()) },
                    colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("chapter_test_submit_button")
                ) {
                    Text("Submit Chapter Test (${selectedAnswers.size}/${questions.size} answered)", fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ResultMetricPill(
    label: String,
    value: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier
) {
    Surface(color = bg, shape = RoundedCornerShape(14.dp), modifier = modifier) {
        Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = fg)
            Text(value, style = MaterialTheme.typography.titleMedium, color = fg, fontWeight = FontWeight.Bold)
        }
    }
}
