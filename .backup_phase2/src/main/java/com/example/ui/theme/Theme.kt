package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SmartStudyLightColorScheme = lightColorScheme(
    primary = RoyalBlue,
    onPrimary = PureWhite,
    primaryContainer = RoyalBlueContainer,
    onPrimaryContainer = RoyalBlueDeep,
    secondary = PurplePrimary,
    onSecondary = PureWhite,
    secondaryContainer = PurpleSoft,
    onSecondaryContainer = PurpleDeep,
    tertiary = SkyBlue,
    onTertiary = PureWhite,
    tertiaryContainer = SkyBlueSoft,
    onTertiaryContainer = RoyalBlueDeep,
    background = SurfaceBackground,
    onBackground = InkPrimary,
    surface = PureWhite,
    onSurface = InkPrimary,
    surfaceVariant = SurfaceMuted,
    onSurfaceVariant = InkSecondary,
    outline = DividerSubtle,
    error = ErrorRed,
    onError = PureWhite,
    errorContainer = ErrorRedSoft,
    onErrorContainer = ErrorRed
)

val SmartStudyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun SmartStudyTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SmartStudyLightColorScheme,
        typography = SmartStudyTypography,
        shapes = SmartStudyShapes,
        content = content
    )
}
