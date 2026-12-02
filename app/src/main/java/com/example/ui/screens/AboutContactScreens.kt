package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.SmartStudyLogoEmblem
import com.example.ui.components.SmartStudyWordmark
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.SurfaceBackground
import com.example.ui.theme.WarmYellow

@Composable
fun AboutSmartStudyScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceBackground)
            .navigationBarsPadding()
    ) {
        Surface(
            color = RoyalBlueDeep,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = PureWhite
                    )
                }
                SmartStudyLogoEmblem(size = 36.dp)
                SmartStudyWordmark(darkSurface = true, fontSizeSp = 20)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 760.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                com.example.ui.components.SmartStudyPageHeroBanner(
                    title = "About Smart Study",
                    subtitle = "पढ़ो • सीखो • आगे बढ़ो — Learn • Practice • Grow",
                    eyebrow = "EDUCATIONAL MISSION & SAFETY",
                    icon = Icons.Rounded.School
                )

                com.example.ui.components.SmartStudySurfaceCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.School, contentDescription = null, tint = RoyalBlue)
                            Text(
                                text = "Our Educational Mission",
                                style = MaterialTheme.typography.titleLarge,
                                color = InkPrimary
                            )
                        }
                        Text(
                            text = "Smart Study is built to help students across India—from Class 6 through College and Skill courses—organize their syllabus, read clear concept notes in Hindi and English, and build calm, independent daily study habits.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = SkyBlueSoft.copy(alpha = 0.55f)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Security, contentDescription = null, tint = RoyalBlueDeep)
                            Text(
                                text = "Privacy & Student Safety Principles",
                                style = MaterialTheme.typography.titleLarge,
                                color = RoyalBlueDeep
                            )
                        }
                        Text(
                            text = "• Age-appropriate design with guardian-consent confirmation for students under 18.\n" +
                                "• No public student-to-student messaging in Phase 1.\n" +
                                "• No collection of unnecessary personal or location tracking data.\n" +
                                "• Clear separation between sample demo content and student-entered activity.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkPrimary
                        )
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = null, tint = PurplePrimary)
                            Text(
                                text = "Phase 2 Scope & Transparency",
                                style = MaterialTheme.typography.titleLarge,
                                color = InkPrimary
                            )
                        }
                        Text(
                            text = "This Phase 2 release builds on the complete Phase 1 foundation (branding, landing page, local auth, profile, syllabus, notes library, and planner) and adds GYAAN (ज्ञान) AI Teacher UI, Gyaan Notes Generator + PDF draft export, NCERT/SCERT/CBSE Level 1–4 chapters, Chapter Tests, local points/levels, and rule previews. Live AI API calls, cloud test sync, multiplayer 1-to-1 quizzes, and premium reward verification remain clearly marked as requiring backend/API integration.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ContactHelpScreen(
    onBack: () -> Unit
) {
    var topic by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var submittedNote by remember { mutableStateOf(false) }
    var validationError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceBackground)
            .navigationBarsPadding()
    ) {
        Surface(
            color = RoyalBlueDeep,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = PureWhite
                    )
                }
                SmartStudyLogoEmblem(size = 36.dp)
                SmartStudyWordmark(darkSurface = true, fontSizeSp = 20)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 720.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                com.example.ui.components.SmartStudyPageHeroBanner(
                    title = "Contact & Help Desk",
                    subtitle = "Classes, Syllabus, Notes, Study Planner या Gyaan AI उपयोग में सहायता प्राप्त करें।",
                    eyebrow = "SUPPORT DESK",
                    icon = Icons.Rounded.HelpOutline
                )

                com.example.ui.components.SmartStudySurfaceCard {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.HelpOutline, contentDescription = null, tint = RoyalBlue)
                            Text(
                                text = "Quick Help Guide",
                                style = MaterialTheme.typography.titleLarge,
                                color = InkPrimary
                            )
                        }
                        Text(
                            text = "• Can't sign in? Student accounts are stored locally on your device until cloud auth is connected. Create a local account or use Demo Mode.\n" +
                                "• Looking for GYAAN (ज्ञान) AI Teacher, Notes Generator, Level 1–4, or Chapter Tests? Open them directly from the Dashboard or sidebar.\n" +
                                "• Support Email (Support Desk): help@smartstudy.edu",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkSecondary
                        )
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, com.example.ui.theme.DividerSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Email, contentDescription = null, tint = PurplePrimary)
                            Text(
                                text = "Feedback Draft (Phase 1 Local Preview)",
                                style = MaterialTheme.typography.titleLarge,
                                color = InkPrimary
                            )
                        }
                        OutlinedTextField(
                            value = topic,
                            onValueChange = {
                                topic = it
                                submittedNote = false
                                validationError = false
                            },
                            isError = validationError && topic.isBlank() && message.isBlank(),
                            label = { Text("Subject / Topic") },
                            placeholder = { Text("e.g. Request for Class 10 Science chapters") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = message,
                            onValueChange = {
                                message = it
                                submittedNote = false
                                validationError = false
                            },
                            isError = validationError && topic.isBlank() && message.isBlank(),
                            label = { Text("Your Question or Suggestion") },
                            minLines = 3,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (validationError) {
                            Text(
                                text = "कृपया विषय (Topic) या संदेश (Message) में से कम से कम एक भरें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = ErrorRed
                            )
                        }
                        if (submittedNote) {
                            Surface(
                                color = SuccessGreenSoft,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = "Draft noted locally! Live support ticket submission requires backend API integration.",
                                    color = SuccessGreen,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                        Button(
                            onClick = {
                                if (topic.isBlank() && message.isBlank()) {
                                    validationError = true
                                    submittedNote = false
                                } else {
                                    validationError = false
                                    submittedNote = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = WarmYellow,
                                contentColor = InkPrimary
                            ),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Preview Feedback Submission", fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
