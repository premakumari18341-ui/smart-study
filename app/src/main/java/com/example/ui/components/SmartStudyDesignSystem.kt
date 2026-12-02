package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AmberCoinSoft
import com.example.ui.theme.AmberCoinText
import com.example.ui.theme.BronzeAccent
import com.example.ui.theme.BronzeMedalBg
import com.example.ui.theme.CardBorderSubtle
import com.example.ui.theme.CoralStreakSoft
import com.example.ui.theme.CoralStreakText
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldMedalBg
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.NavyBannerDark
import com.example.ui.theme.NavyBannerDeep
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurplePrimary
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SilverAccent
import com.example.ui.theme.SilverMedalBg
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.TealFocusDark
import com.example.ui.theme.TealFocusSurface
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft
import kotlinx.coroutines.delay

/**
 * Crisp 20dp-22dp rounded white surface card with 1dp border and soft elevation
 * matching Reference Images 2, 3, 4, 6, and 7.
 */
@Composable
fun SmartStudySurfaceCard(
    modifier: Modifier = Modifier,
    containerColor: Color = PureWhite,
    borderColor: Color = CardBorderSubtle,
    cornerRadius: Dp = 20.dp,
    elevation: Dp = 2.dp,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = RoundedCornerShape(cornerRadius),
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            content = content
        )
    }
}

/**
 * Full-width Royal Blue -> Purple gradient hero banner with decorative circles/sparkles
 * inspired by Reference Images 1 & 7. Responsive side-by-side or stacked accessory content.
 */
@Composable
fun SmartStudyPageHeroBanner(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    eyebrow: String? = null,
    icon: ImageVector? = null,
    gradientColors: List<Color> = listOf(RoyalBlueDeep, RoyalBlue, PurplePrimary),
    trailingContent: (@Composable () -> Unit)? = null
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(gradientColors))
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.06f),
                    radius = size.height * 0.65f,
                    center = Offset(size.width * 0.92f, size.height * 0.15f)
                )
                drawCircle(
                    color = WarmYellow.copy(alpha = 0.09f),
                    radius = size.height * 0.42f,
                    center = Offset(size.width * 0.08f, size.height * 0.95f)
                )
            }

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                val wide = maxWidth >= 600.dp && trailingContent != null
                if (wide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HeroTextColumn(
                            title = title,
                            subtitle = subtitle,
                            eyebrow = eyebrow,
                            icon = icon,
                            modifier = Modifier.weight(1f)
                        )
                        trailingContent?.invoke()
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        HeroTextColumn(
                            title = title,
                            subtitle = subtitle,
                            eyebrow = eyebrow,
                            icon = icon
                        )
                        trailingContent?.invoke()
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroTextColumn(
    title: String,
    subtitle: String,
    eyebrow: String?,
    icon: ImageVector?,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (!eyebrow.isNullOrBlank()) {
            Surface(
                color = PureWhite.copy(alpha = 0.16f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (icon != null) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = WarmYellow,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Text(
                        text = eyebrow,
                        style = MaterialTheme.typography.labelSmall,
                        color = WarmYellow,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = PureWhite,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = PureWhite.copy(alpha = 0.9f)
        )
    }
}

/**
 * Dark Slate-Navy header banner with Gold badge/metric on the right
 * inspired directly by Reference Image 6 (Rewards Store).
 */
@Composable
fun SmartStudyDarkHeaderBanner(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    trailingPillText: String? = null,
    trailingIcon: ImageVector? = Icons.Rounded.EmojiEvents
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = NavyBannerDark),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(NavyBannerDeep, NavyBannerDark)))
                .padding(18.dp)
        ) {
            val stacked = maxWidth < 460.dp && !trailingPillText.isNullOrBlank()
            val headerRow: @Composable () -> Unit = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(WarmYellow.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = WarmYellow,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge,
                            color = WarmYellow,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            if (stacked) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    headerRow()
                    if (!trailingPillText.isNullOrBlank()) {
                        DarkBannerBalancePill(trailingPillText, trailingIcon)
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) { headerRow() }
                    if (!trailingPillText.isNullOrBlank()) {
                        Spacer(Modifier.width(12.dp))
                        DarkBannerBalancePill(trailingPillText, trailingIcon)
                    }
                }
            }
        }
    }
}

