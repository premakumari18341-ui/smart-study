package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.LockClock
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Storefront
import com.example.data.model.LeaderboardEntry
import com.example.data.model.RewardDurationOption
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PlannedBadge
import com.example.ui.components.PodiumSpot
import com.example.ui.components.SmartStudyCalloutBanner
import com.example.ui.components.SmartStudyDarkHeaderBanner
import com.example.ui.components.SmartStudyPageHeroBanner
import com.example.ui.components.SmartStudyPodiumRow
import com.example.ui.components.SmartStudyRewardItemCard
import com.example.ui.components.SmartStudyStatPillChip
import com.example.ui.components.SmartStudySurfaceCard
import com.example.ui.components.SmartStudyTableHeaderBar
import com.example.ui.theme.AmberCoinSoft
import com.example.ui.theme.AmberCoinText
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
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PointsLeaderboardScreen(
    uiState: SmartStudyUiState,
    onTakeChapterTest: () -> Unit,
    onOpenReels: () -> Unit,
    onOpenUnlockHistory: () -> Unit,
    onOpenQuizChallenge: () -> Unit,
    onOpenPointsShop: () -> Unit
) {
    val totalPoints = uiState.totalEarnedPoints
    val quizPoints = uiState.quizPointBalance
    val currentLevel = SmartStudyCatalog.levelForPoints(totalPoints + quizPoints * 25)
    val span = (currentLevel.nextLevelPoints - currentLevel.minPoints).coerceAtLeast(1)
    val levelProgress = (((totalPoints + quizPoints * 25) - currentLevel.minPoints).toFloat() / span).coerceIn(0f, 1f)
    var reportDialogAlias by remember { mutableStateOf<String?>(null) }

    val safeAlias = uiState.activeStudent?.displayName
        ?.split(" ")?.firstOrNull()
        ?.let { "$it (You)" } ?: "You (Local)"

    val mergedLeaderboard = (
        SmartStudyCatalog.demoLeaderboardAliases + LeaderboardEntry(
            rank = 0,
            safeDisplayName = safeAlias,
            classLabel = uiState.selectedLevel.labelEn,
            points = totalPoints,
            levelTitle = currentLevel.titleEn,
            isCurrentLearner = true,
            isDemoEntry = false
        )
        ).sortedByDescending { it.points }
        .mapIndexed { idx, entry -> entry.copy(rank = idx + 1) }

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
            val tPointBadgeText = if (uiState.isOwnerUnlimitedMode) "∞ T Points (Owner)" else "$quizPoints T Points"
            SmartStudyPageHeroBanner(
                eyebrow = "T POINTS & LEADERBOARD",
                title = "T Points & Leaderboard",
                subtitle = "प्रत्येक सत्यापित क्विज़ जीत पर +1 T Point अर्जित करें और अपनी अध्ययन रैंक देखें।",
                icon = Icons.Rounded.EmojiEvents,
                trailingContent = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SmartStudyStatPillChip(
                            label = tPointBadgeText,
                            icon = Icons.Rounded.AutoAwesome,
                            backgroundColor = WarmYellow,
                            contentColor = InkPrimary
                        )
                        PlannedBadge("Live Sync Needs DB")
                    }
                }
            )

            SmartStudyCalloutBanner(
                text = "T Points नियम: सत्यापित Chapter Test (≥60%), Today's Study Quiz या Quiz Challenge जीतने पर प्रति क्विज़ ठीक +1 T Point मिलता है। 2 T Points से Smart Study Reel 10 मिनट के लिए अनलॉक होती है।",
                icon = Icons.Rounded.Security,
                backgroundColor = SkyBlueSoft,
                borderColor = RoyalBlue.copy(alpha = 0.25f),
                contentColor = RoyalBlueDeep
            )

            // T Points Wallet + Practice XP Card
            Card(shape = RoundedCornerShape(22.dp), elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(RoyalBlueDeep, RoyalBlue, PurplePrimary)))
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(currentLevel.titleEn, style = MaterialTheme.typography.titleLarge, color = WarmYellow, fontWeight = FontWeight.ExtraBold)
                                Text(currentLevel.titleHi, style = MaterialTheme.typography.bodySmall, color = SkyBlueSoft)
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = tPointBadgeText,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = InkPrimary,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                                Surface(color = PureWhite.copy(alpha = 0.2f), shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "Practice XP: $totalPoints",
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = PureWhite
                                    )
                                }
                            }
                        }
                        LinearProgressIndicator(
                            progress = { levelProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = WarmYellow,
                            trackColor = PureWhite.copy(alpha = 0.25f)
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onOpenQuizChallenge,
                                colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("Play Quiz (+1 T Point)", fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = onOpenPointsShop,
                                colors = ButtonDefaults.buttonColors(containerColor = PureWhite, contentColor = RoyalBlueDeep),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("leaderboard_open_points_shop")
                            ) {
                                Icon(Icons.Rounded.Storefront, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("T Points Shop / कोड", fontWeight = FontWeight.Bold)
                            }
                            OutlinedButton(
                                onClick = onTakeChapterTest,
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.45f)),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("Chapter Test (+1 T Pt)")
                            }
                            OutlinedButton(
                                onClick = onOpenReels,
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.45f)),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("Reels (2 T Pts)")
                            }
                            OutlinedButton(
                                onClick = onOpenUnlockHistory,
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = PureWhite),
                                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.45f)),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text("Unlock History")
                            }
                        }
                    }
                }
            }

            // Reference Image 1 & 2 Podium (2-1-3 Top Learners)
            SmartStudyPodiumRow(
                topThree = mergedLeaderboard.take(3).map { entry ->
                    PodiumSpot(
                        rank = entry.rank,
                        name = entry.safeDisplayName,
                        pointsLabel = "${entry.points} XP",
                        subtitle = "${entry.classLabel} • ${entry.levelTitle}",
                        badges = listOf(entry.levelTitle),
                        isCurrentLearner = entry.isCurrentLearner
                    )
                }
            )

            // Leaderboard Table Card (Image 2 TableHeaderBar + crisp bordered rows)
            Card(
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.dp, CardBorderSubtle),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SmartStudyTableHeaderBar(title = "Top Learners Leaderboard (Safe Aliases Only)")
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Child Safety: Phone numbers, addresses, and private student info are never displayed.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(8.dp))
                            DemoDataBadge("Demo Ranks + Your Local Score")
                        }
                        HorizontalDivider(color = DividerSubtle)

                        mergedLeaderboard.forEach { entry ->
                            Surface(
                                color = if (entry.isCurrentLearner) WarmYellowSoft else PureWhite,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (entry.isCurrentLearner) WarmYellow else CardBorderSubtle
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clip(CircleShape)
                                                .background(if (entry.rank == 1) WarmYellow else RoyalBlue),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "#${entry.rank}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (entry.rank == 1) InkPrimary else PureWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Column {
                                            Text(entry.safeDisplayName, style = MaterialTheme.typography.titleMedium, color = InkPrimary, fontWeight = FontWeight.SemiBold)
                                            Text("${entry.classLabel} • ${entry.levelTitle}", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                        }
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("${entry.points} pts", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep, fontWeight = FontWeight.ExtraBold)
                                        if (!entry.isCurrentLearner) {
                                            IconButton(onClick = { reportDialogAlias = entry.safeDisplayName }) {
                                                Icon(Icons.Rounded.Flag, contentDescription = "Report alias", tint = InkSecondary, modifier = Modifier.size(18.dp))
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

    reportDialogAlias?.let { alias ->
        AlertDialog(
            onDismissRequest = { reportDialogAlias = null },
            title = { Text("Moderation & Safety Report") },
            text = {
                Text("Safety control preview for reporting \"$alias\". Live moderation & reporting workflows connect when the multi-student backend is enabled.")
            },
            confirmButton = {
                TextButton(onClick = { reportDialogAlias = null }) { Text("OK") }
            }
        )
    }
}

private data class DemoQuizMatchSpec(
    val matchId: String,
    val title: String,
    val chapterId: String,
    val chapterTitle: String,
    val targetWinScore: Int = 2
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizChallengeScreen(
    uiState: SmartStudyUiState,
    onVerifiedQuizWin: (matchId: String, chapterTitle: String, correctCount: Int, totalQuestions: Int) -> Unit,
    onOpenReels: () -> Unit,
    onOpenRewards: () -> Unit,
    onOpenPointsShop: () -> Unit
) {
    val matches = remember {
        listOf(
            DemoQuizMatchSpec("match_force_1", "Force & Pressure Challenge", "ch_sci_force", "Force & Pressure"),
            DemoQuizMatchSpec("match_light_2", "Light & Reflection Challenge", "ch_sci_light", "Light & Reflection"),
            DemoQuizMatchSpec("match_quad_3", "Quadratic & Trig Challenge", "ch_math_quad", "Quadratic & Trigonometry"),
            DemoQuizMatchSpec("match_weather_4", "Winds & Cyclones Challenge", "ch_sci_weather_7", "Winds, Storms & Cyclones")
        )
    }

    var selectedMatch by remember { mutableStateOf(matches.first()) }
    val matchQuestions = remember(selectedMatch) {
        SmartStudyCatalog.questionsForChapter(selectedMatch.chapterId).take(3)
    }
    var selectedAnswers by remember(selectedMatch) { mutableStateOf<Map<String, Int>>(emptyMap()) }
    var submittedMatchSummary by remember(selectedMatch) { mutableStateOf<String?>(null) }

    val alreadyWonMatch = uiState.pointTransactions.any { it.referenceId == selectedMatch.matchId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 940.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val tBalanceLabel = if (uiState.isOwnerUnlimitedMode) "∞ T Points (Owner)" else "${uiState.quizPointBalance} T Points"
            SmartStudyPageHeroBanner(
                eyebrow = "VERIFIED QUIZ ARENA",
                title = "Verified Quiz Challenge Arena",
                subtitle = "सत्यापित क्विज़ जीतें (स्कोर ≥ 2/3) और प्रत्येक अद्वितीय मैच पर ठीक +1 T Point अर्जित करें।",
                icon = Icons.Rounded.SportsEsports,
                gradientColors = listOf(RoyalBlueDeep, PurplePrimary, PurpleDeep),
                trailingContent = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SmartStudyStatPillChip(
                            label = tBalanceLabel,
                            icon = Icons.Rounded.AutoAwesome,
                            backgroundColor = WarmYellow,
                            contentColor = InkPrimary
                        )
                        DemoDataBadge("Local Match Verify")
                    }
                }
            )

            // Challenge Rules Displayed Before Starting
            SmartStudyCalloutBanner(
                text = "T Points एवं सुरक्षा नियम: 1. सही उत्तर देकर क्विज़ जीतें (+1 T Point)। 2. एक ही मैच से डुप्लिकेट अंक ब्लॉक हैं। 3. कोई प्रवेश शुल्क या सट्टेबाज़ी नहीं।",
                icon = Icons.Rounded.Security,
                backgroundColor = SkyBlueSoft,
                borderColor = RoyalBlue.copy(alpha = 0.25f),
                contentColor = RoyalBlueDeep
            )

            // Interactive Verified Quiz Match Selector & Questions
            SmartStudySurfaceCard(cornerRadius = 22.dp, elevation = 3.dp, contentPadding = PaddingValues(20.dp)) {
                Text("Select Verified Practice Match (+1 T Point on Win)", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    matches.forEach { m ->
                        val won = uiState.pointTransactions.any { it.referenceId == m.matchId }
                        FilterChip(
                            selected = selectedMatch.matchId == m.matchId,
                            onClick = { selectedMatch = m },
                            label = { Text(if (won) "${m.title} ✓" else m.title) },
                            modifier = Modifier.testTag("quiz_match_${m.matchId}")
                        )
                    }
                }

                if (alreadyWonMatch) {
                    SmartStudyCalloutBanner(
                        text = "Points already credited for \"${selectedMatch.title}\". Duplicate rewards for the same match are blocked — pick another match or Chapter Test!",
                        icon = Icons.Rounded.CheckCircle,
                        backgroundColor = SuccessGreenSoft,
                        borderColor = SuccessGreen.copy(alpha = 0.4f),
                        contentColor = SuccessGreen
                    )
                }

                HorizontalDivider(color = DividerSubtle)

                matchQuestions.forEachIndexed { idx, q ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Q${idx + 1}. ${q.questionEn}", style = MaterialTheme.typography.titleSmall, color = InkPrimary, fontWeight = FontWeight.Bold)
                        Text(q.questionHi, style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                        q.options.forEachIndexed { optIdx, optText ->
                            val picked = selectedAnswers[q.id] == optIdx
                            Surface(
                                color = if (picked) SkyBlueSoft else PureWhite,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(
                                    width = if (picked) 1.5.dp else 1.dp,
                                    color = if (picked) RoyalBlue else CardBorderSubtle
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { selectedAnswers = selectedAnswers + (q.id to optIdx) }
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (picked) RoyalBlueDeep else InkPrimary,
                                        fontWeight = if (picked) FontWeight.SemiBold else FontWeight.Normal,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = if (picked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                        contentDescription = null,
                                        tint = if (picked) RoyalBlue else InkSecondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                    HorizontalDivider(color = DividerSubtle)
                }

                submittedMatchSummary?.let { msg ->
                    SmartStudyCalloutBanner(
                        text = msg,
                        icon = Icons.Rounded.EmojiEvents,
                        backgroundColor = WarmYellowSoft,
                        borderColor = WarmYellow.copy(alpha = 0.6f),
                        contentColor = InkPrimary
                    )
                }

                FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            val correct = matchQuestions.count { q -> selectedAnswers[q.id] == q.correctOptionIndex }
                            val total = matchQuestions.size
                            if (correct >= selectedMatch.targetWinScore) {
                                onVerifiedQuizWin(selectedMatch.matchId, selectedMatch.chapterTitle, correct, total)
                                submittedMatchSummary = "Verified Win! स्कोर: $correct/$total — +1 T Point अर्जित किया गया!"
                            } else {
                                submittedMatchSummary = "आपका स्कोर: $correct/$total। +1 T Point के लिए कम से कम ${selectedMatch.targetWinScore}/$total आवश्यक हैं।"
                            }
                        },
                        enabled = selectedAnswers.size == matchQuestions.size && matchQuestions.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(containerColor = WarmYellow, contentColor = InkPrimary),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("quiz_challenge_submit")
                    ) {
                        Text("Verify & Submit Match", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(onClick = onOpenReels, shape = RoundedCornerShape(50)) {
                        Text(
                            if (uiState.isOwnerUnlimitedMode) "Smart Study Reels (∞ T Pts)"
                            else "Smart Study Reels (${uiState.quizPointBalance} T Pts)"
                        )
                    }
                    OutlinedButton(onClick = onOpenPointsShop, shape = RoundedCornerShape(50)) {
                        Text("T Points Shop")
                    }
                    OutlinedButton(onClick = onOpenRewards, shape = RoundedCornerShape(50)) {
                        Text("Course Rewards")
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PremiumRewardsScreen(
    uiState: SmartStudyUiState,
    onSelectDuration: (RewardDurationOption) -> Unit,
    onPreviewRewardPass: (courseId: String, courseTitle: String) -> Unit
) {
    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(uiState.activeRewardPass) {
        while (uiState.activeRewardPass != null) {
            nowMillis = System.currentTimeMillis()
            delay(1000)
        }
    }

    val activePass = uiState.activeRewardPass
    val remainingSeconds = if (activePass != null) {
        ((activePass.expiresAtMillis - nowMillis) / 1000L).coerceAtLeast(0L)
    } else 0L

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
            SmartStudyDarkHeaderBanner(
                title = "Rewards Store — Premium Courses",
                subtitle = if (uiState.isOwnerUnlimitedMode) {
                    "Owner Unlimited Mode सक्रिय — सभी कोर्स बिना T Point कटौती के अनलॉक।"
                } else {
                    "T Points एवं क्विज़ विजेता पुरस्कार पास (ऑटो-एक्सपायरी सहित)।"
                },
                icon = Icons.Rounded.Storefront,
                trailingPillText = if (uiState.isOwnerUnlimitedMode) "∞ T Points" else "${uiState.quizPointBalance} T Pts"
            )

            SmartStudyCalloutBanner(
                text = "Notice (Needs Backend Verify): Real payments, subscriptions, and billing are NOT active. Live premium course unlocking requires secure backend verification of quiz challenge wins.",
                icon = Icons.Rounded.VerifiedUser,
                backgroundColor = WarmYellowSoft,
                borderColor = WarmYellow.copy(alpha = 0.5f),
                contentColor = InkPrimary
            )

            // Admin-configurable Reward Duration Selector (1h, 2h, 5h, 6h)
            SmartStudySurfaceCard(cornerRadius = 20.dp, contentPadding = PaddingValues(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = PurplePrimary)
                        Text("Reward Duration Configuration (Admin / Preview)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
                    }
                    PlannedBadge("Needs Backend Verify")
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RewardDurationOption.entries.forEach { option ->
                        FilterChip(
                            selected = uiState.configuredRewardDuration == option,
                            onClick = { onSelectDuration(option) },
                            label = { Text(option.label) },
                            modifier = Modifier.testTag("reward_duration_${option.hours}h")
                        )
                    }
                }
            }

            // Active Countdown Timer Display
            if (activePass != null) {
                val hrs = remainingSeconds / 3600
                val mins = (remainingSeconds % 3600) / 60
                val secs = remainingSeconds % 60
                val formattedRemaining = String.format("%02dh : %02dm : %02ds", hrs, mins, secs)

                SmartStudySurfaceCard(
                    containerColor = if (remainingSeconds > 0) SuccessGreenSoft else PurpleSoft,
                    borderColor = if (remainingSeconds > 0) SuccessGreen.copy(alpha = 0.4f) else PurplePrimary.copy(alpha = 0.35f),
                    cornerRadius = 20.dp,
                    contentPadding = PaddingValues(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
                            Icon(Icons.Rounded.LockClock, contentDescription = null, tint = SuccessGreen)
                            Column {
                                Text("Preview Pass: ${activePass.courseTitle}", style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                                Text(
                                    text = if (remainingSeconds > 0) "Auto-expires after ${activePass.durationHours}h (Requires backend for live unlock)" else "Preview reward expired",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSecondary
                                )
                            }
                        }
                        Surface(color = PureWhite, shape = RoundedCornerShape(50), border = BorderStroke(1.dp, CardBorderSubtle)) {
                            Text(
                                text = formattedRemaining,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalBlueDeep,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Eligible vs Non-Eligible Premium Courses Grid (Image 6 uniform Rewards Store cards)
            Text("Premium Course Passes", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SmartStudyCatalog.premiumCourseCatalog.forEach { course ->
                    val unlockedForOwnerOrEligible = course.isEligibleForReward || uiState.isOwnerUnlimitedMode
                    SmartStudyRewardItemCard(
                        categoryTag = course.boardAndClasses,
                        title = course.titleEn,
                        subtitle = "${course.titleHi} • ${course.description}",
                        costLabel = when {
                            uiState.isOwnerUnlimitedMode -> "Owner Unlimited (0 T Pts)"
                            course.isEligibleForReward -> "Quiz Winner Pass (${uiState.configuredRewardDuration.label})"
                            else -> "Not Reward Eligible"
                        },
                        icon = if (unlockedForOwnerOrEligible) Icons.Rounded.EmojiEvents else Icons.Rounded.School,
                        iconTint = if (unlockedForOwnerOrEligible) AmberCoinText else PurpleDeep,
                        iconBg = if (unlockedForOwnerOrEligible) AmberCoinSoft else PurpleSoft,
                        actionLabel = when {
                            uiState.isOwnerUnlimitedMode -> "Unlock (Owner ∞)"
                            course.isEligibleForReward -> "Preview ${uiState.configuredRewardDuration.label}"
                            else -> "Locked"
                        },
                        enabled = unlockedForOwnerOrEligible,
                        onActionClick = { onPreviewRewardPass(course.id, course.titleEn) },
                        actionTestTag = if (unlockedForOwnerOrEligible) "reward_preview_${course.id}" else null,
                        modifier = Modifier.widthIn(min = 240.dp, max = 310.dp)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
