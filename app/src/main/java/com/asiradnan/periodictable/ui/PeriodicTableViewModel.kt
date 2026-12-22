package com.asiradnan.periodictable.ui

import androidx.lifecycle.ViewModel
import com.asiradnan.periodictable.data.Element
import com.asiradnan.periodictable.data.ElementFilter
import com.asiradnan.periodictable.data.elements
import com.asiradnan.periodictable.data.filterElements
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PeriodicTableUiState(
    val darkThemeOverride: Boolean? = null,
    val isEnglish: Boolean = true,
    val searchQuery: String = "",
    val selectedFilter: ElementFilter = ElementFilter.All,
    val selectedAtomicNumber: Int = 1,
    val filteredElements: List<Element> = elements,
) {
    val selectedElement: Element
        get() = elements.find { it.atomicNumber == selectedAtomicNumber } ?: elements.first()
}

class PeriodicTableViewModel(
    initialDarkThemeOverride: Boolean? = null,
    initialIsEnglish: Boolean = true,
    private val onPersistDarkTheme: (Boolean) -> Unit = {},
    private val onPersistLanguage: (Boolean) -> Unit = {},
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        PeriodicTableUiState(
            darkThemeOverride = initialDarkThemeOverride,
            isEnglish = initialIsEnglish,
            filteredElements = filterElements(
                query = "",
                isEnglish = initialIsEnglish,
                filter = ElementFilter.All
            )
        )
    )
    val uiState: StateFlow<PeriodicTableUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredElements = filterElements(
                    query = query,
                    isEnglish = state.isEnglish,
                    filter = state.selectedFilter
                )
            )
        }
    }

    fun onFilterSelected(filter: ElementFilter) {
        _uiState.update { state ->
            val nextFilter = if (state.selectedFilter == filter && filter != ElementFilter.All) {
                ElementFilter.All
            } else {
                filter
            }
            state.copy(
                selectedFilter = nextFilter,
                filteredElements = filterElements(
                    query = state.searchQuery,
                    isEnglish = state.isEnglish,
                    filter = nextFilter
                )
            )
        }
    }

    fun onElementSelected(atomicNumber: Int) {
        _uiState.update { it.copy(selectedAtomicNumber = atomicNumber) }
    }

    fun onThemeChanged(isDarkTheme: Boolean) {
        onPersistDarkTheme(isDarkTheme)
        _uiState.update { it.copy(darkThemeOverride = isDarkTheme) }
    }

    fun onLanguageChanged(isEnglish: Boolean) {
        onPersistLanguage(isEnglish)
        _uiState.update { state ->
            state.copy(
                isEnglish = isEnglish,
                filteredElements = filterElements(
                    query = state.searchQuery,
                    isEnglish = isEnglish,
                    filter = state.selectedFilter
                )
            )
        }
    }
}
