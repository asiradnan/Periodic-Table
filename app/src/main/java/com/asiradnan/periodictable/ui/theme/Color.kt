package com.asiradnan.periodictable.ui.theme

import androidx.compose.ui.graphics.Color
import com.asiradnan.periodictable.data.ElementKind

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

data class CategoryPalette(
    val container: Color,
    val border: Color,
    val accent: Color,
)

fun categoryPalette(kind: ElementKind, isDarkTheme: Boolean): CategoryPalette {
    val baseAccent = when (kind) {
        ElementKind.ALKALI_METAL -> if (isDarkTheme) Color(0xFFFF8A80) else Color(0xFFC62828)
        ElementKind.ALKALINE_EARTH_METAL -> if (isDarkTheme) Color(0xFFFFB74D) else Color(0xFFEF6C00)
        ElementKind.TRANSITION_METAL -> if (isDarkTheme) Color(0xFF64B5F6) else Color(0xFF1565C0)
        ElementKind.POST_TRANSITION_METAL -> if (isDarkTheme) Color(0xFF4DD0E1) else Color(0xFF00838F)
        ElementKind.METALLOID -> if (isDarkTheme) Color(0xFF81C784) else Color(0xFF2E7D32)
        ElementKind.NONMETAL -> if (isDarkTheme) Color(0xFF4DB6AC) else Color(0xFF00695C)
        ElementKind.HALOGEN -> if (isDarkTheme) Color(0xFFFFD54F) else Color(0xFFF9A825)
        ElementKind.NOBLE_GAS -> if (isDarkTheme) Color(0xFFBA68C8) else Color(0xFF6A1B9A)
        ElementKind.LANTHANIDE -> if (isDarkTheme) Color(0xFFF06292) else Color(0xFFAD1457)
        ElementKind.ACTINIDE -> if (isDarkTheme) Color(0xFFA1887F) else Color(0xFF5D4037)
    }

    return CategoryPalette(
        container = baseAccent.copy(alpha = if (isDarkTheme) 0.16f else 0.10f),
        border = baseAccent.copy(alpha = if (isDarkTheme) 0.42f else 0.30f),
        accent = baseAccent
    )
}
