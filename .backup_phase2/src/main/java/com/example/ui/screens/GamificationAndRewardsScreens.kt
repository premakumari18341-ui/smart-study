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
import com.example.data.model.LeaderboardEntry
import com.example.data.model.RewardDurationOption
import com.example.data.repository.SmartStudyCatalog
import com.example.ui.SmartStudyUiState
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.PlannedBadge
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

@Composable
fun PointsLeaderboardScreen(
    uiState: SmartStudyUiState,
    onTakeChapterTest: () -> Unit
) {
    val totalPoints = uiState.totalEarnedPoints
    val currentLevel = SmartStudyCatalog.levelForPoints(totalPoints)
    val span = (currentLevel.nextLevelPoints - currentLevel.minPoints).coerceAtLeast(1)
    val levelProgress = ((totalPoints - currentLevel.minPoints).toFloat() / span).coerceIn(0f, 1f)
    var reportDialogAlias by remember { mutableStateOf<String?>(null) }

    val safeAlias = uiState.activeStudent?.fullName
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Points, Levels & Leaderboard", style = MaterialTheme.typography.headlineLarge, color = RoyalBlueDeep)
                PlannedBadge("Live Sync Needs DB")
            }

            // Supportive, non-judgmental learning message
            Surface(color = SkyBlueSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Points celebrate steady practice and test completion—never your intelligence or personal worth. Duplicate submissions on the same chapter cannot farm extra points.",
                    style = MaterialTheme.typography.bodySmall,
                    color = RoyalBlueDeep,
                    modifier = Modifier.padding(12.dp)
                )
            }

            // Student Points & Level Progress Card
            Card(shape = RoundedCornerShape(22.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(RoyalBlueDeep, RoyalBlue, PurplePrimary)))
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(currentLevel.titleEn, style = MaterialTheme.typography.titleLarge, color = WarmYellow)
                                Text(currentLevel.titleHi, style = MaterialTheme.typography.bodySmall, color = SkyBlueSoft)
                            }
                            Surface(color = WarmYellow, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "$totalPoints pts",
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = InkPrimary,
                                    fontWeight = FontWeight.ExtraBold
                                )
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
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Next milestone: ${currentLevel.nextLevelPoints} pts",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite
                            )
                            TextButton(onClick = onTakeChapterTest) {
                                Text("Earn via Chapter Test →", color = WarmYellow)
                            }
                        }
                    }
                }
            }

            // Leaderboard Card (Safe aliases only + Report control + Demo badge)
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Leaderboard (Safe Aliases Only)", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        DemoDataBadge("Demo Ranks + Your Local Score")
                    }
                    Text(
                        text = "Child Safety: Phone numbers, addresses, and private student info are never displayed.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                    HorizontalDivider(color = DividerSubtle)

                    mergedLeaderboard.forEach { entry ->
                        Surface(
                            color = if (entry.isCurrentLearner) WarmYellowSoft else SkyBlueSoft.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(14.dp),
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
                                            color = if (entry.rank == 1) InkPrimary else PureWhite
                                        )
                                    }
                                    Column {
                                        Text(entry.safeDisplayName, style = MaterialTheme.typography.titleMedium, color = InkPrimary)
                                        Text("${entry.classLabel} • ${entry.levelTitle}", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                                    }
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("${entry.points} pts", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep, fontWeight = FontWeight.Bold)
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

@Composable
fun QuizChallengeScreen(
    onOpenRewards: () -> Unit
) {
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("One-to-One Quiz Challenge", style = MaterialTheme.typography.headlineLarge, color = RoyalBlueDeep)
                PlannedBadge("Coming Soon")
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = PurpleDeep),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.SportsEsports, contentDescription = null, tint = WarmYellow)
                        Text("Fair 1-on-1 Academic Match (Coming Soon)", style = MaterialTheme.typography.titleLarge, color = PureWhite)
                    }
                    Text(
                        text = "Compare chapter quiz accuracy head-to-head with another learner. Live matchmaking requires real-time backend sync and child-safe moderation before activation.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PureWhite.copy(alpha = 0.9f)
                    )
                }
            }

            // Challenge Rules Displayed Before Starting (Section 8)
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.Security, contentDescription = null, tint = RoyalBlue)
                        Text("Challenge Rules & Child-Safety Commitments", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                    }
                    Text(
                        text = "1. Same chapter & verified MCQ set for both participants.\n" +
                            "2. Winner earns verified practice points and may unlock a time-limited free Premium Course pass.\n" +
                            "3. Duplicate match rewards and repeated-farming attempts are blocked.\n" +
                            "4. Zero entry fees, zero real-money betting, zero gambling, and zero cash prizes.\n" +
                            "5. Private info is never exposed, and unmoderated real-time chat is disabled.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkPrimary
                    )
                    HorizontalDivider(color = DividerSubtle)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = {},
                            enabled = false,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text("Start Live Match (Requires Backend)")
                        }
                        OutlinedButton(onClick = onOpenRewards, shape = RoundedCornerShape(50)) {
                            Text("View Winner Course Rewards →")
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Premium Course — Temporary Rewards", style = MaterialTheme.typography.headlineLarge, color = RoyalBlueDeep)
                    Text("Time-limited winner rewards with automatic expiry. No payments or billing.", style = MaterialTheme.typography.bodySmall, color = InkSecondary)
                }
                PlannedBadge("Needs Backend Verify")
            }

            Surface(color = WarmYellowSoft, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Notice: Real payments, subscriptions, and billing are NOT active. Live premium course unlocking requires secure backend verification of quiz challenge wins.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkPrimary,
                    modifier = Modifier.padding(12.dp)
                )
            }

            // Admin-configurable Reward Duration Selector (1h, 2h, 5h, 6h)
            Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = PurplePrimary)
                        Text("Reward Duration Configuration (Admin / Preview)", style = MaterialTheme.typography.titleMedium, color = RoyalBlueDeep)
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
            }

            // Active Countdown Timer Display
            if (activePass != null) {
                val hrs = remainingSeconds / 3600
                val mins = (remainingSeconds % 3600) / 60
                val secs = remainingSeconds % 60
                val formattedRemaining = String.format("%02dh : %02dm : %02ds", hrs, mins, secs)

                Card(
                    colors = CardDefaults.cardColors(containerColor = if (remainingSeconds > 0) SuccessGreenSoft else PurpleSoft),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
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
                        Surface(color = PureWhite, shape = RoundedCornerShape(50)) {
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

            // Eligible vs Non-Eligible Premium Courses
            Text("Premium Courses", style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
            SmartStudyCatalog.premiumCourseCatalog.forEach { course ->
                Card(colors = CardDefaults.cardColors(containerColor = PureWhite), shape = RoundedCornerShape(18.dp)) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(color = SkyBlueSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = course.boardAndClasses,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = RoyalBlueDeep
                                )
                            }
                            if (course.isEligibleForReward) {
                                Surface(color = SuccessGreenSoft, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "Eligible for Quiz Reward",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SuccessGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            } else {
                                Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                    Text(
                                        text = "Not Reward Eligible",
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PurpleDeep
                                    )
                                }
                            }
                        }
                        Text(course.titleEn, style = MaterialTheme.typography.titleLarge, color = RoyalBlueDeep)
                        Text(course.titleHi, style = MaterialTheme.typography.bodySmall, color = PurplePrimary)
                        Text(course.description, style = MaterialTheme.typography.bodyMedium, color = InkSecondary)

                        if (course.isEligibleForReward) {
                            Button(
                                onClick = { onPreviewRewardPass(course.id, course.titleEn) },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue, contentColor = PureWhite),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.testTag("reward_preview_${course.id}")
                            ) {
                                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Preview ${uiState.configuredRewardDuration.label} Reward Timer")
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
