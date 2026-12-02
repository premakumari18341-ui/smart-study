package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Slideshow
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationLevel
import com.example.data.model.GyaanChatSession
import com.example.data.model.GyaanContentType
import com.example.data.model.LearningLevel
import com.example.data.model.SavedAiNote
import com.example.data.model.ScholarshipOpportunity
import com.example.data.model.StudyDisplayMode
import com.example.data.model.VoiceGenderOption
import com.example.data.repository.AdvanceLearningCatalog
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.PlannedBadge
import com.example.ui.components.SmartStudyCalloutBanner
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
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft
import java.io.File

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GyaanAiTeacherScreen(
    uiState: SmartStudyUiState,
    onSendQuestion: (String) -> Unit,
    onSendFollowUp: (String) -> Unit,
    onStartNewChat: () -> Unit,
    onSelectChatSession: (GyaanChatSession) -> Unit,
    onDeleteChatSession: (String) -> Unit,
    onSelectChatLanguage: (AppLanguage) -> Unit,
    onSelectVoiceGender: (VoiceGenderOption) -> Unit,
    onDismissError: () -> Unit,
    onSelectFormGuideStep: (Int) -> Unit,
    onCloseFormGuide: () -> Unit,
    onToggleParentTalk: () -> Unit,
    onOpenNotesGenerator: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenChapterQa: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenDigitalSkills: () -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var inputText by remember { mutableStateOf("") }
    val chatLang = uiState.gyaanChatLanguage
    val activeFormScholarship = uiState.activeFormGuideScholarshipId?.let { id ->
        AdvanceLearningCatalog.scholarshipOpportunities.firstOrNull { it.id == id }
    }

    // Real On-Device TextToSpeech State (Honest device voice check — no fake voices)
    var ttsReady by remember { mutableStateOf(false) }
    var isSpeaking by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }
    var speechRate by remember { mutableFloatStateOf(1.0f) }
    var detectedFemaleVoice by remember { mutableStateOf<Voice?>(null) }
    var detectedMaleVoice by remember { mutableStateOf<Voice?>(null) }
    var lastSpokenChunkStart by remember { mutableStateOf(0) }
    var activeSpokenText by remember { mutableStateOf("") }

    val tts = remember(context) {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true
                val voices = engine?.voices.orEmpty()
                val langFiltered = voices.filter { v ->
                    v.locale?.language == "hi" || v.locale?.language == "en"
                }
                detectedFemaleVoice = langFiltered.firstOrNull { v ->
                    val n = v.name.lowercase()
                    n.contains("female") || n.contains("-f-") || n.contains("hif") ||
                        n.contains("hie") || n.contains("enc") || n.contains("sfg") || n.endsWith("f")
                }
                detectedMaleVoice = langFiltered.firstOrNull { v ->
                    val n = v.name.lowercase()
                    n.contains("male") && !n.contains("female") || n.contains("-m-") ||
                        n.contains("hid") || n.contains("end") || n.endsWith("m")
                }
            } else {
                ttsReady = false
            }
        }
        engine
    }

    LaunchedEffect(ttsReady) {
        if (ttsReady) {
            tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    isSpeaking = true
                    isPaused = false
                }

                override fun onDone(utteranceId: String?) {
                    isSpeaking = false
                    isPaused = false
                    lastSpokenChunkStart = 0
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    isSpeaking = false
                }
            })
        }
    }

    // Real SpeechRecognizer for Voice Question Input (requires RECORD_AUDIO runtime permission)
    var isListeningVoice by remember { mutableStateOf(false) }
    val sttAvailable = remember(context) { SpeechRecognizer.isRecognitionAvailable(context) }
    val speechRecognizer = remember(context) {
        if (sttAvailable) SpeechRecognizer.createSpeechRecognizer(context) else null
    }
    DisposableEffect(Unit) {
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { isListeningVoice = true }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListeningVoice = false }
            override fun onError(error: Int) {
                isListeningVoice = false
                onNotifyMessage("वॉइस पहचान अभी उपलब्ध नहीं हुई (कोड: $error)। कृपया टेक्स्ट में पूछें।")
            }
            override fun onResults(results: Bundle?) {
                isListeningVoice = false
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val spoken = matches?.firstOrNull()?.trim()
                if (!spoken.isNullOrBlank()) {
                    inputText = spoken
                }
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        onDispose {
            tts.stop()
            tts.shutdown()
            speechRecognizer?.destroy()
        }
    }

    fun startVoiceListening() {
        val sr = speechRecognizer
        if (!sttAvailable || sr == null) {
            onNotifyMessage("इस डिवाइस पर स्पीच-टू-टेक्स्ट (Speech Recognition) उपलब्ध नहीं है। टेक्स्ट चैट सक्रिय है।")
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                if (chatLang == AppLanguage.ENGLISH) "en-IN" else "hi-IN"
            )
            putExtra(RecognizerIntent.EXTRA_PROMPT, "अपना प्रश्न बोलें...")
        }
        try {
            sr.startListening(intent)
        } catch (_: Exception) {
            isListeningVoice = false
            onNotifyMessage("माइक्रोफ़ोन प्रारंभ नहीं हो सका।")
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startVoiceListening()
        } else {
            onNotifyMessage("वॉइस प्रश्न के लिए माइक्रोफ़ोन (RECORD_AUDIO) अनुमति आवश्यक है। टेक्स्ट चैट हमेशा उपलब्ध है।")
        }
    }

    fun speakGyaanReply(textToSpeak: String, fromOffset: Int = 0) {
        if (!ttsReady) {
            onNotifyMessage("इस डिवाइस पर Text-to-Speech इंजन सक्रिय नहीं है।")
            return
        }
        val cleaned = textToSpeak.trim()
        if (cleaned.isBlank()) return
        val slice = cleaned.drop(fromOffset.coerceIn(0, (cleaned.length - 1).coerceAtLeast(0)))
        activeSpokenText = cleaned
        val locale = if (chatLang == AppLanguage.ENGLISH) java.util.Locale.ENGLISH else java.util.Locale("hi", "IN")
        tts.language = locale
        tts.setSpeechRate(speechRate)
        val chosenVoice = when (uiState.selectedVoiceGender) {
            VoiceGenderOption.FEMALE -> detectedFemaleVoice
            VoiceGenderOption.MALE -> detectedMaleVoice
        }
        if (chosenVoice != null) {
            try {
                tts.voice = chosenVoice
            } catch (_: Exception) {
            }
        }
        tts.speak(slice, TextToSpeech.QUEUE_FLUSH, null, "gyaan_reply_${System.currentTimeMillis()}")
        isSpeaking = true
        isPaused = false
    }

    val latestBotMessage = uiState.gyaanMessages.lastOrNull { !it.isFromStudent }?.text.orEmpty()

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
                            FlowRow(
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "GYAAN (ज्ञान) • असीमित निःशुल्क शिक्षक",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                PlannedBadge("Local Preview • No Live AI API")
                            }
                            Text(
                                text = localized(chatLang, "ज्ञान AI एवं वॉइस शिक्षक से पूछें", "Ask GYAAN (ज्ञान) Voice Teacher"),
                                style = MaterialTheme.typography.headlineMedium,
                                color = PureWhite
                            )
                            Text(
                                text = "दोस्ताना सरल हिंदी-अंग्रेज़ी व्याख्या, मम्मी-पापा संवाद मोड (Parent Talk), डिजिटल कौशल और वॉइस वाचन।",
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
                    label = "Ask Gyaan (Unlimited Free)",
                    icon = Icons.Rounded.SmartToy,
                    selected = !uiState.isGyaanParentTalkMode,
                    onClick = { if (uiState.isGyaanParentTalkMode) onToggleParentTalk() }
                )
                GyaanSuiteActionChip(
                    label = if (uiState.isGyaanParentTalkMode) "Parent Talk सक्रिय ✓" else "मम्मी-पापा से बात करें (Parent Talk)",
                    icon = Icons.Rounded.People,
                    selected = uiState.isGyaanParentTalkMode,
                    onClick = onToggleParentTalk
                )
                GyaanSuiteActionChip(
                    label = "Notes (PDF / Excel / PPT)",
                    icon = Icons.Rounded.Description,
                    selected = false,
                    onClick = onOpenNotesGenerator
                )
                GyaanSuiteActionChip(
                    label = "Digital Skills Teacher",
                    icon = Icons.Rounded.Computer,
                    selected = false,
                    onClick = onOpenDigitalSkills
                )
                GyaanSuiteActionChip(
                    label = "Chapter Q&A",
                    icon = Icons.AutoMirrored.Rounded.HelpOutline,
                    selected = false,
                    onClick = onOpenChapterQa
                )
                GyaanSuiteActionChip(
                    label = "Practice Questions",
                    icon = Icons.Rounded.School,
                    selected = false,
                    onClick = onOpenPractice
                )
                GyaanSuiteActionChip(
                    label = "Chapter Test",
                    icon = Icons.Rounded.Quiz,
                    selected = false,
                    onClick = onOpenQuiz
                )
            }

            // Gyan AI Voice Teacher Controls Card (Real Device TextToSpeech + SpeechRecognizer)
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.RecordVoiceOver, contentDescription = null, tint = PurplePrimary)
                            Text("ज्ञान वॉइस शिक्षक नियंत्रण (Voice Teacher Controls)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                        }
                        Surface(color = if (ttsReady) SuccessGreenSoft else WarmYellowSoft, shape = RoundedCornerShape(50)) {
                            Text(
                                text = if (ttsReady) "TTS सक्रिय" else "TTS अनुपलब्ध",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (ttsReady) SuccessGreen else InkPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Female / Male Voice Selection (Strictly from real device TTS engine)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        VoiceGenderOption.entries.forEach { option ->
                            val voiceMatch = if (option == VoiceGenderOption.FEMALE) detectedFemaleVoice else detectedMaleVoice
                            FilterChip(
                                selected = uiState.selectedVoiceGender == option,
                                onClick = { onSelectVoiceGender(option) },
                                label = {
                                    Text(
                                        if (voiceMatch != null) option.labelHi else "${option.labelHi} (डिफ़ॉल्ट)"
                                    )
                                },
                                modifier = Modifier.testTag("gyaan_voice_${option.name.lowercase()}")
                            )
                        }
                    }

                    val selectedVoiceExists = if (uiState.selectedVoiceGender == VoiceGenderOption.FEMALE) {
                        detectedFemaleVoice != null
                    } else {
                        detectedMaleVoice != null
                    }
                    if (!ttsReady || !selectedVoiceExists) {
                        Text(
                            text = if (!ttsReady) {
                                "इस डिवाइस पर Speech Engine (TTS) उपलब्ध नहीं है। टेक्स्ट चैट हमेशा उपलब्ध है।"
                            } else {
                                "इस डिवाइस के Speech Engine में अलग ${uiState.selectedVoiceGender.labelHi} प्रोफ़ाइल नहीं मिली, इसलिए डिवाइस की डिफ़ॉल्ट हिंदी/अंग्रेज़ी आवाज़ उपयोग होगी।"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }

                    // Playback Controls: Play / Pause / Stop / Replay + Speed
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                if (isSpeaking && !isPaused) {
                                    tts.stop()
                                    isSpeaking = false
                                    isPaused = true
                                    lastSpokenChunkStart = (activeSpokenText.length / 2).coerceAtLeast(0)
                                } else {
                                    val offset = if (isPaused) lastSpokenChunkStart else 0
                                    speakGyaanReply(latestBotMessage, offset)
                                }
                            },
                            enabled = ttsReady && latestBotMessage.isNotBlank(),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_tts_play_pause")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking && !isPaused) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                when {
                                    isSpeaking && !isPaused -> "विराम (Pause)"
                                    isPaused -> "जारी रखें (Resume)"
                                    else -> "अंतिम उत्तर सुनें"
                                }
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                tts.stop()
                                isSpeaking = false
                                isPaused = false
                                lastSpokenChunkStart = 0
                            },
                            enabled = isSpeaking || isPaused,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_tts_stop")
                        ) {
                            Icon(Icons.Rounded.Stop, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("रोकें (Stop)")
                        }

                        OutlinedButton(
                            onClick = {
                                lastSpokenChunkStart = 0
                                speakGyaanReply(latestBotMessage, 0)
                            },
                            enabled = ttsReady && latestBotMessage.isNotBlank(),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_tts_replay")
                        ) {
                            Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("दोबारा सुनें")
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("गति (Speed):", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                        listOf(0.75f to "0.75x", 1.0f to "1.0x", 1.25f to "1.25x", 1.5f to "1.5x").forEach { (rate, label) ->
                            FilterChip(
                                selected = speechRate == rate,
                                onClick = { speechRate = rate },
                                label = { Text(label) }
                            )
                        }
                    }
                }

            // Honest AI Integration Banner + Parent Talk Status
            SmartStudyCalloutBanner(
                text = "असीमित निःशुल्क ज्ञान ट्यूटर: चैट, क्विज़ सहायता व Parent Talk पूरी तरह निःशुल्क हैं (4-स्तर सीमा हटाई गई है)। नोट: लाइव क्लाउड AI API अभी कनेक्ट नहीं है — नीचे लोकल पाठ्यक्रम आधारित दोस्ताना उत्तर दिखते हैं।",
                icon = Icons.Rounded.Info,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellowDeep.copy(alpha = 0.45f),
                contentColor = InkPrimary
            )

            if (uiState.isGyaanParentTalkMode) {
                SmartStudyCalloutBanner(
                    text = "Parent Talk Mode सक्रिय: ज्ञान अब मम्मी-पापा से सम्मानपूर्वक बात कर रहा है और वास्तविक पढ़ाई प्रगति बताता है (कोई पासवर्ड/निजी डेटा साझा नहीं)।",
                    icon = Icons.Rounded.People,
                    backgroundColor = SuccessGreenSoft,
                    borderColor = SuccessGreen.copy(alpha = 0.4f),
                    contentColor = SuccessGreen,
                    trailingAction = {
                        TextButton(onClick = onToggleParentTalk) {
                            Text("बंद करें")
                        }
                    }
                )
            }

            if (activeFormScholarship != null && activeFormScholarship.formSteps.isNotEmpty()) {
                CalmFormFillingGuideCard(
                    scholarship = activeFormScholarship,
                    stepIndex = uiState.activeFormGuideStepIndex,
                    language = chatLang,
                    onSelectStep = onSelectFormGuideStep,
                    onClose = onCloseFormGuide
                )
            }

            // Chat Workspace Card
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Study Chat Workspace", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        OutlinedButton(
                            onClick = onStartNewChat,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_new_chat")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = "Start new chat", modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("New Chat")
                        }
                    }

                    // Explicit Chat Language Selector (Hindi / English / Bilingual)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Chat Language:", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AppLanguage.entries.forEach { l ->
                                FilterChip(
                                    selected = chatLang == l,
                                    onClick = { onSelectChatLanguage(l) },
                                    label = { Text(l.shortLabel) },
                                    modifier = Modifier.testTag("gyaan_chat_lang_${l.name.lowercase()}")
                                )
                            }
                        }
                    }

                    // Local Chat History Switcher
                    if (uiState.gyaanChatSessions.isNotEmpty()) {
                        Text("Recent Chat Sessions (Saved Locally):", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            uiState.gyaanChatSessions.forEach { session ->
                                val isCurrent = session.id == uiState.activeGyaanSessionId
                                Surface(
                                    color = if (isCurrent) RoyalBlue else SkyBlueSoft,
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .clickable { onSelectChatSession(session) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = session.title,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (isCurrent) PureWhite else RoyalBlueDeep
                                        )
                                        IconButton(
                                            onClick = { onDeleteChatSession(session.id) },
                                            modifier = Modifier.size(22.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = "Delete chat session",
                                                tint = if (isCurrent) WarmYellow else InkSecondary,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)

                    // Starter prompts
                    Text("Starter Prompts (Tap to fill):", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "मम्मी-पापा से बात करें — पढ़ाई की प्रगति बताएं",
                            "MS Excel SUM फ़ॉर्मूला और शीट समझाओ",
                            "Cyber Security व OTP सुरक्षा नियम बताओ",
                            "क्या बिहार में कक्षा 8 के लिए कोई छात्रवृत्ति आने वाली है?",
                            "बल तथा दाब (Force & Pressure) सरल उदाहरण से समझाओ",
                            "Explain Quadratic Discriminant step by step",
                            "संविधान की प्रस्तावना के मुख्य शब्द समझाइए"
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

                    // Messages List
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
                                    modifier = Modifier.widthIn(max = 640.dp)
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

                    // Loading Indicator
                    if (uiState.gyaanIsLoading) {
                        Surface(color = SkyBlueSoft.copy(alpha = 0.7f), shape = RoundedCornerShape(14.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = RoyalBlue)
                                Text(
                                    text = "GYAAN is organizing a step-by-step explanation...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = RoyalBlueDeep
                                )
                            }
                        }
                    }

                    // Error State Banner
                    uiState.gyaanErrorMessage?.let { err ->
                        Surface(color = ErrorRedSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = ErrorRed)
                                    Text(err, style = MaterialTheme.typography.bodySmall, color = ErrorRed)
                                }
                                TextButton(onClick = onDismissError) { Text("Dismiss") }
                            }
                        }
                    }

                    // Follow-Up Action Chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSendFollowUp("SIMPLER") },
                            enabled = !uiState.gyaanIsLoading,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_followup_simpler")
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Explain Simpler")
                        }
                        OutlinedButton(
                            onClick = { onSendFollowUp("EXAMPLES") },
                            enabled = !uiState.gyaanIsLoading,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_followup_examples")
                        ) {
                            Text("Give Examples")
                        }
                        OutlinedButton(
                            onClick = { onSendFollowUp("KEY_POINTS") },
                            enabled = !uiState.gyaanIsLoading,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_followup_keypoints")
                        ) {
                            Text("Key Points")
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("हिंदी या अंग्रेजी में पूछें / Speak or type...") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("gyaan_chat_input")
                        )
                        OutlinedButton(
                            onClick = {
                                if (isListeningVoice) {
                                    speechRecognizer?.stopListening()
                                    isListeningVoice = false
                                } else {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.RECORD_AUDIO
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        startVoiceListening()
                                    } else {
                                        micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    }
                                }
                            },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("gyaan_mic_button")
                        ) {
                            Icon(
                                imageVector = if (isListeningVoice) Icons.Rounded.MicOff else Icons.Rounded.Mic,
                                contentDescription = if (isListeningVoice) "सुनना बंद करें" else "बोलकर प्रश्न पूछें",
                                tint = if (isListeningVoice) ErrorRed else RoyalBlueDeep
                            )
                        }
                        Button(
                            onClick = {
                                onSendQuestion(inputText)
                                if (inputText.isNotBlank()) inputText = ""
                            },
                            enabled = !uiState.gyaanIsLoading,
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
        examName: String,
        subject: String,
        chapterId: String,
        chapterTitle: String,
        topic: String,
        learningLevel: LearningLevel,
        language: AppLanguage,
        contentType: GyaanContentType,
        regenerateVariation: Boolean
    ) -> Unit,
    onUpdateDraft: (String) -> Unit,
    onSaveNote: (bookmarked: Boolean) -> Unit,
    onToggleSavedNoteBookmark: (String) -> Unit,
    onDeleteSavedNote: (String) -> Unit,
    onExportPdf: ((File?) -> Unit) -> Unit,
    onExportExcelCsv: ((File?) -> Unit) -> Unit,
    onExportPptx: ((File?) -> Unit) -> Unit,
    onChangeDisplayMode: (StudyDisplayMode) -> Unit,
    onNotifyCopied: () -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    var methodTab by remember { mutableStateOf(0) } // 0 = Prompt, 1 = Natural Language
    var readerModeTab by remember { mutableStateOf(0) } // 0 = Formatted View Notes, 1 = Edit Draft Text

    var promptText by remember { mutableStateOf("") }
    var board by remember { mutableStateOf(uiState.selectedBoard) }
    var classLevel by remember { mutableStateOf(uiState.selectedLevel) }
    var selectedExam by remember {
        mutableStateOf(
            SmartStudyCatalog.examOptions.firstOrNull { it.id == uiState.selectedExamId }
                ?: SmartStudyCatalog.examOptions.first()
        )
    }
    var subject by remember { mutableStateOf(uiState.selectedSubject) }
    var selectedChapter by remember { mutableStateOf(uiState.activeChapter) }
    var chapterTitle by remember { mutableStateOf(uiState.activeChapter.titleEn) }
    var topicText by remember { mutableStateOf(uiState.activeChapter.topics.firstOrNull()?.titleEn ?: "Core Concepts") }
    var learningLevel by remember { mutableStateOf(uiState.selectedLearningLevel) }
    var language by remember { mutableStateOf(uiState.currentLanguage) }
    var contentType by remember { mutableStateOf(GyaanContentType.CHAPTER_NOTES) }

    var classDropdownOpen by remember { mutableStateOf(false) }
    var examDropdownOpen by remember { mutableStateOf(false) }
    var chapterDropdownOpen by remember { mutableStateOf(false) }

    val matchingChapters = uiState.allAvailableChapters.filter {
        it.levelId == classLevel.id && it.subject.equals(subject, ignoreCase = true)
    }.ifEmpty {
        uiState.allAvailableChapters.filter { it.subject.equals(subject, ignoreCase = true) }
    }.ifEmpty { uiState.allAvailableChapters }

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
            SmartStudyPageHeroBanner(
                title = "GYAAN AI-Assisted Notes Studio",
                subtitle = "असीमित निःशुल्क नोट्स (4-स्तर सीमा हटाई गई) • PDF, Excel (.csv) और PowerPoint (.pptx) के रूप में सीधे सहेजें व साझा करें।",
                eyebrow = "UNLIMITED FREE NOTES STUDIO",
                icon = Icons.Rounded.AutoAwesome,
                trailingContent = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                            Text(
                                text = "असीमित निःशुल्क",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = InkPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        PlannedBadge("Local Export")
                    }
                }
            )

            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                SmartStudySegmentedTabs(
                    tabs = listOf("Structured Request", "Natural Language"),
                    selectedIndex = methodTab,
                    onSelectTab = { methodTab = it },
                    testTagPrefix = "gyaan_notes_method_tab"
                )

                    if (methodTab == 0) {
                        OutlinedTextField(
                            value = promptText,
                            onValueChange = { promptText = it },
                            label = { Text("Focus Instructions (Optional if Chapter selected)") },
                            placeholder = { Text("e.g. Focus on SI units, numerical examples, and common mistakes...") },
                            minLines = 2,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("gyaan_notes_prompt_input")
                        )
                    } else {
                        OutlinedTextField(
                            value = promptText,
                            onValueChange = { promptText = it },
                            label = { Text("Normal Language Request (Hindi / English)") },
                            placeholder = { Text("Example: Class 8 Science Force and Pressure के आसान notes बनाओ।") },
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
                                "Class 8 Force and Pressure के सरल notes बनाओ।",
                                "Class 10 Maths Quadratic Equations important formulas & Q&A",
                                "Create Level 4 exam revision sheet for Cyclones"
                            ).forEach { sample ->
                                FilterChip(
                                    selected = promptText == sample,
                                    onClick = { promptText = sample },
                                    label = { Text(sample) }
                                )
                            }
                        }
                    }

                    // Board
                    Text("Board", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CurriculumBoard.entries.forEach { b ->
                            FilterChip(selected = board == b, onClick = { board = b }, label = { Text(b.label) })
                        }
                    }

                    // Class & Exam Dropdowns (Responsive on narrow screens)
                    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                        val stackFields = maxWidth < 560.dp
                        val classPicker: @Composable (Modifier) -> Unit = { mod ->
                            ExposedDropdownMenuBox(
                                expanded = classDropdownOpen,
                                onExpandedChange = { classDropdownOpen = !classDropdownOpen },
                                modifier = mod
                            ) {
                                OutlinedTextField(
                                    value = "${classLevel.labelEn} (${classLevel.labelHi})",
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Class / Education Level") },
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
                        }
                        val examPicker: @Composable (Modifier) -> Unit = { mod ->
                            ExposedDropdownMenuBox(
                                expanded = examDropdownOpen,
                                onExpandedChange = { examDropdownOpen = !examDropdownOpen },
                                modifier = mod
                            ) {
                                OutlinedTextField(
                                    value = selectedExam.nameEn,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Exam / Course") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = examDropdownOpen) },
                                    modifier = Modifier
                                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = examDropdownOpen,
                                    onDismissRequest = { examDropdownOpen = false }
                                ) {
                                    SmartStudyCatalog.examOptions.forEach { ex ->
                                        DropdownMenuItem(
                                            text = { Text("${ex.nameEn} (${ex.categoryTag})") },
                                            onClick = {
                                                selectedExam = ex
                                                examDropdownOpen = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        if (stackFields) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                classPicker(Modifier.fillMaxWidth())
                                examPicker(Modifier.fillMaxWidth())
                            }
                        } else {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                classPicker(Modifier.weight(1f))
                                examPicker(Modifier.weight(1f))
                            }
                        }
                    }

                    Text("Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SmartStudyCatalog.allSubjects.forEach { sub ->
                            FilterChip(
                                selected = subject == sub,
                                onClick = {
                                    subject = sub
                                    val firstCh = uiState.allAvailableChapters.firstOrNull {
                                        it.levelId == classLevel.id && it.subject.equals(sub, ignoreCase = true)
                                    } ?: uiState.allAvailableChapters.firstOrNull {
                                        it.subject.equals(sub, ignoreCase = true)
                                    }
                                    if (firstCh != null) {
                                        selectedChapter = firstCh
                                        chapterTitle = firstCh.titleEn
                                        topicText = firstCh.topics.firstOrNull()?.titleEn ?: "Core Concepts"
                                    }
                                },
                                label = { Text(sub) }
                            )
                        }
                    }

                    // Chapter & Topic (Responsive)
                    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                        val stackFields = maxWidth < 560.dp
                        val chapterPicker: @Composable (Modifier) -> Unit = { mod ->
                            ExposedDropdownMenuBox(
                                expanded = chapterDropdownOpen,
                                onExpandedChange = { chapterDropdownOpen = !chapterDropdownOpen },
                                modifier = mod
                            ) {
                                OutlinedTextField(
                                    value = chapterTitle,
                                    onValueChange = { chapterTitle = it },
                                    label = { Text("Chapter") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = chapterDropdownOpen) },
                                    modifier = Modifier
                                        .menuAnchor(MenuAnchorType.PrimaryEditable)
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = chapterDropdownOpen,
                                    onDismissRequest = { chapterDropdownOpen = false }
                                ) {
                                    matchingChapters.forEach { ch ->
                                        DropdownMenuItem(
                                            text = { Text("${ch.titleEn} (${ch.titleHi})") },
                                            onClick = {
                                                selectedChapter = ch
                                                chapterTitle = ch.titleEn
                                                topicText = ch.topics.firstOrNull()?.titleEn ?: "Core Concepts"
                                                chapterDropdownOpen = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        val topicField: @Composable (Modifier) -> Unit = { mod ->
                            OutlinedTextField(
                                value = topicText,
                                onValueChange = { topicText = it },
                                label = { Text("Topic") },
                                singleLine = true,
                                modifier = mod
                            )
                        }
                        if (stackFields) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                chapterPicker(Modifier.fillMaxWidth())
                                topicField(Modifier.fillMaxWidth())
                            }
                        } else {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                chapterPicker(Modifier.weight(1f))
                                topicField(Modifier.weight(1f))
                            }
                        }
                    }

                    // Required Learning Level 1–4
                    Text("Learning Level (1–4)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        LearningLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = learningLevel == lvl,
                                onClick = { learningLevel = lvl },
                                label = { Text(lvl.titleEn) },
                                modifier = Modifier.testTag("notes_learning_level_${lvl.levelNumber}")
                            )
                        }
                    }

                    Text("Preferred Language", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { l ->
                            FilterChip(selected = language == l, onClick = { language = l }, label = { Text(l.label) })
                        }
                    }

                    Text("Format (All 10 Content Types)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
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

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                val label = if (methodTab == 0) "Structured Request" else "Natural Language Request"
                                onSubmitRequest(
                                    label,
                                    promptText,
                                    board,
                                    classLevel,
                                    selectedExam.nameEn,
                                    subject,
                                    selectedChapter.id,
                                    chapterTitle,
                                    topicText,
                                    learningLevel,
                                    language,
                                    contentType,
                                    false
                                )
                                readerModeTab = 0
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalBlue,
                                contentColor = PureWhite
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("gyaan_generate_notes_button")
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Prepare Structured Notes Preview", fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = {
                                val label = if (methodTab == 0) "Structured Request" else "Natural Language Request"
                                onSubmitRequest(
                                    label,
                                    promptText,
                                    board,
                                    classLevel,
                                    selectedExam.nameEn,
                                    subject,
                                    selectedChapter.id,
                                    chapterTitle,
                                    topicText,
                                    learningLevel,
                                    language,
                                    contentType,
                                    true
                                )
                                readerModeTab = 0
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("gyaan_regenerate_notes_button")
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("नया संस्करण (Regenerate)", fontWeight = FontWeight.SemiBold)
                        }
                    }
            }

            // View Notes, Save, Bookmark, Copy & PDF Export Card
            val notesPalette = studySheetPaletteFor(uiState.studyDisplayMode)
            Card(
                colors = CardDefaults.cardColors(containerColor = notesPalette.cardBg),
                border = BorderStroke(1.dp, notesPalette.borderColor),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StudyDisplayModeToggleBar(
                        displayMode = uiState.studyDisplayMode,
                        language = uiState.currentLanguage,
                        onModeChange = onChangeDisplayMode
                    )
                    Text("Notes Reading & Export Workspace", style = MaterialTheme.typography.titleLarge, color = notesPalette.headingInk)
                    if (uiState.gyaanDraftRequestedLabel.isNotBlank()) {
                        Text(uiState.gyaanDraftRequestedLabel, style = MaterialTheme.typography.bodySmall, color = notesPalette.mutedInk)
                    }

                    // Action Bar: Save, Bookmark, Copy, Export PDF
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onSaveNote(false) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_save_notes_button")
                        ) {
                            Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Save Notes")
                        }
                        OutlinedButton(
                            onClick = { onSaveNote(true) },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_bookmark_notes_button")
                        ) {
                            Icon(
                                imageVector = if (uiState.gyaanDraftNote?.isBookmarked == true) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Bookmark")
                        }
                        OutlinedButton(
                            onClick = {
                                val text = uiState.gyaanDraftPreview
                                if (text.isNotBlank()) {
                                    clipboard.setText(AnnotatedString(text))
                                    onNotifyCopied()
                                }
                            },
                            enabled = uiState.gyaanDraftPreview.isNotBlank(),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_copy_notes_button")
                        ) {
                            Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Copy Notes")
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
                                            onNotifyMessage("PDF फ़ाइल सहेजी गई (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                        }
                                    } else {
                                        onNotifyMessage("PDF निर्यात नहीं हो सका — कृपया पहले नोट्स सामग्री तैयार करें।")
                                    }
                                }
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_export_pdf_button")
                        ) {
                            Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Export PDF")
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
                                            context.startActivity(Intent.createChooser(shareIntent, "Share / Open Excel Sheet (.csv)"))
                                        } catch (_: Exception) {
                                            onNotifyMessage("Excel (.csv) सहेजा गया (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                        }
                                    } else {
                                        onNotifyMessage("Excel निर्यात नहीं हो सका — कृपया पहले नोट्स तैयार करें।")
                                    }
                                }
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_export_excel_button")
                        ) {
                            Icon(Icons.Rounded.TableChart, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Export Excel (.csv)")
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
                                            context.startActivity(Intent.createChooser(shareIntent, "Share / Open PowerPoint (.pptx)"))
                                        } catch (_: Exception) {
                                            onNotifyMessage("PowerPoint (.pptx) सहेजा गया (${file.name}), परंतु शेयर शीट उपलब्ध नहीं हुई।")
                                        }
                                    } else {
                                        onNotifyMessage("PPTX निर्यात नहीं हो सका — कृपया पहले नोट्स तैयार करें।")
                                    }
                                }
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("gyaan_export_pptx_button")
                        ) {
                            Icon(Icons.Rounded.Slideshow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Export PPT (.pptx)")
                        }
                    }

                    TabRow(selectedTabIndex = readerModeTab) {
                        Tab(
                            selected = readerModeTab == 0,
                            onClick = { readerModeTab = 0 },
                            text = { Text("View Notes (Clean Reader)") }
                        )
                        Tab(
                            selected = readerModeTab == 1,
                            onClick = { readerModeTab = 1 },
                            text = { Text("Edit Notes Draft") }
                        )
                    }

                    val draftNote = uiState.gyaanDraftNote
                    if (readerModeTab == 0) {
                        if (draftNote == null && uiState.gyaanDraftPreview.isBlank()) {
                            Surface(color = notesPalette.subtleBlockBg, border = BorderStroke(1.dp, notesPalette.borderColor.copy(alpha = 0.4f)), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("No notes prepared yet", style = MaterialTheme.typography.titleMedium, color = notesPalette.headingInk)
                                    Text(
                                        "Select Class, Subject, Chapter, Topic, Language & Level 1–4 above and tap 'Prepare Structured Notes Preview'.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = notesPalette.mutedInk
                                    )
                                }
                            }
                        } else if (draftNote != null) {
                            StructuredNoteReaderView(note = draftNote, palette = notesPalette)
                        } else {
                            Surface(color = notesPalette.subtleBlockBg, border = BorderStroke(1.dp, notesPalette.borderColor.copy(alpha = 0.4f)), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                                Text(uiState.gyaanDraftPreview, modifier = Modifier.padding(14.dp), style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp), color = notesPalette.bodyInk)
                            }
                        }
                    } else {
                        OutlinedTextField(
                            value = uiState.gyaanDraftPreview,
                            onValueChange = onUpdateDraft,
                            label = { Text("Editable Notes Draft") },
                            placeholder = { Text("Submit a request above or type/edit your own study notes here...") },
                            minLines = 8,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("gyaan_draft_editor")
                        )
                    }
                }
            }

            // Saved AI Notes Library Section
            if (uiState.savedAiNotes.isNotEmpty()) {
                Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(22.dp)) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Saved AI-Assisted Notes (${uiState.savedAiNotes.size})", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        uiState.savedAiNotes.forEach { saved ->
                            Surface(
                                color = SkyBlueSoft.copy(alpha = 0.38f),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, DividerSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Text(saved.title, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                        Text(
                                            text = "${saved.educationLevel.labelEn} • ${saved.subject} • ${saved.learningLevel.titleEn} • ${saved.language.shortLabel}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = InkSecondary
                                        )
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        IconButton(onClick = {
                                            onUpdateDraft(saved.toFormattedText())
                                            readerModeTab = 1
                                        }) {
                                            Icon(Icons.Rounded.Description, contentDescription = "Load saved note in editor", tint = RoyalBlue)
                                        }
                                        IconButton(onClick = { onToggleSavedNoteBookmark(saved.id) }) {
                                            Icon(
                                                imageVector = if (saved.isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                                contentDescription = "Bookmark saved note",
                                                tint = if (saved.isBookmarked) WarmYellow else InkSecondary
                                            )
                                        }
                                        IconButton(onClick = { onDeleteSavedNote(saved.id) }) {
                                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete saved note", tint = InkSecondary)
                                        }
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
private fun StructuredNoteReaderView(note: SavedAiNote, palette: StudySheetPalette) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
            color = palette.highlightBg,
            border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.45f)),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = if (palette.isBlackAndWhite) palette.headingInk else SuccessGreen, modifier = Modifier.size(18.dp))
                Text(
                    text = "${note.board.label} • ${note.educationLevel.labelEn} • ${note.examName} • ${note.learningLevel.titleEn} (Local Structured Preview — Live AI API Not Connected)",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.bodyInk
                )
            }
        }
        NoteReaderSection("1. Chapter Introduction", listOf(note.introSection), palette)
        NoteReaderSection("2. Simple Explanation (${note.learningLevel.titleEn})", listOf(note.simpleExplanation), palette)
        NoteReaderSection("3. Definitions", note.definitionsSection, palette)
        NoteReaderSection("4. Rules & Important Facts", note.rulesAndFactsSection, palette)
        NoteReaderSection("5. Examples", note.examplesSection, palette)
        NoteReaderSection("6. Important Points", note.importantPointsSection, palette)
        NoteReaderSection("7. Q&A", note.qaSection.map { "${it.first}\n${it.second}" }, palette)
        NoteReaderSection("8. Practice Questions", note.practiceSection, palette)
    }
}

