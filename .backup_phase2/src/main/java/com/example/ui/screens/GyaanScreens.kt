package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SmartToy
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
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationLevel
import com.example.data.model.GyaanContentType
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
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
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft
import java.io.File

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GyaanAiTeacherScreen(
    uiState: SmartStudyUiState,
    onSendQuestion: (String) -> Unit,
    onClearChat: () -> Unit,
    onOpenNotesGenerator: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    val lang = uiState.currentLanguage

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1020.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Header for GYAAN (ज्ञान)
            Card(shape = RoundedCornerShape(24.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.linearGradient(listOf(RoyalBlueDeep, PurpleDeep, RoyalBlueBright))
                        )
                        .padding(20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "GYAAN (ज्ञान) • AI Teacher",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                PlannedBadge("Requires AI API")
                            }
                            Text(
                                text = localized(lang, "ज्ञान AI शिक्षक से पूछें", "Ask GYAAN (ज्ञान)"),
                                style = MaterialTheme.typography.headlineMedium,
                                color = PureWhite
                            )
                            Text(
                                text = "Designed for Hindi & English step-by-step explanations with examples, follow-ups, and honest answers—never fabricated facts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.9f)
                            )
                        }
                        Image(
                            painter = painterResource(id = R.drawable.img_ai_teacher_preview),
                            contentDescription = stringResource(id = R.string.cd_ai_preview),
                            modifier = Modifier
                                .size(86.dp)
                                .clip(RoundedCornerShape(18.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            // Quick Gyaan Suite Shortcuts
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GyaanSuiteActionChip(
                    label = "Ask Gyaan (Chat)",
                    icon = Icons.Rounded.SmartToy,
                    selected = true,
                    onClick = {}
                )
                GyaanSuiteActionChip(
                    label = "Gyaan Notes Generator",
                    icon = Icons.Rounded.Description,
                    selected = false,
                    onClick = onOpenNotesGenerator
                )
                GyaanSuiteActionChip(
                    label = "Gyaan Practice (Levels 1–4)",
                    icon = Icons.Rounded.School,
                    selected = false,
                    onClick = onOpenPractice
                )
                GyaanSuiteActionChip(
                    label = "Gyaan Quiz (Chapter Test)",
                    icon = Icons.Rounded.Quiz,
                    selected = false,
                    onClick = onOpenQuiz
                )
            }

            // Honest AI Integration Banner
            Surface(
                color = WarmYellowSoft,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.Info, contentDescription = null, tint = InkPrimary)
                    Text(
                        text = "AI Chat UI Ready: Live Gemini / AI tutoring is not connected yet (no paid API activated without your approval). Messages below preview your local session.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkPrimary
                    )
                }
            }

            // Chat History Card
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Ask Gyaan — Session History", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        IconButton(
                            onClick = onClearChat,
                            modifier = Modifier.testTag("gyaan_clear_chat")
                        ) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Clear chat history", tint = InkSecondary)
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)

                    // Starter prompts
                    Text("Sample Prompts (Hindi / English):", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "बल तथा दाब (Force & Pressure) सरल उदाहरण से समझाओ",
                            "Explain Quadratic Discriminant step by step",
                            "What is the difference between conduction and convection?"
                        ).forEach { prompt ->
                            Surface(
                                color = SkyBlueSoft,
                                shape = RoundedCornerShape(50),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable { inputText = prompt }
                            ) {
                                Text(
                                    text = prompt,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = RoyalBlueDeep
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        uiState.gyaanMessages.forEach { msg ->
                            val bg = when {
                                msg.isFromStudent -> RoyalBlue
                                msg.isSystemNotice -> PurpleSoft.copy(alpha = 0.65f)
                                else -> SkyBlueSoft
                            }
                            val fg = if (msg.isFromStudent) PureWhite else InkPrimary
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = if (msg.isFromStudent) Arrangement.End else Arrangement.Start
                            ) {
                                Surface(
                                    color = bg,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.widthIn(max = 620.dp)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = if (msg.isFromStudent) "You" else "GYAAN (ज्ञान)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (msg.isFromStudent) WarmYellow else PurpleDeep,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = msg.text,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = fg
                                        )
                                    }
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("Ask Gyaan in Hindi or English...") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("gyaan_chat_input")
                        )
                        Button(
                            onClick = {
                                if (inputText.isNotBlank()) {
                                    onSendQuestion(inputText)
                                    inputText = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = WarmYellow,
                                contentColor = InkPrimary
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("gyaan_send_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send question to Gyaan")
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun GyaanSuiteActionChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        color = if (selected) RoyalBlue else PureWhite,
        shape = RoundedCornerShape(50),
        shadowElevation = 2.dp,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) WarmYellow else RoyalBlue,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) PureWhite else RoyalBlueDeep
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun GyaanNotesGeneratorScreen(
    uiState: SmartStudyUiState,
    onSubmitRequest: (
        methodLabel: String,
        promptText: String,
        board: CurriculumBoard,
        level: EducationLevel,
        subject: String,
        chapterTitle: String,
        language: AppLanguage,
        contentType: GyaanContentType
    ) -> Unit,
    onUpdateDraft: (String) -> Unit,
    onExportPdf: ((File?) -> Unit) -> Unit
) {
    val context = LocalContext.current
    var methodTab by remember { mutableStateOf(0) } // 0 = Method A Written Prompt, 1 = Method B Normal Language Request
    var promptText by remember { mutableStateOf("") }
    var board by remember { mutableStateOf(uiState.selectedBoard) }
    var classLevel by remember { mutableStateOf(uiState.selectedLevel) }
    var subject by remember { mutableStateOf(uiState.selectedSubject) }
    var chapterTitle by remember { mutableStateOf(uiState.activeChapter.titleEn) }
    var language by remember { mutableStateOf(uiState.currentLanguage) }
    var contentType by remember { mutableStateOf(GyaanContentType.CHAPTER_NOTES) }
    var classDropdownOpen by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1020.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "GYAAN Notes Generator",
                        style = MaterialTheme.typography.headlineLarge,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "Request notes only when you want them—Gyaan never auto-generates on page open.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
                PlannedBadge("Requires AI API")
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TabRow(selectedTabIndex = methodTab) {
                        Tab(
                            selected = methodTab == 0,
                            onClick = { methodTab = 0 },
                            text = { Text("Method A: Written Prompt") }
                        )
                        Tab(
                            selected = methodTab == 1,
                            onClick = { methodTab = 1 },
                            text = { Text("Method B: Normal Language") }
                        )
                    }

                    if (methodTab == 0) {
                        OutlinedTextField(
                            value = promptText,
                            onValueChange = { promptText = it },
                            label = { Text("Custom Written Prompt") },
                            placeholder = { Text("Describe exact topics, difficulty level, and examples you want...") },
                            minLines = 3,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("gyaan_notes_prompt_input")
                        )
                    } else {
                        OutlinedTextField(
                            value = promptText,
                            onValueChange = { promptText = it },
                            label = { Text("Normal Language Request (Hindi / English)") },
                            placeholder = { Text("Example: Class 8 Science chapter 2 के आसान notes बनाओ।") },
                            minLines = 2,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("gyaan_notes_natural_input")
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(
                                "Class 8 Science chapter 2 के आसान notes बनाओ।",
                                "Class 10 Maths Quadratic Equations important MCQs बनाओ",
                                "Create short revision worksheet for Force and Pressure"
                            ).forEach { sample ->
                                FilterChip(
                                    selected = promptText == sample,
                                    onClick = { promptText = sample },
                                    label = { Text(sample) }
                                )
                            }
                        }
                    }

                    // Board, Class, Language selectors
                    Text("Board", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CurriculumBoard.entries.forEach { b ->
                            FilterChip(selected = board == b, onClick = { board = b }, label = { Text(b.label) })
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ExposedDropdownMenuBox(
                            expanded = classDropdownOpen,
                            onExpandedChange = { classDropdownOpen = !classDropdownOpen },
                            modifier = Modifier.weight(1f)
                        ) {
                            OutlinedTextField(
                                value = "${classLevel.labelEn} (${classLevel.labelHi})",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Class") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = classDropdownOpen) },
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = classDropdownOpen,
                                onDismissRequest = { classDropdownOpen = false }
                            ) {
                                EducationLevel.entries.forEach { lvl ->
                                    DropdownMenuItem(
                                        text = { Text("${lvl.labelEn} (${lvl.labelHi})") },
                                        onClick = {
                                            classLevel = lvl
                                            classDropdownOpen = false
                                        }
                                    )
                                }
                            }
                        }
                        OutlinedTextField(
                            value = chapterTitle,
                            onValueChange = { chapterTitle = it },
                            label = { Text("Chapter") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Text("Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SmartStudyCatalog.allSubjects.forEach { sub ->
                            FilterChip(selected = subject == sub, onClick = { subject = sub }, label = { Text(sub) })
                        }
                    }

                    Text("Language", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { l ->
                            FilterChip(selected = language == l, onClick = { language = l }, label = { Text(l.label) })
                        }
                    }

                    Text("Content Type (All 10 Formats)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        GyaanContentType.entries.forEach { type ->
                            FilterChip(
                                selected = contentType == type,
                                onClick = { contentType = type },
                                label = { Text(type.labelEn) }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            val label = if (methodTab == 0) "Method A (Written Prompt)" else "Method B (Normal Language Request)"
                            onSubmitRequest(label, promptText, board, classLevel, subject, chapterTitle, language, contentType)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalBlue,
                            contentColor = PureWhite
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("gyaan_generate_notes_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Prepare Request & Preview Workspace", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Preview, Edit & PDF Export Workspace
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Preview, Edit & Download PDF", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                            if (uiState.gyaanDraftRequestedLabel.isNotBlank()) {
                                Text(uiState.gyaanDraftRequestedLabel, style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                            }
                        }
                        OutlinedButton(
                            onClick = {
                                onExportPdf { file ->
                                    if (file != null) {
                                        try {
                                            val uri = FileProvider.getUriForFile(
                                                context,
                                                "${context.packageName}.fileprovider",
                                                file
                                            )
                                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                type = "application/pdf"
                                                putExtra(Intent.EXTRA_STREAM, uri)
                                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                            }
                                            context.startActivity(Intent.createChooser(shareIntent, "Share / Save Notes PDF"))
                                        } catch (_: Exception) {
                                            // File saved locally in app cache even if no external PDF viewer is installed
                                        }
                                    }
                                }
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_export_pdf_button")
                        ) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Export PDF")
                        }
                    }

                    OutlinedTextField(
                        value = uiState.gyaanDraftPreview,
                        onValueChange = onUpdateDraft,
                        label = { Text("Editable Notes Preview (Empty until you request)") },
                        placeholder = { Text("Submit a request above or type/edit your own study notes here...") },
                        minLines = 8,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("gyaan_draft_editor")
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
