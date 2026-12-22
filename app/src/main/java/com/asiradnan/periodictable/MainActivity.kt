package com.asiradnan.periodictable

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.asiradnan.periodictable.ui.PeriodicTableViewModel
import com.asiradnan.periodictable.ui.theme.PeriodicTableTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: PeriodicTableViewModel = viewModel {
                PeriodicTableViewModel(
                    initialDarkThemeOverride = ThemePreference.getDarkMode(applicationContext),
                    initialLanguage = ThemePreference.getLanguage(applicationContext),
                    onPersistDarkTheme = { ThemePreference.saveDarkMode(applicationContext, it) },
                    onPersistLanguage = { ThemePreference.saveLanguage(applicationContext, it) }
                )
            }
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val isDarkTheme = uiState.darkThemeOverride ?: isSystemInDarkTheme()
            val layoutDirection = if (uiState.language.isRtl) {
                LayoutDirection.Rtl
            } else {
                LayoutDirection.Ltr
            }

            PeriodicTableTheme(darkTheme = isDarkTheme) {
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = MaterialTheme.colorScheme.background
                    ) { innerPadding ->
                        PeriodicTableApp(
                            modifier = Modifier.padding(innerPadding),
                            uiState = uiState,
                            isDarkTheme = isDarkTheme,
                            onThemeChanged = viewModel::onThemeChanged,
                            onLanguageChanged = viewModel::onLanguageChanged,
                            onSearchQueryChange = viewModel::onSearchQueryChange,
                            onFilterSelected = viewModel::onFilterSelected,
                            onElementSelected = viewModel::onElementSelected
                        )
                    }
                }
            }
        }
    }
}
