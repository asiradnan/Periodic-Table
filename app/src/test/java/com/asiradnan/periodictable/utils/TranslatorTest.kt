package com.asiradnan.periodictable.utils

import com.asiradnan.periodictable.data.elements
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TranslatorTest {

    @Test
    fun banglaNamesMatchElementCountAndAreUnique() {
        assertEquals(elements.size, banglaNames.size)
        assertTrue(banglaNames.all { it.isNotBlank() })
        assertEquals(elements.size, banglaNames.toSet().size)
    }

    @Test
    fun allElementKindsTranslateToBangla() {
        val kinds = elements.map { it.kind }.toSet()
        kinds.forEach { kind ->
            val translated = toBanglaKind(kind)
            assertNotEquals("Kind '$kind' was not translated", kind, translated)
            assertNotEquals("Kind '$kind' fell back to unknown", "অজ্ঞাত", translated)
        }
        assertEquals("অন্যান্য ধাতু", toBanglaKind("Post Transition Metal"))
    }

    @Test
    fun allElementStatesTranslateToBangla() {
        val states = elements.map { it.state }.toSet()
        states.forEach { state ->
            val translated = toBanglaState(state)
            assertNotEquals("State '$state' was not translated", state, translated)
            assertNotEquals("State '$state' fell back to unknown", "অজ্ঞাত", translated)
        }
        assertEquals("অজ্ঞাত", toBanglaState("Plasma"))
    }

    @Test
    fun allDetailLabelsTranslateToBangla() {
        val labels = listOf(
            "Kind",
            "Atomic Mass",
            "Group",
            "Period",
            "Protons",
            "Neutrons",
            "Electrons",
            "State",
            "Electronegativity"
        )
        labels.forEach { label ->
            val translated = toBanglaLabel(label)
            assertNotEquals("Label '$label' was not translated", label, translated)
            assertTrue(translated.isNotBlank())
        }
    }

    @Test
    fun numberTranslatorConvertsDigitsAndPreservesNonDigits() {
        assertEquals("০১২৩৪৫৬৭৮৯", NumberTranslator.translateToBangla("0123456789"))
        assertEquals("১০৭.৮৬৮", NumberTranslator.translateToBangla("107.868"))
        assertEquals("প্রযোজ্য নয়", NumberTranslator.translateToBangla("প্রযোজ্য নয়"))
    }
}