@Composable
private fun DarkBannerBalancePill(text: String, icon: ImageVector?) {
    Surface(
        color = PureWhite.copy(alpha = 0.12f),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, WarmYellow.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, tint = WarmYellow, modifier = Modifier.size(18.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium,
                color = WarmYellow,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * Compact stat pill chip for TopBar & Hero headers (Coins, Streaks, XP).
 */
@Composable
fun SmartStudyStatPillChip(
    label: String,
    icon: ImageVector,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, contentColor.copy(alpha = 0.18f)),
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
        }
    }
}

/**
 * Pure white 20dp KPI card with soft tinted circular icon badge, bold number, and subtitle
 * matching Reference Image 7's 4-column stat strip.
 */
@Composable
fun SmartStudyKpiStatCard(
    label: String,
    valueText: String,
    subtitle: String,
    icon: ImageVector,
    iconTint: Color,
    iconContainerColor: Color,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, CardBorderSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(iconContainerColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = iconTint,
                        modifier = Modifier.size(21.dp)
                    )
                }
                Text(
                    text = valueText,
                    style = MaterialTheme.typography.headlineMedium,
                    color = RoyalBlueDeep,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = InkPrimary,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Segmented pill tab selector inspired by Reference Images 1, 4, and 7.
 */
@Composable
fun SmartStudySegmentedTabs(
    tabs: List<String>,
    selectedIndex: Int,
    onSelectTab: (Int) -> Unit,
    modifier: Modifier = Modifier,
    testTagPrefix: String = "segmented_tab"
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = SurfaceMuted,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, CardBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(5.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            tabs.forEachIndexed { idx, title ->
                val selected = idx == selectedIndex
                Surface(
                    color = if (selected) RoyalBlue else Color.Transparent,
                    shape = RoundedCornerShape(12.dp),
                    shadowElevation = if (selected) 2.dp else 0.dp,
                    modifier = Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSelectTab(idx) }
                        .testTag("${testTagPrefix}_$idx")
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) PureWhite else InkSecondary,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

/**
 * Daily Mission row item modeled on Reference Image 7's left-side Daily Missions card.
 */
@Composable
fun SmartStudyMissionRowCard(
    title: String,
    subtitle: String,
    progressRatio: Float,
    xpLabel: String,
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    isCompleted: Boolean,
    actionLabel: String,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = if (isCompleted) SuccessGreenSoft.copy(alpha = 0.45f) else PureWhite,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = if (isCompleted) 1.5.dp else 1.dp,
            color = if (isCompleted) SuccessGreen else CardBorderSubtle
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Rounded.CheckCircle else icon,
                    contentDescription = title,
                    tint = if (isCompleted) SuccessGreen else iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelLarge,
                        color = InkPrimary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        color = if (isCompleted) SuccessGreenSoft else AmberCoinSoft,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = xpLabel,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isCompleted) SuccessGreen else AmberCoinText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                LinearProgressIndicator(
                    progress = { progressRatio.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = if (isCompleted) SuccessGreen else RoyalBlue,
                    trackColor = SkyBlueSoft
                )
            }

            Button(
                onClick = onActionClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCompleted) SuccessGreen else RoyalBlue,
                    contentColor = PureWhite
                ),
                shape = RoundedCornerShape(50),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.defaultMinSize(minHeight = 40.dp)
            ) {
                Text(actionLabel, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(4.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
            }
        }
    }
}

data class PodiumSpot(
    val rank: Int,
    val name: String,
    val pointsLabel: String,
    val subtitle: String,
    val badges: List<String> = emptyList(),
    val isCurrentLearner: Boolean = false
)

