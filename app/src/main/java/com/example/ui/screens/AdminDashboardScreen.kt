package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import com.example.data.model.ContentPublishStatus
import com.example.data.model.CurriculumBoard
import com.example.data.model.CustomCmsMcq
import com.example.data.model.CustomCmsNote
import com.example.data.model.EducationLevel
import com.example.data.model.UserRole
import com.example.data.repository.ApplicationGuideCatalog
import com.example.data.repository.ChapterUploadPayload
import com.example.data.repository.DigitalSkillsCatalog
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyDarkHeaderBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyKpiStatCard
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.SmartStudySurfaceCard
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
import java.io.File
import java.util.UUID

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdminDashboardScreen(
    uiState: SmartStudyUiState,
    onSetupAdminPin: (String) -> Unit,
    onUnlockAdminSession: (String) -> Unit,
    onLockAdminSession: () -> Unit,
    onUpsertCmsNote: (CustomCmsNote) -> Unit,
    onDeleteCmsNote: (String) -> Unit,
    onUpsertCmsMcq: (CustomCmsMcq) -> Unit,
    onDeleteCmsMcq: (String) -> Unit,
    onUploadChapter: (ChapterUploadPayload) -> Unit,
    onDeleteUploadedChapter: (String) -> Unit,
    onUpdateReelRuleConfig: (Int, Int) -> Unit,
    onExportPdf: (fileNamePrefix: String, titleLine: String, contentText: String, onReady: (File?) -> Unit) -> Unit,
    onClearLocalProgress: () -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var pinInput by remember { mutableStateOf("") }
    var pinConfirmInput by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }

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
            // Header
            SmartStudyDarkHeaderBanner(
                title = "एडमिन डैशबोर्ड एवं स्मार्ट CMS (Admin Dashboard)",
                subtitle = "भूमिका: ${if (uiState.adminSessionUnlocked) UserRole.ADMIN.labelHi else UserRole.STUDENT.labelHi} • स्थानीय डिवाइस डेमो एडमिन मोड",
                icon = Icons.Rounded.AdminPanelSettings,
                trailingPillText = if (uiState.adminSessionUnlocked) "UNLOCKED" else "PIN LOCKED",
                trailingIcon = if (uiState.adminSessionUnlocked) Icons.Rounded.LockOpen else Icons.Rounded.Lock
            )

            if (uiState.adminSessionUnlocked) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    OutlinedButton(
                        onClick = onLockAdminSession,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("admin_lock_session")
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("सत्र लॉक करें")
                    }
                }
            }

            // Security Architecture Notice
            SmartStudyCalloutBanner(
                text = "सुरक्षा नियम: यहाँ कोई खुला एडमिन बायपास या हार्डकोड पासवर्ड नहीं है। पिन केवल आपके इस डिवाइस पर Salted SHA-256 हैश के रूप में सहेजा जाता है (Local Device Demonstration)। बहु-प्रयोगकर्ता क्लाउड एडमिन नियंत्रण के लिए सुरक्षित सर्वर प्रमाणीकरण आवश्यक है।",
                icon = Icons.Rounded.Security,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellow.copy(alpha = 0.55f),
                contentColor = InkPrimary
            )

            // Role-Based PIN Gate
            if (!uiState.adminSessionUnlocked) {
                SmartStudySurfaceCard(
                    cornerRadius = 22.dp,
                    elevation = 3.dp,
                    contentPadding = PaddingValues(20.dp)
                ) {
                        if (!uiState.adminPinConfigured) {
                            Text(
                                text = "प्रथम बार लोकल एडमिन पिन सेट करें (First-Time Admin Setup)",
                                style = MaterialTheme.typography.titleLarge,
                                color = RoyalBlueDeep
                            )
                            Text(
                                text = "सामान्य विद्यार्थी प्रोफ़ाइल के पास एडमिन अधिकार नहीं हैं। CMS और प्रबंधन खोलने के लिए कम से कम 6 अक्षरों/अंकों का अपना निजी पिन सेट करें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                            OutlinedTextField(
                                value = pinInput,
                                onValueChange = { pinInput = it },
                                label = { Text("नया एडमिन पिन (न्यूनतम 6 अक्षर/अंक)") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("admin_setup_pin_input")
                            )
                            OutlinedTextField(
                                value = pinConfirmInput,
                                onValueChange = { pinConfirmInput = it },
                                label = { Text("पिन की पुष्टि करें (Confirm PIN)") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("admin_setup_pin_confirm")
                            )
                            Button(
                                onClick = {
                                    when {
                                        pinInput.trim().length < 6 ->
                                            onNotifyMessage("कृपया कम से कम 6 अक्षरों या अंकों का पिन चुनें।")
                                        pinInput != pinConfirmInput ->
                                            onNotifyMessage("दोनों पिन मेल नहीं खाते। कृपया पुनः जांचें।")
                                        else -> {
                                            onSetupAdminPin(pinInput.trim())
                                            pinInput = ""
                                            pinConfirmInput = ""
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("admin_setup_pin_submit")
                            ) {
                                Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("सुरक्षित पिन सेट करें व एडमिन खोलें", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Text(
                                text = "एडमिन प्रमाणीकरण (Admin Verification Required)",
                                style = MaterialTheme.typography.titleLarge,
                                color = RoyalBlueDeep
                            )
                            Text(
                                text = "अनधिकृत पहुँच अवरुद्ध है। एडमिन पिन दर्ज करें:",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                            OutlinedTextField(
                                value = pinInput,
                                onValueChange = { pinInput = it },
                                label = { Text("एडमिन पिन दर्ज करें") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("admin_unlock_pin_input")
                            )
                            Button(
                                onClick = {
                                    onUnlockAdminSession(pinInput.trim())
                                    pinInput = ""
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("admin_unlock_submit")
                            ) {
                                Icon(Icons.Rounded.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("एडमिन डैशबोर्ड अनलॉक करें", fontWeight = FontWeight.Bold)
                            }
                        }
                }
            } else {
                // Unlocked Admin Workspace Tabs
                SmartStudySegmentedTabs(
                    tabs = listOf("Overview", "Notes CMS", "Chapters & Alerts", "Quiz Bank", "Privacy & Settings"),
                    selectedIndex = selectedTab,
                    onSelectTab = { selectedTab = it },
                    testTagPrefix = "admin_tab"
                )

                when (selectedTab) {
                    0 -> AdminOverviewTab(uiState = uiState)
                    1 -> AdminNotesCmsTab(
                        uiState = uiState,
                        onUpsertCmsNote = onUpsertCmsNote,
                        onDeleteCmsNote = onDeleteCmsNote,
                        onExportNotePdf = { note ->
                            val body = buildString {
                                appendLine("${note.titleHi} (${note.titleEn})")
                                appendLine("Class: ${note.classLabel} | Subject: ${note.subject} | Status: ${note.status.labelEn}")
                                appendLine()
                                appendLine(note.bodyText)
                            }
                            onExportPdf("cms_note", note.titleEn, body) { file ->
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
                                        context.startActivity(Intent.createChooser(shareIntent, "Share CMS Note PDF"))
                                    } catch (_: Exception) {
                                        onNotifyMessage("PDF सहेजा गया (${file.name}), लेकिन शेयर ऐप उपलब्ध नहीं है।")
                                    }
                                }
                            }
                        },
                        onNotifyMessage = onNotifyMessage
                    )
                    2 -> AdminChaptersAndAlertsTab(
                        uiState = uiState,
                        onUploadChapter = onUploadChapter,
                        onDeleteUploadedChapter = onDeleteUploadedChapter,
                        onNotifyMessage = onNotifyMessage
                    )
                    3 -> AdminQuizBankTab(
                        uiState = uiState,
                        onUpsertCmsMcq = onUpsertCmsMcq,
                        onDeleteCmsMcq = onDeleteCmsMcq,
                        onNotifyMessage = onNotifyMessage
                    )
                    else -> AdminSettingsPrivacyTab(
                        uiState = uiState,
                        onUpdateReelRuleConfig = onUpdateReelRuleConfig,
                        onLockSession = onLockAdminSession,
                        onClearLocalProgress = onClearLocalProgress
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AdminOverviewTab(uiState: SmartStudyUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmartStudyKpiStatCard(
                label = "सक्रिय छात्र खाता",
                valueText = uiState.activeStudent?.displayName ?: "Demo",
                subtitle = "Local Profile",
                icon = Icons.Rounded.Person,
                iconTint = RoyalBlue,
                iconContainerColor = SkyBlueSoft,
                modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
            )
            SmartStudyKpiStatCard(
                label = "कुल सिलेबस अध्याय",
                valueText = "${uiState.allAvailableChapters.size}",
                subtitle = "Verified chapters",
                icon = Icons.Rounded.MenuBook,
                iconTint = PurplePrimary,
                iconContainerColor = PurpleSoft,
                modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
            )
            SmartStudyKpiStatCard(
                label = "CMS कस्टम नोट्स",
                valueText = "${uiState.cmsNotes.size}",
                subtitle = "Draft & Published",
                icon = Icons.Rounded.Description,
                iconTint = WarmYellowDeep,
                iconContainerColor = WarmYellowSoft,
                modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
            )
            SmartStudyKpiStatCard(
                label = "CMS प्रश्न बैंक",
                valueText = "${uiState.cmsMcqs.size}",
                subtitle = "Custom MCQs",
                icon = Icons.Rounded.Quiz,
                iconTint = RoyalBlue,
                iconContainerColor = SkyBlueSoft,
                modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
            )
            SmartStudyKpiStatCard(
                label = "डिजिटल कौशल पाठ",
                valueText = "${DigitalSkillsCatalog.allLessons.size}",
                subtitle = "16 Categories",
                icon = Icons.Rounded.AutoStories,
                iconTint = PurplePrimary,
                iconContainerColor = PurpleSoft,
                modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
            )
            SmartStudyKpiStatCard(
                label = "आवेदन गाइड्स",
                valueText = "${ApplicationGuideCatalog.guides.size}",
                subtitle = "Verified Portals",
                icon = Icons.Rounded.Security,
                iconTint = SuccessGreen,
                iconContainerColor = SuccessGreenSoft,
                modifier = Modifier.widthIn(min = 165.dp, max = 310.dp)
            )
        }

        SmartStudySurfaceCard(cornerRadius = 18.dp, contentPadding = PaddingValues(16.dp)) {
            Text("Student Management & Activity Overview (Local Device)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
            Text(
                text = "प्रोफ़ाइल मोड: ${if (uiState.activeStudent?.isDemoMode == true) "Demo Workspace" else "Local Student Registration"} • इतिहास प्रविष्टियाँ: ${uiState.learningHistory.size} • कमजोर विषय चिह्नित: ${uiState.weakTopics.size}",
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary
            )
            Text(
                text = "नोट: किसी भी छात्र का पासवर्ड, OTP या GPS लोकेशन एडमिन पैनल में प्रदर्शित या संग्रहीत नहीं किया जाता।",
                style = MaterialTheme.typography.labelMedium,
                color = SuccessGreen
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AdminNotesCmsTab(
    uiState: SmartStudyUiState,
    onUpsertCmsNote: (CustomCmsNote) -> Unit,
    onDeleteCmsNote: (String) -> Unit,
    onExportNotePdf: (CustomCmsNote) -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    var editingId by remember { mutableStateOf<String?>(null) }
    var titleHi by remember { mutableStateOf("") }
    var titleEn by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Science") }
    var classLabel by remember { mutableStateOf("Class 8") }
    var bodyText by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(ContentPublishStatus.PUBLISHED) }
    var search by remember { mutableStateOf("") }
    var filterStatus by remember { mutableStateOf<ContentPublishStatus?>(null) }

    val filtered = uiState.cmsNotes.filter { note ->
        val sMatch = filterStatus == null || note.status == filterStatus
        val qMatch = search.isBlank() ||
            note.titleHi.contains(search, ignoreCase = true) ||
            note.titleEn.contains(search, ignoreCase = true) ||
            note.subject.contains(search, ignoreCase = true)
        sMatch && qMatch
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(16.dp)) {
                Text(
                    text = if (editingId == null) "नया CMS नोट बनाएँ (Notes Editor)" else "CMS नोट संपादित करें",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep
                )
                OutlinedTextField(
                    value = titleHi,
                    onValueChange = { titleHi = it },
                    label = { Text("शीर्षक (हिंदी) *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("cms_note_title_hi")
                )
                OutlinedTextField(
                    value = titleEn,
                    onValueChange = { titleEn = it },
                    label = { Text("Title (English)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = subject,
                        onValueChange = { subject = it },
                        label = { Text("Subject") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = classLabel,
                        onValueChange = { classLabel = it },
                        label = { Text("Class") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = bodyText,
                    onValueChange = { bodyText = it },
                    label = { Text("नोट्स सामग्री (हिंदी / English) *") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth().testTag("cms_note_body")
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ContentPublishStatus.entries.forEach { st ->
                        FilterChip(
                            selected = status == st,
                            onClick = { status = st },
                            label = { Text(st.labelHi) }
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            if (titleHi.isBlank() || bodyText.isBlank()) {
                                onNotifyMessage("कृपया हिंदी शीर्षक और नोट्स सामग्री दोनों भरें।")
                                return@Button
                            }
                            onUpsertCmsNote(
                                CustomCmsNote(
                                    id = editingId ?: "cms_note_${UUID.randomUUID().toString().take(8)}",
                                    titleEn = titleEn.ifBlank { titleHi },
                                    titleHi = titleHi.trim(),
                                    subject = subject.ifBlank { "General" },
                                    classLabel = classLabel.ifBlank { "Class 8" },
                                    bodyText = bodyText.trim(),
                                    status = status,
                                    updatedAtMillis = System.currentTimeMillis()
                                )
                            )
                            editingId = null
                            titleHi = ""
                            titleEn = ""
                            bodyText = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("cms_note_save_button")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (editingId == null) "नोट सहेजें" else "परिवर्तन सहेजें")
                    }
                    if (editingId != null) {
                        OutlinedButton(onClick = {
                            editingId = null
                            titleHi = ""
                            titleEn = ""
                            bodyText = ""
                        }, shape = RoundedCornerShape(50)) {
                            Text("रद्द करें")
                        }
                    }
                }
        }

        // Search & Filter CMS Notes
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("CMS नोट्स खोजें") },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = filterStatus == null, onClick = { filterStatus = null }, label = { Text("सभी (${uiState.cmsNotes.size})") })
            ContentPublishStatus.entries.forEach { st ->
                FilterChip(selected = filterStatus == st, onClick = { filterStatus = st }, label = { Text(st.labelHi) })
            }
            if (search.isNotBlank() || filterStatus != null) {
                OutlinedButton(onClick = { search = ""; filterStatus = null }, shape = RoundedCornerShape(50)) {
                    Text("फ़िल्टर साफ़ करें")
                }
            }
        }

        if (filtered.isEmpty()) {
            SmartStudyEmptyStateCard(
                title = "अभी कोई CMS नोट उपलब्ध नहीं है",
                message = "ऊपर फॉर्म से नया Draft या Published नोट जोड़ें।",
                icon = Icons.Rounded.Description
            )
        } else {
            filtered.forEach { note ->
                SmartStudySurfaceCard(cornerRadius = 18.dp, contentPadding = PaddingValues(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = if (note.status == ContentPublishStatus.PUBLISHED) SuccessGreenSoft else WarmYellowSoft,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "${note.status.labelHi} • ${note.classLabel} • ${note.subject}",
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkPrimary
                                )
                            }
                            Row {
                                IconButton(onClick = { onExportNotePdf(note) }) {
                                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = "Export PDF", tint = RoyalBlue)
                                }
                                IconButton(onClick = {
                                    editingId = note.id
                                    titleHi = note.titleHi
                                    titleEn = note.titleEn
                                    subject = note.subject
                                    classLabel = note.classLabel
                                    bodyText = note.bodyText
                                    status = note.status
                                }) {
                                    Icon(Icons.Rounded.Edit, contentDescription = "Edit note", tint = RoyalBlue)
                                }
                                IconButton(onClick = { onDeleteCmsNote(note.id) }) {
                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete note", tint = ErrorRed)
                                }
                            }
                        }
                        Text(note.titleHi, style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                        Text(note.bodyText, style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                }
            }
        }
    }
}

@Composable
private fun AdminChaptersAndAlertsTab(
    uiState: SmartStudyUiState,
    onUploadChapter: (ChapterUploadPayload) -> Unit,
    onDeleteUploadedChapter: (String) -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    var titleHi by remember { mutableStateOf("") }
    var titleEn by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("Science") }
    var explanation by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(16.dp)) {
                Text("त्वरित अध्याय प्रबंधन (Chapter Manager)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                OutlinedTextField(
                    value = titleEn,
                    onValueChange = { titleEn = it },
                    label = { Text("Chapter Title (English) *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = titleHi,
                    onValueChange = { titleHi = it },
                    label = { Text("अध्याय शीर्षक (हिंदी)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = subject,
                    onValueChange = { subject = it },
                    label = { Text("Subject") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = explanation,
                    onValueChange = { explanation = it },
                    label = { Text("सरल व्याख्या / विवरण *") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        if (titleEn.isBlank() || explanation.isBlank()) {
                            onNotifyMessage("कृपया अध्याय का अंग्रेज़ी नाम और व्याख्या भरें।")
                            return@Button
                        }
                        onUploadChapter(
                            ChapterUploadPayload(
                                board = CurriculumBoard.NCERT,
                                level = EducationLevel.CLASS_8,
                                subject = subject.ifBlank { "Science" },
                                chapterNumber = uiState.uploadedChapters.size + 1,
                                titleEn = titleEn.trim(),
                                titleHi = titleHi.ifBlank { titleEn.trim() },
                                topicTitle = titleEn.trim(),
                                simpleExplanation = explanation.trim(),
                                definitions = "",
                                examples = "",
                                importantPoints = ""
                            )
                        )
                        titleEn = ""
                        titleHi = ""
                        explanation = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("नया अध्याय जोड़ें")
                }
        }

        if (uiState.uploadedChapters.isNotEmpty()) {
            SmartStudySurfaceCard(cornerRadius = 18.dp, contentPadding = PaddingValues(16.dp)) {
                Text("स्थानीय अपलोडेड अध्याय (${uiState.uploadedChapters.size})", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                uiState.uploadedChapters.forEach { ch ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("${ch.subject}: ${ch.titleEn} (${ch.titleHi})", modifier = Modifier.weight(1f))
                        IconButton(onClick = { onDeleteUploadedChapter(ch.id) }) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete chapter", tint = ErrorRed)
                        }
                    }
                }
            }
        }

        SmartStudySurfaceCard(cornerRadius = 18.dp, contentPadding = PaddingValues(16.dp)) {
            Text("डिजिटल कौशल व आवेदन गाइड सत्यापन स्थिति", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
            Text(
                text = "• डिजिटल कौशल श्रेणियाँ: 16 सक्रिय (${DigitalSkillsCatalog.allLessons.size} पाठ)",
                style = MaterialTheme.typography.bodySmall,
                color = InkPrimary
            )
            Text(
                text = "• आवेदन गाइड्स: ${ApplicationGuideCatalog.guides.size} सक्रिय (अंतिम सत्यापन: ${ApplicationGuideCatalog.LAST_VERIFICATION_DATE})",
                style = MaterialTheme.typography.bodySmall,
                color = InkPrimary
            )
            ApplicationGuideCatalog.guides.forEach { g ->
                Text(
                    text = "  - ${g.titleHi}: ${if (g.isDatesTentative) "Tentative" else "Ongoing"} (${g.officialWebsiteUrl})",
                    style = MaterialTheme.typography.labelSmall,
                    color = InkSecondary
                )
            }
        }
    }
}

@Composable
private fun AdminQuizBankTab(
    uiState: SmartStudyUiState,
    onUpsertCmsMcq: (CustomCmsMcq) -> Unit,
    onDeleteCmsMcq: (String) -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    var target by remember { mutableStateOf("Science • Class 8") }
    var qHi by remember { mutableStateOf("") }
    var qEn by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var explanationHi by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(ContentPublishStatus.PUBLISHED) }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(16.dp)) {
                Text("MCQ क्विज़ व प्रश्न बैंक निर्माता (Quiz Creator)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                OutlinedTextField(value = target, onValueChange = { target = it }, label = { Text("अध्याय / श्रेणी") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = qHi, onValueChange = { qHi = it }, label = { Text("प्रश्न (हिंदी) *") }, modifier = Modifier.fillMaxWidth().testTag("cms_mcq_q_hi"))
                OutlinedTextField(value = qEn, onValueChange = { qEn = it }, label = { Text("Question (English)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("विकल्प A *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("विकल्प B *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("विकल्प C *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("विकल्प D *") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Text("सही विकल्प चुनें:", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A", "B", "C", "D").forEachIndexed { idx, letter ->
                        FilterChip(selected = correctIdx == idx, onClick = { correctIdx = idx }, label = { Text(letter) })
                    }
                }
                OutlinedTextField(value = explanationHi, onValueChange = { explanationHi = it }, label = { Text("व्याख्या (Explanation)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ContentPublishStatus.entries.forEach { st ->
                        FilterChip(selected = status == st, onClick = { status = st }, label = { Text(st.labelHi) })
                    }
                }
                Button(
                    onClick = {
                        if (qHi.isBlank() || optA.isBlank() || optB.isBlank() || optC.isBlank() || optD.isBlank()) {
                            onNotifyMessage("कृपया प्रश्न और सभी 4 विकल्प (A–D) भरें।")
                            return@Button
                        }
                        onUpsertCmsMcq(
                            CustomCmsMcq(
                                id = "cms_mcq_${UUID.randomUUID().toString().take(8)}",
                                targetChapterOrCategory = target.ifBlank { "General" },
                                questionHi = qHi.trim(),
                                questionEn = qEn.ifBlank { qHi.trim() },
                                options = listOf(optA.trim(), optB.trim(), optC.trim(), optD.trim()),
                                correctIndex = correctIdx,
                                explanationHi = explanationHi.ifBlank { "सही उत्तर विकल्प ${'A' + correctIdx} है।" },
                                status = status,
                                updatedAtMillis = System.currentTimeMillis()
                            )
                        )
                        qHi = ""; qEn = ""; optA = ""; optB = ""; optC = ""; optD = ""; explanationHi = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.testTag("cms_mcq_save_button")
                ) {
                    Text("MCQ प्रश्न बैंक में सहेजें")
                }
        }

        if (uiState.cmsMcqs.isEmpty()) {
            SmartStudyEmptyStateCard(
                title = "अभी कोई कस्टम CMS MCQ प्रश्न नहीं जोड़ा गया है",
                message = "ऊपर दिए गए क्विज़ निर्माता फॉर्म से नया प्रश्न जोड़ें।",
                icon = Icons.Rounded.Quiz
            )
        } else {
            uiState.cmsMcqs.forEach { mcq ->
                SmartStudySurfaceCard(cornerRadius = 18.dp, contentPadding = PaddingValues(14.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${mcq.targetChapterOrCategory} • ${mcq.status.labelHi}", style = MaterialTheme.typography.labelMedium, color = PurpleDeep)
                        IconButton(onClick = { onDeleteCmsMcq(mcq.id) }) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete MCQ", tint = ErrorRed)
                        }
                    }
                    Text(mcq.questionHi, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                    Text("सही उत्तर: ${'A' + mcq.correctIndex}. ${mcq.options.getOrElse(mcq.correctIndex) { "" }}", style = MaterialTheme.typography.bodySmall, color = SuccessGreen)
                }
            }
        }
    }
}

@Composable
private fun AdminSettingsPrivacyTab(
    uiState: SmartStudyUiState,
    onUpdateReelRuleConfig: (Int, Int) -> Unit,
    onLockSession: () -> Unit,
    onClearLocalProgress: () -> Unit
) {
    var pointsText by remember(uiState.reelRuleConfig) { mutableStateOf(uiState.reelRuleConfig.pointsPerLockedReel.toString()) }
    var minsText by remember(uiState.reelRuleConfig) { mutableStateOf(uiState.reelRuleConfig.accessDurationMinutes.toString()) }

    SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
            Text("Admin Settings & Student Data Privacy", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
            Text(
                text = "• भूमिका पृथक्करण: एडमिन कार्य केवल Salted SHA-256 पिन अनलॉक के बाद ही चलते हैं।\n" +
                    "• गोपनीयता सुरक्षा: Smart Study कोई GPS लोकेशन, बैंक OTP, या बाहरी पासवर्ड एकत्र नहीं करता।\n" +
                    "• डेटा पारदर्शिता: Demo Workspace और Local Student Account डेटा स्पष्ट रूप से अलग दिखते हैं।",
                style = MaterialTheme.typography.bodySmall,
                color = InkPrimary
            )

            HorizontalDivider(color = DividerSubtle)
            Text("Smart Study Reels अनलॉक नियम कॉन्फ़िगरेशन", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = pointsText,
                    onValueChange = { if (it.all(Char::isDigit)) pointsText = it },
                    label = { Text("अंक / रील") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = minsText,
                    onValueChange = { if (it.all(Char::isDigit)) minsText = it },
                    label = { Text("अवधि (मिनट)") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
            }
            Button(
                onClick = {
                    onUpdateReelRuleConfig(pointsText.toIntOrNull() ?: 2, minsText.toIntOrNull() ?: 10)
                },
                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                shape = RoundedCornerShape(50)
            ) {
                Text("रील नियम अपडेट करें")
            }

            HorizontalDivider(color = DividerSubtle)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onLockSession, shape = RoundedCornerShape(50)) {
                    Text("एडमिन सत्र लॉक करें")
                }
                OutlinedButton(onClick = onClearLocalProgress, shape = RoundedCornerShape(50)) {
                    Text("स्थानीय प्रगति रीसेट करें", color = ErrorRed)
                }
            }
        }
}
