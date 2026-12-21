package com.example.gongreen.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ThemeForest = lightColorScheme(
    primary = olive_leaf,
    onPrimary = cornsilk,
    secondary = light_caramel,
    onSecondary = black_forest,
    tertiary = copper,
    background = cornsilk,
    onBackground = black_forest,
    surface = cornsilk1,
    onSurface = black_forest
)

@Composable
fun GonGreenTheme(
    content: @Composable () -> Unit
){
    MaterialTheme(
        colorScheme = ThemeForest,
        typography = Typography,
        content = content
    )
}