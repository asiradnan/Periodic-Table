package com.asiradnan.periodictable.data

import com.asiradnan.periodictable.i18n.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ElementFilterTest {

    @Test
    fun searchByAtomicNumberFindsElementAcrossNumeralSystems() {
        assertTrue(filterElements("79", AppLanguage.ENGLISH).any { it.symbol == "Au" })
        assertEquals(listOf("Au"), filterElements("৭৯", AppLanguage.BANGLA).map { it.symbol })
        assertEquals(listOf("Au"), filterElements("७९", AppLanguage.HINDI).map { it.symbol })
        assertEquals(listOf("Au"), filterElements("٧٩", AppLanguage.ARABIC).map { it.symbol })
        assertEquals(listOf("Au"), filterElements("۷۹", AppLanguage.URDU).map { it.symbol })
    }

    @Test
    fun searchByLocalizedNameWorksInMultipleLanguages() {
        assertEquals(listOf("Au"), filterElements("सोना", AppLanguage.HINDI).map { it.symbol })
        assertEquals(listOf("Au"), filterElements("ذهب", AppLanguage.ARABIC).map { it.symbol })
        assertEquals(listOf("H"), filterElements("水素", AppLanguage.JAPANESE).map { it.symbol })
        assertEquals(listOf("H"), filterElements("Wasserstoff", AppLanguage.GERMAN).map { it.symbol })
    }

    @Test
    fun filterByStateReturnsOnlyMatchingElements() {
        val liquids = filterElements(
            query = "",
            language = AppLanguage.ENGLISH,
            filter = ElementFilter.ByState(ElementState.LIQUID)
        )
        assertEquals(setOf("Br", "Hg"), liquids.map { it.symbol }.toSet())

        val gases = filterElements(
            query = "",
            language = AppLanguage.ENGLISH,
            filter = ElementFilter.ByState(ElementState.GAS)
        )
        assertTrue(gases.isNotEmpty())
        assertTrue(gases.all { it.state == ElementState.GAS })
    }

    @Test
    fun filterByKindCombinesWithSearchQuery() {
        val nobleGases = filterElements(
            query = "",
            language = AppLanguage.ENGLISH,
            filter = ElementFilter.ByKind(ElementKind.NOBLE_GAS)
        )
        assertTrue(nobleGases.isNotEmpty())
        assertTrue(nobleGases.all { it.kind == ElementKind.NOBLE_GAS })

        val neonOnly = filterElements(
            query = "Neon",
            language = AppLanguage.ENGLISH,
            filter = ElementFilter.ByKind(ElementKind.NOBLE_GAS)
        )
        assertEquals(listOf("Ne"), neonOnly.map { it.symbol })

        val noMatch = filterElements(
            query = "Gold",
            language = AppLanguage.ENGLISH,
            filter = ElementFilter.ByKind(ElementKind.NOBLE_GAS)
        )
        assertTrue(noMatch.isEmpty())
    }
}
