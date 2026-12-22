package com.asiradnan.periodictable.i18n

import com.asiradnan.periodictable.data.ElementKind
import com.asiradnan.periodictable.data.ElementState
import com.asiradnan.periodictable.data.elements
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalizationTest {

    @Test
    fun everyLanguageHas118UniqueNonBlankElementNames() {
        AppLanguage.entries.forEach { language ->
            val names = elements.map { it.localizedName(language) }
            assertEquals("Expected 118 names for $language", 118, names.size)
            assertTrue("Blank element name in $language", names.all { it.isNotBlank() })
            assertEquals(
                "Duplicate element name in $language",
                118,
                names.toSet().size
            )
        }
    }

    @Test
    fun everyLanguageTranslatesAllKindsStatesAndUiStrings() {
        AppLanguage.entries.forEach { language ->
            val s = language.strings()
            assertTrue(s.light.isNotBlank())
            assertTrue(s.dark.isNotBlank())
            assertTrue(s.chooseLanguageTitle.isNotBlank())
            assertTrue(s.searchPlaceholder.isNotBlank())
            assertTrue(s.noElementsFound.isNotBlank())
            assertTrue(s.filterAll.isNotBlank())
            assertTrue(s.notAvailable.isNotBlank())
            assertTrue(s.sectionAtomicStructure.isNotBlank())
            assertTrue(s.sectionProperties.isNotBlank())
            assertTrue(s.sectionPosition.isNotBlank())

            ElementKind.entries.forEach { kind ->
                assertTrue("Missing kind $kind in $language", s.kindLabel(kind).isNotBlank())
            }
            ElementState.entries.forEach { state ->
                assertTrue("Missing state $state in $language", s.stateLabel(state).isNotBlank())
            }
        }
    }

    @Test
    fun rtlAndDigitFormattingAreConfiguredCorrectly() {
        assertTrue(AppLanguage.ARABIC.isRtl)
        assertTrue(AppLanguage.URDU.isRtl)
        assertFalse(AppLanguage.ENGLISH.isRtl)
        assertFalse(AppLanguage.BANGLA.isRtl)
        assertFalse(AppLanguage.HINDI.isRtl)

        assertEquals("107.868", AppLanguage.ENGLISH.formatDigits("107.868"))
        assertEquals("১০৭.৮৬৮", AppLanguage.BANGLA.formatDigits("107.868"))
        assertEquals("१०७.८६८", AppLanguage.HINDI.formatDigits("107.868"))
        assertEquals("١٠٧.٨٦٨", AppLanguage.ARABIC.formatDigits("107.868"))
        assertEquals("۱۰۷.۸۶۸", AppLanguage.URDU.formatDigits("107.868"))
    }
}
