package com.example.ui.screens

import android.net.Uri
import android.speech.tts.TextToSpeech
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.VideoCall
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.model.AppLanguage
import com.example.data.model.CurriculumBoard
import com.example.data.model.EducationLevel
import com.example.data.model.EducationalReel
import com.example.data.model.ModerationStatus
import com.example.data.model.ReelCategory
import com.example.data.repository.SmartStudyCatalog
import com.example.data.repository.SubmitReelPayload
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.rounded.AutoAwesome
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PlannedBadge
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.formatRemainingMillis
import com.example.ui.components.localized
import com.example.ui.theme.AmberCoinSoft
import com.example.ui.theme.AmberCoinText
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRed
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
import kotlinx.coroutines.delay
import java.util.Locale

enum class ReelsViewMode(val label: String) {
    ALL("All Educational Reels"),
    CLASS_WISE("Class-wise Reels"),
    CHAPTER_WISE("Chapter-wise Reels"),
    SAVED("My Saved Reels")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SmartStudyReelsScreen(
    uiState: SmartStudyUiState,
    initialMode: ReelsViewMode,
    onSetFilters: (CurriculumBoard?, EducationLevel?, String?, String?) -> Unit,
    onTopicQueryChange: (String) -> Unit,
    onUnlockReel: (EducationalReel) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onReportReel: (String, String) -> Unit,
    onOpenCreatorProfile: (String) -> Unit,
    onNavigateCreateReel: () -> Unit,
    onNavigateQuizChallenge: () -> Unit,
    onNavigateHistory: () -> Unit,
    onBackToDashboard: () -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var viewMode by remember(initialMode) { mutableStateOf(initialMode) }
    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var unlockConfirmReel by remember { mutableStateOf<EducationalReel?>(null) }
    var reportReelId by remember { mutableStateOf<String?>(null) }
    var reportReason by remember { mutableStateOf("Concept inaccuracy or off-topic content") }
    var activePlayingReelId by remember { mutableStateOf<String?>(null) }
    var reelLangChoice by remember { mutableStateOf(AppLanguage.BILINGUAL) }
    var activeElapsedSec by remember { mutableIntStateOf(0) }

    // On-device Android TextToSpeech for clean Teacher/AI Voice explanation (Hindi / English, zero entertainment music)
    var ttsReady by remember { mutableStateOf(false) }
    var speakingReelId by remember { mutableStateOf<String?>(null) }
    val tts = remember(context) {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context) { status ->
            ttsReady = status == TextToSpeech.SUCCESS
        }
        instance
    }
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            nowMillis = System.currentTimeMillis()
            if (activePlayingReelId != null) {
                activeElapsedSec += 1
            }
        }
    }

    // Auto-stop playback/TTS if a 10-minute unlock session expires
    LaunchedEffect(nowMillis, uiState.reelUnlockSessions, activePlayingReelId) {
        val currentId = activePlayingReelId ?: return@LaunchedEffect
        val reel = uiState.approvedReels.firstOrNull { it.id == currentId } ?: return@LaunchedEffect
        if (reel.isLockedByPoints && uiState.activeUnlockSessionForReel(reel.id, nowMillis) == null) {
            activePlayingReelId = null
            activeElapsedSec = 0
            if (speakingReelId == currentId) {
                tts.stop()
                speakingReelId = null
            }
        }
    }

    val selectedBoard = uiState.reelsFilterBoard
    val selectedLevel = when (viewMode) {
        ReelsViewMode.CLASS_WISE -> uiState.reelsFilterLevel ?: uiState.selectedLevel
        else -> uiState.reelsFilterLevel
    }
    val selectedSubject = uiState.reelsFilterSubject
    val selectedChapterId = when (viewMode) {
        ReelsViewMode.CHAPTER_WISE -> uiState.reelsFilterChapterId ?: uiState.activeChapter.id
        else -> uiState.reelsFilterChapterId
    }

    val filteredReels = remember(
        uiState.approvedReels,
        viewMode,
        selectedBoard,
        selectedLevel,
        selectedSubject,
        selectedChapterId,
        uiState.reelsTopicQuery,
        uiState.bookmarkedReelIds
    ) {
        val q = uiState.reelsTopicQuery.trim()
        uiState.approvedReels.filter { reel ->
            val modeMatch = if (viewMode == ReelsViewMode.SAVED) reel.id in uiState.bookmarkedReelIds else true
            val boardMatch = selectedBoard == null || reel.board == selectedBoard
            val levelMatch = selectedLevel == null || reel.educationLevel == selectedLevel
            val subjectMatch = selectedSubject == null || reel.subject.equals(selectedSubject, ignoreCase = true)
            val chapterMatch = selectedChapterId == null || reel.chapterId == selectedChapterId
            val topicMatch = q.isBlank() ||
                reel.title.contains(q, ignoreCase = true) ||
                reel.topic.contains(q, ignoreCase = true) ||
                reel.chapterTitle.contains(q, ignoreCase = true) ||
                reel.description.contains(q, ignoreCase = true)
            modeMatch && boardMatch && levelMatch && subjectMatch && chapterMatch && topicMatch
        }
    }

    val activeAnySession = uiState.reelUnlockSessions
        .filter { it.expiresAtMillis > nowMillis }
        .maxByOrNull { it.expiresAtMillis }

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
                eyebrow = "100% STUDY REELS",
                title = localized(uiState.currentLanguage, "स्मार्ट स्टडी रील्स (Educational Reels)", "Smart Study Reels"),
                subtitle = "100% Study-Focused Short Concept Videos (60–90s) • Zero Entertainment / Filmi Songs",
                icon = Icons.Rounded.School,
                trailingContent = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SmartStudyStatPillChip(
                            label = if (uiState.isOwnerUnlimitedMode) "∞ T Points (Owner)" else "T Points: ${uiState.quizPointBalance} T Pts",
                            icon = Icons.Rounded.AutoAwesome,
                            backgroundColor = WarmYellow,
                            contentColor = InkPrimary
                        )
                        OutlinedButton(
                            onClick = {
                                tts.stop()
                                speakingReelId = null
                                onBackToDashboard()
                            },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.55f)),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("reels_back_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Back")
                        }
                    }
                }
            )

            // Active 10-Minute Session Limit Banner OR Rules Banner
            if (activeAnySession != null) {
                val remaining = activeAnySession.expiresAtMillis - nowMillis
                SmartStudyCalloutBanner(
                    text = "10-Minute Session Active (${activeAnySession.reelTitle}) — auto-locks when timer hits 00:00.",
                    icon = Icons.Rounded.Timer,
                    backgroundColor = SuccessGreenSoft,
                    borderColor = SuccessGreen.copy(alpha = 0.4f),
                    contentColor = SuccessGreen,
                    trailingAction = {
                        Surface(color = PureWhite, shape = RoundedCornerShape(50)) {
                            Text(
                                text = formatRemainingMillis(remaining),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.titleSmall,
                                color = SuccessGreen,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                )
            } else if (uiState.isOwnerUnlimitedMode) {
                SmartStudyCalloutBanner(
                    text = "Owner Unlimited Access सक्रिय: सभी शैक्षणिक Reels बिना T Points कटौती के अनलॉक हैं।",
                    icon = Icons.Rounded.Security,
                    backgroundColor = SuccessGreenSoft,
                    borderColor = SuccessGreen.copy(alpha = 0.4f),
                    contentColor = SuccessGreen
                )
            } else {
                SmartStudyCalloutBanner(
                    text = "लॉक्ड कॉन्सेप्ट Reels के लिए ${uiState.reelRuleConfig.pointsPerLockedReel} T Points = ${uiState.reelRuleConfig.accessDurationMinutes} मिनट। हर सत्यापित क्विज़ जीत पर +1 T Point कमाएँ।",
                    icon = Icons.Rounded.Security,
                    backgroundColor = SkyBlueSoft,
                    borderColor = RoyalBlue.copy(alpha = 0.28f),
                    contentColor = RoyalBlueDeep,
                    trailingAction = {
                        TextButton(onClick = onNavigateQuizChallenge) {
                            Text("Earn T Pts →", fontWeight = FontWeight.Bold)
                        }
                    }
                )
            }

            // Segmented Tabs + Quick Actions Row
            SmartStudySegmentedTabs(
                tabs = ReelsViewMode.entries.map { it.label },
                selectedIndex = ReelsViewMode.entries.indexOf(viewMode).coerceAtLeast(0),
                onSelectTab = { idx -> viewMode = ReelsViewMode.entries[idx] },
                testTagPrefix = "reels_mode_tab"
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(onClick = onNavigateCreateReel, shape = RoundedCornerShape(50)) {
                    Icon(Icons.Rounded.AddCircleOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Admin Upload / Review")
                }
                OutlinedButton(onClick = onNavigateHistory, shape = RoundedCornerShape(50)) {
                    Icon(Icons.Rounded.History, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Unlock History")
                }
            }

            // Explanation Voice & Language Toggle + Topic Search
            SmartStudySurfaceCard(contentPadding = PaddingValues(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Explanation Language (हिंदी / English)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            AppLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = reelLangChoice == lang,
                                    onClick = { reelLangChoice = lang },
                                    label = { Text(lang.shortLabel) }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = uiState.reelsTopicQuery,
                        onValueChange = onTopicQueryChange,
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        label = { Text("Search topic (e.g., Sky Blue, Reflection, Cyclones, Acids, Quadratic)") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reels_topic_search")
                    )

                    Text("Strict Hierarchy Filter: Board -> Class -> Subject -> Chapter", style = MaterialTheme.typography.labelMedium, color = InkSecondary)

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = selectedBoard == null,
                            onClick = { onSetFilters(null, selectedLevel, selectedSubject, selectedChapterId) },
                            label = { Text("All Boards") }
                        )
                        CurriculumBoard.entries.forEach { b ->
                            FilterChip(
                                selected = selectedBoard == b,
                                onClick = { onSetFilters(b, selectedLevel, selectedSubject, null) },
                                label = { Text(b.label) }
                            )
                        }
                    }

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = selectedLevel == null,
                            onClick = {
                                viewMode = ReelsViewMode.ALL
                                onSetFilters(selectedBoard, null, selectedSubject, null)
                            },
                            label = { Text("All Classes") }
                        )
                        SmartStudyCatalog.curriculumFocusClasses.forEach { lvl ->
                            FilterChip(
                                selected = selectedLevel == lvl,
                                onClick = {
                                    onSetFilters(selectedBoard, lvl, selectedSubject, null)
                                },
                                label = { Text(lvl.labelEn) }
                            )
                        }
                    }

                    val subjects = listOf("Science", "Mathematics", "Social Science", "English")
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = selectedSubject == null,
                            onClick = { onSetFilters(selectedBoard, selectedLevel, null, null) },
                            label = { Text("All Subjects") }
                        )
                        subjects.forEach { subj ->
                            FilterChip(
                                selected = selectedSubject == subj,
                                onClick = { onSetFilters(selectedBoard, selectedLevel, subj, null) },
                                label = { Text(subj) }
                            )
                        }
                    }

                    val matchingChapters = uiState.allAvailableChapters.filter { ch ->
                        (selectedBoard == null || ch.board == selectedBoard) &&
                            (selectedLevel == null || ch.levelId == selectedLevel.id) &&
                            (selectedSubject == null || ch.subject.equals(selectedSubject, ignoreCase = true))
                    }
                    if (matchingChapters.isNotEmpty()) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            FilterChip(
                                selected = selectedChapterId == null,
                                onClick = {
                                    if (viewMode == ReelsViewMode.CHAPTER_WISE) viewMode = ReelsViewMode.ALL
                                    onSetFilters(selectedBoard, selectedLevel, selectedSubject, null)
                                },
                                label = { Text("All Matching Chapters") }
                            )
                            matchingChapters.forEach { ch ->
                                FilterChip(
                                    selected = selectedChapterId == ch.id,
                                    onClick = { onSetFilters(selectedBoard, selectedLevel, selectedSubject, ch.id) },
                                    label = { Text("Ch ${ch.chapterNumber}: ${ch.titleEn}") }
                                )
                            }
                        }
                    }
                }

            // Strict Chapter/Class Empty State (Never show unrelated reels)
            if (filteredReels.isEmpty()) {
                SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(SkyBlueSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.School, contentDescription = null, tint = RoyalBlue, modifier = Modifier.size(26.dp))
                        }
                        Text(
                            text = "इस अध्याय या कक्षा के लिए अभी कोई शैक्षणिक Reel उपलब्ध नहीं है।",
                            style = MaterialTheme.typography.titleMedium,
                            color = RoyalBlueDeep,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "No educational reels match your selected Board / Class / Subject / Chapter filter. Reset filters or upload a verified reel for this chapter.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(onClick = {
                                viewMode = ReelsViewMode.ALL
                                onSetFilters(null, null, null, null)
                                onTopicQueryChange("")
                            }) {
                                Text("फ़िल्टर साफ़ करें / Show All")
                            }
                            Button(
                                onClick = onNavigateCreateReel,
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite)
                            ) {
                                Text("Upload Chapter Reel")
                            }
                        }
                    }
                }
            } else {
                // Vertical 9:16 Educational Reels Cards + Side-by-Side / Below Short Explanation & Key Learning
                filteredReels.forEach { reel ->
                    val activeSession = uiState.activeUnlockSessionForReel(reel.id, nowMillis)
                    val isUnlocked = !reel.isLockedByPoints || activeSession != null
                    val isPlaying = activePlayingReelId == reel.id && isUnlocked
                    val isSaved = reel.id in uiState.bookmarkedReelIds

                    SmartStudySurfaceCard(
                        cornerRadius = 22.dp,
                        elevation = 3.dp,
                        borderColor = CardBorderSubtle,
                        contentPadding = PaddingValues(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reel_card_${reel.id}")
                    ) {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            // Mobile Vertical 9:16 Video Frame
                            Box(
                                modifier = Modifier
                                    .widthIn(min = 240.dp, max = 310.dp)
                                    .aspectRatio(9f / 16f)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            colors = if (reel.isAiVideoPlaceholder) {
                                                listOf(PurpleDeep, InkPrimary)
                                            } else {
                                                listOf(RoyalBlueDeep, PurpleDeep)
                                            }
                                        )
                                    )
                            ) {
                                if (reel.isAiVideoPlaceholder) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(18.dp),
                                        verticalArrangement = Arrangement.Center,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        PlannedBadge("Coming Soon • API Required")
                                        Spacer(Modifier.height(12.dp))
                                        Text(
                                            text = reel.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = WarmYellow
                                        )
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            text = reel.description,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = PureWhite.copy(alpha = 0.9f)
                                        )
                                    }
                                } else if (!isUnlocked) {
                                    // Locked Reel Gate (2 Points = 10-Min Access)
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(18.dp),
                                        verticalArrangement = Arrangement.Center,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(Icons.Rounded.Lock, contentDescription = "Locked", tint = WarmYellow, modifier = Modifier.size(44.dp))
                                        Spacer(Modifier.height(10.dp))
                                        Text(
                                            text = "${reel.pointCost} T Points Required",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = WarmYellow,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = "${reel.educationLevel.labelEn} • ${reel.subject}\n${reel.chapterTitle}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = PureWhite.copy(alpha = 0.9f)
                                        )
                                        Spacer(Modifier.height(10.dp))
                                        Text(
                                            text = "Unlock for ${uiState.reelRuleConfig.accessDurationMinutes} minutes using T Points (Balance: ${uiState.quizPointBalance} T Pts).",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SkyBlueSoft
                                        )
                                        Spacer(Modifier.height(14.dp))
                                        Button(
                                            onClick = { unlockConfirmReel = reel },
                                            colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                            shape = RoundedCornerShape(50),
                                            modifier = Modifier.testTag("unlock_reel_${reel.id}")
                                        ) {
                                            Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Unlock (${reel.pointCost} T Pts)", fontWeight = FontWeight.Bold)
                                        }
                                        if (uiState.quizPointBalance < reel.pointCost) {
                                            TextButton(onClick = onNavigateQuizChallenge) {
                                                Text("Play Quiz (+1 T Point) →", color = WarmYellow)
                                            }
                                        }
                                    }
                                } else if (!reel.videoUri.isNullOrBlank() && isPlaying) {
                                    // Real Android VideoView for Uploaded Teacher/Admin MP4 Reels
                                    AndroidView(
                                        factory = { ctx ->
                                            VideoView(ctx).apply {
                                                setVideoURI(Uri.parse(reel.videoUri))
                                                val mc = MediaController(ctx)
                                                mc.setAnchorView(this)
                                                setMediaController(mc)
                                                setOnPreparedListener { mp ->
                                                    mp.isLooping = true
                                                    start()
                                                }
                                                setOnErrorListener { _, _, _ ->
                                                    onNotifyMessage("वीडियो चलाने में समस्या हुई। कृपया नेटवर्क या फ़ाइल जांचें।")
                                                    true
                                                }
                                            }
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    // Unlocked Educational Concept 9:16 Vertical Lesson Frame
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(16.dp),
                                        verticalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                                    Text(
                                                        text = "${reel.durationSeconds}s • 9:16",
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = InkPrimary,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                                if (activeSession != null) {
                                                    Surface(color = SuccessGreen, shape = RoundedCornerShape(50)) {
                                                        Text(
                                                            text = formatRemainingMillis(activeSession.expiresAtMillis - nowMillis),
                                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = PureWhite,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                } else {
                                                    Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(50)) {
                                                        Text(
                                                            text = "Free Concept",
                                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = SuccessGreen,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                }
                                            }
                                            Text(
                                                text = "${reel.subject} • ${reel.educationLevel.labelEn}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = WarmYellow
                                            )
                                            Text(
                                                text = reel.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = PureWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Surface(
                                            color = PureWhite.copy(alpha = 0.12f),
                                            shape = RoundedCornerShape(14.dp)
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Text(
                                                    text = "Topic: ${reel.topic}",
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = WarmYellow
                                                )
                                                Text(
                                                    text = extractLanguageSlice(reel, reelLangChoice),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = PureWhite
                                                )
                                            }
                                        }

                                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                            if (isPlaying) {
                                                val progress = (activeElapsedSec % reel.durationSeconds).toFloat() / reel.durationSeconds.coerceAtLeast(1)
                                                LinearProgressIndicator(
                                                    progress = { progress },
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .height(6.dp)
                                                        .clip(RoundedCornerShape(50)),
                                                    color = WarmYellow,
                                                    trackColor = PureWhite.copy(alpha = 0.2f)
                                                )
                                            }
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Button(
                                                    onClick = {
                                                        if (isPlaying) {
                                                            activePlayingReelId = null
                                                        } else {
                                                            activePlayingReelId = reel.id
                                                            activeElapsedSec = 0
                                                        }
                                                    },
                                                    colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                                    shape = RoundedCornerShape(50)
                                                ) {
                                                    Icon(
                                                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                                        contentDescription = if (isPlaying) "Pause reel" else "Play reel",
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                    Spacer(Modifier.width(4.dp))
                                                    Text(if (isPlaying) "Pause" else if (reel.videoUri != null) "Play Video" else "Start Lesson", fontWeight = FontWeight.Bold)
                                                }
                                                if (!reel.videoUri.isNullOrBlank()) {
                                                    Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(50)) {
                                                        Text("Video Ready", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall, color = SuccessGreen)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Educational Context Panel: Chapter, Topic, Explanation, Key Learning & Voice Explanation
                            Column(
                                modifier = Modifier
                                    .weight(1f, fill = false)
                                    .widthIn(min = 260.dp, max = 640.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = "${reel.board.label} • ${reel.educationLevel.labelEn}",
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = RoyalBlueDeep
                                            )
                                        }
                                        Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = reel.category.label,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = PurpleDeep
                                            )
                                        }
                                        if (reel.isDemoContent) {
                                            DemoDataBadge("Educational Demo")
                                        }
                                    }

                                    // Bookmark for Revision + Content Safety Report (NO Like/Share social buttons!)
                                    Row {
                                        IconButton(onClick = { onToggleBookmark(reel.id) }) {
                                            Icon(
                                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                                contentDescription = "Save for study revision",
                                                tint = RoyalBlue
                                            )
                                        }
                                        IconButton(onClick = { reportReelId = reel.id }) {
                                            Icon(Icons.Rounded.Flag, contentDescription = "Report inaccuracy", tint = InkSecondary)
                                        }
                                    }
                                }

                                Text(reel.title, style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                                Text(
                                    text = "Subject: ${reel.subject}  •  Chapter: ${reel.chapterTitle}  •  Topic: ${reel.topic}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PurplePrimary
                                )
                                Text(reel.description, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)

                                // Short Explanation & Key Takeaway (मुख्य सीख)
                                Surface(color = SkyBlueSoft.copy(alpha = 0.45f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("Short Explanation & मुख्य सीख (Key Learning)", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                                        Text(
                                            text = if (isUnlocked) {
                                                extractLanguageSlice(reel, reelLangChoice)
                                            } else {
                                                "Unlock this reel for ${reel.pointCost} T Points (${uiState.reelRuleConfig.accessDurationMinutes} min access) to view the full bilingual explanation and voice lesson."
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            color = InkPrimary
                                        )
                                    }
                                }

                                // On-Device AI/Teacher Voice Explanation (No entertainment music)
                                if (isUnlocked && !reel.isAiVideoPlaceholder) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        val isSpeakingThis = speakingReelId == reel.id
                                        OutlinedButton(
                                            onClick = {
                                                if (isSpeakingThis) {
                                                    tts.stop()
                                                    speakingReelId = null
                                                } else if (ttsReady) {
                                                    val locale = if (reelLangChoice == AppLanguage.ENGLISH) Locale.ENGLISH else Locale("hi", "IN")
                                                    tts.language = locale
                                                    val spoken = "${reel.title}. ${extractLanguageSlice(reel, reelLangChoice)}"
                                                    tts.speak(spoken, TextToSpeech.QUEUE_FLUSH, null, reel.id)
                                                    speakingReelId = reel.id
                                                } else {
                                                    onNotifyMessage("इस डिवाइस पर हिंदी/अंग्रेज़ी वॉइस (TTS) इंजन अभी तैयार नहीं है।")
                                                }
                                            },
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Icon(
                                                imageVector = if (isSpeakingThis) Icons.Rounded.Stop else Icons.Rounded.RecordVoiceOver,
                                                contentDescription = null,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(if (isSpeakingThis) "Stop Voice Explanation" else "Listen Voice Explanation (${reelLangChoice.shortLabel})")
                                        }
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Icon(Icons.Rounded.VolumeOff, contentDescription = null, tint = InkSecondary, modifier = Modifier.size(15.dp))
                                            Text("No Filmi/Entertainment Songs", style = MaterialTheme.typography.labelSmall, color = InkSecondary)
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Source: ${reel.sourceReference}", style = MaterialTheme.typography.labelSmall, color = InkSecondary, modifier = Modifier.weight(1f))
                                    TextButton(onClick = { onOpenCreatorProfile(reel.creatorUsername) }) {
                                        Icon(Icons.Rounded.School, contentDescription = null, modifier = Modifier.size(15.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text(reel.creatorDisplayName)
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

    unlockConfirmReel?.let { reel ->
        val cost = uiState.reelRuleConfig.pointsPerLockedReel
        val mins = uiState.reelRuleConfig.accessDurationMinutes
        AlertDialog(
            onDismissRequest = { unlockConfirmReel = null },
            title = { Text("Unlock Educational Reel?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Reel: ${reel.title}", fontWeight = FontWeight.Bold)
                    Text("Subject & Chapter: ${reel.subject} • ${reel.chapterTitle}", style = MaterialTheme.typography.bodySmall)
                    HorizontalDivider(color = DividerSubtle)
                    Text("Point Cost: $cost T Points")
                    Text("Your T Points Balance: ${uiState.quizPointBalance} T Pts")
                    Text("Access Duration: $mins minutes (closes automatically when timer finishes)")
                    if (uiState.quizPointBalance < cost) {
                        Text(
                            "अपर्याप्त T Points! Chapter Test (≥60%), Today's Study Quiz या Quiz Challenge से +1 T Point अर्जित करें या T Points Shop देखें।",
                            color = ErrorRed,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUnlockReel(reel)
                        unlockConfirmReel = null
                    },
                    enabled = uiState.quizPointBalance >= cost,
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite)
                ) {
                    Text("Spend $cost T Pts & Unlock ($mins min)")
                }
            },
            dismissButton = {
                TextButton(onClick = { unlockConfirmReel = null }) { Text("Cancel") }
            }
        )
    }

    reportReelId?.let { id ->
        AlertDialog(
            onDismissRequest = { reportReelId = null },
            title = { Text("Report Reel for Academic Review") },
            text = {
                OutlinedTextField(
                    value = reportReason,
                    onValueChange = { reportReason = it },
                    label = { Text("Describe issue or inaccuracy") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    onReportReel(id, reportReason.ifBlank { "Verification check requested" })
                    reportReelId = null
                }) { Text("Submit", color = ErrorRed) }
            },
            dismissButton = {
                TextButton(onClick = { reportReelId = null }) { Text("Cancel") }
            }
        )
    }
}

private fun extractLanguageSlice(reel: EducationalReel, lang: AppLanguage): String {
    val lines = reel.subtitlesPreview.lines()
    return when (lang) {
        AppLanguage.HINDI -> lines.filter { it.startsWith("हिंदी") || it.startsWith("मुख्य सीख") || !it.startsWith("English:") }
            .joinToString("\n").ifBlank { reel.subtitlesPreview }
        AppLanguage.ENGLISH -> lines.filter { it.startsWith("English:") || it.contains("Key Takeaway") }
            .joinToString("\n").ifBlank { reel.subtitlesPreview }
        AppLanguage.BILINGUAL -> reel.subtitlesPreview
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CreateReelScreen(
    uiState: SmartStudyUiState,
    onSubmitReel: (SubmitReelPayload) -> Unit,
    onModerateReel: (String, ModerationStatus) -> Unit,
    onDeleteReel: (String) -> Unit,
    onBackToReels: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(ReelCategory.SCIENCE_EXPLANATION) }
    var board by remember { mutableStateOf(uiState.selectedBoard) }
    var level by remember { mutableStateOf(uiState.selectedLevel) }
    var subject by remember { mutableStateOf("Science") }

    val matchingChapters = remember(uiState.allAvailableChapters, level, subject) {
        uiState.allAvailableChapters.filter {
            it.levelId == level.id && it.subject.equals(subject, ignoreCase = true)
        }.ifEmpty { uiState.allAvailableChapters }
    }
    var selectedChapter by remember(matchingChapters) { mutableStateOf(matchingChapters.first()) }
    var chapterMenuOpen by remember { mutableStateOf(false) }

    var topic by remember { mutableStateOf("") }
    var durationSecondsText by remember { mutableStateOf("65") }
    var subtitles by remember { mutableStateOf("") }
    var sourceReference by remember { mutableStateOf("NCERT Textbook Verified") }
    var videoUri by remember { mutableStateOf<String?>(null) }
    var lockWithPoints by remember { mutableStateOf(false) }

    val videoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            videoUri = uri.toString()
        }
    }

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
                eyebrow = "TEACHER / ADMIN STUDIO",
                title = "Admin / Teacher Reel Upload & Moderation",
                subtitle = "Upload 60–90s educational reels mapped strictly to Class, Subject & Chapter.",
                icon = Icons.Rounded.VideoCall,
                trailingContent = {
                    OutlinedButton(
                        onClick = onBackToReels,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.55f)),
                        shape = RoundedCornerShape(50)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to Reels", modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Back to Reels")
                    }
                }
            )

            // Honest AI Video Generation API Notice
            SmartStudyCalloutBanner(
                text = "AI Video Generation Status (API Required • Coming Soon): Automated AI video synthesis is NOT operational offline because generating rendered MP4 videos requires an external AI Video Generation API and cloud storage/CDN. Use the Admin/Teacher Video Upload form below to attach real educational videos right now.",
                icon = Icons.Rounded.AutoAwesome,
                backgroundColor = PurpleSoft,
                borderColor = PurplePrimary.copy(alpha = 0.35f),
                contentColor = PurpleDeep
            )

            // Upload Educational Reel Form
            SmartStudySurfaceCard(cornerRadius = 22.dp, contentPadding = PaddingValues(20.dp)) {
                    Text("Upload Verified Educational Reel (Max 90s)", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Educational Reel Title (e.g., आसमान नीला क्यों दिखता है?)") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_reel_title")
                    )

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Short Concept Explanation (No entertainment content)") },
                        minLines = 2,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_reel_description")
                    )

                    Text("Educational Category", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ReelCategory.entries.filter { it != ReelCategory.AI_VIDEO_PLANNED }.forEach { cat ->
                            FilterChip(
                                selected = category == cat,
                                onClick = { category = cat },
                                label = { Text(cat.label) }
                            )
                        }
                    }

                    Text("Board & Class", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CurriculumBoard.entries.forEach { b ->
                            FilterChip(selected = board == b, onClick = { board = b }, label = { Text(b.label) })
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SmartStudyCatalog.curriculumFocusClasses.forEach { lvl ->
                            FilterChip(selected = level == lvl, onClick = { level = lvl }, label = { Text(lvl.labelEn) })
                        }
                    }

                    Text("Subject", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Science", "Mathematics", "Social Science", "English", "Physics", "Chemistry", "Biology").forEach { subj ->
                            FilterChip(selected = subject == subj, onClick = { subject = subj }, label = { Text(subj) })
                        }
                    }

                    ExposedDropdownMenuBox(
                        expanded = chapterMenuOpen,
                        onExpandedChange = { chapterMenuOpen = !chapterMenuOpen }
                    ) {
                        OutlinedTextField(
                            value = "Ch ${selectedChapter.chapterNumber}: ${selectedChapter.titleEn}",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Target Chapter") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = chapterMenuOpen) },
                            modifier = Modifier
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = chapterMenuOpen,
                            onDismissRequest = { chapterMenuOpen = false }
                        ) {
                            matchingChapters.forEach { ch ->
                                DropdownMenuItem(
                                    text = { Text("${ch.board.label} • ${ch.subject} Ch ${ch.chapterNumber}: ${ch.titleEn}") },
                                    onClick = {
                                        selectedChapter = ch
                                        chapterMenuOpen = false
                                    }
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = topic,
                            onValueChange = { topic = it },
                            label = { Text("Topic Name") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = durationSecondsText,
                            onValueChange = { raw -> durationSecondsText = raw.filter { it.isDigit() }.take(2) },
                            label = { Text("Duration (sec ≤ 90)") },
                            singleLine = true,
                            modifier = Modifier.width(150.dp)
                        )
                    }

                    OutlinedTextField(
                        value = subtitles,
                        onValueChange = { subtitles = it },
                        label = { Text("Hindi + English Explanation & मुख्य सीख (Key Learning)") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = sourceReference,
                        onValueChange = { sourceReference = it },
                        label = { Text("Academic Verification Source (NCERT / Textbook Page)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = {
                                videoPicker.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.VideoOnly)
                                )
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("create_reel_pick_video")
                        ) {
                            Icon(Icons.Rounded.VideoCall, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (videoUri == null) "Attach Video (9:16 MP4)" else "Video Attached ✓")
                        }
                        if (videoUri != null) {
                            TextButton(onClick = { videoUri = null }) { Text("Clear Video") }
                        }
                    }

                    Button(
                        onClick = {
                            onSubmitReel(
                                SubmitReelPayload(
                                    title = title.trim(),
                                    description = description.trim(),
                                    category = category,
                                    board = board,
                                    educationLevel = level,
                                    subject = subject,
                                    chapterId = selectedChapter.id,
                                    chapterTitle = selectedChapter.titleEn,
                                    topic = topic.ifBlank { selectedChapter.topics.firstOrNull()?.titleEn ?: "Core Concept" },
                                    videoUri = videoUri,
                                    subtitlesPreview = subtitles.ifBlank { description.trim() },
                                    sourceReference = sourceReference.ifBlank { "Teacher Submitted Reference" }
                                )
                            )
                            title = ""
                            description = ""
                            topic = ""
                            subtitles = ""
                            videoUri = null
                        },
                        enabled = title.isNotBlank() && description.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_reel_submit")
                    ) {
                        Text("Submit for Academic Verification", fontWeight = FontWeight.Bold)
                    }
                }

            // Verification & Moderation Queue (Prevents unverified reels from publishing publicly)
            SmartStudySurfaceCard(cornerRadius = 22.dp, contentPadding = PaddingValues(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.Verified, contentDescription = null, tint = PurplePrimary)
                        Text("Verification & Moderation Queue (${uiState.submittedReels.size})", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    }
                    Text(
                        text = "Every uploaded reel stays in Pending Review until verified for academic accuracy and zero entertainment content (production moderation syncs via backend).",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    HorizontalDivider(color = DividerSubtle)

                    if (uiState.submittedReels.isEmpty()) {
                        Text("No uploaded reels in queue yet.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    } else {
                        uiState.submittedReels.forEach { r ->
                            Surface(color = SkyBlueSoft.copy(alpha = 0.4f), shape = RoundedCornerShape(14.dp)) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(r.title, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                            Text("${r.board.label} • ${r.educationLevel.labelEn} • ${r.subject} • ${r.durationSeconds}s", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                        }
                                        Surface(color = WarmYellowSoft, shape = RoundedCornerShape(50)) {
                                            Text(r.moderationStatus.badgeText, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp), style = MaterialTheme.typography.labelSmall)
                                        }
                                    }
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        if (r.moderationStatus != ModerationStatus.APPROVED) {
                                            Button(
                                                onClick = { onModerateReel(r.id, ModerationStatus.APPROVED) },
                                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen, contentColor = PureWhite),
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(Modifier.width(4.dp))
                                                Text("Verify & Approve")
                                            }
                                        }
                                        if (r.moderationStatus != ModerationStatus.REMOVED) {
                                            OutlinedButton(
                                                onClick = { onModerateReel(r.id, ModerationStatus.REMOVED) },
                                                shape = RoundedCornerShape(50)
                                            ) {
                                                Text("Reject / Remove", color = ErrorRed)
                                            }
                                        }
                                        IconButton(onClick = { onDeleteReel(r.id) }) {
                                            Icon(Icons.Rounded.Delete, contentDescription = "Delete submission", tint = ErrorRed)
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
fun ReelUnlockHistoryScreen(
    uiState: SmartStudyUiState,
    onUpdateRuleConfig: (pointsCost: Int, durationMinutes: Int) -> Unit,
    onOpenReels: () -> Unit,
    onOpenQuizChallenge: () -> Unit
) {
    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var editPointsCost by remember(uiState.reelRuleConfig) { mutableStateOf(uiState.reelRuleConfig.pointsPerLockedReel.toString()) }
    var editMinutes by remember(uiState.reelRuleConfig) { mutableStateOf(uiState.reelRuleConfig.accessDurationMinutes.toString()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            nowMillis = System.currentTimeMillis()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 920.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "REELS LEDGER",
                title = "Reel Unlock History & Points Ledger",
                subtitle = "Transparent log of verified Quiz Points earned and 10-minute locked Reel unlocks.",
                icon = Icons.Rounded.History,
                trailingContent = {
                    SmartStudyStatPillChip(
                        label = "${uiState.quizPointBalance} Quiz Pts",
                        icon = Icons.Rounded.AutoAwesome,
                        backgroundColor = WarmYellow,
                        contentColor = InkPrimary
                    )
                }
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onOpenReels,
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("Open Smart Study Reels")
                }
                OutlinedButton(onClick = onOpenQuizChallenge, shape = RoundedCornerShape(50)) {
                    Text("Earn Points in Quiz")
                }
            }

            // Unlock Sessions History
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                    Text("Unlocked Reel Sessions (${uiState.reelUnlockSessions.size})", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    if (uiState.reelUnlockSessions.isEmpty()) {
                        Text("No locked reels unlocked yet. Earn 2 Quiz Points to unlock any locked educational reel for 10 minutes.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    } else {
                        uiState.reelUnlockSessions.forEach { session ->
                            val isActive = session.expiresAtMillis > nowMillis
                            Surface(
                                color = if (isActive) SuccessGreenSoft else SkyBlueSoft.copy(alpha = 0.35f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(session.reelTitle, style = MaterialTheme.typography.titleSmall, color = InkPrimary)
                                        Text("-${session.pointsSpent} pts • ${session.durationMinutes} min pass", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                    }
                                    Surface(color = PureWhite, shape = RoundedCornerShape(50)) {
                                        Text(
                                            text = if (isActive) "Active ${formatRemainingMillis(session.expiresAtMillis - nowMillis)}" else "Expired",
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (isActive) SuccessGreen else InkSecondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

            // Point Transaction Ledger
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("Verified Quiz Point Ledger (${uiState.pointTransactions.size})", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                if (uiState.pointTransactions.isEmpty()) {
                    Text("No quiz point transactions recorded yet.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                } else {
                    uiState.pointTransactions.forEach { tx ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(tx.description, style = MaterialTheme.typography.bodyMedium, color = InkPrimary, modifier = Modifier.weight(1f))
                            Text(
                                text = if (tx.deltaPoints > 0) "+${tx.deltaPoints} pt" else "${tx.deltaPoints} pts",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (tx.deltaPoints > 0) SuccessGreen else ErrorRed,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        HorizontalDivider(color = DividerSubtle)
                    }
                }
            }

            // Admin Rule Configuration
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                    Text("Admin Reel Access Rule Configuration", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                    Text("Default rule: 2 Quiz Points = 1 Locked Reel = 10 Minutes Access.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = editPointsCost,
                            onValueChange = { editPointsCost = it.filter { c -> c.isDigit() }.take(2) },
                            label = { Text("Points Cost") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = editMinutes,
                            onValueChange = { editMinutes = it.filter { c -> c.isDigit() }.take(2) },
                            label = { Text("Access Minutes") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Button(
                        onClick = {
                            onUpdateRuleConfig(
                                editPointsCost.toIntOrNull() ?: 2,
                                editMinutes.toIntOrNull() ?: 10
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary, contentColor = PureWhite),
                        shape = RoundedCornerShape(50)
                    ) {
                    Text("Save Access Rule")
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
