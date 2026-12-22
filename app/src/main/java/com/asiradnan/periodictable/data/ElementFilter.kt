package com.asiradnan.periodictable.data

import com.asiradnan.periodictable.i18n.AppLanguage
import com.asiradnan.periodictable.i18n.localizedName
import com.asiradnan.periodictable.i18n.strings

sealed interface ElementFilter {
    val id: String
    fun label(language: AppLanguage): String

    data object All : ElementFilter {
        override val id: String = "all"
        override fun label(language: AppLanguage): String = language.strings().filterAll
    }

    data class ByState(val state: ElementState) : ElementFilter {
        override val id: String = "state_${state.name}"
        override fun label(language: AppLanguage): String = language.strings().stateLabel(state)
    }

    data class ByKind(val kind: ElementKind) : ElementFilter {
        override val id: String = "kind_${kind.name}"
        override fun label(language: AppLanguage): String = language.strings().kindLabel(kind)
    }
}

val elementFilterOptions: List<ElementFilter> = buildList {
    add(ElementFilter.All)
    ElementState.entries.forEach { add(ElementFilter.ByState(it)) }
    ElementKind.entries.forEach { add(ElementFilter.ByKind(it)) }
}

fun filterElements(
    query: String,
    language: AppLanguage = AppLanguage.ENGLISH,
    filter: ElementFilter = ElementFilter.All,
    source: List<Element> = elements
): List<Element> {
    val trimmedQuery = query.trim()

    return source.filter { element ->
        val matchesCategory = when (filter) {
            ElementFilter.All -> true
            is ElementFilter.ByState -> element.state == filter.state
            is ElementFilter.ByKind -> element.kind == filter.kind
        }
        if (!matchesCategory) return@filter false
        if (trimmedQuery.isEmpty()) return@filter true

        val atomicNumberStr = element.atomicNumber.toString()
        val localizedAtomicNumberStr = language.formatDigits(atomicNumberStr)
        val matchesAtomicNumber = atomicNumberStr.contains(trimmedQuery) ||
                localizedAtomicNumberStr.contains(trimmedQuery)

        val matchesSymbol = element.symbol.contains(trimmedQuery, ignoreCase = true)
        val matchesLocalizedName = element.localizedName(language)
            .contains(trimmedQuery, ignoreCase = true)
        val matchesEnglishName = element.name.contains(trimmedQuery, ignoreCase = true)

        matchesLocalizedName || matchesEnglishName || matchesSymbol || matchesAtomicNumber
    }
}
