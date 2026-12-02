package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.PlayCircleOutline
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.components.LanguageSelectorDropdown
import com.example.ui.components.PlannedBadge
import com.example.ui.components.SmartStudyLogoEmblem
import com.example.ui.components.SmartStudyWordmark
import com.example.ui.components.localized
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.InkOnDarkMuted
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleCardBg
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueContainer
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueCardBg
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceBackground
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowCardBg
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeLandingScreen(
    currentLanguage: AppLanguage,
    isSignedInOrDemo: Boolean,
    onLanguageSelected: (AppLanguage) -> Unit,
    onNavigateLogin: () -> Unit,
    onNavigateRegister: () -> Unit,
    onNavigateDashboard: () -> Unit,
    onNavigateDemoWorkspace: () -> Unit,
    onNavigateAbout: () -> Unit,
    onNavigateContact: () -> Unit
) {
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    var mobileMenuOpen by remember { mutableStateOf(false) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceBackground)
    ) {
        val isWide = maxWidth >= 780.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .navigationBarsPadding()
        ) {
            // HERO + HEADER BAND (Reference Image 3)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(RoyalBlueDeep, RoyalBlue, RoyalBlueBright)
                        )
                    )
                    .statusBarsPadding()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // TOP NAVIGATION BAR
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 1140.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SmartStudyLogoEmblem(size = 44.dp)
                            SmartStudyWordmark(darkSurface = true, fontSizeSp = 20)
                        }

                        if (isWide) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                HeaderNavLink("Home", active = true) {
                                    coroutineScope.launch { scrollState.animateScrollTo(0) }
                                }
                                HeaderNavLink("Features") {
                                    coroutineScope.launch { scrollState.animateScrollTo(520) }
                                }
                                HeaderNavLink("Classes") {
                                    coroutineScope.launch { scrollState.animateScrollTo(920) }
                                }
                                HeaderNavLink("Exams") {
                                    coroutineScope.launch { scrollState.animateScrollTo(920) }
                                }
                                HeaderNavLink("Notes") {
                                    coroutineScope.launch { scrollState.animateScrollTo(520) }
                                }
                                HeaderNavLink("About", onClick = onNavigateAbout)
                                HeaderNavLink("Contact", onClick = onNavigateContact)
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            LanguageSelectorDropdown(
                                currentLanguage = currentLanguage,
                                onLanguageSelected = onLanguageSelected,
                                darkSurface = true
                            )
                            if (isSignedInOrDemo) {
                                Button(
                                    onClick = onNavigateDashboard,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = WarmYellow,
                                        contentColor = InkPrimary
                                    ),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.testTag("home_dashboard_button")
                                ) {
                                    Text("Dashboard", fontWeight = FontWeight.Bold)
                                }
                            } else {
                                OutlinedButton(
                                    onClick = onNavigateLogin,
                                    shape = RoundedCornerShape(50),
                                    border = androidx.compose.foundation.BorderStroke(1.2.dp, PureWhite),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                                    modifier = Modifier.testTag("home_login_button")
                                ) {
                                    Text(localized(currentLanguage, "लॉगिन", "Login"))
                                }
                                if (isWide) {
                                    Button(
                                        onClick = onNavigateRegister,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = WarmYellow,
                                            contentColor = InkPrimary
                                        ),
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier.testTag("home_signup_button")
                                    ) {
                                        Text(
                                            localized(currentLanguage, "साइन अप", "Sign Up"),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            if (!isWide) {
                                Box {
                                    IconButton(
                                        onClick = { mobileMenuOpen = true },
                                        modifier = Modifier.testTag("home_mobile_menu_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Menu,
                                            contentDescription = "Open navigation menu",
                                            tint = PureWhite
                                        )
                                    }
                                    DropdownMenu(
                                        expanded = mobileMenuOpen,
                                        onDismissRequest = { mobileMenuOpen = false }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Home") },
                                            onClick = {
                                                mobileMenuOpen = false
                                                coroutineScope.launch { scrollState.animateScrollTo(0) }
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Features & Notes") },
                                            onClick = {
                                                mobileMenuOpen = false
                                                coroutineScope.launch { scrollState.animateScrollTo(650) }
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Classes & Exams") },
                                            onClick = {
                                                mobileMenuOpen = false
                                                coroutineScope.launch { scrollState.animateScrollTo(1250) }
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("About Smart Study") },
                                            onClick = {
                                                mobileMenuOpen = false
                                                onNavigateAbout()
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Contact / Help") },
                                            onClick = {
                                                mobileMenuOpen = false
                                                onNavigateContact()
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Sign Up / Register") },
                                            onClick = {
                                                mobileMenuOpen = false
                                                onNavigateRegister()
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    // HERO CONTENT (Matches Reference Image 3 Layout)
                    if (isWide) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 1140.dp),
                            horizontalArrangement = Arrangement.spacedBy(24.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            HeroTextBlock(
                                currentLanguage = currentLanguage,
                                onGetStarted = onNavigateRegister,
                                onLearnMore = {
                                    coroutineScope.launch { scrollState.animateScrollTo(520) }
                                },
                                onDemoWorkspace = onNavigateDemoWorkspace,
                                modifier = Modifier.weight(1.1f)
                            )
                            HeroIllustrationCard(modifier = Modifier.weight(0.95f))
                            WhyChooseOverlayCard(
                                currentLanguage = currentLanguage,
                                onGetStarted = onNavigateRegister,
                                modifier = Modifier.weight(0.85f)
                            )
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            HeroTextBlock(
                                currentLanguage = currentLanguage,
                                onGetStarted = onNavigateRegister,
                                onLearnMore = {
                                    coroutineScope.launch { scrollState.animateScrollTo(680) }
                                },
                                onDemoWorkspace = onNavigateDemoWorkspace
                            )
                            HeroIllustrationCard()
                            WhyChooseOverlayCard(
                                currentLanguage = currentLanguage,
                                onGetStarted = onNavigateRegister
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(26.dp))

                    // BOTTOM FEATURE STRIP ON HERO (Phase 1 + Phase 2 Modules)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 1140.dp)
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HeroQuickFeatureTile(
                            title = localized(currentLanguage, "GYAAN (ज्ञान) शिक्षक", "GYAAN AI Teacher"),
                            subtitle = localized(currentLanguage, "हिंदी व अंग्रेजी चैट UI", "Hindi & English Chat UI"),
                            icon = Icons.Rounded.SmartToy,
                            containerColor = SkyBlueCardBg,
                            iconTint = RoyalBlueDeep,
                            badge = "Needs AI API",
                            onClick = onNavigateDemoWorkspace
                        )
                        HeroQuickFeatureTile(
                            title = localized(currentLanguage, "ज्ञान नोट्स जनरेटर", "Gyaan Notes + PDF"),
                            subtitle = localized(currentLanguage, "10 फॉर्मेट व PDF निर्यात", "10 study formats + PDF"),
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            containerColor = SkyBlueSoft,
                            iconTint = RoyalBlue,
                            badge = "Needs AI API",
                            onClick = onNavigateDemoWorkspace
                        )
                        HeroQuickFeatureTile(
                            title = localized(currentLanguage, "स्तर 1–4 पाठ्यक्रम", "Level 1–4 & Boards"),
                            subtitle = localized(currentLanguage, "NCERT / SCERT / CBSE", "Class 7–10 + Expandable"),
                            icon = Icons.Rounded.School,
                            containerColor = PurpleSoft,
                            iconTint = PurpleDeep,
                            badge = null,
                            onClick = onNavigateDemoWorkspace
                        )
                        HeroQuickFeatureTile(
                            title = localized(currentLanguage, "अध्याय टेस्ट व अंक", "Chapter Tests & Points"),
                            subtitle = localized(currentLanguage, "4-विकल्प MCQ व परिणाम", "4-option MCQs & review"),
                            icon = Icons.Rounded.Quiz,
                            containerColor = PurpleCardBg,
                            iconTint = PurpleDeep,
                            badge = null,
                            onClick = onNavigateDemoWorkspace
                        )
                        HeroQuickFeatureTile(
                            title = localized(currentLanguage, "1-बनाम-1 क्विज़ व इनाम", "Quiz & Course Rewards"),
                            subtitle = localized(currentLanguage, "नियम व टाइमर प्रीव्यू", "1h–6h pass preview"),
                            icon = Icons.Rounded.EmojiEvents,
                            containerColor = WarmYellowSoft,
                            iconTint = InkPrimary,
                            badge = "Coming Soon",
                            onClick = onNavigateDemoWorkspace
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            // MAIN WHITE CONTENT SECTIONS
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier.widthIn(max = 1140.dp),
                    verticalArrangement = Arrangement.spacedBy(28.dp)
                ) {
                    // PHASE 1 + PHASE 2 LEARNING ECOSYSTEM
                    SectionHeader(
                        eyebrow = localized(currentLanguage, "चरण 2 स्मार्ट शिक्षण मंच", "PHASE 2 SMART LEARNING PLATFORM"),
                        title = localized(
                            currentLanguage,
                            "Smart Study — चरण 1 व चरण 2 की संपूर्ण सीखने की व्यवस्था",
                            "Modern Learning with GYAAN (ज्ञान), Level 1–4 & Chapter Tests"
                        ),
                        subtitle = localized(
                            currentLanguage,
                            "कक्षा 6 से कॉलेज तक सिलेबस, NCERT/SCERT/CBSE अध्याय, 4-स्तरीय अभ्यास, GYAAN नोट्स और सुरक्षित छात्र प्रगति।",
                            "Built on Phase 1's strong foundation with Level 1–4 structured chapters, chapter tests, PDF draft export, and transparent API-ready AI workflows."
                        )
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        FeaturePillarCard(
                            title = localized(currentLanguage, "GYAAN (ज्ञान) AI शिक्षक", "GYAAN (ज्ञान) AI Teacher"),
                            description = "Bilingual Hindi & English chat interface with starter prompts, session history, Gyaan Practice, and Gyaan Quiz links.",
                            icon = Icons.Rounded.SmartToy,
                            accentBg = PurpleSoft,
                            accentTint = PurpleDeep,
                            statusText = "UI Ready • Needs AI API",
                            modifier = Modifier.widthIn(min = 240.dp, max = 360.dp),
                            onClick = onNavigateDemoWorkspace
                        )
                        FeaturePillarCard(
                            title = localized(currentLanguage, "ज्ञान नोट्स जनरेटर + PDF", "Gyaan Notes Generator"),
                            description = "Prompt & natural-language request modes supporting 10 formats (Notes, MCQs, Practice Papers) with editable draft & PDF export.",
                            icon = Icons.AutoMirrored.Rounded.MenuBook,
                            accentBg = SkyBlueSoft,
                            accentTint = RoyalBlue,
                            statusText = "PDF Active • Needs AI API",
                            modifier = Modifier.widthIn(min = 240.dp, max = 360.dp),
                            onClick = onNavigateDemoWorkspace
                        )
                        FeaturePillarCard(
                            title = localized(currentLanguage, "NCERT / SCERT / CBSE • स्तर 1–4", "Level 1–4 & Board Library"),
                            description = "Board -> Class (7–10 & expandable) -> Chapter -> Level 1 (Basic) to Level 4 (Exam Prep) plus local custom chapter upload.",
                            icon = Icons.Rounded.School,
                            accentBg = SkyBlueCardBg,
                            accentTint = RoyalBlueDeep,
                            statusText = "Phase 2 Active",
                            modifier = Modifier.widthIn(min = 240.dp, max = 360.dp),
                            onClick = onNavigateDemoWorkspace
                        )
                        FeaturePillarCard(
                            title = localized(currentLanguage, "अध्याय टेस्ट, अंक एवं इनाम", "Chapter Tests & Rewards"),
                            description = "4-option MCQs with explanations & revision areas, duplicate-guarded points, child-safe aliases, and 1h–6h reward pass previews.",
                            icon = Icons.Rounded.Quiz,
                            accentBg = WarmYellowSoft,
                            accentTint = InkPrimary,
                            statusText = "Local Active • Sync Needs DB",
                            modifier = Modifier.widthIn(min = 240.dp, max = 360.dp),
                            onClick = onNavigateDemoWorkspace
                        )
                        FeaturePillarCard(
                            title = localized(currentLanguage, "नोट्स लाइब्रेरी व स्टडी प्लानर", "Notes Library & Study Planner"),
                            description = "Preserved Phase 1 searchable notes, bookmarks, recently viewed chapters, and daily/weekly study goal planner.",
                            icon = Icons.Rounded.CalendarMonth,
                            accentBg = RoyalBlueContainer,
                            accentTint = RoyalBlueDeep,
                            statusText = "Phase 1 Preserved",
                            modifier = Modifier.widthIn(min = 240.dp, max = 360.dp),
                            onClick = onNavigateDemoWorkspace
                        )
                        FeaturePillarCard(
                            title = localized(currentLanguage, "1-बनाम-1 क्विज़ चैलेंज", "One-to-One Quiz Challenge"),
                            description = "Fair academic matchmaking rules upfront: zero entry fees, zero gambling, and child-safe alias protection.",
                            icon = Icons.Rounded.EmojiEvents,
                            accentBg = PurpleCardBg,
                            accentTint = PurpleDeep,
                            statusText = "Coming Soon",
                            modifier = Modifier.widthIn(min = 240.dp, max = 360.dp),
                            onClick = onNavigateDemoWorkspace
                        )
                    }

                    // CLASSES & EXAMS PREVIEW BAND
                    Card(
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DividerSubtle)
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = localized(
                                    currentLanguage,
                                    "विस्तार योग्य बोर्ड, कक्षाएं एवं परीक्षा श्रेणियाँ",
                                    "NCERT / SCERT / CBSE Boards, Levels 1–4 & Exam Tracks"
                                ),
                                style = MaterialTheme.typography.headlineMedium,
                                color = RoyalBlueDeep
                            )
                            Text(
                                text = "Organized Board -> Class (7, 8, 9, 10 + expandable Class 6 to College) -> Subject -> Chapter -> Level 1–4 learning pathways.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkSecondary
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(
                                    "NCERT / SCERT / CBSE",
                                    "Classes 7 – 10 Focus",
                                    "Level 1–4 Mastery",
                                    "Class 6 – 12 & College",
                                    "Scholarship Exams",
                                    "JEE / NEET / CUET"
                                ).forEach { chip ->
                                    Surface(
                                        color = SkyBlueSoft,
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = chip,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = RoyalBlueDeep,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Button(
                                    onClick = onNavigateRegister,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = RoyalBlue,
                                        contentColor = PureWhite
                                    ),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text("Create Student Account")
                                }
                                OutlinedButton(
                                    onClick = onNavigateDemoWorkspace,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text("Explore Demo Workspace")
                                }
                            }
                        }
                    }

                    // FUTURE ROADMAP TRANSPARENCY BAND
                    Card(
                        colors = CardDefaults.cardColors(containerColor = PurpleSoft.copy(alpha = 0.55f)),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = PurpleDeep
                                )
                                Text(
                                    text = localized(
                                        currentLanguage,
                                        "पारदर्शी API एवं बैकएंड स्थिति",
                                        "Transparent AI, Database & Multiplayer Roadmap"
                                    ),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PurpleDeep
                                )
                            }
                            Text(
                                text = "Phase 2 upgrades Smart Study with GYAAN (ज्ञान) interfaces, Level 1–4 NCERT/SCERT/CBSE curriculum, Chapter Tests, and PDF note drafts. Live AI generation, cloud test sync, multiplayer 1-to-1 quizzes, and premium reward verification clearly indicate required API/backend integration.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkPrimary
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SmartStudyCatalog.plannedFutureFeatures.take(6).forEach { feature ->
                                    Surface(
                                        color = PureWhite,
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = feature.titleEn,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = InkPrimary
                                            )
                                            PlannedBadge(text = feature.statusBadge)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // PRIVACY & SAFETY CARD
                    Card(
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        shape = RoundedCornerShape(20.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, DividerSubtle)
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(CircleShape)
                                    .background(SkyBlueSoft),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Security,
                                    contentDescription = "Student safety and privacy",
                                    tint = RoyalBlue
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = localized(
                                        currentLanguage,
                                        "छात्र सुरक्षा एवं गोपनीयता प्राथमिकता",
                                        "Student Safety, Guardian Consent & Privacy First"
                                    ),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = InkPrimary
                                )
                                Text(
                                    text = "No public student messaging in Phase 1, guardian consent planning for minors, and local-only Phase 1 storage until verified backend setup.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                        }
                    }
                }
            }

            // FOOTER (100% Smart Study Brand Ownership)
            Surface(
                color = RoyalBlueDeep,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier.widthIn(max = 1140.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                SmartStudyLogoEmblem(size = 40.dp)
                                Column {
                                    SmartStudyWordmark(darkSurface = true, fontSizeSp = 18)
                                    Text(
                                        text = stringResource(id = R.string.tagline_hi),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = WarmYellow
                                    )
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = onNavigateAbout) {
                                    Text("About", color = PureWhite)
                                }
                                TextButton(onClick = onNavigateContact) {
                                    Text("Contact / Help", color = PureWhite)
                                }
                                TextButton(onClick = onNavigateLogin) {
                                    Text("Login", color = WarmYellow)
                                }
                            }
                        }
                        HorizontalDivider(color = PureWhite.copy(alpha = 0.16f))
                        Text(
                            text = "© Smart Study Educational Platform • Phase 2 Upgrade • Support: help@smartstudy.edu",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkOnDarkMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderNavLink(
    label: String,
    active: Boolean = false,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (active) WarmYellow else PureWhite
        )
        if (active) {
            Spacer(modifier = Modifier.height(3.dp))
            Box(
                modifier = Modifier
                    .width(26.dp)
                    .height(2.5.dp)
                    .background(WarmYellow, RoundedCornerShape(50))
            )
        }
    }
}

@Composable
private fun HeroTextBlock(
    currentLanguage: AppLanguage,
    onGetStarted: () -> Unit,
    onLearnMore: () -> Unit,
    onDemoWorkspace: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            color = PureWhite.copy(alpha = 0.16f),
            shape = RoundedCornerShape(50)
        ) {
            Text(
                text = "PHASE 2 • GYAAN (ज्ञान) & SMART LEARNING",
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                style = MaterialTheme.typography.labelSmall,
                color = WarmYellow,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = PureWhite, fontWeight = FontWeight.ExtraBold)) {
                    append("Smart ")
                }
                withStyle(SpanStyle(color = WarmYellow, fontWeight = FontWeight.ExtraBold)) {
                    append("Study")
                }
                withStyle(SpanStyle(color = PureWhite, fontWeight = FontWeight.Bold)) {
                    append("\nYour Smart Learning Partner")
                }
            },
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 34.sp, lineHeight = 40.sp)
        )

        Text(
            text = stringResource(id = R.string.tagline_hi),
            style = MaterialTheme.typography.headlineMedium,
            color = WarmYellow,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = localized(
                currentLanguage,
                "Smart Study छात्रों को स्पष्ट अध्ययन सामग्री, व्यवस्थित सिलेबस और आत्मनिर्भर सीखने की आदत विकसित करने में मदद करता है।",
                "Smart Study is designed to help students learn concepts step by step, prepare for examinations, and build confident independent learning skills."
            ),
            style = MaterialTheme.typography.bodyLarge,
            color = PureWhite.copy(alpha = 0.94f)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onGetStarted,
                colors = ButtonDefaults.buttonColors(
                    containerColor = WarmYellow,
                    contentColor = InkPrimary
                ),
                shape = RoundedCornerShape(50),
                contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp),
                modifier = Modifier.testTag("hero_get_started_button")
            ) {
                Text(
                    text = localized(currentLanguage, "शुरू करें", "Get Started"),
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }

            OutlinedButton(
                onClick = onLearnMore,
                shape = RoundedCornerShape(50),
                border = androidx.compose.foundation.BorderStroke(1.2.dp, PureWhite.copy(alpha = 0.85f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                modifier = Modifier.testTag("hero_learn_more_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayCircleOutline,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(localized(currentLanguage, "और जानें", "Learn More"))
            }
        }

        TextButton(
            onClick = onDemoWorkspace,
            modifier = Modifier.testTag("hero_demo_preview_button")
        ) {
            Text(
                text = "Preview Student Dashboard (Demo Mode) →",
                color = WarmYellowSoft,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
private fun HeroIllustrationCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1672f / 941f)
            .clip(RoundedCornerShape(22.dp))
            .border(2.dp, WarmYellow.copy(alpha = 0.65f), RoundedCornerShape(22.dp))
            .background(RoyalBlueDeep),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_banner),
            contentDescription = stringResource(id = R.string.cd_hero_student),
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
private fun WhyChooseOverlayCard(
    currentLanguage: AppLanguage,
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = localized(currentLanguage, "क्यों चुनें Smart Study ?", "Why Choose Smart Study?"),
                style = MaterialTheme.typography.titleLarge,
                color = RoyalBlueDeep
            )
            val points = listOf(
                localized(currentLanguage, "कक्षा 6 से कॉलेज तक सामग्री", "Class 6 to College coverage"),
                localized(currentLanguage, "बोर्ड व प्रतियोगी परीक्षा संरचना", "Board & Competitive readiness"),
                localized(currentLanguage, "नोट्स, सिलेबस और स्टडी प्लानर", "Notes, Syllabus & Study Planner"),
                localized(currentLanguage, "सुरक्षित एवं अभिभावक-सहमति अनुकूल", "Safe & Privacy-First Platform")
            )
            points.forEach { item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = SuccessGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = item,
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkPrimary
                    )
                }
            }
            HorizontalDivider(color = DividerSubtle)
            Text(
                text = localized(
                    currentLanguage,
                    "आज ही शुरू करें अपनी सफलता की यात्रा!",
                    "Start your structured learning journey today!"
                ),
                style = MaterialTheme.typography.labelLarge,
                color = RoyalBlue,
                modifier = Modifier.clickable(onClick = onGetStarted)
            )
        }
    }
}

@Composable
private fun HeroQuickFeatureTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    iconTint: Color,
    badge: String?,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(195.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        color = containerColor,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(PureWhite),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconTint,
                        modifier = Modifier.size(22.dp)
                    )
                }
                if (badge != null) {
                    PlannedBadge(text = badge)
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = InkPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary
            )
        }
    }
}

@Composable
private fun SectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = eyebrow,
            style = MaterialTheme.typography.labelMedium,
            color = PurplePrimary,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = RoyalBlueDeep
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = InkSecondary
        )
    }
}

@Composable
private fun FeaturePillarCard(
    title: String,
    description: String,
    icon: ImageVector,
    accentBg: Color,
    accentTint: Color,
    statusText: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(accentBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = accentTint
                    )
                }
                Surface(
                    color = accentBg,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = statusText,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = accentTint,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = InkPrimary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = InkSecondary
            )
        }
    }
}
