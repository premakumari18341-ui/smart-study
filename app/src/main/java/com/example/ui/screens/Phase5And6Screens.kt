package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.core.content.FileProvider
import androidx.compose.foundation.layout.PaddingValues
import com.example.data.model.CertificateRequirementProgress
import com.example.data.model.DigitalSkillCategory
import com.example.data.model.DigitalSkillLevel
import com.example.data.model.NotificationPreferences
import com.example.data.repository.DigitalSkillsCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyEmptyStateCard
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.SmartStudyTierBadgeEmblem
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRedSoft
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldMedalBg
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
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SmartRevisionHistoryScreen(
    uiState: SmartStudyUiState,
    onMarkWeakTopicRevised: (String) -> Unit,
    onOpenDigitalSkill: (DigitalSkillCategory, DigitalSkillLevel) -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenTodayStudy: () -> Unit
) {
    val formatter = remember { SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()) }
    val lastDigitalLesson = uiState.lastDigitalLessonId?.let { id ->
        DigitalSkillsCatalog.allLessons.firstOrNull { it.id == id }
    }
    val lastOpenedChapter = uiState.recentChapters.firstOrNull()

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
                eyebrow = "SMART REVISION",
                title = "स्मार्ट पुनरावृत्ति व अध्ययन इतिहास (Smart Revision & History)",
                subtitle = "अधूरा पाठ जारी रखें, कमजोर विषयों का अभ्यास करें और वास्तविक इतिहास देखें।",
                icon = Icons.Rounded.HistoryEdu
            )

            // Resume Learning Card
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("जहाँ छोड़ा था वहाँ से जारी रखें (Resume Learning)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                if (lastDigitalLesson == null && lastOpenedChapter == null) {
                    Text(
                        text = "अभी कोई पिछला अध्याय या डिजिटल पाठ दर्ज नहीं है। कोई भी अध्याय या डिजिटल कौशल पाठ खोलते ही वह यहाँ दिखेगा।",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                } else {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (lastOpenedChapter != null) {
                            Button(
                                onClick = { onOpenChapter(lastOpenedChapter.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                shape = RoundedCornerShape(50)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("अध्याय: ${lastOpenedChapter.titleHi}")
                            }
                        }
                        if (lastDigitalLesson != null) {
                            Button(
                                onClick = { onOpenDigitalSkill(lastDigitalLesson.category, lastDigitalLesson.level) },
                                colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary, contentColor = PureWhite),
                                shape = RoundedCornerShape(50)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("डिजिटल पाठ: ${lastDigitalLesson.titleHi}")
                            }
                        }
                    }
                }
            }

            // Weak Topic Detection
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text(
                    text = "कमज़ोर विषय पहचान (Weak Topic Detection)",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep
                )
                if (uiState.weakTopics.isEmpty()) {
                    SmartStudyCalloutBanner(
                        text = "अभी कोई कमज़ोर विषय दर्ज नहीं है। जब आप Chapter Test, Today's Study Quiz, NMMS या Digital Skills Quiz हल करेंगे, तो गलत हुए विषय स्वतः यहाँ पुनरावृत्ति के लिए दिखेंगे।",
                        icon = Icons.Rounded.CheckCircle,
                        backgroundColor = SuccessGreenSoft.copy(alpha = 0.5f),
                        borderColor = SuccessGreen.copy(alpha = 0.35f),
                        contentColor = SuccessGreen
                    )
                } else {
                    uiState.weakTopics.forEach { wt ->
                        Surface(
                            color = ErrorRedSoft.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, CardBorderSubtle),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(wt.topicTag, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                    Text(
                                        text = "स्रोत: ${wt.sourceModule} • गलत प्रयास: ${wt.incorrectCount}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    OutlinedButton(onClick = onOpenTodayStudy, shape = RoundedCornerShape(50)) {
                                        Text("अभ्यास")
                                    }
                                    Button(
                                        onClick = { onMarkWeakTopicRevised(wt.topicTag) },
                                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen, contentColor = PureWhite),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("mark_revised_${wt.topicTag.hashCode()}")
                                    ) {
                                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(15.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("पुनरावृत्ति पूर्ण")
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Learning History Timeline
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text(
                    text = "वास्तविक अध्ययन इतिहास (${uiState.learningHistory.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = RoyalBlueDeep
                )
                if (uiState.learningHistory.isEmpty()) {
                    Text(
                        text = "अभी कोई गतिविधि इतिहास नहीं है। अध्याय पूर्ण करने, क्विज़ सबमिट करने या आवेदन गाइड की समीक्षा करने पर यहाँ समय के साथ रिकॉर्ड बनेगा।",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                } else {
                    uiState.learningHistory.forEach { entry ->
                        Surface(
                            color = SkyBlueSoft.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, CardBorderSubtle),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(entry.categoryTag, style = MaterialTheme.typography.labelSmall, color = PurpleDeep, fontWeight = FontWeight.Bold)
                                    Text(formatter.format(Date(entry.timestampMillis)), style = MaterialTheme.typography.labelSmall, color = InkSecondary)
                                }
                                Text(entry.titleHi, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                Text(entry.detailText, style = MaterialTheme.typography.bodySmall, color = InkPrimary)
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
fun CertificatesScreen(
    uiState: SmartStudyUiState,
    onExportPdf: (fileNamePrefix: String, titleLine: String, contentText: String, onReady: (File?) -> Unit) -> Unit,
    onNotifyMessage: (String) -> Unit
) {
    val context = LocalContext.current
    var previewCert by remember { mutableStateOf<CertificateRequirementProgress?>(null) }
    val dateLabel = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date()) }
    val studentName = uiState.activeStudent?.displayName?.ifBlank { uiState.activeStudent.fullName } ?: "Smart Study Learner"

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
                eyebrow = "ACHIEVEMENTS & CERTIFICATES",
                title = "प्रमाणपत्र एवं उपलब्धियाँ (Certificates & Achievements)",
                subtitle = "प्रमाणपत्र केवल वास्तविक पाठ व क्विज़ मानदंड पूरा होने पर ही अनलॉक होते हैं — कोई नकली या पूर्व-अनलॉक प्रमाणपत्र नहीं।",
                icon = Icons.Rounded.WorkspacePremium
            )

            // Reference Image 3 Hexagon Tier Badge Showcase
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Text("Achievement Tier Badges", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    uiState.certificates.forEach { cert ->
                        SmartStudyTierBadgeEmblem(
                            title = cert.titleEn,
                            tierLabel = if (cert.isUnlocked) "Unlocked" else "${cert.completedSteps}/${cert.totalSteps}",
                            accentColor = if (cert.isUnlocked) GoldAccent else PurplePrimary,
                            softBg = if (cert.isUnlocked) GoldMedalBg else PurpleSoft,
                            isUnlocked = cert.isUnlocked,
                            icon = Icons.Rounded.WorkspacePremium,
                            modifier = Modifier.widthIn(min = 140.dp, max = 210.dp)
                        )
                    }
                }
            }

            uiState.certificates.forEach { cert ->
                val ratio = if (cert.totalSteps > 0) cert.completedSteps.toFloat() / cert.totalSteps else 0f
                SmartStudySurfaceCard(
                    cornerRadius = 22.dp,
                    borderColor = if (cert.isUnlocked) WarmYellow else CardBorderSubtle,
                    elevation = 3.dp,
                    contentPadding = PaddingValues(18.dp)
                ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = if (cert.isUnlocked) SuccessGreenSoft else PurpleSoft,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = if (cert.isUnlocked) Icons.Rounded.CheckCircle else Icons.Rounded.Lock,
                                        contentDescription = null,
                                        tint = if (cert.isUnlocked) SuccessGreen else PurpleDeep,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = if (cert.isUnlocked) "अनलॉक ✓ (Unlocked)" else "लॉक (In Progress)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (cert.isUnlocked) SuccessGreen else PurpleDeep,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Text(
                                text = "${cert.completedSteps} / ${cert.totalSteps} चरण",
                                style = MaterialTheme.typography.labelLarge,
                                color = RoyalBlueDeep
                            )
                        }

                        Text(cert.titleHi, style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        Text(cert.titleEn, style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                        Text(cert.subtitleHi, style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                        Text(
                            text = "शर्त: ${cert.criteriaSummaryHi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )

                        LinearProgressIndicator(
                            progress = { ratio },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = if (cert.isUnlocked) SuccessGreen else RoyalBlue,
                            trackColor = SkyBlueSoft
                        )

                        if (cert.isUnlocked) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Button(
                                    onClick = { previewCert = cert },
                                    colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text("प्रमाणपत्र देखें (Preview)")
                                }
                                OutlinedButton(
                                    onClick = {
                                        val content = buildString {
                                            appendLine("SMART STUDY — CERTIFICATE OF ACHIEVEMENT")
                                            appendLine("==========================================")
                                            appendLine("Awarded to: $studentName")
                                            appendLine("Certificate: ${cert.titleEn}")
                                            appendLine("Hindi Title: ${cert.titleHi}")
                                            appendLine("Verified Criteria: ${cert.criteriaSummaryHi}")
                                            appendLine("Completion Progress: ${cert.completedSteps} / ${cert.totalSteps}")
                                            appendLine("Date Issued (Local Verified): $dateLabel")
                                            appendLine()
                                            appendLine("Padho • Seekho • Aage Badho")
                                        }
                                        onExportPdf("certificate_${cert.id}", "Smart Study Certificate", content) { file ->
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
                                                    context.startActivity(Intent.createChooser(shareIntent, "Download / Share Certificate PDF"))
                                                } catch (_: Exception) {
                                                    onNotifyMessage("प्रमाणपत्र PDF तैयार: ${file.name}")
                                                }
                                            }
                                        }
                                    },
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.testTag("export_cert_${cert.id}")
                                ) {
                                    Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("PDF डाउनलोड")
                                }
                            }
                    }
                }
            }

            // Styled Royal Blue + Gold Certificate Preview Card
            previewCert?.let { cert ->
                Card(
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(3.dp, WarmYellow),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.linearGradient(listOf(RoyalBlueDeep, RoyalBlue)))
                            .padding(24.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = WarmYellow, modifier = Modifier.size(34.dp))
                            Text("SMART STUDY • प्रमाणपत्र", style = MaterialTheme.typography.labelLarge, color = WarmYellow, fontWeight = FontWeight.Bold)
                            Text(cert.titleEn, style = MaterialTheme.typography.headlineSmall, color = PureWhite, fontWeight = FontWeight.Bold)
                            Text("यह प्रमाणित किया जाता है कि", style = MaterialTheme.typography.bodySmall, color = SkyBlueSoft)
                            Text(studentName, style = MaterialTheme.typography.headlineMedium, color = WarmYellow, fontWeight = FontWeight.ExtraBold)
                            Text("ने ${cert.titleHi} के सभी सत्यापित मानदंड सफलतापूर्वक पूर्ण किए हैं।", style = MaterialTheme.typography.bodyMedium, color = PureWhite)
                            HorizontalDivider(color = WarmYellow.copy(alpha = 0.4f))
                            Text("दिनांक: $dateLabel", style = MaterialTheme.typography.labelMedium, color = SkyBlueSoft)
                            TextButton(onClick = { previewCert = null }) {
                                Text("प्रीव्यू बंद करें", color = WarmYellow)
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
fun NotificationCenterScreen(
    uiState: SmartStudyUiState,
    onUpdatePreferences: (NotificationPreferences) -> Unit,
    onMarkNotificationRead: (String) -> Unit
) {
    val prefs = uiState.notificationPrefs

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
                eyebrow = "SMART ALERTS",
                title = "स्मार्ट सूचना एवं रिमाइंडर केंद्र (Notifications Center)",
                subtitle = "अध्ययन कार्य, पुनरावृत्ति, संभावित छात्रवृत्ति अलर्ट और प्रमाणपत्र सूचनाएँ।",
                icon = Icons.Rounded.NotificationsActive
            )

            SmartStudyCalloutBanner(
                text = "पारदर्शिता: ये स्थानीय इन-ऐप रिमाइंडर हैं जो आपकी अध्ययन सूची, कमज़ोर विषयों और छात्रवृत्ति चुनाव पर आधारित हैं। बैकग्राउंड पुश नोटिफ़िकेशन के लिए FCM/बैकएंड सेटअप आवश्यक है।",
                icon = Icons.Rounded.NotificationsActive,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellow.copy(alpha = 0.5f),
                contentColor = InkPrimary
            )

            // Preferences Card
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(16.dp)) {
                Text("सूचना प्राथमिकताएँ (Notification Preferences)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                PrefSwitchRow("अध्ययन कार्य रिमाइंडर (Study Reminders)", prefs.studyRemindersEnabled) {
                    onUpdatePreferences(prefs.copy(studyRemindersEnabled = it))
                }
                PrefSwitchRow("स्मार्ट पुनरावृत्ति सुझाव (Weak Topic Revision)", prefs.revisionRemindersEnabled) {
                    onUpdatePreferences(prefs.copy(revisionRemindersEnabled = it))
                }
                PrefSwitchRow("छात्रवृत्ति अलर्ट (Opt-in • Tentative Labeled)", prefs.scholarshipAlertsEnabled) {
                    onUpdatePreferences(prefs.copy(scholarshipAlertsEnabled = it))
                }
                PrefSwitchRow("परीक्षा अलर्ट (Exam Watch)", prefs.examAlertsEnabled) {
                    onUpdatePreferences(prefs.copy(examAlertsEnabled = it))
                }
            }

            if (uiState.smartNotifications.isEmpty()) {
                SmartStudyEmptyStateCard(
                    title = "अभी कोई सक्रिय सूचना नहीं है",
                    message = "ऊपर से रिमाइंडर विकल्प चालू करें या Study Planner में लक्ष्य जोड़ें।",
                    icon = Icons.Rounded.NotificationsActive
                )
            } else {
                uiState.smartNotifications.forEach { notif ->
                    SmartStudySurfaceCard(
                        containerColor = if (notif.isRead) PureWhite else SkyBlueSoft.copy(alpha = 0.45f),
                        borderColor = if (notif.isRead) CardBorderSubtle else RoyalBlue.copy(alpha = 0.3f),
                        cornerRadius = 18.dp,
                        contentPadding = PaddingValues(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                        Text(
                                            text = notif.categoryHi,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PurpleDeep
                                        )
                                    }
                                    if (notif.isTentative) {
                                        Surface(color = WarmYellowSoft, shape = RoundedCornerShape(50)) {
                                            Text(
                                                text = "Tentative",
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InkPrimary
                                            )
                                        }
                                    }
                                }
                                Text(notif.titleHi, style = MaterialTheme.typography.titleSmall, color = RoyalBlueDeep)
                                Text(notif.messageHi, style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                            }
                            if (!notif.isRead) {
                                TextButton(onClick = { onMarkNotificationRead(notif.id) }) {
                                    Text("पठित ✓")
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
private fun PrefSwitchRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = InkPrimary, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
