package com.asiradnan.periodictable.data

import com.asiradnan.periodictable.utils.NumberTranslator
import com.asiradnan.periodictable.utils.banglaNames

sealed interface ElementFilter {
    val id: String
    fun label(isEnglish: Boolean): String

    data object All : ElementFilter {
        override val id: String = "all"
        override fun label(isEnglish: Boolean): String = if (isEnglish) "All" else "সব"
    }

    data class ByState(val state: ElementState) : ElementFilter {
        override val id: String = "state_${state.name}"
        override fun label(isEnglish: Boolean): String = state.label(isEnglish)
    }

    data class ByKind(val kind: ElementKind) : ElementFilter {
        override val id: String = "kind_${kind.name}"
        override fun label(isEnglish: Boolean): String = kind.label(isEnglish)
    }
}

val elementFilterOptions: List<ElementFilter> = buildList {
    add(ElementFilter.All)
    ElementState.entries.forEach { add(ElementFilter.ByState(it)) }
    ElementKind.entries.forEach { add(ElementFilter.ByKind(it)) }
}

fun filterElements(
    query: String,
    isEnglish: Boolean,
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
        val banglaAtomicNumberStr = NumberTranslator.translateToBangla(atomicNumberStr)
        val matchesAtomicNumber = atomicNumberStr.contains(trimmedQuery) ||
                banglaAtomicNumberStr.contains(trimmedQuery)

        val matchesSymbol = element.symbol.contains(trimmedQuery, ignoreCase = true)
        val matchesName = if (isEnglish) {
            element.name.contains(trimmedQuery, ignoreCase = true)
        } else {
            val index = element.atomicNumber - 1
            index in banglaNames.indices && banglaNames[index].contains(trimmedQuery, ignoreCase = true)
        }

        matchesName || matchesSymbol || matchesAtomicNumber
    }
}