/**
 * Top-3 2-1-3 Podium Cards modeled directly on Reference Images 1, 2 & 7.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SmartStudyPodiumRow(
    topThree: List<PodiumSpot>,
    modifier: Modifier = Modifier
) {
    if (topThree.isEmpty()) return
    val first = topThree.getOrNull(0)
    val second = topThree.getOrNull(1)
    val third = topThree.getOrNull(2)
    val ordered = listOfNotNull(second, first, third)

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val stacked = maxWidth < 460.dp
        if (stacked) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                topThree.forEach { spot ->
                    PodiumSpotCard(spot = spot, elevatedCenter = spot.rank == 1, modifier = Modifier.fillMaxWidth())
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                ordered.forEach { spot ->
                    PodiumSpotCard(
                        spot = spot,
                        elevatedCenter = spot.rank == 1,
                        modifier = Modifier
                            .weight(if (spot.rank == 1) 1.15f else 1f)
                            .padding(top = if (spot.rank == 1) 0.dp else 18.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PodiumSpotCard(
    spot: PodiumSpot,
    elevatedCenter: Boolean,
    modifier: Modifier = Modifier
) {
    val topWash = when (spot.rank) {
        1 -> GoldMedalBg
        2 -> SilverMedalBg
        else -> BronzeMedalBg
    }
    val medalColor = when (spot.rank) {
        1 -> GoldAccent
        2 -> SilverAccent
        else -> BronzeAccent
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(
            width = if (spot.isCurrentLearner || elevatedCenter) 1.8.dp else 1.dp,
            color = if (spot.isCurrentLearner) RoyalBlue else medalColor.copy(alpha = 0.65f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (elevatedCenter) 5.dp else 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(topWash, PureWhite)))
                    .padding(top = 14.dp, bottom = 8.dp, start = 12.dp, end = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(
                        modifier = Modifier
                            .size(if (elevatedCenter) 44.dp else 36.dp)
                            .clip(CircleShape)
                            .background(medalColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${spot.rank}",
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Text(
                        text = spot.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = InkPrimary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = spot.pointsLabel,
                    style = MaterialTheme.typography.titleLarge,
                    color = RoyalBlue,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = spot.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (spot.badges.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        spot.badges.take(2).forEach { badge ->
                            Surface(color = PurpleSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = badge,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PurpleDeep
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Royal-Purple leaderboard table header strip inspired by Reference Image 2.
 */
@Composable
fun SmartStudyTableHeaderBar(
    title: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
        color = RoyalBlue
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(RoyalBlue, PurplePrimary)))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = PureWhite,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Geometric shield/hexagon tier badge emblem inspired by Reference Images 3 & 7.
 */
