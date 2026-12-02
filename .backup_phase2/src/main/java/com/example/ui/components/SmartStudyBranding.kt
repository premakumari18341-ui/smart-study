package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueBright
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowDeep
import com.example.ui.theme.WarmYellowSoft

/**
 * Custom Smart Study emblem combining an open book, glowing lightbulb, and graduation cap
 * inspired directly by Reference Image 1 (Opening Logo).
 */
@Composable
fun SmartStudyLogoEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(RoyalBlue, RoyalBlueDeep)
                )
            )
            .border(
                width = (size * 0.045f).coerceAtLeast(1.5.dp),
                brush = Brush.linearGradient(listOf(WarmYellow, SkyBlue, WarmYellowDeep)),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.78f)) {
            val w = this.size.width
            val h = this.size.height

            // Soft golden lightbulb halo behind center
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(WarmYellow.copy(alpha = 0.85f), WarmYellow.copy(alpha = 0f)),
                    center = Offset(w * 0.5f, h * 0.44f),
                    radius = w * 0.36f
                ),
                radius = w * 0.36f,
                center = Offset(w * 0.5f, h * 0.44f)
            )

            // Glowing lightbulb sphere + rays
            drawCircle(
                color = WarmYellow,
                radius = w * 0.13f,
                center = Offset(w * 0.5f, h * 0.43f)
            )
            drawCircle(
                color = WarmYellowSoft,
                radius = w * 0.06f,
                center = Offset(w * 0.48f, h * 0.40f)
            )

            // Graduation cap diamond on top
            val capPath = Path().apply {
                moveTo(w * 0.5f, h * 0.07f)
                lineTo(w * 0.80f, h * 0.21f)
                lineTo(w * 0.5f, h * 0.33f)
                lineTo(w * 0.20f, h * 0.21f)
                close()
            }
            drawPath(capPath, color = RoyalBlueBright)
            drawPath(capPath, color = PureWhite.copy(alpha = 0.7f), style = Stroke(width = w * 0.022f))

            // Cap tassel in gold
            drawLine(
                color = WarmYellow,
                start = Offset(w * 0.76f, h * 0.22f),
                end = Offset(w * 0.78f, h * 0.45f),
                strokeWidth = w * 0.032f,
                cap = StrokeCap.Round
            )
            drawCircle(
                color = WarmYellowDeep,
                radius = w * 0.035f,
                center = Offset(w * 0.78f, h * 0.47f)
            )

            // Open Book wings (left & right pages)
            val leftPage = Path().apply {
                moveTo(w * 0.5f, h * 0.78f)
                quadraticTo(w * 0.27f, h * 0.72f, w * 0.11f, h * 0.77f)
                lineTo(w * 0.16f, h * 0.53f)
                quadraticTo(w * 0.34f, h * 0.50f, w * 0.5f, h * 0.62f)
                close()
            }
            val rightPage = Path().apply {
                moveTo(w * 0.5f, h * 0.78f)
                quadraticTo(w * 0.73f, h * 0.72f, w * 0.89f, h * 0.77f)
                lineTo(w * 0.84f, h * 0.53f)
                quadraticTo(w * 0.66f, h * 0.50f, w * 0.5f, h * 0.62f)
                close()
            }
            drawPath(leftPage, color = PureWhite)
            drawPath(rightPage, color = SkyBlueSoft)
            drawPath(leftPage, color = SkyBlue, style = Stroke(width = w * 0.025f))
            drawPath(rightPage, color = SkyBlue, style = Stroke(width = w * 0.025f))

            // Rising golden learner/flame swoosh from center spine
            val flamePath = Path().apply {
                moveTo(w * 0.5f, h * 0.76f)
                lineTo(w * 0.30f, h * 0.44f)
                lineTo(w * 0.5f, h * 0.57f)
                lineTo(w * 0.70f, h * 0.44f)
                close()
            }
            drawPath(flamePath, color = WarmYellow)

            // Golden bottom swoosh
            drawRoundRect(
                color = WarmYellow,
                topLeft = Offset(w * 0.22f, h * 0.84f),
                size = Size(w * 0.56f, h * 0.055f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
            )
        }
    }
}

@Composable
fun SmartStudyWordmark(
    modifier: Modifier = Modifier,
    darkSurface: Boolean = true,
    fontSizeSp: Int = 22
) {
    Column(modifier = modifier) {
        Text(
            text = buildAnnotatedString {
                withStyle(
                    SpanStyle(
                        color = if (darkSurface) PureWhite else RoyalBlueDeep,
                        fontWeight = FontWeight.ExtraBold
                    )
                ) {
                    append("Smart ")
                }
                withStyle(
                    SpanStyle(
                        color = if (darkSurface) WarmYellow else RoyalBlue,
                        fontWeight = FontWeight.ExtraBold
                    )
                ) {
                    append("Study")
                }
            },
            style = MaterialTheme.typography.titleLarge.copy(fontSize = fontSizeSp.sp)
        )
    }
}

@Composable
fun PlannedBadge(
    text: String = "Planned",
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = PurpleSoft,
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Schedule,
                contentDescription = null,
                tint = PurpleDeep,
                modifier = Modifier.size(13.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = PurpleDeep,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DemoDataBadge(
    text: String = "Demo Content",
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = WarmYellowSoft,
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = InkPrimary,
                modifier = Modifier.size(13.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = InkPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun LanguageSelectorDropdown(
    currentLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
    darkSurface: Boolean = false,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        Surface(
            modifier = Modifier
                .testTag("language_selector_button")
                .clip(RoundedCornerShape(50))
                .clickable { expanded = true },
            color = if (darkSurface) PureWhite.copy(alpha = 0.14f) else SkyBlueSoft,
            shape = RoundedCornerShape(50)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Language,
                    contentDescription = "Select language",
                    tint = if (darkSurface) PureWhite else RoyalBlueDeep,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = currentLanguage.shortLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (darkSurface) PureWhite else RoyalBlueDeep
                )
                Icon(
                    imageVector = Icons.Rounded.ArrowDropDown,
                    contentDescription = null,
                    tint = if (darkSurface) PureWhite else RoyalBlueDeep,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            AppLanguage.entries.forEach { lang ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = lang.label,
                            fontWeight = if (lang == currentLanguage) FontWeight.Bold else FontWeight.Normal,
                            color = if (lang == currentLanguage) RoyalBlue else InkPrimary
                        )
                    },
                    onClick = {
                        onLanguageSelected(lang)
                        expanded = false
                    }
                )
            }
        }
    }
}
