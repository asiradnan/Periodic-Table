package com.asiradnan.periodictable.data

import com.asiradnan.periodictable.utils.NumberTranslator
import com.asiradnan.periodictable.utils.banglaNames
import com.asiradnan.periodictable.utils.toBanglaKind
import com.asiradnan.periodictable.utils.toBanglaState

enum class FilterType {
    ALL,
    STATE,
    KIND
}

data class ElementFilterOption(
    val id: String,
    val type: FilterType,
    val value: String,
) {
    fun label(isEnglish: Boolean): String = when (type) {
        FilterType.ALL -> if (isEnglish) "All" else "সব"
        FilterType.STATE -> if (isEnglish) value else toBanglaState(value)
        FilterType.KIND -> if (isEnglish) value else toBanglaKind(value)
    }
}

val elementFilterOptions: List<ElementFilterOption> = listOf(
    ElementFilterOption("all", FilterType.ALL, ""),
    ElementFilterOption("state_gas", FilterType.STATE, "Gas"),
    ElementFilterOption("state_liquid", FilterType.STATE, "Liquid"),
    ElementFilterOption("state_solid", FilterType.STATE, "Solid"),
    ElementFilterOption("kind_alkali", FilterType.KIND, "Alkali Metal"),
    ElementFilterOption("kind_alkaline_earth", FilterType.KIND, "Alkaline Earth Metal"),
    ElementFilterOption("kind_transition", FilterType.KIND, "Transition Metal"),
    ElementFilterOption("kind_post_transition", FilterType.KIND, "Post Transition Metal"),
    ElementFilterOption("kind_metalloid", FilterType.KIND, "Metalloid"),
    ElementFilterOption("kind_nonmetal", FilterType.KIND, "Nonmetal"),
    ElementFilterOption("kind_halogen", FilterType.KIND, "Halogen"),
    ElementFilterOption("kind_noble_gas", FilterType.KIND, "Noble Gas"),
    ElementFilterOption("kind_lanthanide", FilterType.KIND, "Lanthanide"),
    ElementFilterOption("kind_actinide", FilterType.KIND, "Actinide"),
)

fun filterElements(
    query: String,
    isEnglish: Boolean,
    selectedFilterId: String = "all",
    source: List<Element> = elements
): List<Element> {
    val trimmedQuery = query.trim()
    val filterOption = elementFilterOptions.firstOrNull { it.id == selectedFilterId }
        ?: elementFilterOptions.first()

    return source.filter { element ->
        val matchesCategory = when (filterOption.type) {
            FilterType.ALL -> true
            FilterType.STATE -> element.state == filterOption.value
            FilterType.KIND -> element.kind == filterOption.value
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