@Composable
private fun NoteReaderSection(heading: String, lines: List<String>, palette: StudySheetPalette) {
    if (lines.isEmpty()) return
    Surface(
        color = palette.subtleBlockBg,
        border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(heading, style = MaterialTheme.typography.titleSmall, color = palette.headingInk, fontWeight = FontWeight.Bold)
            lines.forEach { line ->
                Text("• $line", style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp), color = palette.bodyInk)
            }
        }
    }
}

@Composable
private fun CalmFormFillingGuideCard(
    scholarship: ScholarshipOpportunity,
    stepIndex: Int,
    language: AppLanguage,
    onSelectStep: (Int) -> Unit,
    onClose: () -> Unit
) {
    val steps = scholarship.formSteps
    val safeIndex = stepIndex.coerceIn(0, (steps.size - 1).coerceAtLeast(0))
    val step = steps[safeIndex]

    Card(
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(2.dp, PurplePrimary),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("gyaan_form_guide_card")
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                        Text(
                            text = "Calm Form Guide • Step ${step.stepNumber} of ${steps.size}",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "${scholarship.titleEn} (${scholarship.titleHi})",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep
                    )
                }
                IconButton(onClick = onClose, modifier = Modifier.testTag("form_guide_close_button")) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close form filling guide", tint = InkSecondary)
                }
            }

            // Step number pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                steps.forEachIndexed { idx, item ->
                    FilterChip(
                        selected = idx == safeIndex,
                        onClick = { onSelectStep(idx) },
                        label = { Text("Step ${item.stepNumber}") }
                    )
                }
            }

            Surface(color = SkyBlueSoft.copy(alpha = 0.45f), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (language == AppLanguage.HINDI) step.titleHi else step.titleEn,
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep,
                        fontWeight = FontWeight.Bold
                    )
                    if (language == AppLanguage.BILINGUAL) {
                        Text(step.titleHi, style = MaterialTheme.typography.labelLarge, color = PurplePrimary)
                    }
                    Text(
                        text = if (language == AppLanguage.HINDI) step.explanationHi else step.explanationEn,
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkPrimary
                    )
                    if (language == AppLanguage.BILINGUAL) {
                        Text(step.explanationHi, style = MaterialTheme.typography.bodySmall, color = PurpleDeep)
                    }
                }
            }

            Surface(color = PurpleSoft.copy(alpha = 0.45f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("What to check slowly in this step:", style = MaterialTheme.typography.labelLarge, color = PurpleDeep)
                    step.fieldChecklist.forEach { item ->
                        Text("✓ $item", style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                    }
                }
            }

            Surface(color = WarmYellowSoft, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Security, contentDescription = null, tint = InkPrimary, modifier = Modifier.size(18.dp))
                    Text(
                        text = "${step.safetyTip} Official Portal: ${scholarship.officialPortalUrl}",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkPrimary
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { if (safeIndex > 0) onSelectStep(safeIndex - 1) },
                    enabled = safeIndex > 0,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("form_guide_prev_step")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Previous")
                }
                if (safeIndex < steps.lastIndex) {
                    Button(
                        onClick = { onSelectStep(safeIndex + 1) },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("form_guide_next_step")
                    ) {
                        Text("Next Step")
                        Spacer(Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                } else {
                    Button(
                        onClick = onClose,
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("form_guide_done_button")
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Done Reviewing Guide", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
