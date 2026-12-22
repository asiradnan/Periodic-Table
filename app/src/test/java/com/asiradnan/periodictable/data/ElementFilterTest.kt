package com.asiradnan.periodictable.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ElementFilterTest {

    @Test
    fun searchByAtomicNumberFindsElementInEnglishAndBangla() {
        val goldEn = filterElements(query = "79", isEnglish = true)
        assertTrue(goldEn.any { it.symbol == "Au" && it.atomicNumber == 79 })

        val goldBn = filterElements(query = "৭৯", isEnglish = false)
        assertEquals(listOf("Au"), goldBn.map { it.symbol })
    }

    @Test
    fun filterByStateReturnsOnlyMatchingElements() {
        val liquids = filterElements(
            query = "",
            isEnglish = true,
            filter = ElementFilter.ByState(ElementState.LIQUID)
        )
        assertEquals(setOf("Br", "Hg"), liquids.map { it.symbol }.toSet())

        val gases = filterElements(
            query = "",
            isEnglish = true,
            filter = ElementFilter.ByState(ElementState.GAS)
        )
        assertTrue(gases.isNotEmpty())
        assertTrue(gases.all { it.state == ElementState.GAS })
    }

    @Test
    fun filterByKindCombinesWithSearchQuery() {
        val nobleGases = filterElements(
            query = "",
            isEnglish = true,
            filter = ElementFilter.ByKind(ElementKind.NOBLE_GAS)
        )
        assertTrue(nobleGases.isNotEmpty())
        assertTrue(nobleGases.all { it.kind == ElementKind.NOBLE_GAS })

        val neonOnly = filterElements(
            query = "Neon",
            isEnglish = true,
            filter = ElementFilter.ByKind(ElementKind.NOBLE_GAS)
        )
        assertEquals(listOf("Ne"), neonOnly.map { it.symbol })

        val noMatch = filterElements(
            query = "Gold",
            isEnglish = true,
            filter = ElementFilter.ByKind(ElementKind.NOBLE_GAS)
        )
        assertTrue(noMatch.isEmpty())
    }
}
