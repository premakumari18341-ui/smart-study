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
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AssignmentTurnedIn
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Verified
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
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.EducationLevel
import com.example.data.model.McqQuestion
import com.example.data.model.NmmsPaperSection
import com.example.data.model.RoutineBlock
import com.example.data.model.RoutineBuilderInput
import com.example.data.model.ScholarshipOpportunity
import com.example.data.model.StudyDisplayMode
import com.example.data.repository.AdvanceLearningCatalog
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudySegmentedTabs
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.StudyDisplayModeToggleBar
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
import com.example.ui.theme.WarmYellowSoft

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScholarshipAndExamHubScreen(
    uiState: SmartStudyUiState,
    onSelectState: (String) -> Unit,
    onSelectLevel: (EducationLevel) -> Unit,
    onToggleReminder: (ScholarshipOpportunity) -> Unit,
    onMarkCompleted: (ScholarshipOpportunity, Boolean) -> Unit,
    onLaunchFormGuide: (ScholarshipOpportunity) -> Unit,
    onAskGyaanScholarship: (String) -> Unit,
    onOpenNmmsRevision: () -> Unit,
    onPortalOpenFailed: (String) -> Unit
) {
    val lang = uiState.currentLanguage
    val uriHandler = LocalUriHandler.current
    var gyaanQuery by remember { mutableStateOf("") }
    var filterAllClasses by remember { mutableStateOf(false) }

    val selectedState = uiState.selectedScholarshipState
    val filteredScholarships = if (filterAllClasses) {
        AdvanceLearningCatalog.filterScholarships(selectedState, null)
    } else {
        AdvanceLearningCatalog.filterScholarships(selectedState, uiState.selectedLevel)
    }

    val stateChips = listOf("Bihar", "Uttar Pradesh", "Jharkhand", "Rajasthan", "Madhya Pradesh", "Delhi NCR", "Maharashtra", "All States")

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
            // Hero Header
            SmartStudyPageHeroBanner(
                title = localized(
                    lang,
                    "आगामी छात्रवृत्ति और परीक्षाएँ (6–12 माह अग्रिम)",
                    "Upcoming Scholarships & Exams (6–12 Months Advance)"
                ),
                subtitle = "Filter by state & class. Tentative cycles are clearly marked until official portals finalize dates.",
                eyebrow = localized(lang, "छात्रवृत्ति एवं परीक्षा अलर्ट", "SCHOLARSHIP & EXAM ALERTS"),
                icon = Icons.Rounded.EmojiEvents,
                trailingContent = {
                    Button(
                        onClick = onOpenNmmsRevision,
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("scholarship_open_nmms_revision")
                    ) {
                        Icon(Icons.Rounded.Psychology, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("NMMS MAT+SAT & Routine", fontWeight = FontWeight.Bold)
                    }
                }
            )

            // State & Class Filter Card
            SmartStudySurfaceCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = localized(lang, "1. अपना राज्य चुनें (State Filter)", "1. Select State (Default from Profile)"),
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        stateChips.forEach { st ->
                            FilterChip(
                                selected = selectedState.equals(st, ignoreCase = true),
                                onClick = { onSelectState(st) },
                                label = { Text(st) },
                                modifier = Modifier.testTag("scholarship_state_${st.lowercase().replace(" ", "_")}")
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = localized(lang, "2. कक्षा चुनें (Class Filter)", "2. Class / Education Level"),
                            style = MaterialTheme.typography.labelLarge,
                            color = RoyalBlueDeep
                        )
                        FilterChip(
                            selected = filterAllClasses,
                            onClick = { filterAllClasses = !filterAllClasses },
                            label = { Text(if (filterAllClasses) "Showing All Classes" else "Show All Classes") }
                        )
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            EducationLevel.CLASS_7,
                            EducationLevel.CLASS_8,
                            EducationLevel.CLASS_9,
                            EducationLevel.CLASS_10,
                            EducationLevel.CLASS_11,
                            EducationLevel.CLASS_12,
                            EducationLevel.COLLEGE_UG
                        ).forEach { lvl ->
                            FilterChip(
                                selected = !filterAllClasses && uiState.selectedLevel == lvl,
                                onClick = {
                                    filterAllClasses = false
                                    onSelectLevel(lvl)
                                },
                                label = { Text(if (lang == AppLanguage.HINDI) lvl.labelHi else lvl.labelEn) }
                            )
                        }
                    }
                }

            // Direct Ask Gyan AI About Upcoming Scholarships
            Card(
                colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.72f)),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, PurpleDeep.copy(alpha = 0.25f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = PurpleDeep)
                        Text(
                            text = localized(
                                lang,
                                "GYAAN (ज्ञान) AI से छात्रवृत्ति या फॉर्म के बारे में पूछें",
                                "Ask Gyan AI About Upcoming Scholarships & Forms"
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            color = PurpleDeep
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "क्या बिहार में कक्षा 8 के लिए कोई छात्रवृत्ति आने वाली है?",
                            "Are any scholarships coming up in Bihar for Class 10?",
                            "What documents do I need for Bihar NMMS?",
                            "Bihar Class 12 & College scholarships"
                        ).forEach { sampleQ ->
                            Surface(
                                color = PureWhite,
                                shape = RoundedCornerShape(50),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable { gyaanQuery = sampleQ }
                            ) {
                                Text(
                                    text = sampleQ,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = RoyalBlueDeep
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = gyaanQuery,
                            onValueChange = { gyaanQuery = it },
                            placeholder = { Text("Ask e.g. 'Bihar Class 8 scholarship upcoming?'") },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("scholarship_gyaan_input")
                        )
                        Button(
                            onClick = {
                                val q = gyaanQuery.ifBlank {
                                    "Are any scholarships or applications coming up in $selectedState for ${uiState.selectedLevel.labelEn}?"
                                }
                                onAskGyaanScholarship(q)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("scholarship_ask_gyaan_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Ask Gyan AI")
                        }
                    }
                }
            }

            // Scholarship Opportunity Cards
            if (filteredScholarships.isEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, DividerSubtle)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "चुने गए राज्य ($selectedState) और कक्षा (${uiState.selectedLevel.labelHi}) के लिए कोई छात्रवृत्ति सूची नहीं मिली।",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkPrimary
                        )
                        Text(
                            text = "सभी राज्यों व कक्षाओं की छात्रवृत्तियां देखने के लिए फ़िल्टर साफ़ करें।",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                        OutlinedButton(
                            onClick = {
                                onSelectState("All States")
                                filterAllClasses = true
                            },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("scholarship_clear_filters")
                        ) {
                            Text("फ़िल्टर साफ़ करें (Clear Filters)")
                        }
                    }
                }
            }

            filteredScholarships.forEach { item ->
                val reminderState = uiState.scholarshipReminders.firstOrNull { it.scholarshipId == item.id }
                val optedIn = reminderState?.isOptedIn ?: false
                val completed = reminderState?.isFormCompleted ?: false

                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(22.dp),
                    border = if (item.isNewLaunchAlert) BorderStroke(2.dp, WarmYellow) else BorderStroke(1.dp, DividerSubtle),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (item.isNewLaunchAlert) {
                                Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "Launch Cycle Watch • ${item.states.first()}",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = InkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Surface(
                                color = if (item.isConfirmedDate) SuccessGreenSoft else WarmYellowSoft,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = item.statusBadge,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (item.isConfirmedDate) SuccessGreen else InkPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = item.applicableLevels.joinToString(", ") { it.labelEn },
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = RoyalBlueDeep
                                )
                            }
                        }

                        Text(item.titleEn, style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        Text(item.titleHi, style = MaterialTheme.typography.titleMedium, color = PurplePrimary)

                        Surface(color = SkyBlueSoft.copy(alpha = 0.45f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Expected Timeline (6–12 Months Advance):", style = MaterialTheme.typography.labelLarge, color = RoyalBlueDeep)
                                Text(item.expectedWindowEn, style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                                Text(item.expectedWindowHi, style = MaterialTheme.typography.bodySmall, color = PurpleDeep)
                            }
                        }

                        Text("Eligibility: ${if (lang == AppLanguage.HINDI) item.eligibilityHi else item.eligibilityEn}", style = MaterialTheme.typography.bodyMedium, color = InkPrimary)
                        Text(
                            text = if (lang == AppLanguage.HINDI) item.advanceGuidanceHi else item.advanceGuidanceEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )

                        // Required Documents Checklist
                        Surface(color = PurpleSoft.copy(alpha = 0.4f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Required Documents Checklist:", style = MaterialTheme.typography.labelLarge, color = PurpleDeep)
                                item.requiredDocuments.forEach { doc ->
                                    Text("✓ $doc", style = MaterialTheme.typography.bodySmall, color = InkPrimary)
                                }
                            }
                        }

                        // Opt-In Daily Gentle Reminder & Mark Form Completed Row
                        Surface(
                            color = if (completed) SuccessGreenSoft else WarmYellowSoft.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = RoyalBlueDeep, modifier = Modifier.size(20.dp))
                                        Column {
                                            Text(
                                                text = localized(lang, "दैनिक विनम्र रिमाइंडर (Opt-in)", "Daily Gentle Reminder (Opt-in)"),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = InkPrimary
                                            )
                                            Text(
                                                text = if (completed) "Paused — you marked this form completed!" else if (optedIn) "Active — gentle reminder until marked completed" else "Off — tap to receive gentle document/form reminders",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = InkSecondary
                                            )
                                        }
                                    }
                                    Switch(
                                        checked = optedIn && !completed,
                                        enabled = !completed,
                                        onCheckedChange = { onToggleReminder(item) },
                                        modifier = Modifier.testTag("scholarship_reminder_switch_${item.id}")
                                    )
                                }

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { onLaunchFormGuide(item) },
                                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("scholarship_fill_form_guide_${item.id}")
                                    ) {
                                        Icon(Icons.Rounded.School, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Yes, I want to fill this form / मुझे फॉर्म भरना है")
                                    }

                                    OutlinedButton(
                                        onClick = { onMarkCompleted(item, !completed) },
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("scholarship_mark_done_${item.id}")
                                    ) {
                                        Icon(Icons.Rounded.AssignmentTurnedIn, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (completed) "Completed ✓ (Undo)" else "Mark Form Completed")
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            try {
                                                uriHandler.openUri(item.officialPortalUrl)
                                            } catch (_: Exception) {
                                                onPortalOpenFailed("आधिकारिक पोर्टल (${item.officialPortalUrl}) खोलने में समस्या हुई। कृपया डिवाइस ब्राउज़र जांचें।")
                                            }
                                        },
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Official Portal")
                                    }
                                }
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Rounded.Security, contentDescription = null, tint = InkSecondary, modifier = Modifier.size(15.dp))
                            Text(
                                text = "Safety: Smart Study never asks for OTP/passwords and never submits official forms on your behalf (${item.officialPortalUrl}).",
                                style = MaterialTheme.typography.labelSmall,
                                color = InkSecondary
                            )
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
fun NmmsRevisionAndRoutineScreen(
    uiState: SmartStudyUiState,
    onChangeDisplayMode: (StudyDisplayMode) -> Unit,
    onSubmitNmmsPractice: (String, List<McqQuestion>, Map<String, Int>) -> Unit,
    onClearNmmsResult: () -> Unit,
    onAddRoutineToPlanner: (List<RoutineBlock>) -> Unit,
    onOpenPlanner: () -> Unit
) {
    val lang = uiState.currentLanguage
    val palette = studySheetPaletteFor(uiState.studyDisplayMode)

    var selectedMainTab by remember { mutableIntStateOf(0) } // 0 = MAT+SAT Practice & Revision, 1 = Routine Builder
    var paperMode by remember { mutableStateOf(NmmsPaperSection.COMBINED) }

    val activeTaggedQuestions = remember(paperMode) {
        when (paperMode) {
            NmmsPaperSection.COMBINED -> AdvanceLearningCatalog.nmmsQuestionBank
            else -> AdvanceLearningCatalog.nmmsQuestionBank.filter { it.paperSection == paperMode }
        }
    }
    val selectedAnswers = remember(paperMode) { mutableStateMapOf<String, Int>() }
    val result = uiState.nmmsPracticeResult
    val labels = listOf("A", "B", "C", "D")

    // Routine Builder state
    var availableHours by remember { mutableFloatStateOf(2.5f) }
    var schoolSchedule by remember { mutableStateOf("9:00 AM – 3:00 PM") }
    var coachingSchedule by remember { mutableStateOf("None (Self-Study)") }
    var focusPriority by remember { mutableStateOf("Balanced (School + NMMS MAT & SAT)") }
    var includeRest by remember { mutableStateOf(true) }

    val routineInput = RoutineBuilderInput(
        availableStudyHours = availableHours,
        schoolSchedule = schoolSchedule,
        coachingSchedule = coachingSchedule,
        focusPriority = focusPriority,
        includeGentleBreaksAndRest = includeRest
    )
    val generatedRoutine = remember(routineInput) {
        AdvanceLearningCatalog.buildSupportiveRoutine(routineInput)
    }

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
                title = localized(lang, "NMMS रिवीजन: MAT + SAT व दैनिक रूटीन", "NMMS Revision: MAT + SAT & Custom Routine"),
                subtitle = "Practice combined Mental Ability (MAT) + Scholastic (SAT) tests and build a calm, realistic daily routine.",
                eyebrow = "NMMS EXAM STUDIO",
                icon = Icons.Rounded.Psychology,
                trailingContent = {
                    DemoDataBadge("NMMS Prep Studio")
                }
            )

            StudyDisplayModeToggleBar(
                displayMode = uiState.studyDisplayMode,
                language = lang,
                onModeChange = onChangeDisplayMode
            )

            SmartStudySegmentedTabs(
                tabs = listOf("MAT + SAT Practice & Revision", "Supportive Routine Builder"),
                selectedIndex = selectedMainTab,
                onSelectTab = { selectedMainTab = it },
                testTagPrefix = "nmms_main_tab"
            )

            if (selectedMainTab == 0) {
                // High-Yield NMMS Revision Cards
                AdvanceLearningCatalog.nmmsRevisionCards.forEach { card ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = palette.cardBg),
                        border = BorderStroke(1.dp, palette.borderColor),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(if (lang == AppLanguage.HINDI) card.titleHi else card.titleEn, style = MaterialTheme.typography.titleMedium, color = palette.headingInk)
                            val points = if (lang == AppLanguage.HINDI) card.keyPointsHi else card.keyPointsEn
                            points.forEach { pt ->
                                Text("• $pt", style = MaterialTheme.typography.bodySmall, color = palette.bodyInk)
                            }
                        }
                    }
                }

                // Paper Mode Selector (Combined MAT+SAT / MAT Only / SAT Only)
                Card(
                    colors = CardDefaults.cardColors(containerColor = palette.cardBg),
                    border = BorderStroke(1.dp, palette.borderColor),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Select NMMS Practice Set", style = MaterialTheme.typography.titleMedium, color = palette.headingInk)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            NmmsPaperSection.entries.forEach { sec ->
                                FilterChip(
                                    selected = paperMode == sec,
                                    onClick = {
                                        onClearNmmsResult()
                                        selectedAnswers.clear()
                                        paperMode = sec
                                    },
                                    label = { Text(if (lang == AppLanguage.HINDI) sec.labelHi else sec.labelEn) },
                                    modifier = Modifier.testTag("nmms_mode_${sec.name.lowercase()}")
                                )
                            }
                        }

                        if (result != null) {
                            val matIds = AdvanceLearningCatalog.nmmsQuestionBank
                                .filter { it.paperSection == NmmsPaperSection.MAT }
                                .map { it.question.id }.toSet()
                            val matReviews = result.questionReviews.filter { it.question.id in matIds }
                            val satReviews = result.questionReviews.filter { it.question.id !in matIds }

                            Surface(
                                color = palette.highlightBg,
                                border = BorderStroke(1.dp, palette.borderColor),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "Result: ${result.correctCount} / ${result.totalQuestions} (${result.percentage}%)",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = palette.headingInk,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Correct: ${result.correctCount}  •  Incorrect: ${result.incorrectCount}  •  Unanswered: ${result.unansweredCount}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = palette.bodyInk
                                    )
                                    if (matReviews.isNotEmpty() || satReviews.isNotEmpty()) {
                                        Text(
                                            text = "Section Breakdown — MAT: ${matReviews.count { it.isCorrect }}/${matReviews.size}  |  SAT: ${satReviews.count { it.isCorrect }}/${satReviews.size}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = palette.headingInk
                                        )
                                    }
                                    OutlinedButton(onClick = {
                                        selectedAnswers.clear()
                                        onClearNmmsResult()
                                    }, shape = RoundedCornerShape(50)) {
                                        Text("Retry Practice Set")
                                    }
                                }
                            }
                        }

                        activeTaggedQuestions.forEachIndexed { idx, tagged ->
                            val q = tagged.question
                            Surface(
                                color = palette.subtleBlockBg,
                                border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.4f)),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(
                                        text = "${tagged.paperSection.name} • ${tagged.topicLabel}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = palette.mutedInk,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text("Q${idx + 1}. ${q.questionEn}", style = MaterialTheme.typography.titleMedium, color = palette.headingInk)
                                    Text(q.questionHi, style = MaterialTheme.typography.bodyMedium, color = palette.mutedInk)

                                    q.options.forEachIndexed { optIdx, optText ->
                                        val picked = if (result != null) {
                                            result.questionReviews.firstOrNull { it.question.id == q.id }?.selectedIndex == optIdx
                                        } else {
                                            selectedAnswers[q.id] == optIdx
                                        }
                                        val isCorrectOpt = result != null && optIdx == q.correctOptionIndex
                                        Surface(
                                            color = when {
                                                palette.isBlackAndWhite && picked -> Color(0xFFE2E8F0)
                                                isCorrectOpt -> SuccessGreenSoft
                                                result != null && picked && !isCorrectOpt -> ErrorRedSoft
                                                picked -> SkyBlueSoft
                                                else -> palette.cardBg
                                            },
                                            border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.45f)),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(10.dp))
                                                .clickable(enabled = result == null) { selectedAnswers[q.id] = optIdx }
                                        ) {
                                            Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                                RadioButton(
                                                    selected = picked,
                                                    onClick = if (result == null) { { selectedAnswers[q.id] = optIdx } } else null
                                                )
                                                Text(
                                                    text = "${labels.getOrElse(optIdx) { "" }}. $optText",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = palette.bodyInk,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (isCorrectOpt) {
                                                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = if (palette.isBlackAndWhite) Color.Black else SuccessGreen, modifier = Modifier.size(18.dp))
                                                } else if (result != null && picked && !isCorrectOpt) {
                                                    Icon(Icons.Rounded.Close, contentDescription = null, tint = if (palette.isBlackAndWhite) Color.Black else ErrorRed, modifier = Modifier.size(18.dp))
                                                }
                                            }
                                        }
                                    }

                                    if (result != null) {
                                        HorizontalDivider(color = palette.borderColor.copy(alpha = 0.3f))
                                        Text(
                                            text = "Correct Answer: ${labels.getOrElse(q.correctOptionIndex) { "" }}. ${q.options.getOrElse(q.correctOptionIndex) { "" }}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = palette.headingInk
                                        )
                                        Text("Explanation: ${q.explanation}", style = MaterialTheme.typography.bodySmall, color = palette.bodyInk)
                                    }
                                }
                            }
                        }

                        if (result == null) {
                            Button(
                                onClick = {
                                    onSubmitNmmsPractice(
                                        paperMode.labelEn,
                                        activeTaggedQuestions.map { it.question },
                                        selectedAnswers.toMap()
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = palette.buttonPrimaryBg, contentColor = palette.buttonPrimaryFg),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("nmms_submit_practice")
                            ) {
                                Text("Submit ${paperMode.name} Practice Set", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            } else {
                // Custom Supportive Routine Builder
                Card(
                    colors = CardDefaults.cardColors(containerColor = palette.cardBg),
                    border = BorderStroke(1.dp, palette.borderColor),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = localized(lang, "बिना दबाव के वास्तविक दैनिक समय-सारिणी बनाएँ", "Build a Realistic, Guilt-Free Daily Routine"),
                            style = MaterialTheme.typography.titleLarge,
                            color = palette.headingInk
                        )
                        Text(
                            text = "Tell us your available self-study hours, school timing, and coaching schedule. Rest & play time are always respected.",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.mutedInk
                        )

                        Text("Available Self-Study Hours Per Day:", style = MaterialTheme.typography.labelLarge, color = palette.headingInk)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(1.5f, 2.0f, 2.5f, 3.0f, 4.0f).forEach { hrs ->
                                FilterChip(
                                    selected = availableHours == hrs,
                                    onClick = { availableHours = hrs },
                                    label = { Text("$hrs hrs / day") }
                                )
                            }
                        }

                        Text("School Timing:", style = MaterialTheme.typography.labelLarge, color = palette.headingInk)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("7:00 AM – 1:00 PM", "9:00 AM – 3:00 PM", "10:00 AM – 4:00 PM").forEach { sch ->
                                FilterChip(
                                    selected = schoolSchedule == sch,
                                    onClick = { schoolSchedule = sch },
                                    label = { Text(sch) }
                                )
                            }
                        }

                        Text("Coaching / Tuition Timing:", style = MaterialTheme.typography.labelLarge, color = palette.headingInk)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("None (Self-Study)", "Morning 6–7 AM", "Evening 4–5 PM").forEach { chg ->
                                FilterChip(
                                    selected = coachingSchedule == chg,
                                    onClick = { coachingSchedule = chg },
                                    label = { Text(chg) }
                                )
                            }
                        }

                        Text("Focus Balance:", style = MaterialTheme.typography.labelLarge, color = palette.headingInk)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(
                                "Balanced (School + NMMS MAT & SAT)",
                                "Extra MAT Reasoning",
                                "Revision & Homework"
                            ).forEach { prio ->
                                FilterChip(
                                    selected = focusPriority == prio,
                                    onClick = { focusPriority = prio },
                                    label = { Text(prio) }
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Include Gentle Breaks & Rest Time", style = MaterialTheme.typography.bodyMedium, color = palette.bodyInk)
                            Switch(checked = includeRest, onCheckedChange = { includeRest = it })
                        }

                        HorizontalDivider(color = palette.borderColor.copy(alpha = 0.35f))

                        Text("Your Supportive Daily Plan", style = MaterialTheme.typography.titleMedium, color = palette.headingInk)
                        generatedRoutine.forEach { block ->
                            Surface(
                                color = if (block.isRestOrBreak) palette.highlightBg else palette.subtleBlockBg,
                                border = BorderStroke(1.dp, palette.borderColor.copy(alpha = 0.45f)),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (block.isRestOrBreak) Icons.Rounded.Verified else Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = palette.headingInk,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${block.timeSlot}  •  ${block.categoryTag}", style = MaterialTheme.typography.labelMedium, color = palette.mutedInk, fontWeight = FontWeight.Bold)
                                        Text(block.titleEn, style = MaterialTheme.typography.titleSmall, color = palette.headingInk)
                                        Text(block.titleHi, style = MaterialTheme.typography.bodySmall, color = palette.bodyInk)
                                    }
                                    Surface(color = palette.cardBg, shape = RoundedCornerShape(50)) {
                                        Text(
                                            text = "${block.durationMinutes} min",
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.headingInk
                                        )
                                    }
                                }
                            }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onAddRoutineToPlanner(generatedRoutine) },
                                colors = ButtonDefaults.buttonColors(containerColor = palette.buttonPrimaryBg, contentColor = palette.buttonPrimaryFg),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("routine_save_to_planner")
                            ) {
                                Icon(Icons.Rounded.CalendarMonth, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Add Study Blocks to Study Planner")
                            }
                            OutlinedButton(onClick = onOpenPlanner, shape = RoundedCornerShape(50)) {
                                Text("Open Study Planner")
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
