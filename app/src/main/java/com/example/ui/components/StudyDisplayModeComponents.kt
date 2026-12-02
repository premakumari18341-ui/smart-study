package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.StudyDisplayMode
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.PurpleDeep
import com.example.ui.theme.PurpleSoft
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.theme.WarmYellow
import com.example.ui.theme.WarmYellowSoft

data class StudySheetPalette(
    val isBlackAndWhite: Boolean,
    val containerBg: Color,
    val cardBg: Color,
    val subtleBlockBg: Color,
    val highlightBg: Color,
    val accentHeaderBg: Color,
    val accentHeaderFg: Color,
    val borderColor: Color,
    val headingInk: Color,
    val bodyInk: Color,
    val mutedInk: Color,
    val buttonPrimaryBg: Color,
    val buttonPrimaryFg: Color
)

fun studySheetPaletteFor(mode: StudyDisplayMode): StudySheetPalette {
    return if (mode == StudyDisplayMode.BLACK_AND_WHITE) {
        StudySheetPalette(
            isBlackAndWhite = true,
            containerBg = Color(0xFFFFFFFF),
            cardBg = Color(0xFFFFFFFF),
            subtleBlockBg = Color(0xFFF8FAFC),
            highlightBg = Color(0xFFF1F5F9),
            accentHeaderBg = Color(0xFF0F172A),
            accentHeaderFg = Color(0xFFFFFFFF),
            borderColor = Color(0xFF0F172A),
            headingInk = Color(0xFF000000),
            bodyInk = Color(0xFF0F172A),
            mutedInk = Color(0xFF334155),
            buttonPrimaryBg = Color(0xFF0F172A),
            buttonPrimaryFg = Color(0xFFFFFFFF)
        )
    } else {
        StudySheetPalette(
            isBlackAndWhite = false,
            containerBg = SkyBlueSoft.copy(alpha = 0.25f),
            cardBg = PureWhite,
            subtleBlockBg = SkyBlueSoft.copy(alpha = 0.45f),
            highlightBg = WarmYellowSoft,
            accentHeaderBg = RoyalBlueDeep,
            accentHeaderFg = WarmYellow,
            borderColor = DividerSubtle,
            headingInk = RoyalBlueDeep,
            bodyInk = InkPrimary,
            mutedInk = InkSecondary,
            buttonPrimaryBg = RoyalBlue,
            buttonPrimaryFg = PureWhite
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StudyDisplayModeToggleBar(
    displayMode: StudyDisplayMode,
    language: AppLanguage,
    onModeChange: (StudyDisplayMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val isBw = displayMode == StudyDisplayMode.BLACK_AND_WHITE
    Surface(
        color = if (isBw) Color(0xFFFFFFFF) else PurpleSoft.copy(alpha = 0.6f),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (isBw) Color(0xFF0F172A) else PurpleDeep.copy(alpha = 0.25f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = localized(language, "अध्ययन दृश्य / प्रिंट मोड", "Study View & Print Mode"),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isBw) Color(0xFF000000) else PurpleDeep,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isBw) {
                        localized(language, "स्याही-बचत ब्लैक एंड व्हाइट उच्च स्पष्टता सक्रिय", "Ink-friendly crisp Black & White typography active")
                    } else {
                        localized(language, "रंगीन स्मार्ट स्टडी दृश्य सक्रिय", "Vibrant Colorful Smart Study view active")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isBw) Color(0xFF1E293B) else InkSecondary
                )
            }
            Spacer(Modifier.width(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilterChip(
                    selected = displayMode == StudyDisplayMode.COLORFUL,
                    onClick = { onModeChange(StudyDisplayMode.COLORFUL) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Palette,
                            contentDescription = "Colorful Mode",
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("Colorful") },
                    modifier = Modifier.testTag("display_mode_colorful")
                )
                FilterChip(
                    selected = displayMode == StudyDisplayMode.BLACK_AND_WHITE,
                    onClick = { onModeChange(StudyDisplayMode.BLACK_AND_WHITE) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Contrast,
                            contentDescription = "Black and White Print Mode",
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("Black & White") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF0F172A),
                        selectedLabelColor = Color(0xFFFFFFFF),
                        selectedLeadingIconColor = Color(0xFFFFFFFF)
                    ),
                    modifier = Modifier.testTag("display_mode_bw")
                )
            }
        }
    }
}