@Composable
fun SmartStudyTierBadgeEmblem(
    title: String,
    tierLabel: String,
    accentColor: Color,
    softBg: Color,
    isUnlocked: Boolean,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = if (isUnlocked) PureWhite else SurfaceMuted.copy(alpha = 0.7f),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, if (isUnlocked) accentColor.copy(alpha = 0.45f) else CardBorderSubtle)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier.size(48.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    val w = size.width
                    val h = size.height
                    val hex = Path().apply {
                        moveTo(w * 0.5f, 0f)
                        lineTo(w * 0.94f, h * 0.25f)
                        lineTo(w * 0.94f, h * 0.75f)
                        lineTo(w * 0.5f, h)
                        lineTo(w * 0.06f, h * 0.75f)
                        lineTo(w * 0.06f, h * 0.25f)
                        close()
                    }
                    drawPath(hex, color = if (isUnlocked) softBg else DividerSubtle)
                    drawPath(
                        hex,
                        color = if (isUnlocked) accentColor else SilverAccent,
                        style = Stroke(width = 3.5f)
                    )
                }
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isUnlocked) accentColor else InkSecondary,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = if (isUnlocked) InkPrimary else InkSecondary,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
            Surface(
                color = if (isUnlocked) softBg else DividerSubtle.copy(alpha = 0.6f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = tierLabel,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isUnlocked) accentColor else InkSecondary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Clean Streak Calendar card inspired directly by Reference Image 3.
 */
@Composable
fun SmartStudyCalendarStreakCard(
    activeDaysCount: Int,
    completedUnits: Int,
    modifier: Modifier = Modifier
) {
    val weekdays = listOf("S", "M", "T", "W", "T", "F", "S")
    val daysCount = 30
    val highlightedCount = activeDaysCount.coerceIn(1, 28)

    SmartStudySurfaceCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(CoralStreakSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalFireDepartment,
                        contentDescription = null,
                        tint = CoralStreakText,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column {
                    Text(
                        text = "Study Activity Streak",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalBlueDeep,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "$activeDaysCount active checkpoints • $completedUnits units done",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary
                    )
                }
            }
            SmartStudyStatPillChip(
                label = "${activeDaysCount}d Streak",
                icon = Icons.Rounded.LocalFireDepartment,
                backgroundColor = CoralStreakSoft,
                contentColor = CoralStreakText
            )
        }

        HorizontalDivider(color = DividerSubtle)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            weekdays.forEach { day ->
                Text(
                    text = day,
                    style = MaterialTheme.typography.labelSmall,
                    color = InkSecondary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        val rows = (1..daysCount).chunked(7)
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            rows.forEach { week ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (idx in 0 until 7) {
                        val day = week.getOrNull(idx)
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(30.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (day != null) {
                                val active = day <= highlightedCount
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(if (active) SuccessGreenSoft else Color.Transparent),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$day",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (active) SuccessGreen else InkSecondary,
                                        fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Store / Reward item tile modeled directly on Reference Image 6 (Rewards Store).
 */
@Composable
fun SmartStudyRewardItemCard(
    categoryTag: String,
    title: String,
    subtitle: String,
    costLabel: String,
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    actionLabel: String,
    enabled: Boolean,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
    actionTestTag: String? = null
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, CardBorderSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                Surface(color = SurfaceMuted, shape = RoundedCornerShape(6.dp)) {
                    Text(
                        text = categoryTag.uppercase(),
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = InkSecondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(28.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = InkPrimary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Surface(color = AmberCoinSoft, shape = RoundedCornerShape(50)) {
                Text(
                    text = costLabel,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelMedium,
                    color = AmberCoinText,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Button(
                onClick = onActionClick,
                enabled = enabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = SuccessGreen,
                    contentColor = PureWhite
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 44.dp)
                    .then(if (actionTestTag != null) Modifier.testTag(actionTestTag) else Modifier)
            ) {
                Text(actionLabel, fontWeight = FontWeight.Bold, maxLines = 1)
            }
        }
    }
}

/**
 * Community / Note card styled after Reference Image 4 (star bookmark toggle, unread dot,
 * author badge with green active indicator, and crisp category pill).
 */
@Composable
fun SmartStudyDiscussionCard(
    title: String,
    previewText: String,
    categoryLabel: String,
    authorLabel: String,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    metaCountLabel: String? = null,
    unreadHighlight: Boolean = false,
    bookmarkTestTag: String? = null
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, if (isBookmarked) WarmYellowDeep else CardBorderSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (unreadHighlight) {
                        Box(
                            modifier = Modifier
                                .size(9.dp)
                                .clip(CircleShape)
                                .background(RoyalBlueBright)
                        )
                    }
                    Surface(color = SkyBlueSoft, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = categoryLabel,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = RoyalBlueDeep,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier
                        .size(48.dp)
                        .then(if (bookmarkTestTag != null) Modifier.testTag(bookmarkTestTag) else Modifier)
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Rounded.Star else Icons.Rounded.StarOutline,
                        contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark item",
                        tint = if (isBookmarked) WarmYellowDeep else InkSecondary
                    )
                }
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = RoyalBlueDeep,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = previewText,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            HorizontalDivider(color = DividerSubtle)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(PurpleSoft),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = authorLabel.firstOrNull()?.uppercase() ?: "S",
                            style = MaterialTheme.typography.labelSmall,
                            color = PurpleDeep,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = authorLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = InkSecondary,
                        maxLines = 1
                    )
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(EmeraldMint)
                    )
                }
                if (!metaCountLabel.isNullOrBlank()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.Visibility, contentDescription = null, tint = InkSecondary, modifier = Modifier.size(14.dp))
                        Text(metaCountLabel, style = MaterialTheme.typography.labelSmall, color = InkSecondary)
                    }
                }
            }
        }
    }
}

/**
 * Interactive Study Focus Timer widget inspired directly by Reference Image 5's Pomodoro panel.
 */
