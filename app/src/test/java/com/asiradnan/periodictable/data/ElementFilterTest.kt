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
        val liquids = filterElements(query = "", isEnglish = true, selectedFilterId = "state_liquid")
        assertEquals(setOf("Br", "Hg"), liquids.map { it.symbol }.toSet())

        val gases = filterElements(query = "", isEnglish = true, selectedFilterId = "state_gas")
        assertTrue(gases.isNotEmpty())
        assertTrue(gases.all { it.state == "Gas" })
    }

    @Test
    fun filterByKindCombinesWithSearchQuery() {
        val nobleGases = filterElements(query = "", isEnglish = true, selectedFilterId = "kind_noble_gas")
        assertTrue(nobleGases.isNotEmpty())
        assertTrue(nobleGases.all { it.kind == "Noble Gas" })

        val neonOnly = filterElements(query = "Neon", isEnglish = true, selectedFilterId = "kind_noble_gas")
        assertEquals(listOf("Ne"), neonOnly.map { it.symbol })

        val noMatch = filterElements(query = "Gold", isEnglish = true, selectedFilterId = "kind_noble_gas")
        assertTrue(noMatch.isEmpty())
    }
}
