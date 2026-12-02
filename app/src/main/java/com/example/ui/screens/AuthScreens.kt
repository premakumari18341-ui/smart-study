package com.example.ui.screens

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.DeviceType
import com.example.data.model.EducationGroup
import com.example.data.model.EducationLevel
import com.example.data.repository.RegistrationPayload
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.components.SmartStudyLogoEmblem
import com.example.ui.components.SmartStudyWordmark
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.ErrorRedSoft
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft

@Composable
fun LoginScreen(
    authError: String?,
    onClearError: () -> Unit,
    onLoginSubmit: (contact: String, password: String) -> Unit,
    onEnterDemoMode: () -> Unit,
    onNavigateRegister: () -> Unit,
    onBackHome: () -> Unit
) {
    var contact by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showForgotDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        com.example.ui.theme.SidebarIndigoDark,
                        RoyalBlueDeep,
                        RoyalBlue,
                        com.example.ui.theme.PurplePrimary
                    )
                )
            )
            .safeDrawingPadding()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 480.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackHome,
                    modifier = Modifier.testTag("login_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Home",
                        tint = PureWhite
                    )
                }
                Spacer(Modifier.width(8.dp))
                SmartStudyLogoEmblem(size = 40.dp)
                Spacer(Modifier.width(10.dp))
                SmartStudyWordmark(darkSurface = true, fontSizeSp = 20)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, com.example.ui.theme.DividerSubtle),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(color = com.example.ui.theme.PurpleSoft, shape = RoundedCornerShape(50)) {
                        Text(
                            text = "SMART STUDY STUDENT PORTAL",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = com.example.ui.theme.PurpleDeep,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "Student Login",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "Sign in to your Smart Study workspace.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkSecondary
                    )

                    Surface(
                        color = SkyBlueSoft,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = null,
                                tint = RoyalBlue
                            )
                            Text(
                                text = "Local Storage Mode: Student accounts are saved safely on this device.",
                                style = MaterialTheme.typography.bodySmall,
                                color = RoyalBlueDeep
                            )
                        }
                    }

                    if (authError != null) {
                        Surface(
                            color = ErrorRedSoft,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = authError,
                                color = ErrorRed,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = contact,
                        onValueChange = {
                            contact = it
                            onClearError()
                        },
                        label = { Text("Email or Mobile Number") },
                        placeholder = { Text("Enter your email or 10-digit mobile") },
                        leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_contact_input")
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            onClearError()
                        },
                        label = { Text("Password") },
                        leadingIcon = { Icon(Icons.Rounded.Lock, contentDescription = null) },
                        trailingIcon = {
                            IconButton(
                                onClick = { showPassword = !showPassword },
                                modifier = Modifier.testTag("login_toggle_password")
                            ) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (showPassword) "Hide password" else "Show password"
                                )
                            }
                        },
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("login_password_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = { showForgotDialog = true },
                            modifier = Modifier.testTag("login_forgot_password")
                        ) {
                            Text("Forgot Password?", color = RoyalBlue)
                        }
                    }

                    Button(
                        onClick = { onLoginSubmit(contact, password) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalBlue,
                            contentColor = PureWhite
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("login_submit_button")
                    ) {
                        Text("Secure Sign In", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = onEnterDemoMode,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("login_demo_button")
                    ) {
                        Text("Open Demo Mode (No Account Needed)")
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "New to Smart Study?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                        TextButton(
                            onClick = onNavigateRegister,
                            modifier = Modifier.testTag("login_go_register")
                        ) {
                            Text("Create New Account", fontWeight = FontWeight.Bold, color = RoyalBlue)
                        }
                    }
                }
            }
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            title = { Text("Password Recovery (Planned)") },
            text = {
                Text(
                    "In Phase 1, accounts are stored locally on this device without a cloud server. Automated email/SMS password reset will launch in Phase 2. You can create a new local account or explore Demo Mode right now."
                )
            },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) {
                    Text("Understood")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RegisterScreen(
    authError: String?,
    onClearError: () -> Unit,
    onRegisterSubmit: (RegistrationPayload) -> Unit,
    onNavigateLogin: () -> Unit,
    onBackHome: () -> Unit
) {
    var studentName by remember { mutableStateOf("") }
    var ageText by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    var selectedGroup by remember { mutableStateOf(EducationGroup.MIDDLE_SCHOOL) }
    var selectedLevel by remember { mutableStateOf(EducationLevel.CLASS_8) }
    var levelSectionExpanded by remember { mutableStateOf(true) }

    var selectedState by remember { mutableStateOf(SmartStudyCatalog.indianStates.first()) }
    var stateDropdownOpen by remember { mutableStateOf(false) }
    var district by remember { mutableStateOf("") }

    var preferredLanguage by remember { mutableStateOf(AppLanguage.BILINGUAL) }
    var selectedSubjects by remember { mutableStateOf(setOf("Science", "Mathematics")) }
    var selectedExams by remember { mutableStateOf(setOf("School & Board Exams")) }
    var selectedDevice by remember { mutableStateOf(DeviceType.SMARTPHONE) }
    var guardianConsentConfirmed by remember { mutableStateOf(false) }
    var localValidationError by remember { mutableStateOf<String?>(null) }

    val parsedAge = ageText.toIntOrNull()
    val requiresGuardianConsent = parsedAge != null && parsedAge < 18

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        com.example.ui.theme.SidebarIndigoDark,
                        RoyalBlueDeep,
                        RoyalBlue,
                        com.example.ui.theme.PurplePrimary
                    )
                )
            )
            .safeDrawingPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackHome,
                    modifier = Modifier.testTag("register_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Home",
                        tint = PureWhite
                    )
                }
                SmartStudyLogoEmblem(size = 38.dp)
                Spacer(Modifier.width(10.dp))
                SmartStudyWordmark(darkSurface = true, fontSizeSp = 20)
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(24.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, com.example.ui.theme.DividerSubtle),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Student Registration",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RoyalBlueDeep
                    )
                    Text(
                        text = "Enter only your own details. Smart Study never fills fictional personal data.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )

                    val displayError = localValidationError ?: authError
                    if (displayError != null) {
                        Surface(color = ErrorRedSoft, shape = RoundedCornerShape(12.dp)) {
                            Text(
                                text = displayError,
                                color = ErrorRed,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = studentName,
                        onValueChange = {
                            studentName = it
                            localValidationError = null
                            onClearError()
                        },
                        label = { Text("Student Name *") },
                        placeholder = { Text("Enter student full name") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("register_name_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = ageText,
                            onValueChange = { input ->
                                if (input.all { it.isDigit() } && input.length <= 2) {
                                    ageText = input
                                    localValidationError = null
                                }
                            },
                            label = { Text("Age *") },
                            placeholder = { Text("e.g. 14") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier
                                .weight(0.35f)
                                .testTag("register_age_input")
                        )

                        OutlinedTextField(
                            value = contact,
                            onValueChange = {
                                contact = it
                                localValidationError = null
                                onClearError()
                            },
                            label = { Text("Email or Mobile *") },
                            placeholder = { Text("Email or 10-digit mobile") },
                            singleLine = true,
                            modifier = Modifier
                                .weight(0.65f)
                                .testTag("register_contact_input")
                        )
                    }

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            localValidationError = null
                        },
                        label = { Text("Create Password * (min 6 chars)") },
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (showPassword) "Hide password" else "Show password"
                                )
                            }
                        },
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("register_password_input")
                    )

                    if (requiresGuardianConsent) {
                        Surface(
                            color = WarmYellowSoft,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { guardianConsentConfirmed = !guardianConsentConfirmed }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = guardianConsentConfirmed,
                                    onCheckedChange = { guardianConsentConfirmed = it },
                                    modifier = Modifier.testTag("register_guardian_checkbox")
                                )
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Guardian Consent (Required Under 18)",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = InkPrimary
                                    )
                                    Text(
                                        text = "Parent/Guardian approves using Smart Study for safe educational learning. Public messaging is disabled.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                            }
                        }
                    }

                    // Expandable Education Level & Class Selector
                    Surface(
                        color = SkyBlueSoft.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { levelSectionExpanded = !levelSectionExpanded },
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Education Level & Class *",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = RoyalBlueDeep
                                    )
                                    Text(
                                        text = "Selected: ${selectedLevel.labelEn} (${selectedLevel.labelHi})",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                                Icon(
                                    imageVector = if (levelSectionExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                    contentDescription = "Expand education levels",
                                    tint = RoyalBlue
                                )
                            }

                            if (levelSectionExpanded) {
                                Spacer(Modifier.height(10.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    EducationGroup.entries.forEach { group ->
                                        FilterChip(
                                            selected = selectedGroup == group,
                                            onClick = {
                                                selectedGroup = group
                                                val firstInGroup = EducationLevel.entries.first { it.group == group }
                                                selectedLevel = firstInGroup
                                            },
                                            label = { Text(group.labelEn, style = MaterialTheme.typography.labelSmall) }
                                        )
                                    }
                                }
                                Spacer(Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    EducationLevel.entries
                                        .filter { it.group == selectedGroup }
                                        .forEach { level ->
                                            FilterChip(
                                                selected = selectedLevel == level,
                                                onClick = { selectedLevel = level },
                                                label = { Text(level.labelEn) }
                                            )
                                        }
                                }
                            }
                        }
                    }

                    // State & District
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ExposedDropdownMenuBox(
                            expanded = stateDropdownOpen,
                            onExpandedChange = { stateDropdownOpen = !stateDropdownOpen },
                            modifier = Modifier.weight(1f)
                        ) {
                            OutlinedTextField(
                                value = selectedState,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("State") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = stateDropdownOpen)
                                },
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = stateDropdownOpen,
                                onDismissRequest = { stateDropdownOpen = false }
                            ) {
                                SmartStudyCatalog.indianStates.forEach { stateName ->
                                    DropdownMenuItem(
                                        text = { Text(stateName) },
                                        onClick = {
                                            selectedState = stateName
                                            stateDropdownOpen = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = district,
                            onValueChange = { district = it },
                            label = { Text("District") },
                            placeholder = { Text("Your district") },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("register_district_input")
                        )
                    }

                    Text(
                        text = "Preferred Language",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { lang ->
                            FilterChip(
                                selected = preferredLanguage == lang,
                                onClick = { preferredLanguage = lang },
                                label = { Text(lang.label) }
                            )
                        }
                    }

                    Text(
                        text = "Subjects of Interest",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SmartStudyCatalog.allSubjects.forEach { subject ->
                            val selected = subject in selectedSubjects
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    selectedSubjects = if (selected && selectedSubjects.size > 1) {
                                        selectedSubjects - subject
                                    } else {
                                        selectedSubjects + subject
                                    }
                                },
                                label = { Text(subject) }
                            )
                        }
                    }

                    Text(
                        text = "Examination Interests",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SmartStudyCatalog.examOptions.forEach { exam ->
                            val selected = exam.nameEn in selectedExams
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    selectedExams = if (selected) {
                                        selectedExams - exam.nameEn
                                    } else {
                                        selectedExams + exam.nameEn
                                    }
                                },
                                label = { Text(exam.nameEn) }
                            )
                        }
                    }

                    Text(
                        text = "Available Device",
                        style = MaterialTheme.typography.labelLarge,
                        color = RoyalBlueDeep
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        DeviceType.entries.forEach { device ->
                            FilterChip(
                                selected = selectedDevice == device,
                                onClick = { selectedDevice = device },
                                label = { Text(device.label) }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            when {
                                studentName.isBlank() -> {
                                    localValidationError = "Please enter the student's name."
                                }
                                parsedAge == null || parsedAge !in 6..65 -> {
                                    localValidationError = "Please enter a valid age between 6 and 65."
                                }
                                contact.isBlank() -> {
                                    localValidationError = "Please enter an email address or mobile number."
                                }
                                password.length < 6 -> {
                                    localValidationError = "Password must be at least 6 characters."
                                }
                                requiresGuardianConsent && !guardianConsentConfirmed -> {
                                    localValidationError = "Please confirm Guardian Consent for students under 18."
                                }
                                else -> {
                                    onRegisterSubmit(
                                        RegistrationPayload(
                                            fullName = studentName,
                                            age = parsedAge,
                                            contact = contact,
                                            rawPassword = password,
                                            educationLevel = selectedLevel,
                                            state = selectedState,
                                            district = district.ifBlank { "Not specified" },
                                            preferredLanguage = preferredLanguage,
                                            subjects = selectedSubjects,
                                            examInterests = selectedExams.ifEmpty { setOf("School & Board Exams") },
                                            availableDevice = selectedDevice,
                                            guardianConsentConfirmed = !requiresGuardianConsent || guardianConsentConfirmed
                                        )
                                    )
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WarmYellow,
                            contentColor = InkPrimary
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("register_submit_button")
                    ) {
                        Text("Create Local Student Account", fontWeight = FontWeight.Bold)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Already have a local account?", color = InkSecondary)
                        TextButton(onClick = onNavigateLogin) {
                            Text("Sign In", fontWeight = FontWeight.Bold, color = RoyalBlue)
                        }
                    }
                }
            }
        }
    }
}
