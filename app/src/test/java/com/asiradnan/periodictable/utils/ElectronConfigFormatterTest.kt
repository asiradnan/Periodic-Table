package com.asiradnan.periodictable.utils

import androidx.compose.ui.text.style.BaselineShift
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ElectronConfigFormatterTest {

    @Test
    fun formatsSubshellExponentsAsSuperscripts() {
        val formatted = formatElectronConfiguration("1s2 2s2 2p6 3d10")
        assertEquals("1s2 2s2 2p6 3d10", formatted.text)

        val superscripts = formatted.spanStyles
            .filter { it.item.baselineShift == BaselineShift.Superscript }
            .map { formatted.text.substring(it.start, it.end) }

        assertEquals(listOf("2", "2", "6", "10"), superscripts)
    }

    @Test
    fun handlesSingleSubshell() {
        val formatted = formatElectronConfiguration("1s1")
        assertEquals("1s1", formatted.text)
        assertEquals(1, formatted.spanStyles.size)
        assertEquals("1", formatted.text.substring(formatted.spanStyles[0].start, formatted.spanStyles[0].end))
        assertTrue(formatted.spanStyles[0].item.baselineShift == BaselineShift.Superscript)
    }
}
