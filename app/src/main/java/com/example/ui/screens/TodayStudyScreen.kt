package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Slideshow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Intent
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import com.example.data.model.AppLanguage
import java.io.File
import com.example.data.model.LearningLevel
import com.example.data.model.SavedAiNote
import com.example.data.model.StudyDisplayMode
import com.example.data.model.TodayGoalRequestKind
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.SmartStudyFocusTimerCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.StudyDisplayModeToggleBar
import com.example.ui.components.StudySheetPalette
import com.example.ui.components.localized
import com.example.ui.components.studySheetPaletteFor
import com.example.ui.theme.CardBorderSubtle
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TodayStudyScreen(
    uiState: SmartStudyUiState,
    onGenerateTodayPlan: (String, TodayGoalRequestKind) -> Unit,
    onSubmitQuiz: (Map<String, Int>) -> Unit,
    onClearTodaySession: () -> Unit,
    onChangeDisplayMode: (StudyDisplayMode) -> Unit,
    onSaveGeneratedNote: (Boolean) -> Unit,
    onOpenGyaanNotes: () -> Unit,
    onOpenNmmsRevision: () -> Unit,
    onExportExcelCsv: ((File?) -> Unit) -> Unit,
    onExportPptx: ((File?) -> Unit) -> Unit,
    onNotifyMessage: (String) -> Unit,
    onNotifyCopied: () -> Unit
) {
    val lang = uiState.currentLanguage
    val palette = studySheetPaletteFor(uiState.studyDisplayMode)
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current

    var studyInput by remember { mutableStateOf("") }
    var selectedKind by remember { mutableStateOf(TodayGoalRequestKind.AUTO) }
    var notesVsPptTab by remember { mutableIntStateOf(0) } // 0 = PPT Slide Deck, 1 = Structured Notes
    var currentSlideIndex by remember(uiState.todayStudySession?.id) { mutableIntStateOf(0) }

    val session = uiState.todayStudySession
    val quizAnswers = remember(session?.id) { mutableStateMapOf<String, Int>() }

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
            // Bilingual Hero Banner
            SmartStudyPageHeroBanner(
                title = "आज मैं क्या पढ़ने वाला हूं",
                subtitle = "What am I going to study today? — " + localized(
                    lang,
                    "यहाँ लिखें या चुनें कि आप आज क्या पढ़ना या अभ्यास करना चाहते हैं — क्विज़/टेस्ट (जैसे NMMS Reasoning या गणित) या अध्याय नोट्स + स्लाइड-बाय-स्लाइड PPT प्रेजेंटेशन सीधे यहीं तैयार हो जाएगा।",
                    "Tell Smart Study what you want to learn or practice today — get an interactive quiz/test (e.g., NMMS Reasoning or Math) or structured chapter notes + slide-by-slide PPT deck right inside the app."
                ),
                eyebrow = localized(lang, "आज का अध्ययन स्टूडियो", "TODAY'S STUDY STUDIO"),
                icon = Icons.Rounded.AutoAwesome,
                trailingContent = {
                    DemoDataBadge("In-App Study Studio")
                }
            )

            // Colorful vs Ink-Friendly Black & White Toggle
            StudyDisplayModeToggleBar(
                displayMode = uiState.studyDisplayMode,
                language = lang,
                onModeChange = onChangeDisplayMode
            )

            if (!palette.isBlackAndWhite) {
                SmartStudyFocusTimerCard(
                    titleHi = localized(lang, "फोकस स्टडी टाइमर (25:00 Focus Mode)", "25:00 Focus Study Timer")
                )
            }

            // Input & Preset Selector Card
            Card(
                colors = CardDefaults.cardColors(containerColor = palette.cardBg),
                border = BorderStroke(1.dp, palette.borderColor),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = localized(lang, "आज का लक्ष्य चुनें या लिखें", "Choose or Enter Today's Study Topic"),
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.headingInk
                    )

                    OutlinedTextField(
                        value = studyInput,
                        onValueChange = { studyInput = it },
                        label = { Text("आज मैं क्या पढ़ने वाला हूं / What do you want to study today?") },
                        placeholder = { Text("e.g., NMMS Reasoning quiz, Math linear equations test, or Science Force and Pressure slides") },
                        singleLine = false,
                        minLines = 2,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("today_study_input")
                    )

                    Text("Quick Picks (एक टैप में चुनें):", style = MaterialTheme.typography.labelLarge, color = palette.headingInk)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "NMMS Reasoning Quiz (MAT)" to TodayGoalRequestKind.QUIZ_TEST,
                            "Math Linear Equations Quiz" to TodayGoalRequestKind.QUIZ_TEST,
                            "Science: Force & Pressure (Notes + PPT)" to TodayGoalRequestKind.CHAPTER_NOTES_AND_PPT,
                            "Science: Light & Reflection (Notes + PPT)" to TodayGoalRequestKind.CHAPTER_NOTES_AND_PPT,
                            "Social Science: Indian Constitution (Notes + PPT)" to TodayGoalRequestKind.CHAPTER_NOTES_AND_PPT
                        ).forEach { (presetLabel, kind) ->
                            FilterChip(
                                selected = studyInput.equals(presetLabel, ignoreCase = true),
                                onClick = {
                                    studyInput = presetLabel
                                    selectedKind = kind
                                    onGenerateTodayPlan(presetLabel, kind)
                                },
                                label = { Text(presetLabel) }
                            )
                        }
                    }

                    Text("Format Preference:", style = MaterialTheme.typography.labelLarge, color = palette.headingInk)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TodayGoalRequestKind.entries.forEach { kind ->
                            FilterChip(
                                selected = selectedKind == kind,
                                onClick = { selectedKind = kind },
                                label = { Text(if (lang == AppLanguage.HINDI) kind.labelHi else kind.labelEn) }
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onGenerateTodayPlan(studyInput, selectedKind) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (palette.isBlackAndWhite) Color(0xFF0F172A) else WarmYellow,
                                contentColor = if (palette.isBlackAndWhite) PureWhite else InkPrimary
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("today_study_generate_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = localized(lang, "आज का अध्ययन शुरू करें", "Start Today's Study"),
                                fontWeight = FontWeight.Bold
                            )
                        }
                        OutlinedButton(onClick = onOpenNmmsRevision, shape = RoundedCornerShape(50)) {
                            Text("NMMS MAT+SAT Practice")
                        }
                        if (session != null) {
                            OutlinedButton(onClick = onClearTodaySession, shape = RoundedCornerShape(50)) {
                                Text("Reset")
                            }
                        }
                    }
                }
            }

            // Generated Output Section
            if (session != null) {
                if (session.resolvedKind == TodayGoalRequestKind.QUIZ_TEST) {
                    TodayInteractiveQuizCard(
                        session = session,
                        palette = palette,
                        selectedAnswers = quizAnswers,
                        onSelectOption = { qId, optIdx -> quizAnswers[qId] = optIdx },
                        onSubmit = { onSubmitQuiz(quizAnswers.toMap()) }
                    )
                } else {
                    // Chapter Notes + Slide-by-Slide PPT Deck View
                    Card(
                        colors = CardDefaults.cardColors(containerColor = palette.cardBg),
                        border = BorderStroke(1.dp, palette.borderColor),
                        shape = RoundedCornerShape(22.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(session.titleEn, style = MaterialTheme.typography.titleLarge, color = palette.headingInk)
                                    Text(session.titleHi, style = MaterialTheme.typography.bodyMedium, color = palette.mutedInk)
                                }
                                Surface(
                                    color = palette.highlightBg,
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(1.dp, palette.borderColor)
                                ) {
                                    Text(
                                        text = "${session.slides.size} Slides Ready",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.headingInk,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            if (palette.isBlackAndWhite) {
                                TabRow(selectedTabIndex = notesVsPptTab) {
                                    Tab(
                                        selected = notesVsPptTab == 0,
                                        onClick = { notesVsPptTab = 0 },
                                        icon = { Icon(Icons.Rounded.Slideshow, contentDescription = null) },
                                        text = { Text("PPT Presentation Slides") }
                                    )
                                    Tab(
                                        selected = notesVsPptTab == 1,
                                        onClick = { notesVsPptTab = 1 },
                                        icon = { Icon(Icons.Rounded.Description, contentDescription = null) },
                                        text = { Text("Chapter Study Notes") }
                                    )
                                }
                            } else {
                                SmartStudySegmentedTabs(
                                    tabs = listOf("PPT Presentation Slides", "Chapter Study Notes"),
                                    selectedIndex = notesVsPptTab,
                                    onSelectTab = { notesVsPptTab = it },
                                    testTagPrefix = "today_deck_tab"
                                )
                            }

                            if (notesVsPptTab == 0 && session.slides.isNotEmpty()) {
                                val safeIndex = currentSlideIndex.coerceIn(0, session.slides.lastIndex)
                                val slide = session.slides[safeIndex]

                                // Slide thumbnail chips
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    session.slides.forEachIndexed { idx, s ->
                                        FilterChip(
                                            selected = safeIndex == idx,
                                            onClick = { currentSlideIndex = idx },
                                            label = { Text("Slide ${s.slideNumber}") }
                                        )
                                    }
                                }

                                // Visual PPT-style Slide Frame (respects B&W or Colorful mode!)
                                Surface(
                                    color = palette.cardBg,
                                    border = BorderStroke(2.dp, palette.borderColor),
                                    shape = RoundedCornerShape(20.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column {
                                        Surface(
                                            color = palette.accentHeaderBg,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 18.dp, vertical = 14.dp),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        text = "SLIDE ${slide.slideNumber} / ${session.slides.size}",
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = palette.accentHeaderFg,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    Text(
                                                        text = slide.titleEn,
                                                        style = MaterialTheme.typography.titleLarge,
                                                        color = PureWhite
                                                    )
                                                    Text(
                                                        text = slide.titleHi,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        color = palette.accentHeaderFg
                                                    )
                                                }
                                            }
                                        }
                                        Column(
                                            modifier = Modifier.padding(18.dp),
                                            verticalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            slide.bulletPoints.forEach { bullet ->
                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    verticalAlignment = Alignment.Top
                                                ) {
                                                    Text(
                                                        text = "•",
                                                        style = MaterialTheme.typography.titleMedium,
                                                        color = palette.headingInk,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    Text(
                                                        text = bullet,
                                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                                        color = palette.bodyInk
                                                    )
                                                }
                                            }
                                            Surface(
                                                color = palette.highlightBg,
                                                border = BorderStroke(1.dp, palette.borderColor),
                                                shape = RoundedCornerShape(14.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(12.dp),
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = palette.headingInk, modifier = Modifier.size(18.dp))
                                                    Text(
                                                        text = "Key Takeaway: ${slide.keyTakeaway}",
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        color = palette.bodyInk,
                                                        fontWeight = FontWeight.Medium
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedButton(
                                        onClick = { if (safeIndex > 0) currentSlideIndex = safeIndex - 1 },
                                        enabled = safeIndex > 0,
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("ppt_prev_slide")
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Previous Slide")
                                    }
                                    Text(
                                        text = "${safeIndex + 1} / ${session.slides.size}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = palette.headingInk
                                    )
                                    Button(
                                        onClick = { if (safeIndex < session.slides.lastIndex) currentSlideIndex = safeIndex + 1 },
                                        enabled = safeIndex < session.slides.lastIndex,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = palette.buttonPrimaryBg,
                                            contentColor = palette.buttonPrimaryFg
                                        ),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("ppt_next_slide")
                                    ) {
                                        Text("Next Slide")
                                        Spacer(Modifier.width(6.dp))
                                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                                    }
                                }

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            onExportPptx { file ->
                                                if (file != null) {
                                                    try {
                                                        val uri = FileProvider.getUriForFile(
                                                            context,
                                                            "${context.packageName}.fileprovider",
                                                            file
                                                        )
                                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                            type = "application/vnd.openxmlformats-officedocument.presentationml.presentation"
                                                            putExtra(Intent.EXTRA_STREAM, uri)
                                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                        }
                                                        context.startActivity(Intent.createChooser(shareIntent, "Share / Open PPT (.pptx)"))
                                                    } catch (_: Exception) {
                                                        onNotifyMessage("PPT (.pptx) सहेजा गया (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                                    }
                                                } else {
                                                    onNotifyMessage("PPT फ़ाइल निर्यात नहीं हो सकी।")
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("today_export_pptx_button")
                                    ) {
                                        Icon(Icons.Rounded.Slideshow, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Download / Share PPT (.pptx)")
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            onExportExcelCsv { file ->
                                                if (file != null) {
                                                    try {
                                                        val uri = FileProvider.getUriForFile(
                                                            context,
                                                            "${context.packageName}.fileprovider",
                                                            file
                                                        )
                                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                            type = "text/csv"
                                                            putExtra(Intent.EXTRA_STREAM, uri)
                                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                        }
                                                        context.startActivity(Intent.createChooser(shareIntent, "Share / Open Excel (.csv)"))
                                                    } catch (_: Exception) {
                                                        onNotifyMessage("Excel (.csv) सहेजा गया (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                                    }
                                                } else {
                                                    onNotifyMessage("Excel फ़ाइल निर्यात नहीं हो सकी।")
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("today_export_excel_button")
                                    ) {
                                        Icon(Icons.Rounded.TableChart, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Export Excel (.csv)")
                                    }
                                }
                            } else if (session.summaryNote != null) {
                                TodayNoteSheetView(note = session.summaryNote, palette = palette)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { onSaveGeneratedNote(false) },
                                        colors = ButtonDefaults.buttonColors(containerColor = palette.buttonPrimaryBg, contentColor = palette.buttonPrimaryFg),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Save Notes")
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            clipboard.setText(AnnotatedString(session.summaryNote.toFormattedText()))
                                            onNotifyCopied()
                                        },
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Copy Sheet")
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            onExportExcelCsv { file ->
                                                if (file != null) {
                                                    try {
                                                        val uri = FileProvider.getUriForFile(
                                                            context,
                                                            "${context.packageName}.fileprovider",
                                                            file
                                                        )
                                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                            type = "text/csv"
                                                            putExtra(Intent.EXTRA_STREAM, uri)
                                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                        }
                                                        context.startActivity(Intent.createChooser(shareIntent, "Share / Open Excel (.csv)"))
                                                    } catch (_: Exception) {
                                                        onNotifyMessage("Excel (.csv) सहेजा गया (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                                    }
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Icon(Icons.Rounded.TableChart, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Excel (.csv)")
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            onExportPptx { file ->
                                                if (file != null) {
                                                    try {
                                                        val uri = FileProvider.getUriForFile(
                                                            context,
                                                            "${context.packageName}.fileprovider",
                                                            file
                                                        )
                                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                                            type = "application/vnd.openxmlformats-officedocument.presentationml.presentation"
                                                            putExtra(Intent.EXTRA_STREAM, uri)
                                                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                                        }
                                                        context.startActivity(Intent.createChooser(shareIntent, "Share / Open PPT (.pptx)"))
                                                    } catch (_: Exception) {
                                                        onNotifyMessage("PPT (.pptx) सहेजा गया (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                                    }
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Icon(Icons.Rounded.Slideshow, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("PPT (.pptx)")
                                    }
                                    OutlinedButton(onClick = onOpenGyaanNotes, shape = RoundedCornerShape(50)) {
                                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("PDF Export Studio")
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TodayInteractiveQuizCard(
    session: com.example.data.model.TodayStudySession,
    palette: StudySheetPalette,
    selectedAnswers: Map<String, Int>,
    onSelectOption: (String, Int) -> Unit,
    onSubmit: () -> Unit
) {
    val submitted = session.submittedAnswers
    val labels = listOf("A", "B", "C", "D")

    Card(
        colors = CardDefaults.cardColors(containerColor = palette.cardBg),
        border = BorderStroke(1.dp, palette.borderColor),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(session.titleEn, style = MaterialTheme.typography.titleLarge, color = palette.headingInk)
                    Text(session.titleHi, style = MaterialTheme.typography.bodyMedium, color = palette.mutedInk)
                }
                Icon(Icons.Rounded.Quiz, contentDescription = null, tint = palette.headingInk)
            }

            if (submitted != null) {
                val total = session.quizQuestions.size
                val correct = session.quizQuestions.count { q -> submitted[q.id] == q.correctOptionIndex }
                val unanswered = session.quizQuestions.count { q -> submitted[q.id] == null }
                val incorrect = total - correct - unanswered
                val pct = if (total > 0) (correct * 100) / total else 0

                Surface(
                    color = palette.highlightBg,
                    border = BorderStroke(1.dp, palette.borderColor),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Quiz Score: $correct / $total ($pct%)",
                            style = MaterialTheme.typography.titleLarge,
                            color = palette.headingInk,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Correct: $correct  •  Incorrect: $incorrect  •  Unanswered: $unanswered" +
                                if (pct >= 60) "  •  +1 T Point Reward!" else "",
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.bodyInk
                        )
                    }
                }
            }

            session.quizQuestions.forEachIndexed { idx, q ->
                Surface(
                    color = palette.subtleBlockBg,
                    border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.4f)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Q${idx + 1}. ${q.questionEn}",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.headingInk
                        )
                        Text(
                            text = q.questionHi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.mutedInk
                        )
                        q.options.forEachIndexed { optIdx, optText ->
                            val picked = if (submitted != null) submitted[q.id] == optIdx else selectedAnswers[q.id] == optIdx
                            val isCorrectOpt = submitted != null && optIdx == q.correctOptionIndex
                            val rowBg = when {
                                palette.isBlackAndWhite && picked -> Color(0xFFE2E8F0)
                                isCorrectOpt -> SuccessGreenSoft
                                submitted != null && picked && !isCorrectOpt -> ErrorRedSoft
                                picked -> SkyBlueSoft
                                else -> palette.cardBg
                            }
                            Surface(
                                color = rowBg,
                                border = BorderStroke(if (picked || isCorrectOpt) 1.5.dp else 1.dp, palette.borderColor.copy(alpha = 0.5f)),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(enabled = submitted == null) { onSelectOption(q.id, optIdx) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = picked,
                                        onClick = if (submitted == null) { { onSelectOption(q.id, optIdx) } } else null
                                    )
                                    Text(
                                        text = "${labels.getOrElse(optIdx) { "" }}. $optText",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = palette.bodyInk,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isCorrectOpt) {
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Correct option", tint = if (palette.isBlackAndWhite) Color.Black else SuccessGreen, modifier = Modifier.size(18.dp))
                                    } else if (submitted != null && picked && !isCorrectOpt) {
                                        Icon(Icons.Rounded.Close, contentDescription = "Incorrect choice", tint = if (palette.isBlackAndWhite) Color.Black else ErrorRed, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }

                        if (submitted != null) {
                            HorizontalDivider(color = palette.borderColor.copy(alpha = 0.35f))
                            Text(
                                text = "Answer: ${labels.getOrElse(q.correctOptionIndex) { "" }}. ${q.options.getOrElse(q.correctOptionIndex) { "" }}",
                                style = MaterialTheme.typography.labelLarge,
                                color = palette.headingInk,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Explanation: ${q.explanation}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.bodyInk
                            )
                            Text(
                                text = "Why it matters: ${q.resolvedWhyItMatters()}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.mutedInk
                            )
                        }
                    }
                }
            }

            if (submitted == null) {
                Button(
                    onClick = onSubmit,
                    colors = ButtonDefaults.buttonColors(containerColor = palette.buttonPrimaryBg, contentColor = palette.buttonPrimaryFg),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("today_quiz_submit_button")
                ) {
                    Text("Submit Today's Quiz & View Answers", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun TodayNoteSheetView(note: SavedAiNote, palette: StudySheetPalette) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        listOf(
            "1. Introduction (परिचय)" to listOf(note.introSection),
            "2. Simple Explanation (${note.learningLevel.titleEn})" to listOf(note.simpleExplanation),
            "3. Key Definitions & Formulas" to note.definitionsSection,
            "4. Important Rules & Facts" to note.rulesAndFactsSection,
            "5. Examples" to note.examplesSection,
            "6. Revision Points" to note.importantPointsSection,
            "7. Q&A" to note.qaSection.map { "${it.first}\n${it.second}" }
        ).forEach { (heading, items) ->
            if (items.isNotEmpty()) {
                Surface(
                    color = palette.subtleBlockBg,
                    border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.45f)),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(heading, style = MaterialTheme.typography.titleSmall, color = palette.headingInk, fontWeight = FontWeight.Bold)
                        items.forEach { item ->
                            Text("• $item", style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp), color = palette.bodyInk)
                        }
                    }
                }
            }
        }
    }
}
