package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.ChapterQaType
import com.example.data.model.EducationLevel
import com.example.data.model.LearningLevel
import com.example.data.model.McqQuestion
import com.example.data.model.StudyDisplayMode
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.LanguageSelectorDropdown
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.StudyDisplayModeToggleBar
import com.example.ui.components.StudySheetPalette
import com.example.ui.components.localized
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
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChapterQaScreen(
    uiState: SmartStudyUiState,
    onSelectEducationLevel: (EducationLevel) -> Unit,
    onSelectSubject: (String) -> Unit,
    onSelectChapter: (String) -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onChangeDisplayMode: (StudyDisplayMode) -> Unit,
    onOpenPractice: (String) -> Unit,
    onStartTest: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    val sheetPalette = studySheetPaletteFor(uiState.studyDisplayMode)
    var filterAllClasses by remember { mutableStateOf(true) }
    var selectedQaType by remember { mutableStateOf<ChapterQaType?>(null) }
    val expandedQaIds = remember { mutableStateMapOf<String, Boolean>() }

    val matchingChapters = uiState.allAvailableChapters.filter { ch ->
        val levelMatch = filterAllClasses || ch.levelId == uiState.selectedLevel.id
        val subjectMatch = uiState.selectedSubject == "All" || ch.subject.equals(uiState.selectedSubject, ignoreCase = true)
        levelMatch && subjectMatch
    }

    val activeChapter = matchingChapters.firstOrNull { it.id == uiState.selectedChapterId }
        ?: matchingChapters.firstOrNull()

    val allChapterQas = activeChapter?.let { SmartStudyCatalog.qaForChapter(it.id) }.orEmpty()
    val filteredQas = allChapterQas
        .filter { selectedQaType == null || it.qaType == selectedQaType }
        .distinctBy { it.questionEn }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1000.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                title = localized(lang, "अध्याय प्रश्नोत्तर (Chapter Q&A)", "Chapter Questions & Answers"),
                subtitle = localized(
                    lang,
                    "महत्वपूर्ण, लघु, दीर्घ और अवधारणात्मक प्रश्नोत्तर हिंदी व अंग्रेजी दोनों में।",
                    "Important, Short-Answer, Long-Answer, and Conceptual questions in Hindi & English."
                ),
                eyebrow = localized(lang, "प्रश्नोत्तर बैंक", "CHAPTER Q&A BANK"),
                icon = Icons.AutoMirrored.Rounded.HelpOutline,
                trailingContent = {
                    LanguageSelectorDropdown(
                        currentLanguage = lang,
                        onLanguageSelected = onLanguageSelected,
                        darkSurface = true
                    )
                }
            )

            SmartStudyCalloutBanner(
                text = "Source Distinction: Items labeled 'Demo Practice Q&A' are structured practice examples, not verified official board question papers.",
                icon = Icons.Rounded.Info,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellowDeep.copy(alpha = 0.45f),
                contentColor = InkPrimary
            )

            StudyDisplayModeToggleBar(
                displayMode = uiState.studyDisplayMode,
                language = lang,
                onModeChange = onChangeDisplayMode
            )

            // Class -> Subject -> Chapter Filter Card
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Class / Level", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        if (!filterAllClasses || uiState.selectedSubject != "All" || selectedQaType != null) {
                            OutlinedButton(
                                onClick = {
                                    filterAllClasses = true
                                    selectedQaType = null
                                    onSelectSubject("All")
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("फ़िल्टर साफ़ करें (Clear Filters)")
                            }
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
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

                    Text("Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        (listOf("All") + SmartStudyCatalog.allSubjects).forEach { sub ->
                            FilterChip(
                                selected = uiState.selectedSubject == sub,
                                onClick = { onSelectSubject(sub) },
                                label = { Text(sub) }
                            )
                        }
                    }

                    Text("Chapter", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    if (matchingChapters.isEmpty()) {
                        Text("चुने गए फ़िल्टर में कोई अध्याय नहीं मिला।", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    } else {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            matchingChapters.forEach { ch ->
                                FilterChip(
                                    selected = ch.id == activeChapter?.id,
                                    onClick = { onSelectChapter(ch.id) },
                                    label = { Text("${ch.subject}: ${ch.titleEn}") }
                                )
                            }
                        }
                    }

                    Text("Question Category", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = selectedQaType == null,
                            onClick = { selectedQaType = null },
                            label = { Text("All (${allChapterQas.size})") }
                        )
                        ChapterQaType.entries.forEach { type ->
                            FilterChip(
                                selected = selectedQaType == type,
                                onClick = { selectedQaType = type },
                                label = { Text(if (lang == AppLanguage.HINDI) type.labelHi else type.labelEn) },
                                modifier = Modifier.testTag("qa_filter_${type.name.lowercase()}")
                            )
                        }
                    }
                }

            if (activeChapter == null || filteredQas.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = if (activeChapter == null) {
                        "चुनी गई कक्षा और विषय के लिए कोई अध्याय उपलब्ध नहीं है।"
                    } else {
                        "इस श्रेणी फ़िल्टर में अभी कोई प्रश्नोत्तर नहीं हैं।"
                    },
                    message = if (activeChapter == null) {
                        "सभी अध्याय देखने के लिए फ़िल्टर साफ़ करें।"
                    } else {
                        "${activeChapter.titleEn} के सभी प्रश्न देखने के लिए 'All' या Clear Filters चुनें।"
                    },
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें (Clear Filters)",
                    onActionClick = {
                        filterAllClasses = true
                        selectedQaType = null
                        onSelectSubject("All")
                    }
                )
            } else {
                filteredQas.forEachIndexed { idx, qa ->
                    val isExpanded = expandedQaIds[qa.id] ?: (idx == 0)
                    Card(
                        colors = CardDefaults.cardColors(containerColor = sheetPalette.cardBg),
                        border = BorderStroke(1.dp, sheetPalette.borderColor),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { expandedQaIds[qa.id] = !isExpanded }
                            .testTag("qa_card_${qa.id}")
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        color = if (sheetPalette.isBlackAndWhite) sheetPalette.highlightBg else PurpleSoft,
                                        border = if (sheetPalette.isBlackAndWhite) BorderStroke(1.dp, sheetPalette.borderColor) else null,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = if (lang == AppLanguage.HINDI) qa.qaType.labelHi else qa.qaType.labelEn,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (sheetPalette.isBlackAndWhite) sheetPalette.headingInk else PurpleDeep,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Surface(
                                        color = when {
                                            sheetPalette.isBlackAndWhite -> sheetPalette.subtleBlockBg
                                            qa.isVerifiedOfficial -> SuccessGreenSoft
                                            else -> SkyBlueSoft
                                        },
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = qa.sourceLabel,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = when {
                                                sheetPalette.isBlackAndWhite -> sheetPalette.bodyInk
                                                qa.isVerifiedOfficial -> SuccessGreen
                                                else -> RoyalBlueDeep
                                            }
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = if (isExpanded) "Collapse answer" else "Expand answer",
                                    tint = sheetPalette.headingInk
                                )
                            }

                            if (lang != AppLanguage.HINDI) {
                                Text("Q${idx + 1}. ${qa.questionEn}", style = MaterialTheme.typography.titleMedium, color = sheetPalette.headingInk)
                            }
                            if (lang != AppLanguage.ENGLISH) {
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "प्र${idx + 1}. ${qa.questionHi}" else qa.questionHi,
                                    style = if (lang == AppLanguage.HINDI) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
                                    color = if (sheetPalette.isBlackAndWhite) sheetPalette.bodyInk else if (lang == AppLanguage.HINDI) RoyalBlueDeep else PurplePrimary
                                )
                            }

                            AnimatedVisibility(visible = isExpanded) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    HorizontalDivider(color = sheetPalette.borderColor.copy(alpha = 0.4f))
                                    Surface(
                                        color = sheetPalette.subtleBlockBg,
                                        border = BorderStroke(1.dp, sheetPalette.borderColor.copy(alpha = 0.4f)),
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text("Simple Answer", style = MaterialTheme.typography.labelLarge, color = sheetPalette.headingInk)
                                            if (lang != AppLanguage.HINDI) {
                                                Text(qa.answerEn, style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp), color = sheetPalette.bodyInk)
                                            }
                                            if (lang != AppLanguage.ENGLISH) {
                                                Text(qa.answerHi, style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp), color = if (sheetPalette.isBlackAndWhite) sheetPalette.bodyInk else PurpleDeep)
                                            }
                                        }
                                    }
                                    Surface(
                                        color = sheetPalette.highlightBg,
                                        border = if (sheetPalette.isBlackAndWhite) BorderStroke(1.dp, sheetPalette.borderColor.copy(alpha = 0.4f)) else null,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = sheetPalette.headingInk, modifier = Modifier.size(18.dp))
                                            Text("Why it helps: ${qa.conceptExplanation}", style = MaterialTheme.typography.bodySmall, color = sheetPalette.bodyInk)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (activeChapter != null) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onOpenPractice(activeChapter.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.weight(1f).widthIn(min = 160.dp)
                    ) {
                        Text("Practice Questions")
                    }
                    Button(
                        onClick = { onStartTest(activeChapter.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.weight(1f).widthIn(min = 160.dp)
                    ) {
                        Text("Chapter MCQ Test", fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeQuestionsScreen(
    uiState: SmartStudyUiState,
    onSelectEducationLevel: (EducationLevel) -> Unit,
    onSelectSubject: (String) -> Unit,
    onSelectChapter: (String) -> Unit,
    onSelectLearningLevel: (LearningLevel) -> Unit,
    onChangeDisplayMode: (StudyDisplayMode) -> Unit,
    onOpenChapterTest: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    val sheetPalette = studySheetPaletteFor(uiState.studyDisplayMode)
    var filterAllClasses by remember { mutableStateOf(true) }
    var practiceTab by remember { mutableStateOf(0) } // 0 = MCQ Practice (A-D), 1 = Short Answer Practice
    var filterByDifficulty by remember { mutableStateOf<LearningLevel?>(null) }
    var selectedTopicFilter by remember { mutableStateOf("All Topics") }

    val matchingChapters = uiState.allAvailableChapters.filter { ch ->
        val levelMatch = filterAllClasses || ch.levelId == uiState.selectedLevel.id
        val subjectMatch = uiState.selectedSubject == "All" || ch.subject.equals(uiState.selectedSubject, ignoreCase = true)
        levelMatch && subjectMatch
    }

    val activeChapter = matchingChapters.firstOrNull { it.id == uiState.selectedChapterId }
        ?: matchingChapters.firstOrNull()

    val chapterMcqs = activeChapter?.let { SmartStudyCatalog.questionsForChapter(it.id) }.orEmpty()
    val topicsList = listOf("All Topics") + chapterMcqs.map { it.topicTag }.distinct()
    val filteredMcqs = chapterMcqs.filter { q ->
        (filterByDifficulty == null || q.difficultyLevel == filterByDifficulty) &&
            (selectedTopicFilter == "All Topics" || q.topicTag == selectedTopicFilter)
    }

    // Track non-repeating practice session progress per chapter/filter
    val sessionAttemptedIds = remember(activeChapter?.id, filterByDifficulty, selectedTopicFilter) {
        mutableStateMapOf<String, Int>()
    }
    var currentIndex by remember(activeChapter?.id, filterByDifficulty, selectedTopicFilter) {
        mutableStateOf(0)
    }
    var selectedPendingOption by remember(activeChapter?.id, currentIndex) {
        mutableStateOf<Int?>(null)
    }

    // Short-answer session state
    val shortQuestions = activeChapter?.let { SmartStudyCatalog.shortPracticeForChapter(it.id) }.orEmpty()
    val shortAttemptTexts = remember(activeChapter?.id) { mutableStateMapOf<String, String>() }
    val shortRevealedIds = remember(activeChapter?.id) { mutableStateMapOf<String, Boolean>() }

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
                title = localized(lang, "अभ्यास प्रश्न (Practice Questions)", "Interactive Practice Questions"),
                subtitle = localized(
                    lang,
                    "जब तक आप उत्तर नहीं चुनते, तब तक सही उत्तर छुपा रहता है — विस्तृत व्याख्या सहित अभ्यास करें।",
                    "Answers stay hidden until you attempt! Non-repeating session questions with rich concept explanations."
                ),
                eyebrow = localized(lang, "इंटरएक्टिव अभ्यास", "PRACTICE ARENA"),
                icon = Icons.Rounded.Quiz,
                trailingContent = {
                    DemoDataBadge("Sample Practice")
                }
            )

            StudyDisplayModeToggleBar(
                displayMode = uiState.studyDisplayMode,
                language = lang,
                onModeChange = onChangeDisplayMode
            )

            // Selectors Card
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("1. Class & Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        if (!filterAllClasses || uiState.selectedSubject != "All" || filterByDifficulty != null || selectedTopicFilter != "All Topics") {
                            OutlinedButton(
                                onClick = {
                                    filterAllClasses = true
                                    filterByDifficulty = null
                                    selectedTopicFilter = "All Topics"
                                    onSelectSubject("All")
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("फ़िल्टर साफ़ करें (Clear Filters)")
                            }
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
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
                                label = { Text(lvl.labelEn) }
                            )
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        (listOf("All") + SmartStudyCatalog.allSubjects).forEach { sub ->
                            FilterChip(
                                selected = uiState.selectedSubject == sub,
                                onClick = {
                                    selectedTopicFilter = "All Topics"
                                    onSelectSubject(sub)
                                },
                                label = { Text(sub) }
                            )
                        }
                    }

                    Text("2. Chapter & Topic", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    if (matchingChapters.isNotEmpty()) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            matchingChapters.forEach { ch ->
                                FilterChip(
                                    selected = ch.id == activeChapter?.id,
                                    onClick = {
                                        selectedTopicFilter = "All Topics"
                                        onSelectChapter(ch.id)
                                    },
                                    label = { Text(ch.titleEn) }
                                )
                            }
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        topicsList.forEach { topic ->
                            FilterChip(
                                selected = selectedTopicFilter == topic,
                                onClick = { selectedTopicFilter = topic },
                                label = { Text(topic) }
                            )
                        }
                    }

                    Text("3. Difficulty & Explanation Level", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = filterByDifficulty == null,
                            onClick = { filterByDifficulty = null },
                            label = { Text("All Difficulties") }
                        )
                        LearningLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = filterByDifficulty == lvl,
                                onClick = {
                                    filterByDifficulty = lvl
                                    onSelectLearningLevel(lvl)
                                },
                                label = { Text(lvl.titleEn) }
                            )
                        }
                    }
                }

            SmartStudySegmentedTabs(
                tabs = listOf("MCQs (A / B / C / D)", "Short Answer Practice"),
                selectedIndex = practiceTab,
                onSelectTab = { practiceTab = it },
                testTagPrefix = "practice_mode_tab"
            )

            if (activeChapter == null) {
                SmartStudyEmptyStateCard(
                    title = "चुने गए फ़िल्टर के लिए कोई अध्याय नहीं मिला।",
                    message = "सभी अभ्यास प्रश्न देखने के लिए फ़िल्टर साफ़ करें।",
                    icon = Icons.Rounded.SearchOff,
                    actionLabel = "फ़िल्टर साफ़ करें (Clear Filters)",
                    onActionClick = {
                        filterAllClasses = true
                        filterByDifficulty = null
                        selectedTopicFilter = "All Topics"
                        onSelectSubject("All")
                    }
                )
            } else if (practiceTab == 0) {
                val safeIndex = currentIndex.coerceIn(0, (filteredMcqs.size - 1).coerceAtLeast(0))
                val currentQuestion = filteredMcqs.getOrNull(safeIndex)
                val attemptedCount = sessionAttemptedIds.size
                val correctCount = filteredMcqs.count { q -> sessionAttemptedIds[q.id] == q.correctOptionIndex }
                val sessionCompleted = filteredMcqs.isNotEmpty() && sessionAttemptedIds.size >= filteredMcqs.size

                if (currentQuestion == null) {
                    Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(18.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("इस विषय/कठिनाई स्तर फ़िल्टर में कोई MCQ प्रश्न उपलब्ध नहीं है।", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                            OutlinedButton(
                                onClick = {
                                    filterByDifficulty = null
                                    selectedTopicFilter = "All Topics"
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("फ़िल्टर साफ़ करें (Clear Filters)")
                            }
                        }
                    }
                } else {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = sheetPalette.cardBg),
                        border = BorderStroke(1.dp, sheetPalette.borderColor),
                        shape = RoundedCornerShape(22.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Question ${safeIndex + 1} of ${filteredMcqs.size} • Attempted $attemptedCount/${filteredMcqs.size}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (sheetPalette.isBlackAndWhite) sheetPalette.headingInk else PurplePrimary
                                )
                                Surface(color = sheetPalette.subtleBlockBg, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = currentQuestion.difficultyLevel.titleEn,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = sheetPalette.headingInk
                                    )
                                }
                            }

                            LinearProgressIndicator(
                                progress = {
                                    if (filteredMcqs.isEmpty()) 0f
                                    else attemptedCount.toFloat() / filteredMcqs.size.toFloat()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = if (sheetPalette.isBlackAndWhite) sheetPalette.headingInk else RoyalBlue,
                                trackColor = sheetPalette.subtleBlockBg
                            )

                            Text(
                                text = currentQuestion.questionEn,
                                style = MaterialTheme.typography.titleLarge,
                                color = sheetPalette.headingInk
                            )
                            Text(
                                text = currentQuestion.questionHi,
                                style = MaterialTheme.typography.bodyMedium,
                                color = sheetPalette.mutedInk
                            )

                            val submittedIdx = sessionAttemptedIds[currentQuestion.id]
                            val hasAttempted = submittedIdx != null

                            currentQuestion.options.forEachIndexed { idx, optText ->
                                val letter = ('A' + idx).toString()
                                val isPicked = if (hasAttempted) submittedIdx == idx else selectedPendingOption == idx
                                val isRightOption = idx == currentQuestion.correctOptionIndex
                                val bgColor = when {
                                    sheetPalette.isBlackAndWhite && isPicked -> Color(0xFFE2E8F0)
                                    sheetPalette.isBlackAndWhite -> sheetPalette.cardBg
                                    hasAttempted && isRightOption -> SuccessGreenSoft
                                    hasAttempted && isPicked && !isRightOption -> ErrorRedSoft
                                    isPicked -> SkyBlueSoft
                                    else -> PureWhite
                                }
                                val borderColor = when {
                                    sheetPalette.isBlackAndWhite && (isPicked || (hasAttempted && isRightOption)) -> Color(0xFF000000)
                                    sheetPalette.isBlackAndWhite -> Color(0xFF64748B)
                                    hasAttempted && isRightOption -> SuccessGreen
                                    hasAttempted && isPicked && !isRightOption -> ErrorRed
                                    isPicked -> RoyalBlue
                                    else -> DividerSubtle
                                }
                                Surface(
                                    color = bgColor,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(if (isPicked) 1.6.dp else 1.2.dp, borderColor),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable(enabled = !hasAttempted) {
                                            selectedPendingOption = idx
                                        }
                                        .testTag("practice_option_${idx}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(
                                            selected = isPicked,
                                            enabled = !hasAttempted,
                                            onClick = { if (!hasAttempted) selectedPendingOption = idx }
                                        )
                                        Text(
                                            text = "$letter. $optText",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = InkPrimary,
                                            fontWeight = if (isPicked || (hasAttempted && isRightOption)) FontWeight.SemiBold else FontWeight.Normal,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (hasAttempted && isRightOption) {
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = "Correct option",
                                                tint = if (sheetPalette.isBlackAndWhite) Color.Black else SuccessGreen,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        } else if (hasAttempted && isPicked && !isRightOption) {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = "Incorrect option",
                                                tint = if (sheetPalette.isBlackAndWhite) Color.Black else ErrorRed,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            if (!hasAttempted) {
                                Surface(color = WarmYellowSoft.copy(alpha = 0.65f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                    Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.AutoMirrored.Rounded.HelpOutline, contentDescription = null, tint = InkPrimary, modifier = Modifier.size(18.dp))
                                        Text("Answer & explanation stay hidden until you choose an option and tap Check Answer.", style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                                    }
                                }
                                Button(
                                    onClick = {
                                        val choice = selectedPendingOption
                                        if (choice != null) {
                                            sessionAttemptedIds[currentQuestion.id] = choice
                                        }
                                    },
                                    enabled = selectedPendingOption != null,
                                    colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("practice_check_answer_button")
                                ) {
                                    Text("Check Answer", fontWeight = FontWeight.Bold)
                                }
                            } else {
                                val isCorrect = submittedIdx == currentQuestion.correctOptionIndex
                                Surface(
                                    color = if (isCorrect) SuccessGreenSoft else ErrorRedSoft,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                            contentDescription = null,
                                            tint = if (isCorrect) SuccessGreen else ErrorRed
                                        )
                                        Text(
                                            text = if (isCorrect) "Correct! Well done." else "Good try — let's review why the answer is ${'A' + currentQuestion.correctOptionIndex}.",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (isCorrect) SuccessGreen else ErrorRed
                                        )
                                    }
                                }

                                Section9ExplanationCard(
                                    question = currentQuestion,
                                    learningLevel = uiState.selectedLearningLevel,
                                    palette = sheetPalette
                                )

                                val nextUnattempted = filteredMcqs.indexOfFirst { it.id !in sessionAttemptedIds }
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    if (nextUnattempted != -1) {
                                        Button(
                                            onClick = {
                                                currentIndex = nextUnattempted
                                                selectedPendingOption = null
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier
                                                .weight(1f)
                                                .widthIn(min = 160.dp)
                                                .height(48.dp)
                                                .testTag("practice_next_question_button")
                                        ) {
                                            Text("Next New Question")
                                            Spacer(Modifier.width(6.dp))
                                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                                        }
                                    } else {
                                        Button(
                                            onClick = {
                                                sessionAttemptedIds.clear()
                                                currentIndex = 0
                                                selectedPendingOption = null
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier.weight(1f).widthIn(min = 160.dp).height(48.dp)
                                        ) {
                                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Restart Session ($correctCount/${filteredMcqs.size})")
                                        }
                                    }
                                    OutlinedButton(
                                        onClick = { onOpenChapterTest(activeChapter.id) },
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Full Test")
                                    }
                                }
                            }

                            if (sessionCompleted) {
                                Surface(color = PurpleSoft.copy(alpha = 0.65f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = "Practice Session Complete (Zero Repeated Questions): You scored $correctCount / ${filteredMcqs.size}. Ready for the Chapter Test or restart to try again!",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PurpleDeep,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                if (shortQuestions.isEmpty()) {
                    Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(18.dp)) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("इस अध्याय के लिए संक्षिप्त उत्तर अभ्यास प्रश्न शीघ्र जोड़े जाएँगे।", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                        }
                    }
                }
                // Short-Answer Self-Check Mode
                shortQuestions.forEachIndexed { idx, sq ->
                    val draftAns = shortAttemptTexts[sq.id].orEmpty()
                    val isRevealed = shortRevealedIds[sq.id] == true
                    Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Short Practice ${idx + 1} • ${sq.topicTag}", style = MaterialTheme.typography.labelLarge, color = PurplePrimary)
                                DemoDataBadge(sq.difficultyLevel.titleEn)
                            }
                            Text(sq.questionEn, style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                            Text(sq.questionHi, style = MaterialTheme.typography.bodySmall, color = InkSecondary)

                            OutlinedTextField(
                                value = draftAns,
                                onValueChange = { shortAttemptTexts[sq.id] = it },
                                label = { Text("Write your answer attempt first") },
                                placeholder = { Text("Type a brief explanation or final value before revealing...") },
                                minLines = 2,
                                modifier = Modifier.fillMaxWidth()
                            )

                            if (!isRevealed) {
                                Button(
                                    onClick = { shortRevealedIds[sq.id] = true },
                                    enabled = draftAns.isNotBlank(),
                                    colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text("Submit Attempt & Reveal Explanation", fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("Correct Answer: ${sq.keyAnswerSummary}", style = MaterialTheme.typography.titleSmall, color = SuccessGreen)
                                        Text("Why It Is Correct: ${sq.whyCorrect}", style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                                        Text("Why Concept Matters: ${sq.whyConceptMatters}", style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                                        Text("Simple Level Tip: ${sq.levelSimpleNote}", style = MaterialTheme.typography.bodySmall, color = PurpleDeep)
                                    }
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
fun Section9ExplanationCard(
    question: McqQuestion,
    learningLevel: LearningLevel,
    palette: StudySheetPalette = studySheetPaletteFor(StudyDisplayMode.COLORFUL)
) {
    val letter = ('A' + question.correctOptionIndex).toString()
    val correctText = question.options.getOrNull(question.correctOptionIndex).orEmpty()
    Surface(
        color = palette.subtleBlockBg,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, palette.borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(Icons.Rounded.Psychology, contentDescription = null, tint = palette.headingInk, modifier = Modifier.size(18.dp))
                Text("Step-by-Step Answer Explanation", style = MaterialTheme.typography.titleSmall, color = palette.headingInk)
            }
            Text("1. Correct Answer: $letter. $correctText", style = MaterialTheme.typography.labelLarge, color = if (palette.isBlackAndWhite) palette.headingInk else SuccessGreen)
            Text("2. Why It Is Correct: ${question.explanation}", style = MaterialTheme.typography.bodySmall, color = palette.bodyInk)
            Text("3. Why This Concept Matters: ${question.resolvedWhyItMatters()}", style = MaterialTheme.typography.bodySmall, color = palette.bodyInk)
            Text(
                text = "4. ${learningLevel.titleEn} View: ${question.explanationForLevel(learningLevel)}",
                style = MaterialTheme.typography.bodySmall,
                color = if (palette.isBlackAndWhite) palette.mutedInk else PurpleDeep,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
