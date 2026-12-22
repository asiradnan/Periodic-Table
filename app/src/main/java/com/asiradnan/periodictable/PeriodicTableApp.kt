package com.asiradnan.periodictable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.asiradnan.periodictable.data.elements
import com.asiradnan.periodictable.ui.screens.ElementDetailScreen
import com.asiradnan.periodictable.ui.screens.HomeScreen

@Composable
fun PeriodicTableApp(
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit,
    isEnglish: Boolean,
    onLanguageChanged: (Boolean) -> Unit
) {
    val isExpandedWidth = LocalConfiguration.current.screenWidthDp.dp >= 600.dp
    var selectedAtomicNumber by rememberSaveable { mutableIntStateOf(1) }

    if (isExpandedWidth) {
        val selectedElement = elements.find { it.atomicNumber == selectedAtomicNumber }
            ?: elements.first()

        Row(modifier = modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(0.42f)
                    .fillMaxHeight()
            ) {
                HomeScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeChanged = onThemeChanged,
                    isEnglish = isEnglish,
                    onLanguageChanged = onLanguageChanged,
                    selectedAtomicNumber = selectedElement.atomicNumber,
                    onElementClick = { atomicNumber ->
                        selectedAtomicNumber = atomicNumber
                    }
                )
            }
            VerticalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f)
            )
            Box(
                modifier = Modifier
                    .weight(0.58f)
                    .fillMaxHeight()
            ) {
                ElementDetailScreen(
                    element = selectedElement,
                    isDarkTheme = isDarkTheme,
                    isEnglish = isEnglish,
                    onBackClick = {},
                    showBackButton = false
                )
            }
        }
    } else {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "homeScreen",
            modifier = modifier
        ) {
            composable("homeScreen") {
                HomeScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeChanged = onThemeChanged,
                    isEnglish = isEnglish,
                    onLanguageChanged = onLanguageChanged,
                    onElementClick = { atomicNumber ->
                        selectedAtomicNumber = atomicNumber
                        navController.navigate("elementDetail/$atomicNumber") {
                            launchSingleTop = true
                        }
                    },
                )
            }
            composable("elementDetail/{atomicNumber}") { backStackEntry ->
                val atomicNumber =
                    backStackEntry.arguments?.getString("atomicNumber")?.toIntOrNull()
                val element = elements.find { it.atomicNumber == atomicNumber }
                if (element != null) {
                    ElementDetailScreen(
                        element = element,
                        isDarkTheme = isDarkTheme,
                        isEnglish = isEnglish,
                        onBackClick = { navController.navigateUp() },
                        showBackButton = true
                    )
                }
            }
        }
    }
}
