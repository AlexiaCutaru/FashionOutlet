
package com.example.outletfashion.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LuxuryColors = lightColorScheme(
    primary = LuxuryBlack,
    onPrimary = LuxuryWhite,
    background = LuxuryWhite,
    onBackground = LuxuryBlack,
    surface = LuxuryWhite,
    onSurface = LuxuryBlack,
    surfaceVariant = LuxuryLightGray,
    onSurfaceVariant = LuxuryBlack,
    outline = LuxuryGray,
    outlineVariant = LuxuryBorder,
    secondary = LuxuryBlack,
    onSecondary = LuxuryWhite,
    secondaryContainer = LuxuryLightGray,
    onSecondaryContainer = LuxuryBlack,
    tertiary = LuxuryBlack,
    onTertiary = LuxuryWhite,
    tertiaryContainer = LuxuryLightGray,
    onTertiaryContainer = LuxuryBlack,
    primaryContainer = LuxuryLightGray,
    onPrimaryContainer = LuxuryBlack,
    error = LuxuryRed
)

@Composable
fun OutletFashionTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LuxuryColors,
        typography = Typography,
        shapes = Shapes(
            small = RoundedCornerShape(2.dp),
            medium = RoundedCornerShape(4.dp),
            large = RoundedCornerShape(6.dp)
        ),
        content = content
    )
}