@Composable
fun SmartStudyFocusTimerCard(
    modifier: Modifier = Modifier,
    titleHi: String = "फोकस स्टडी टाइमर (25:00 Focus Mode)"
) {
    var totalSeconds by remember { mutableIntStateOf(25 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    var focusModeOn by remember { mutableStateOf(true) }

    LaunchedEffect(isRunning) {
        while (isRunning && totalSeconds > 0) {
            delay(1000L)
            totalSeconds -= 1
        }
        if (totalSeconds == 0) {
            isRunning = false
        }
    }

    val mins = totalSeconds / 60
    val secs = totalSeconds % 60
    val timeText = "%02d:%02d".format(mins, secs)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (focusModeOn) TealFocusDark else PureWhite
        ),
        border = BorderStroke(1.dp, if (focusModeOn) TealFocusSurface else CardBorderSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            val stacked = maxWidth < 460.dp
            val titleColor = if (focusModeOn) PureWhite else RoyalBlueDeep
            val mutedColor = if (focusModeOn) SkyBlueSoft.copy(alpha = 0.85f) else InkSecondary

            val leftInfo: @Composable () -> Unit = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Timer,
                            contentDescription = null,
                            tint = if (focusModeOn) WarmYellow else RoyalBlue,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = titleHi,
                            style = MaterialTheme.typography.titleMedium,
                            color = titleColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = if (isRunning) "एकाग्र सत्र सक्रिय — ध्यान भटकाए बिना पढ़ें।" else "25 मिनट के पोमोडोरो सत्र से अपनी पढ़ाई की रफ़्तार बढ़ाएँ।",
                        style = MaterialTheme.typography.bodySmall,
                        color = mutedColor
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Dark Focus Theme",
                            style = MaterialTheme.typography.labelMedium,
                            color = mutedColor
                        )
                        Switch(
                            checked = focusModeOn,
                            onCheckedChange = { focusModeOn = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = InkPrimary,
                                checkedTrackColor = WarmYellow
                            )
                        )
                    }
                }
            }

            val timerControls: @Composable () -> Unit = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = if (focusModeOn) TealFocusSurface else SkyBlueSoft,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = timeText,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            style = MaterialTheme.typography.headlineMedium,
                            color = if (focusModeOn) WarmYellow else RoyalBlueDeep,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Button(
                        onClick = { isRunning = !isRunning },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isRunning) CoralStreakText else SuccessGreen,
                            contentColor = PureWhite
                        ),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            imageVector = if (isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = if (isRunning) "Pause timer" else "Start timer",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (isRunning) "Pause" else "Start", fontWeight = FontWeight.Bold)
                    }
                    IconButton(
                        onClick = {
                            isRunning = false
                            totalSeconds = 25 * 60
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Reset 25:00 timer",
                            tint = if (focusModeOn) PureWhite else RoyalBlueDeep
                        )
                    }
                }
            }

            if (stacked) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    leftInfo()
                    timerControls()
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) { leftInfo() }
                    Spacer(Modifier.width(12.dp))
                    timerControls()
                }
            }
        }
    }
}

/**
 * Clean callout notice banner with left circular icon badge and crisp 1dp border.
 */
@Composable
fun SmartStudyCalloutBanner(
    text: String,
    icon: ImageVector,
    backgroundColor: Color,
    borderColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    trailingAction: (@Composable () -> Unit)? = null
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = backgroundColor,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(contentColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = contentColor,
                modifier = Modifier.weight(1f)
            )
            trailingAction?.invoke()
        }
    }
}

/**
 * Unified empty-state card with circular icon badge and clear guidance.
 */
@Composable
fun SmartStudyEmptyStateCard(
    title: String,
    message: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    SmartStudySurfaceCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(SkyBlueSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = RoyalBlue,
                    modifier = Modifier.size(26.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = RoyalBlueDeep,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = InkSecondary,
                textAlign = TextAlign.Center
            )
            if (!actionLabel.isNullOrBlank() && onActionClick != null) {
                Spacer(Modifier.height(4.dp))
                OutlinedButton(
                    onClick = onActionClick,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(actionLabel)
                }
            }
        }
    }
}
