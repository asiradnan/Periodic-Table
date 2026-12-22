package com.asiradnan.periodictable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.asiradnan.periodictable.data.ElementFilter
import com.asiradnan.periodictable.data.elements
import com.asiradnan.periodictable.i18n.AppLanguage
import com.asiradnan.periodictable.ui.PeriodicTableUiState
import com.asiradnan.periodictable.ui.screens.ElementDetailScreen
import com.asiradnan.periodictable.ui.screens.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data class ElementDetailRoute(val atomicNumber: Int)

@Composable
fun PeriodicTableApp(
    modifier: Modifier = Modifier,
    uiState: PeriodicTableUiState,
    isDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit,
    onLanguageChanged: (AppLanguage) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onFilterSelected: (ElementFilter) -> Unit,
    onElementSelected: (Int) -> Unit,
) {
    val isExpandedWidth = LocalConfiguration.current.screenWidthDp.dp >= 600.dp

    if (isExpandedWidth) {
        val selectedElement = uiState.selectedElement

        Row(modifier = modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .weight(0.42f)
                    .fillMaxHeight()
            ) {
                HomeScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeChanged = onThemeChanged,
                    language = uiState.language,
                    onLanguageChanged = onLanguageChanged,
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = onFilterSelected,
                    filteredElements = uiState.filteredElements,
                    selectedAtomicNumber = selectedElement.atomicNumber,
                    onElementClick = onElementSelected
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
                    language = uiState.language,
                    onBackClick = {},
                    showBackButton = false
                )
            }
        }
    } else {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = modifier
        ) {
            composable<HomeRoute> {
                HomeScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeChanged = onThemeChanged,
                    language = uiState.language,
                    onLanguageChanged = onLanguageChanged,
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = onFilterSelected,
                    filteredElements = uiState.filteredElements,
                    onElementClick = { atomicNumber ->
                        onElementSelected(atomicNumber)
                        navController.navigate(ElementDetailRoute(atomicNumber)) {
                            launchSingleTop = true
                        }
                    },
                )
            }
            composable<ElementDetailRoute> { backStackEntry ->
                val route = backStackEntry.toRoute<ElementDetailRoute>()
                val element = elements.find { it.atomicNumber == route.atomicNumber }
                if (element != null) {
                    ElementDetailScreen(
                        element = element,
                        isDarkTheme = isDarkTheme,
                        language = uiState.language,
                        onBackClick = { navController.navigateUp() },
                        showBackButton = true
                    )
                }
            }
        }
    }
}
