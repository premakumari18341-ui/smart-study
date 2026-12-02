package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.PaddingValues
import com.example.data.model.MusicTrack
import com.example.data.model.ProfileVisibility
import com.example.data.model.StoryItem
import com.example.data.model.StoryStylePreset
import com.example.data.repository.CreateStoryPayload
import com.example.data.repository.SocialReelsCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PickedPhotoImage
import com.example.ui.components.PlannedBadge
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.copyPickedImageToInternalStorage
import com.example.ui.components.formatStoryExpiryRemaining
import com.example.ui.components.localized
import com.example.ui.components.shareEducationalItemSafely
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
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StoriesFeedScreen(
    uiState: SmartStudyUiState,
    onNavigateCreateStory: () -> Unit,
    onNavigateMusicSearch: () -> Unit,
    onToggleStoryLike: (String) -> Unit,
    onRecordStoryView: (String) -> Unit,
    onReportStory: (String, String) -> Unit,
    onDeleteOwnStory: (String) -> Unit,
    onBlockCreator: (String) -> Unit,
    onOpenCreatorProfile: (String) -> Unit,
    onPurgeExpired: () -> Unit
) {
    val context = LocalContext.current
    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var activeStoryDialog by remember { mutableStateOf<StoryItem?>(null) }
    var reportStoryId by remember { mutableStateOf<String?>(null) }
    var reportReason by remember { mutableStateOf("Off-topic or inappropriate content") }

    LaunchedEffect(Unit) {
        onPurgeExpired()
        while (true) {
            delay(30_000)
            nowMillis = System.currentTimeMillis()
        }
    }

    val visibleStories = remember(uiState.stories, uiState.blockedCreators, nowMillis) {
        uiState.stories.filter { story ->
            story.authorUsername !in uiState.blockedCreators &&
                story.expiresAtMillis > nowMillis &&
                (story.isOwnedByMe || story.visibility != ProfileVisibility.PRIVATE_ONLY)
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
                eyebrow = "24H STUDY STORIES",
                title = localized(uiState.currentLanguage, "स्मार्ट स्टडी स्टोरीज़ (Photo Stories)", "Smart Study Stories"),
                subtitle = "Temporary 24-hour study photo stories & revision cards. Video stories are disabled.",
                icon = Icons.Rounded.AddPhotoAlternate,
                trailingContent = {
                    Button(
                        onClick = onNavigateCreateStory,
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("stories_create_button")
                    ) {
                        Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Create Photo Story", fontWeight = FontWeight.Bold)
                    }
                }
            )

            SmartStudyCalloutBanner(
                text = "Photo-only format • Auto-expires after 24 hours • Optional royalty-free study music.",
                icon = Icons.Rounded.Schedule,
                backgroundColor = SkyBlueSoft,
                borderColor = RoyalBlue.copy(alpha = 0.25f),
                contentColor = RoyalBlueDeep,
                trailingAction = {
                    TextButton(onClick = onNavigateMusicSearch) {
                        Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Story Music", fontWeight = FontWeight.Bold)
                    }
                }
            )

            if (visibleStories.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = "No Active Stories Right Now",
                    message = "Upload a study photo, handwritten formula card, or quick revision note. Stories automatically disappear after 24 hours.",
                    icon = Icons.Rounded.AddPhotoAlternate,
                    actionLabel = "Create Photo Story",
                    onActionClick = onNavigateCreateStory
                )
            } else {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    visibleStories.forEach { story ->
                        val bgColor = Color(story.stylePreset.bgHex)
                        val fgColor = Color(story.stylePreset.textHex)
                        val remainingText = formatStoryExpiryRemaining(story.expiresAtMillis, nowMillis)

                        Card(
                            modifier = Modifier
                                .widthIn(min = 270.dp, max = 440.dp)
                                .testTag("story_card_${story.id}"),
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            shape = RoundedCornerShape(22.dp),
                            border = BorderStroke(1.dp, CardBorderSubtle),
                            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                // Story visual area (Photo OR Styled Study Card)
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(220.dp)
                                        .background(bgColor)
                                        .clickable {
                                            onRecordStoryView(story.id)
                                            activeStoryDialog = story
                                        }
                                ) {
                                    if (!story.photoUri.isNullOrBlank()) {
                                        PickedPhotoImage(
                                            photoUri = story.photoUri,
                                            contentDescription = story.caption.ifBlank { "Study photo story" },
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        ) {
                                            Text(story.caption, color = fgColor, modifier = Modifier.padding(16.dp))
                                        }
                                    } else {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(20.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = story.caption,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = fgColor,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                    }

                                    // 24h Expiry Badge
                                    Surface(
                                        color = InkPrimary.copy(alpha = 0.72f),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(10.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = WarmYellow, modifier = Modifier.size(13.dp))
                                            Text(remainingText, style = MaterialTheme.typography.labelSmall, color = PureWhite)
                                        }
                                    }

                                    if (story.isDemoContent) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopStart)
                                                .padding(10.dp)
                                        ) {
                                            DemoDataBadge("Demo Story")
                                        }
                                    }
                                }

                                Column(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(8.dp))
                                                .clickable { onOpenCreatorProfile(story.authorUsername) }
                                        ) {
                                            Text(story.authorDisplayName, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                            Text("@${story.authorUsername} • ${story.authorClassLabel}", style = MaterialTheme.typography.labelSmall, color = InkSecondary)
                                        }
                                        if (story.isOwnedByMe) {
                                            IconButton(onClick = { onDeleteOwnStory(story.id) }) {
                                                Icon(Icons.Rounded.Delete, contentDescription = "Delete my story", tint = ErrorRed)
                                            }
                                        }
                                    }

                                    if (!story.photoUri.isNullOrBlank() && story.caption.isNotBlank()) {
                                        Text(story.caption, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                                    }

                                    if (!story.musicTrackTitle.isNullOrBlank()) {
                                        Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = PurpleDeep, modifier = Modifier.size(14.dp))
                                                Text(
                                                    text = "${story.musicTrackTitle} (${story.musicSegmentStartSec}s • ${story.musicVolumePercent}%)",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = PurpleDeep
                                                )
                                            }
                                        }
                                    }

                                    HorizontalDivider(color = DividerSubtle)

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                            IconButton(onClick = { onToggleStoryLike(story.id) }) {
                                                Icon(
                                                    imageVector = if (story.isLikedByMe) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                                    contentDescription = "Like story",
                                                    tint = if (story.isLikedByMe) PurplePrimary else InkSecondary
                                                )
                                            }
                                            Text("${story.baseLikeCount}", style = MaterialTheme.typography.labelLarge, color = InkPrimary)

                                            if (story.isOwnedByMe && uiState.activeStudent?.allowStoryViewCounts != false) {
                                                Spacer(Modifier.width(8.dp))
                                                Icon(Icons.Rounded.Visibility, contentDescription = "View count", tint = InkSecondary, modifier = Modifier.size(16.dp))
                                                Text("${story.viewCount}", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                                            }
                                        }

                                        Row {
                                            IconButton(onClick = {
                                                shareEducationalItemSafely(
                                                    context = context,
                                                    chooserTitle = "Share Smart Study Story",
                                                    shareText = "Smart Study Story by ${story.authorDisplayName}: ${story.caption}"
                                                )
                                            }) {
                                                Icon(Icons.Rounded.Share, contentDescription = "Share story", tint = RoyalBlue)
                                            }
                                            if (!story.isOwnedByMe) {
                                                IconButton(onClick = { reportStoryId = story.id }) {
                                                    Icon(Icons.Rounded.Flag, contentDescription = "Report story", tint = InkSecondary)
                                                }
                                                IconButton(onClick = { onBlockCreator(story.authorUsername) }) {
                                                    Icon(Icons.Rounded.Block, contentDescription = "Block creator", tint = ErrorRed)
                                                }
                                            }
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

    activeStoryDialog?.let { st ->
        AlertDialog(
            onDismissRequest = { activeStoryDialog = null },
            title = { Text("${st.authorDisplayName} (@${st.authorUsername})") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (!st.photoUri.isNullOrBlank()) {
                        PickedPhotoImage(
                            photoUri = st.photoUri,
                            contentDescription = st.caption,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                                .clip(RoundedCornerShape(14.dp)),
                            contentScale = ContentScale.Crop
                        ) {}
                    }
                    Text(st.caption, style = MaterialTheme.typography.bodyMedium)
                    if (!st.musicTrackTitle.isNullOrBlank()) {
                        Text(
                            text = "Music Tag: ${st.musicTrackTitle} — ${st.musicArtist ?: "Royalty-Free"} (Audio streaming requires licensed provider SDK).",
                            style = MaterialTheme.typography.bodySmall,
                            color = PurpleDeep
                        )
                    }
                    Text(
                        text = "Expires automatically in ${formatStoryExpiryRemaining(st.expiresAtMillis, nowMillis)}.",
                        style = MaterialTheme.typography.labelSmall,
                        color = InkSecondary
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { activeStoryDialog = null }) { Text("Close") }
            }
        )
    }

    reportStoryId?.let { id ->
        AlertDialog(
            onDismissRequest = { reportStoryId = null },
            title = { Text("Report Story for Safety Review") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Tell our safety log why this story should be reviewed:", style = MaterialTheme.typography.bodySmall)
                    OutlinedTextField(
                        value = reportReason,
                        onValueChange = { reportReason = it },
                        label = { Text("Reason") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onReportStory(id, reportReason.ifBlank { "Safety review requested" })
                    reportStoryId = null
                }) { Text("Submit Report", color = ErrorRed) }
            },
            dismissButton = {
                TextButton(onClick = { reportStoryId = null }) { Text("Cancel") }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreateStoryScreen(
    uiState: SmartStudyUiState,
    onPickMusic: () -> Unit,
    onClearMusic: () -> Unit,
    onUpdateSegmentStart: (Int) -> Unit,
    onUpdateVolume: (Int) -> Unit,
    onCreateStory: (CreateStoryPayload) -> Unit,
    onBackToStories: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var photoUri by remember { mutableStateOf<String?>(null) }
    var caption by remember { mutableStateOf("") }
    var stylePreset by remember { mutableStateOf(StoryStylePreset.ROYAL_BLUE) }
    var visibility by remember {
        mutableStateOf(uiState.activeStudent?.storyVisibility ?: ProfileVisibility.PUBLIC_STUDENTS)
    }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                photoUri = copyPickedImageToInternalStorage(context, uri)
            }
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
            modifier = Modifier.widthIn(max = 820.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "NEW STUDY STORY",
                title = "Create Photo Story",
                subtitle = "1 photo at a time • Auto-expires in 24 hours • Video stories disabled",
                icon = Icons.Rounded.AddPhotoAlternate,
                trailingContent = {
                    OutlinedButton(
                        onClick = onBackToStories,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.55f)),
                        shape = RoundedCornerShape(50)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to Stories", modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Back to Stories")
                    }
                }
            )

            SmartStudySurfaceCard(cornerRadius = 22.dp, contentPadding = PaddingValues(20.dp)) {
                SmartStudyCalloutBanner(
                    text = "Photo Only Policy: Uses zero-permission Android Photo Picker (1 image). Video stories are intentionally disabled to keep Stories fast and lightweight.",
                    icon = Icons.Rounded.AddPhotoAlternate,
                    backgroundColor = WarmYellowSoft,
                    borderColor = WarmYellow.copy(alpha = 0.5f),
                    contentColor = InkPrimary
                )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = {
                                photoPicker.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("create_story_pick_photo")
                        ) {
                            Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(if (photoUri == null) "Select Study Photo" else "Change Photo")
                        }
                        if (photoUri != null) {
                            TextButton(onClick = { photoUri = null }) { Text("Remove Photo") }
                        }
                    }

                    if (photoUri != null) {
                        PickedPhotoImage(
                            photoUri = photoUri,
                            contentDescription = "Selected story photo preview",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(210.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        ) {}
                    }

                    OutlinedTextField(
                        value = caption,
                        onValueChange = { caption = it.take(180) },
                        label = { Text("Study Caption / Formula / Motivation (max 180 chars)") },
                        minLines = 2,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_story_caption")
                    )

                    Text("Card Style Preset", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StoryStylePreset.entries.forEach { preset ->
                            FilterChip(
                                selected = stylePreset == preset,
                                onClick = { stylePreset = preset },
                                label = { Text(preset.label) }
                            )
                        }
                    }

                    Text("Story Privacy", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ProfileVisibility.entries.forEach { vis ->
                            FilterChip(
                                selected = visibility == vis,
                                onClick = { visibility = vis },
                                label = { Text(vis.label) }
                            )
                        }
                    }

                    HorizontalDivider(color = DividerSubtle)
                    Text("Optional Background Music (Royalty-Free Sample)", style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                    val selectedTrack = uiState.selectedStoryMusic
                    if (selectedTrack == null) {
                        OutlinedButton(onClick = onPickMusic, shape = RoundedCornerShape(50)) {
                            Icon(Icons.Rounded.LibraryMusic, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Browse & Attach Story Music")
                        }
                    } else {
                        Surface(color = PurpleSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("${selectedTrack.title} • ${selectedTrack.artist}", style = MaterialTheme.typography.labelLarge, color = PurpleDeep, modifier = Modifier.weight(1f))
                                    TextButton(onClick = onClearMusic) { Text("Remove") }
                                }
                                Text("Clip Start: ${uiState.selectedMusicSegmentStartSec}s (max ${(selectedTrack.durationSeconds - 15).coerceAtLeast(0)}s)", style = MaterialTheme.typography.bodySmall)
                                Slider(
                                    value = uiState.selectedMusicSegmentStartSec.toFloat(),
                                    onValueChange = { onUpdateSegmentStart(it.toInt()) },
                                    valueRange = 0f..(selectedTrack.durationSeconds - 15).coerceAtLeast(1).toFloat()
                                )
                                Text("Music Volume: ${uiState.selectedMusicVolumePercent}%", style = MaterialTheme.typography.bodySmall)
                                Slider(
                                    value = uiState.selectedMusicVolumePercent.toFloat(),
                                    onValueChange = { onUpdateVolume(it.toInt()) },
                                    valueRange = 0f..100f
                                )
                                OutlinedButton(onClick = onPickMusic, shape = RoundedCornerShape(50)) {
                                    Text("Change Track")
                                }
                            }
                        }
                    }

                    Button(
                        onClick = {
                            onCreateStory(
                                CreateStoryPayload(
                                    photoUri = photoUri,
                                    caption = caption.trim(),
                                    stylePreset = stylePreset,
                                    musicTrack = uiState.selectedStoryMusic,
                                    musicSegmentStartSec = uiState.selectedMusicSegmentStartSec,
                                    musicVolumePercent = uiState.selectedMusicVolumePercent,
                                    visibility = visibility
                                )
                            )
                            onBackToStories()
                        },
                        enabled = photoUri != null || caption.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_story_post_button")
                    ) {
                    Text("Publish 24-Hour Photo Story", fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun StoryMusicSearchScreen(
    uiState: SmartStudyUiState,
    onSearchQueryChange: (String) -> Unit,
    onSelectTrack: (MusicTrack) -> Unit,
    onClearTrack: () -> Unit,
    onUpdateSegmentStart: (Int) -> Unit,
    onUpdateVolume: (Int) -> Unit,
    onDoneToCreateStory: () -> Unit
) {
    var previewingTrackId by remember { mutableStateOf<String?>(null) }

    val filteredTracks = remember(uiState.musicSearchQuery) {
        val q = uiState.musicSearchQuery.trim()
        if (q.isBlank()) {
            SocialReelsCatalog.musicTrackCatalog
        } else {
            SocialReelsCatalog.musicTrackCatalog.filter {
                it.title.contains(q, ignoreCase = true) ||
                    it.artist.contains(q, ignoreCase = true) ||
                    it.moodTag.contains(q, ignoreCase = true)
            }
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
            modifier = Modifier.widthIn(max = 880.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SmartStudyPageHeroBanner(
                eyebrow = "CALM STUDY AUDIO",
                title = "Story Music Library",
                subtitle = "Search calm instrumental & study focus tracks for Photo Stories.",
                icon = Icons.Rounded.LibraryMusic,
                trailingContent = { PlannedBadge("Demo Catalog") }
            )

            SmartStudyCalloutBanner(
                text = "Licensing & API Disclosure: Tracks below are royalty-free sample catalog entries. Searching/streaming a live external music library requires a licensed music provider SDK and involves licensing/API quota costs. Zero unauthorized tracks or frontend API keys are included.",
                icon = Icons.Rounded.MusicNote,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellow.copy(alpha = 0.5f),
                contentColor = InkPrimary
            )

            OutlinedTextField(
                value = uiState.musicSearchQuery,
                onValueChange = onSearchQueryChange,
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                label = { Text("Search by song name, artist, or mood (e.g., Piano, Lo-Fi, Bansuri)") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("story_music_search_input")
            )

            uiState.selectedStoryMusic?.let { activeTrack ->
                SmartStudySurfaceCard(
                    containerColor = PurpleSoft,
                    borderColor = PurplePrimary.copy(alpha = 0.35f),
                    cornerRadius = 18.dp,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Selected: ${activeTrack.title}", style = MaterialTheme.typography.titleMedium, color = PurpleDeep)
                        TextButton(onClick = onClearTrack) { Text("Clear") }
                    }
                    Text("Segment Start: ${uiState.selectedMusicSegmentStartSec}s  •  Volume: ${uiState.selectedMusicVolumePercent}%", style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = uiState.selectedMusicSegmentStartSec.toFloat(),
                        onValueChange = { onUpdateSegmentStart(it.toInt()) },
                        valueRange = 0f..(activeTrack.durationSeconds - 15).coerceAtLeast(1).toFloat()
                    )
                    Slider(
                        value = uiState.selectedMusicVolumePercent.toFloat(),
                        onValueChange = { onUpdateVolume(it.toInt()) },
                        valueRange = 0f..100f
                    )
                    Button(
                        onClick = onDoneToCreateStory,
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text("Attach to Photo Story →")
                    }
                }
            }

            filteredTracks.forEach { track ->
                val isSelected = uiState.selectedStoryMusic?.id == track.id
                val isPreviewing = previewingTrackId == track.id
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isSelected) SkyBlueSoft else PureWhite),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, if (isSelected) RoyalBlue else CardBorderSubtle),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(RoyalBlueDeep),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isPreviewing) Icons.Rounded.GraphicEq else Icons.Rounded.MusicNote,
                                    contentDescription = null,
                                    tint = WarmYellow
                                )
                            }
                            Column {
                                Text(track.title, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                Text("${track.artist} • ${track.moodTag} • ${track.durationSeconds}s", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                if (isPreviewing) {
                                    Text(
                                        "Preview Indicator Active (Live audio stream awaits licensed provider SDK)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PurplePrimary
                                    )
                                }
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            IconButton(onClick = {
                                previewingTrackId = if (isPreviewing) null else track.id
                            }) {
                                Icon(
                                    imageVector = if (isPreviewing) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                    contentDescription = if (isPreviewing) "Stop preview indicator" else "Preview metadata",
                                    tint = PurplePrimary
                                )
                            }
                            Button(
                                onClick = { onSelectTrack(track) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isSelected) WarmYellow else RoyalBlue,
                                    contentColor = if (isSelected) InkPrimary else PureWhite
                                ),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(if (isSelected) "Selected" else "Select")
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
