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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PlayCircleOutline
import androidx.compose.material.icons.rounded.Visibility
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.graphics.Brush
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarPreset
import com.example.data.model.CreatorPublicProfile
import com.example.data.model.DeviceType
import com.example.data.model.EducationLevel
import com.example.data.model.ProfileVisibility
import com.example.data.repository.ProfileUpdatePayload
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.StudentAvatarVisual
import com.example.ui.components.copyPickedImageToInternalStorage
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
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun StudentProfileScreen(
    uiState: SmartStudyUiState,
    onUpdateProfile: (ProfileUpdatePayload, (Boolean) -> Unit) -> Unit,
    onOpenStories: () -> Unit,
    onOpenCreateStory: () -> Unit,
    onOpenReels: () -> Unit,
    onOpenPoints: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val student = uiState.activeStudent
    var isEditing by remember { mutableStateOf(false) }

    var editName by remember(student) { mutableStateOf(student?.fullName ?: "") }
    var editDisplayName by remember(student) { mutableStateOf(student?.displayName ?: student?.fullName ?: "") }
    var editUsername by remember(student) { mutableStateOf(student?.username ?: "learner") }
    var editPhotoUri by remember(student) { mutableStateOf(student?.profilePhotoUri) }
    var editAvatarPreset by remember(student) { mutableStateOf(student?.avatarPresetId ?: AvatarPreset.BOOK_LIGHT.id) }
    var editBio by remember(student) { mutableStateOf(student?.bio ?: "") }
    var editShowClassInterests by remember(student) { mutableStateOf(student?.showClassAndInterests ?: true) }
    var editProfileVisibility by remember(student) { mutableStateOf(student?.profileVisibility ?: ProfileVisibility.PUBLIC_STUDENTS) }
    var editStoryVisibility by remember(student) { mutableStateOf(student?.storyVisibility ?: ProfileVisibility.PUBLIC_STUDENTS) }
    var editAllowStoryViews by remember(student) { mutableStateOf(student?.allowStoryViewCounts ?: true) }

    var editLevel by remember(student) { mutableStateOf(student?.educationLevel ?: uiState.selectedLevel) }
    var editState by remember(student) { mutableStateOf(student?.state ?: SmartStudyCatalog.indianStates.first()) }
    var editDistrict by remember(student) { mutableStateOf(student?.district ?: "") }
    var editLanguage by remember(student) { mutableStateOf(student?.preferredLanguage ?: uiState.currentLanguage) }
    var editSubjects by remember(student) { mutableStateOf(student?.subjects ?: setOf("Science", "Mathematics")) }
    var editExams by remember(student) { mutableStateOf(student?.examInterests ?: setOf("School & Board Exams")) }
    var editDevice by remember(student) { mutableStateOf(student?.availableDevice ?: DeviceType.SMARTPHONE) }

    var levelMenuOpen by remember { mutableStateOf(false) }
    var stateMenuOpen by remember { mutableStateOf(false) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val copied = copyPickedImageToInternalStorage(context, uri)
                editPhotoUri = copied
            }
        }
    }

    val myStories = uiState.stories.filter { it.isOwnedByMe }
    val myReels = uiState.submittedReels.filter { it.creatorUsername == student?.username }
    val storiesLikes = myStories.sumOf { it.baseLikeCount }
    val reelsLikes = myReels.sumOf {
        it.baseLikeCount + if (it.id in uiState.likedReelIds) 1 else 0
    }
    val totalLikesReceived = storiesLikes + reelsLikes
    var showLikesBreakdown by remember { mutableStateOf(false) }
    val achievementLevel = SmartStudyCatalog.levelForPoints(uiState.totalEarnedPoints + uiState.quizPointBalance * 25)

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
                eyebrow = "STUDENT IDENTITY",
                title = localized(uiState.currentLanguage, "मेरी प्रोफ़ाइल (My Profile)", "My Student Profile"),
                subtitle = "Personal learning identity, achievements, stories, reels & privacy controls.",
                icon = Icons.Rounded.AutoAwesome,
                trailingContent = {
                    Button(
                        onClick = { isEditing = !isEditing },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isEditing) PurpleSoft else WarmYellow,
                            contentColor = if (isEditing) PurpleDeep else InkPrimary
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("profile_edit_toggle")
                    ) {
                        Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isEditing) "Cancel Edit" else "Edit Profile", fontWeight = FontWeight.Bold)
                    }
                }
            )

            SmartStudyCalloutBanner(
                text = "Privacy Protection Active: Phone numbers, emails, passwords, home addresses, and exact school/location details are NEVER displayed publicly.",
                icon = Icons.Rounded.Lock,
                backgroundColor = SkyBlueSoft,
                borderColor = RoyalBlue.copy(alpha = 0.25f),
                contentColor = RoyalBlueDeep
            )

            if (!isEditing) {
                // Header Social Profile Card
                SmartStudySurfaceCard(cornerRadius = 22.dp, elevation = 3.dp, contentPadding = PaddingValues(22.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(WarmYellow, PurplePrimary, RoyalBlue)))
                                    .padding(3.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                        .background(RoyalBlueDeep)
                                ) {
                                    StudentAvatarVisual(
                                        photoUri = student?.profilePhotoUri,
                                        avatarPresetId = student?.avatarPresetId ?: AvatarPreset.BOOK_LIGHT.id,
                                        displayName = student?.displayName ?: "S",
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = student?.displayName ?: "Student (Demo Mode)",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = RoyalBlueDeep
                                    )
                                    if (student?.isDemoMode == true) {
                                        DemoDataBadge("Demo")
                                    }
                                }
                                Text(
                                    text = "@${student?.username ?: "demo_learner"}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = PurplePrimary
                                )
                                if (!student?.bio.isNullOrBlank()) {
                                    Text(
                                        text = student?.bio ?: "",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                            }
                        }

                        // Points, Achievement, Stories, Reels, Likes Metrics
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ProfileStatPill(
                                label = "Quiz Points",
                                value = "${uiState.quizPointBalance} pts",
                                bg = WarmYellowSoft,
                                fg = InkPrimary,
                                onClick = onOpenPoints
                            )
                            ProfileStatPill(
                                label = "Practice Pts",
                                value = "${uiState.totalEarnedPoints} pts",
                                bg = SkyBlueSoft,
                                fg = RoyalBlueDeep,
                                onClick = onOpenPoints
                            )
                            ProfileStatPill(
                                label = "Achievement",
                                value = achievementLevel.titleEn,
                                bg = PurpleSoft,
                                fg = PurpleDeep,
                                onClick = onOpenPoints
                            )
                            ProfileStatPill(
                                label = "My Stories",
                                value = "${myStories.size}",
                                bg = SkyBlueSoft,
                                fg = RoyalBlueDeep,
                                onClick = onOpenStories
                            )
                            ProfileStatPill(
                                label = "My Reels",
                                value = "${myReels.size}",
                                bg = PurpleSoft,
                                fg = PurpleDeep,
                                onClick = onOpenReels
                            )
                            ProfileStatPill(
                                label = "Likes",
                                value = "$totalLikesReceived",
                                bg = WarmYellowSoft,
                                fg = InkPrimary,
                                onClick = { showLikesBreakdown = true }
                            )
                        }

                        HorizontalDivider(color = DividerSubtle)

                        ProfileRow("Profile Visibility", student?.profileVisibility?.label ?: "Verified Students")
                        ProfileRow("Story Visibility", student?.storyVisibility?.label ?: "Verified Students")
                        ProfileRow(
                            "Class & Interests Visible",
                            if (student?.showClassAndInterests == true) "Visible on public card" else "Hidden from public card"
                        )
                        ProfileRow("Preferred Language", student?.preferredLanguage?.label ?: uiState.currentLanguage.label)

                        if (student?.showClassAndInterests != false) {
                            ProfileRow("Class / Level", student?.educationLevel?.labelEn ?: uiState.selectedLevel.labelEn)
                            Text("Learning Interests", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                (student?.subjects ?: emptySet()).forEach { s ->
                                    Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                        Text(s, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), style = MaterialTheme.typography.labelMedium, color = RoyalBlueDeep)
                                    }
                                }
                                (student?.examInterests ?: emptySet()).forEach { e ->
                                    Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                        Text(e, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), style = MaterialTheme.typography.labelMedium, color = PurpleDeep)
                                    }
                                }
                            }
                        }
                }

                // My Uploaded Stories & My Submitted Educational Reels Summary
                SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("My Active Photo Stories (${myStories.size})", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                            TextButton(onClick = onOpenCreateStory) { Text("+ Create Story") }
                        }
                        if (myStories.isEmpty()) {
                            Text(
                                text = "You haven't posted any active 24-hour photo story yet. Posting is always optional.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        } else {
                            myStories.forEach { st ->
                                Surface(color = SkyBlueSoft.copy(alpha = 0.5f), shape = RoundedCornerShape(12.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(onClick = onOpenStories)
                                            .padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = st.caption.ifBlank { "Photo Story" },
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = InkPrimary,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Rounded.Favorite, contentDescription = null, tint = PurplePrimary, modifier = Modifier.size(16.dp))
                                            Text("${st.baseLikeCount}", style = MaterialTheme.typography.labelMedium)
                                        }
                                    }
                                }
                            }
                        }

                        HorizontalDivider(color = DividerSubtle)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("My Submitted Educational Reels (${myReels.size})", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                            TextButton(onClick = onOpenReels) { Text("Open Reels") }
                        }
                        if (myReels.isEmpty()) {
                            Text(
                                text = "No educational reels submitted by this profile yet.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        } else {
                            myReels.forEach { r ->
                                Surface(color = PurpleSoft.copy(alpha = 0.45f), shape = RoundedCornerShape(12.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(onClick = onOpenReels)
                                            .padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                                            Icon(Icons.Rounded.PlayCircleOutline, contentDescription = null, tint = PurpleDeep)
                                            Column {
                                                Text(r.title, style = MaterialTheme.typography.labelLarge, color = InkPrimary)
                                                Text("${r.board.label} • ${r.educationLevel.labelEn} • ${r.subject}", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                            }
                                        }
                                        Surface(color = WarmYellowSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = r.moderationStatus.badgeText,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InkPrimary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                }
            } else {
                // EDIT PROFILE & PRIVACY CONTROLS
                SmartStudySurfaceCard(cornerRadius = 22.dp, contentPadding = PaddingValues(22.dp)) {
                        Text("Edit Profile, Photo & Privacy", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(RoyalBlueDeep)
                            ) {
                                StudentAvatarVisual(
                                    photoUri = editPhotoUri,
                                    avatarPresetId = editAvatarPreset,
                                    displayName = editDisplayName.ifBlank { "S" },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        photoPicker.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    },
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.testTag("profile_pick_photo_button")
                                ) {
                                    Icon(Icons.Rounded.PhotoCamera, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Choose Profile Photo")
                                }
                                if (editPhotoUri != null) {
                                    TextButton(onClick = { editPhotoUri = null }) {
                                        Text("Remove Custom Photo")
                                    }
                                }
                            }
                        }

                        Text("Or Choose Safe Avatar Badge", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AvatarPreset.entries.forEach { preset ->
                                FilterChip(
                                    selected = editAvatarPreset == preset.id && editPhotoUri == null,
                                    onClick = {
                                        editAvatarPreset = preset.id
                                        editPhotoUri = null
                                    },
                                    label = { Text(preset.label) }
                                )
                            }
                        }

                        OutlinedTextField(
                            value = editDisplayName,
                            onValueChange = { editDisplayName = it },
                            label = { Text("Display Name (Shown on Profile & Reels)") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("profile_display_name_input")
                        )

                        OutlinedTextField(
                            value = editUsername,
                            onValueChange = { raw ->
                                editUsername = raw.lowercase().filter { it.isLetterOrDigit() || it == '_' }
                            },
                            label = { Text("Unique Username (@handle)") },
                            supportingText = { Text("Letters, numbers, underscores only (no phone/email).") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("profile_username_input")
                        )

                        if (student?.isDemoMode != true) {
                            OutlinedTextField(
                                value = editName,
                                onValueChange = { editName = it },
                                label = { Text("Account Full Name (Private)") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        OutlinedTextField(
                            value = editBio,
                            onValueChange = { editBio = it.take(120) },
                            label = { Text("Short Learning Bio (No contact details)") },
                            minLines = 2,
                            modifier = Modifier.fillMaxWidth()
                        )

                        HorizontalDivider(color = DividerSubtle)
                        Text("Privacy Settings", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)

                        Text("Who can view my Profile?", style = MaterialTheme.typography.labelLarge, color = InkPrimary)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ProfileVisibility.entries.forEach { vis ->
                                FilterChip(
                                    selected = editProfileVisibility == vis,
                                    onClick = { editProfileVisibility = vis },
                                    label = { Text(vis.label) }
                                )
                            }
                        }

                        Text("Who can view my Stories?", style = MaterialTheme.typography.labelLarge, color = InkPrimary)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ProfileVisibility.entries.forEach { vis ->
                                FilterChip(
                                    selected = editStoryVisibility == vis,
                                    onClick = { editStoryVisibility = vis },
                                    label = { Text(vis.label) }
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Show Class & Learning Interests on Profile", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                            Switch(checked = editShowClassInterests, onCheckedChange = { editShowClassInterests = it })
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Display Story View Counts", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                            Switch(checked = editAllowStoryViews, onCheckedChange = { editAllowStoryViews = it })
                        }

                        HorizontalDivider(color = DividerSubtle)

                        ExposedDropdownMenuBox(
                            expanded = levelMenuOpen,
                            onExpandedChange = { levelMenuOpen = !levelMenuOpen }
                        ) {
                            OutlinedTextField(
                                value = "${editLevel.labelEn} (${editLevel.labelHi})",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Education Level & Class") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = levelMenuOpen) },
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = levelMenuOpen,
                                onDismissRequest = { levelMenuOpen = false }
                            ) {
                                EducationLevel.entries.forEach { lvl ->
                                    DropdownMenuItem(
                                        text = { Text("${lvl.labelEn} (${lvl.labelHi})") },
                                        onClick = {
                                            editLevel = lvl
                                            levelMenuOpen = false
                                        }
                                    )
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            ExposedDropdownMenuBox(
                                expanded = stateMenuOpen,
                                onExpandedChange = { stateMenuOpen = !stateMenuOpen },
                                modifier = Modifier.weight(1f)
                            ) {
                                OutlinedTextField(
                                    value = editState,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("State (Private)") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = stateMenuOpen) },
                                    modifier = Modifier
                                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                        .fillMaxWidth()
                                )
                                ExposedDropdownMenu(
                                    expanded = stateMenuOpen,
                                    onDismissRequest = { stateMenuOpen = false }
                                ) {
                                    SmartStudyCatalog.indianStates.forEach { st ->
                                        DropdownMenuItem(
                                            text = { Text(st) },
                                            onClick = {
                                                editState = st
                                                stateMenuOpen = false
                                            }
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = editDistrict,
                                onValueChange = { editDistrict = it },
                                label = { Text("District (Private)") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Text("Preferred Language", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AppLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = editLanguage == lang,
                                    onClick = { editLanguage = lang },
                                    label = { Text(lang.label) }
                                )
                            }
                        }

                        Text("Subjects", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            SmartStudyCatalog.allSubjects.forEach { subject ->
                                val selected = subject in editSubjects
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        editSubjects = if (selected && editSubjects.size > 1) editSubjects - subject else editSubjects + subject
                                    },
                                    label = { Text(subject) }
                                )
                            }
                        }

                        Text("Examination Interests", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            SmartStudyCatalog.examOptions.forEach { exam ->
                                val selected = exam.nameEn in editExams
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        editExams = if (selected) editExams - exam.nameEn else editExams + exam.nameEn
                                    },
                                    label = { Text(exam.nameEn) }
                                )
                            }
                        }

                        Text("Available Device", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            DeviceType.entries.forEach { device ->
                                FilterChip(
                                    selected = editDevice == device,
                                    onClick = { editDevice = device },
                                    label = { Text(device.label) }
                                )
                            }
                        }

                        Button(
                            onClick = {
                                onUpdateProfile(
                                    ProfileUpdatePayload(
                                        fullName = editName.ifBlank { student?.fullName ?: "Student" },
                                        displayName = editDisplayName.ifBlank { editName.ifBlank { "Student" } },
                                        username = editUsername,
                                        profilePhotoUri = editPhotoUri,
                                        avatarPresetId = editAvatarPreset,
                                        bio = editBio,
                                        showClassAndInterests = editShowClassInterests,
                                        profileVisibility = editProfileVisibility,
                                        storyVisibility = editStoryVisibility,
                                        allowStoryViewCounts = editAllowStoryViews,
                                        educationLevel = editLevel,
                                        state = editState,
                                        district = editDistrict.ifBlank { "Not specified" },
                                        preferredLanguage = editLanguage,
                                        subjects = editSubjects,
                                        examInterests = editExams.ifEmpty { setOf("School & Board Exams") },
                                        availableDevice = editDevice
                                    )
                                ) { success ->
                                    if (success) isEditing = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("profile_save_button")
                        ) {
                        Text("Save Profile & Privacy", fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }

    if (showLikesBreakdown) {
        AlertDialog(
            onDismissRequest = { showLikesBreakdown = false },
            title = { Text("प्रशंसा एवं लाइक्स विवरण (Likes Breakdown)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProfileRow("स्टोरीज़ पर लाइक्स (Stories Likes)", "$storiesLikes")
                    ProfileRow("रील्स पर लाइक्स (Reels Likes)", "$reelsLikes")
                    HorizontalDivider(color = DividerSubtle)
                    ProfileRow("कुल प्राप्त लाइक्स (Total Likes)", "$totalLikesReceived")
                }
            },
            confirmButton = {
                TextButton(onClick = { showLikesBreakdown = false }) {
                    Text("बंद करें")
                }
            }
        )
    }
}

@Composable
private fun ProfileStatPill(
    label: String,
    value: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Surface(
        color = bg,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, CardBorderSubtle),
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = InkSecondary)
            Text(value, style = MaterialTheme.typography.titleMedium, color = fg, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ProfileRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)
        Text(value, style = MaterialTheme.typography.titleMedium, color = InkPrimary)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreatorProfileDialog(
    creator: CreatorPublicProfile,
    onDismiss: () -> Unit,
    onBlockCreator: (String) -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = PurplePrimary)
                Column {
                    Text(creator.displayName)
                    Text("@${creator.username}", style = MaterialTheme.typography.labelMedium, color = PurplePrimary)
                }
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (creator.isDemoCreator) {
                    DemoDataBadge("Demo Creator Profile")
                }
                Text("Class / Track: ${creator.classLabel}", style = MaterialTheme.typography.bodyMedium)
                Text("Achievement: ${creator.achievementLevel} (${creator.points} pts)", style = MaterialTheme.typography.bodyMedium)
                Text("Stories: ${creator.storyCount}  •  Reels: ${creator.reelCount}  •  Likes: ${creator.totalLikesReceived}", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                if (creator.interests.isNotEmpty()) {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        creator.interests.forEach { tag ->
                            Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                Text(tag, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall, color = RoyalBlueDeep)
                            }
                        }
                    }
                }
                Surface(color = WarmYellowSoft, shape = RoundedCornerShape(10.dp)) {
                    Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Visibility, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text(
                            "Contact details & direct messaging are hidden for student safety.",
                            style = MaterialTheme.typography.labelSmall,
                            color = InkPrimary
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        },
        dismissButton = {
            if (!creator.isCurrentLearner) {
                TextButton(onClick = {
                    onBlockCreator(creator.username)
                    onDismiss()
                }) {
                    Text("Block Creator")
                }
            }
        }
    )
}
