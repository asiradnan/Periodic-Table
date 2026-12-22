package com.asiradnan.periodictable.ui

import com.asiradnan.periodictable.data.ElementFilter
import com.asiradnan.periodictable.data.ElementKind
import com.asiradnan.periodictable.data.ElementState
import com.asiradnan.periodictable.i18n.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PeriodicTableViewModelTest {

    @Test
    fun searchAndFilterUpdateFilteredElements() {
        val viewModel = PeriodicTableViewModel()

        viewModel.onFilterSelected(ElementFilter.ByState(ElementState.LIQUID))
        assertEquals(setOf("Br", "Hg"), viewModel.uiState.value.filteredElements.map { it.symbol }.toSet())

        // Tapping active filter again resets to All
        viewModel.onFilterSelected(ElementFilter.ByState(ElementState.LIQUID))
        assertEquals(ElementFilter.All, viewModel.uiState.value.selectedFilter)
        assertEquals(118, viewModel.uiState.value.filteredElements.size)

        viewModel.onSearchQueryChange("79")
        assertTrue(viewModel.uiState.value.filteredElements.any { it.symbol == "Au" })
    }

    @Test
    fun languageSwitchRefiltersAndPersists() {
        var persistedLanguage: AppLanguage? = null
        val viewModel = PeriodicTableViewModel(
            initialLanguage = AppLanguage.ENGLISH,
            onPersistLanguage = { persistedLanguage = it }
        )

        viewModel.onSearchQueryChange("সোনা")
        assertTrue(viewModel.uiState.value.filteredElements.isEmpty())

        viewModel.onLanguageChanged(AppLanguage.BANGLA)
        assertEquals(AppLanguage.BANGLA, viewModel.uiState.value.language)
        assertEquals(AppLanguage.BANGLA, persistedLanguage)
        assertEquals(listOf("Au"), viewModel.uiState.value.filteredElements.map { it.symbol })
    }

    @Test
    fun themeAndSelectionUpdateStateAndPersist() {
        var persistedTheme: Boolean? = null
        val viewModel = PeriodicTableViewModel(
            initialDarkThemeOverride = null,
            onPersistDarkTheme = { persistedTheme = it }
        )

        viewModel.onThemeChanged(true)
        assertEquals(true, viewModel.uiState.value.darkThemeOverride)
        assertEquals(true, persistedTheme)

        viewModel.onElementSelected(47)
        assertEquals("Ag", viewModel.uiState.value.selectedElement.symbol)
        assertEquals(ElementKind.TRANSITION_METAL, viewModel.uiState.value.selectedElement.kind)
    }
}
