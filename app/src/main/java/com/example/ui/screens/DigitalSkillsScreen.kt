package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.DigitalSkillCategory
import com.example.data.model.DigitalSkillDiagramType
import com.example.data.model.DigitalSkillLevel
import com.example.data.repository.DigitalSkillsCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.localized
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
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DigitalSkillsScreen(
    uiState: SmartStudyUiState,
    onSelectSkill: (DigitalSkillCategory, DigitalSkillLevel) -> Unit,
    onToggleCompleted: (DigitalSkillCategory, DigitalSkillLevel) -> Unit,
    onSubmitQuiz: (
        lessonId: String,
        titleHi: String,
        titleEn: String,
        scorePercent: Int,
        wrongTopics: List<String>
    ) -> Unit,
    onAskGyaanDigitalSkill: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    var searchQuery by remember { mutableStateOf("") }
    val selectedCategory = uiState.selectedDigitalCategory
    val selectedLevel = uiState.selectedDigitalLevel

    val matchingCategories = remember(searchQuery, selectedLevel) {
        val q = searchQuery.trim()
        if (q.isBlank()) {
            DigitalSkillCategory.entries
        } else {
            DigitalSkillCategory.entries.filter { cat ->
                val lesson = DigitalSkillsCatalog.lessonFor(cat, selectedLevel)
                cat.titleEn.contains(q, ignoreCase = true) ||
                    cat.titleHi.contains(q, ignoreCase = true) ||
                    cat.subtitleHi.contains(q, ignoreCase = true) ||
                    lesson.easyExplanationHi.contains(q, ignoreCase = true) ||
                    lesson.terminology.any {
                        it.termEn.contains(q, ignoreCase = true) ||
                            it.meaningHi.contains(q, ignoreCase = true)
                    }
            }
        }
    }

    val activeLesson = DigitalSkillsCatalog.lessonFor(selectedCategory, selectedLevel)
    val isLessonCompleted = activeLesson.id in uiState.completedDigitalSkillIds
    val totalLessonsCount = DigitalSkillsCatalog.allLessons.size
    val completedLessonsCount = uiState.completedDigitalSkillIds.size
    val progressRatio = if (totalLessonsCount > 0) completedLessonsCount.toFloat() / totalLessonsCount else 0f

    val resumeLesson = uiState.lastDigitalLessonId?.let { id ->
        DigitalSkillsCatalog.allLessons.firstOrNull { it.id == id }
    }

    val practiceChecked = remember(activeLesson.id) { mutableStateMapOf<Int, Boolean>() }
    val selectedQuizAnswers = remember(activeLesson.id) { mutableStateMapOf<String, Int>() }
    var quizSubmitted by remember(activeLesson.id) { mutableStateOf(false) }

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
            // Header Banner
            SmartStudyPageHeroBanner(
                title = localized(
                    lang,
                    "उन्नत डिजिटल कौशल शिक्षक (16 श्रेणियाँ • 3 स्तर)",
                    "Advanced Digital Skills Teacher (16 Categories • 3 Levels)"
                ),
                subtitle = "आसान हिंदी व्याख्या + English शब्दावली • चरणबद्ध अभ्यास • आरेख एवं MCQ क्विज़",
                eyebrow = localized(lang, "कंप्यूटर एवं साइबर दक्षता", "DIGITAL SKILLS STUDIO"),
                icon = Icons.Rounded.Computer,
                trailingContent = {
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SmartStudyStatPillChip(
                            label = "$completedLessonsCount / $totalLessonsCount पूर्ण (${(progressRatio * 100).toInt()}%)",
                            icon = Icons.Rounded.CheckCircle,
                            backgroundColor = WarmYellowSoft,
                            contentColor = InkPrimary
                        )
                        LinearProgressIndicator(
                            progress = { progressRatio },
                            modifier = Modifier
                                .width(180.dp)
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = WarmYellow,
                            trackColor = PureWhite.copy(alpha = 0.25f)
                        )
                    }
                }
            )

            // Resume Learning Banner
            if (resumeLesson != null && resumeLesson.id != activeLesson.id) {
                SmartStudyCalloutBanner(
                    text = "अधूरा पाठ जारी रखें: ${resumeLesson.category.number}. ${resumeLesson.titleHi}",
                    icon = Icons.Rounded.PlayArrow,
                    backgroundColor = WarmYellowSoft,
                    borderColor = WarmYellowDeep.copy(alpha = 0.5f),
                    contentColor = InkPrimary,
                    trailingAction = {
                        Button(
                            onClick = { onSelectSkill(resumeLesson.category, resumeLesson.level) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50)
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("खोलें")
                        }
                    }
                )
            }

            // Search + Clear Filters + 16 Category Chips
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("डिजिटल कौशल या शब्द खोजें (जैसे Excel, 2FA, Email)") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("digital_skills_search")
                        )
                        if (searchQuery.isNotBlank() || selectedLevel != DigitalSkillLevel.BEGINNER) {
                            OutlinedButton(
                                onClick = {
                                    searchQuery = ""
                                    onSelectSkill(selectedCategory, DigitalSkillLevel.BEGINNER)
                                },
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("digital_skills_clear_filters")
                            ) {
                                Text("फ़िल्टर साफ़ करें")
                            }
                        }
                    }

                    Text(
                        text = "1. सीखने का स्तर चुनें (Learning Level):",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        DigitalSkillLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = selectedLevel == lvl,
                                onClick = { onSelectSkill(selectedCategory, lvl) },
                                label = { Text(lvl.labelHi) },
                                modifier = Modifier.testTag("digital_level_${lvl.name.lowercase()}")
                            )
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)
                    Text(
                        text = "2. डिजिटल श्रेणी चुनें (${matchingCategories.size} / 16 श्रेणियाँ):",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )

                    if (matchingCategories.isEmpty()) {
                        SmartStudyEmptyStateCard(
                            title = "आपकी खोज \"$searchQuery\" से कोई डिजिटल श्रेणी मेल नहीं खाई।",
                            message = "कृपया 'फ़िल्टर साफ़ करें' दबाकर सभी 16 डिजिटल कौशल श्रेणियाँ देखें।",
                            icon = Icons.Rounded.SearchOff,
                            actionLabel = "सभी 16 श्रेणियाँ दिखाएँ",
                            onActionClick = { searchQuery = "" }
                        )
                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            matchingCategories.forEach { cat ->
                                val isSelected = cat == selectedCategory
                                val catLessonId = DigitalSkillsCatalog.lessonFor(cat, selectedLevel).id
                                val isDone = catLessonId in uiState.completedDigitalSkillIds
                                Surface(
                                    color = if (isSelected) RoyalBlue else SkyBlueSoft.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(1.dp, if (isSelected) RoyalBlueDeep else DividerSubtle),
                                    modifier = Modifier
                                        .widthIn(min = 185.dp, max = 230.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable { onSelectSkill(cat, selectedLevel) }
                                        .testTag("digital_cat_${cat.id}")
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Surface(
                                                color = if (isSelected) WarmYellow else PureWhite,
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Text(
                                                    text = "#${cat.number}",
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = InkPrimary,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                            if (isDone) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = "पाठ पूर्ण",
                                                    tint = if (isSelected) WarmYellow else SuccessGreen,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = cat.titleHi,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = if (isSelected) PureWhite else RoyalBlueDeep,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = cat.titleEn,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isSelected) SkyBlueSoft else PurplePrimary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

            // Active Lesson Content Card
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "${selectedCategory.number}. ${selectedCategory.titleEn} • ${selectedLevel.badgeShort}",
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PurpleDeep,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = activeLesson.titleHi,
                                style = MaterialTheme.typography.headlineSmall,
                                color = RoyalBlueDeep,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = activeLesson.titleEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onToggleCompleted(selectedCategory, selectedLevel) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isLessonCompleted) SuccessGreen else WarmYellow,
                                contentColor = if (isLessonCompleted) PureWhite else InkPrimary
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("digital_mark_complete")
                        ) {
                            Icon(
                                imageVector = if (isLessonCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (isLessonCompleted) "पाठ पूर्ण चिह्नित ✓" else "पाठ पूर्ण चिह्नित करें",
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                onAskGyaanDigitalSkill(
                                    "${selectedCategory.titleHi} (${selectedCategory.titleEn}) सरल हिंदी में उदाहरण सहित समझाओ"
                                )
                            },
                            shape = RoundedCornerShape(50)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("GYAAN AI से पूछें")
                        }
                    }

                    // Visual Educational Diagram Canvas
                    DigitalSkillIllustrationCard(
                        diagramType = selectedCategory.diagramType,
                        captionHi = activeLesson.visualCaptionHi
                    )

                    // Easy Hindi Explanation + English Overview
                    Surface(
                        color = SkyBlueSoft.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "सरल हिंदी व्याख्या (Easy Hindi Explanation)",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlueDeep,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = activeLesson.easyExplanationHi,
                                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                                color = InkPrimary
                            )
                            Text(
                                text = "English Summary: ${activeLesson.explanationEn}",
                                style = MaterialTheme.typography.bodySmall,
                                color = PurpleDeep
                            )
                        }
                    }

                    // English Terminology
                    Text(
                        text = "महत्वपूर्ण अंग्रेज़ी शब्दावली (Important English Terminology)",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        activeLesson.terminology.forEach { term ->
                            Surface(
                                color = PurpleSoft.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, PurplePrimary.copy(alpha = 0.25f))
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                                    Text(
                                        text = term.termEn,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = PurpleDeep,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = term.meaningHi,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkPrimary
                                    )
                                }
                            }
                        }
                    }

                    // Step-by-Step Instructions
                    Surface(
                        color = SkyBlueSoft.copy(alpha = 0.28f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, DividerSubtle),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "चरणबद्ध निर्देश (Step-by-Step Instructions)",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlueDeep
                            )
                            activeLesson.stepByStepHi.forEach { step ->
                                Text("• $step", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                            }
                        }
                    }

                    // Practical Examples
                    Surface(
                        color = SuccessGreenSoft.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "व्यावहारिक उदाहरण (Practical Example)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SuccessGreen
                                )
                            }
                            activeLesson.practicalExamplesHi.forEach { ex ->
                                Text(ex, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                            }
                        }
                    }

                    // Common Mistakes
                    Surface(
                        color = ErrorRedSoft.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(18.dp))
                                Text(
                                    text = "सामान्य गलतियाँ जिनसे बचें (Common Mistakes)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ErrorRed
                                )
                            }
                            activeLesson.commonMistakesHi.forEach { mistake ->
                                Text("• $mistake", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                            }
                        }
                    }

                    // Quick Revision
                    Surface(
                        color = WarmYellowSoft,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "त्वरित पुनरावृत्ति (Quick Revision)",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            activeLesson.quickRevisionHi.forEach { rev ->
                                Text("✓ $rev", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                            }
                        }
                    }

                    // Interactive Practice Exercises
                    Surface(
                        color = PureWhite,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, DividerSubtle),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "अभ्यास कार्य (Practice Exercises)",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlueDeep
                            )
                            activeLesson.practiceExercisesHi.forEachIndexed { idx, exercise ->
                                val done = practiceChecked[idx] == true
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { practiceChecked[idx] = !done }
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = done,
                                        onCheckedChange = { practiceChecked[idx] = it }
                                    )
                                    Text(
                                        text = exercise,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = InkPrimary
                                    )
                                }
                            }
                        }
                    }

                    // Interactive 4-Option MCQ Quiz
                    HorizontalDivider(color = DividerSubtle)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Quiz, contentDescription = null, tint = PurplePrimary)
                        Text(
                            text = "डिजिटल कौशल MCQ क्विज़ (4 विकल्प व व्याख्या सहित)",
                            style = MaterialTheme.typography.titleLarge,
                            color = RoyalBlueDeep
                        )
                    }

                    val existingScore = uiState.digitalSkillQuizScores[activeLesson.id]
                    if (existingScore != null) {
                        Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "सहेजा गया क्विज़ स्कोर: $existingScore% (कम से कम 60% पर पाठ स्वतः पूर्ण माना जाता है)",
                                style = MaterialTheme.typography.labelLarge,
                                color = SuccessGreen,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    activeLesson.mcqs.forEachIndexed { qIdx, q ->
                        val picked = selectedQuizAnswers[q.id]
                        Surface(
                            color = SkyBlueSoft.copy(alpha = 0.28f),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, DividerSubtle),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "प्र${qIdx + 1}. ${q.questionHi}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = RoyalBlueDeep,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = q.questionEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )

                                q.options.forEachIndexed { optIdx, optText ->
                                    val isPicked = picked == optIdx
                                    val isRight = optIdx == q.correctOptionIndex
                                    val optBg = when {
                                        quizSubmitted && isRight -> SuccessGreenSoft
                                        quizSubmitted && isPicked && !isRight -> ErrorRedSoft
                                        isPicked -> SkyBlueSoft
                                        else -> PureWhite
                                    }
                                    Surface(
                                        color = optBg,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, if (isPicked) RoyalBlue else DividerSubtle),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable(enabled = !quizSubmitted) {
                                                selectedQuizAnswers[q.id] = optIdx
                                            }
                                            .testTag("digital_quiz_${q.id}_opt_$optIdx")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            RadioButton(
                                                selected = isPicked,
                                                enabled = !quizSubmitted,
                                                onClick = { if (!quizSubmitted) selectedQuizAnswers[q.id] = optIdx }
                                            )
                                            Text(
                                                text = "${'A' + optIdx}. $optText",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = InkPrimary,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (quizSubmitted && isRight) {
                                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                                            } else if (quizSubmitted && isPicked && !isRight) {
                                                Icon(Icons.Rounded.Close, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(18.dp))
                                            }
                                        }
                                    }
                                }

                                if (quizSubmitted) {
                                    Surface(
                                        color = PureWhite,
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, DividerSubtle),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                            Text(
                                                text = "सही उत्तर: ${'A' + q.correctOptionIndex}. ${q.options.getOrElse(q.correctOptionIndex) { "" }}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = SuccessGreen
                                            )
                                            Text(
                                                text = "व्याख्या: ${q.explanation}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = InkPrimary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    val total = activeLesson.mcqs.size
                                    val correct = activeLesson.mcqs.count { selectedQuizAnswers[it.id] == it.correctOptionIndex }
                                    val pct = if (total > 0) (correct * 100) / total else 0
                                    val wrongTopics = activeLesson.mcqs
                                        .filter { selectedQuizAnswers[it.id] != it.correctOptionIndex }
                                        .map { it.topicTag }
                                        .distinct()
                                    quizSubmitted = true
                                    onSubmitQuiz(activeLesson.id, activeLesson.titleHi, activeLesson.titleEn, pct, wrongTopics)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("digital_quiz_submit")
                            ) {
                                Text("क्विज़ सबमिट करें व जांचें", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            TextButton(
                                onClick = {
                                    selectedQuizAnswers.clear()
                                    quizSubmitted = false
                                }
                            ) {
                                Text("क्विज़ पुनः प्रयास करें")
                            }
                        }
                    }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun DigitalSkillIllustrationCard(
    diagramType: DigitalSkillDiagramType,
    captionHi: String
) {
    Surface(
        color = SkyBlueSoft.copy(alpha = 0.32f),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, RoyalBlue.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "चित्र / आरेख समझ (Visual Diagram)",
                style = MaterialTheme.typography.labelLarge,
                color = RoyalBlueDeep
            )
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
            ) {
                val w = size.width
                val h = size.height
                when (diagramType) {
                    DigitalSkillDiagramType.HARDWARE_FLOW,
                    DigitalSkillDiagramType.SEARCH_QUERY_FLOW,
                    DigitalSkillDiagramType.AI_CODING_LOOP -> {
                        val boxW = w * 0.24f
                        val boxH = h * 0.56f
                        val topY = h * 0.22f
                        val xs = listOf(w * 0.05f, w * 0.38f, w * 0.71f)
                        val colors = listOf(RoyalBlue, PurplePrimary, SuccessGreen)
                        xs.forEachIndexed { i, x ->
                            drawRoundRect(
                                color = colors[i],
                                topLeft = Offset(x, topY),
                                size = Size(boxW, boxH),
                                cornerRadius = CornerRadius(14f, 14f)
                            )
                            if (i < 2) {
                                drawLine(
                                    color = WarmYellowDeepColor,
                                    start = Offset(x + boxW + 6f, h * 0.5f),
                                    end = Offset(xs[i + 1] - 6f, h * 0.5f),
                                    strokeWidth = 6f,
                                    cap = StrokeCap.Round
                                )
                            }
                        }
                    }
                    DigitalSkillDiagramType.SPREADSHEET_GRID -> {
                        val cols = 4
                        val rows = 3
                        val cellW = (w * 0.76f) / cols
                        val cellH = (h * 0.78f) / rows
                        val startX = w * 0.12f
                        val startY = h * 0.11f
                        for (r in 0 until rows) {
                            for (c in 0 until cols) {
                                val fill = if (r == 0) RoyalBlue else if (r == 2 && c == 3) WarmYellow else PureWhite
                                drawRect(
                                    color = fill,
                                    topLeft = Offset(startX + c * cellW, startY + r * cellH),
                                    size = Size(cellW, cellH)
                                )
                                drawRect(
                                    color = RoyalBlueDeep,
                                    topLeft = Offset(startX + c * cellW, startY + r * cellH),
                                    size = Size(cellW, cellH),
                                    style = Stroke(width = 2.5f)
                                )
                            }
                        }
                    }
                    DigitalSkillDiagramType.CYBER_SHIELD_2FA,
                    DigitalSkillDiagramType.BROWSER_HTTPS,
                    DigitalSkillDiagramType.SAFE_PRIVACY_RULES -> {
                        val cx = w * 0.5f
                        val shield = Path().apply {
                            moveTo(cx, h * 0.08f)
                            lineTo(cx + w * 0.14f, h * 0.25f)
                            lineTo(cx + w * 0.11f, h * 0.70f)
                            lineTo(cx, h * 0.92f)
                            lineTo(cx - w * 0.11f, h * 0.70f)
                            lineTo(cx - w * 0.14f, h * 0.25f)
                            close()
                        }
                        drawPath(shield, color = RoyalBlue)
                        drawPath(shield, color = WarmYellow, style = Stroke(width = 5f))
                        drawCircle(color = SuccessGreen, radius = h * 0.16f, center = Offset(cx, h * 0.48f))
                    }
                    else -> {
                        // Clean Folder / Card / Device Sync visual representation
                        drawRoundRect(
                            color = RoyalBlue,
                            topLeft = Offset(w * 0.12f, h * 0.18f),
                            size = Size(w * 0.28f, h * 0.64f),
                            cornerRadius = CornerRadius(16f, 16f)
                        )
                        drawRoundRect(
                            color = WarmYellow,
                            topLeft = Offset(w * 0.44f, h * 0.26f),
                            size = Size(w * 0.44f, h * 0.48f),
                            cornerRadius = CornerRadius(16f, 16f)
                        )
                        drawCircle(
                            color = PurplePrimary,
                            radius = h * 0.16f,
                            center = Offset(w * 0.26f, h * 0.50f)
                        )
                        drawLine(
                            color = SkyBlue,
                            start = Offset(w * 0.48f, h * 0.42f),
                            end = Offset(w * 0.82f, h * 0.42f),
                            strokeWidth = 6f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = RoyalBlueDeep,
                            start = Offset(w * 0.48f, h * 0.58f),
                            end = Offset(w * 0.74f, h * 0.58f),
                            strokeWidth = 6f,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
            Text(
                text = captionHi,
                style = MaterialTheme.typography.bodySmall,
                color = RoyalBlueDeep,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

private val WarmYellowDeepColor = Color(0xFFEAB308)
