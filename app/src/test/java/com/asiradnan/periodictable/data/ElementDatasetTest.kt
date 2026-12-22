package com.asiradnan.periodictable.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ElementDatasetTest {

    @Test
    fun datasetContainsAll118UniqueElementsInOrder() {
        assertEquals(118, elements.size)
        assertEquals((1..118).toList(), elements.map { it.atomicNumber })
        assertEquals(118, elements.map { it.name }.toSet().size)
        assertEquals(118, elements.map { it.symbol }.toSet().size)
    }

    @Test
    fun allPeriodsMatchStandardPeriodicTable() {
        elements.forEach { element ->
            val expectedPeriod = when (element.atomicNumber) {
                in 1..2 -> 1
                in 3..10 -> 2
                in 11..18 -> 3
                in 19..36 -> 4
                in 37..54 -> 5
                in 55..86 -> 6
                in 87..118 -> 7
                else -> error("Unexpected atomic number: ${element.atomicNumber}")
            }
            assertEquals(
                "Period mismatch for ${element.name} (Z=${element.atomicNumber})",
                expectedPeriod,
                element.period
            )
        }
    }

    @Test
    fun allGroupsAreValid() {
        elements.forEach { element ->
            element.group?.let { group ->
                assertTrue(
                    "Invalid group $group for ${element.name}",
                    group in 1..18
                )
                if (element.kind == ElementKind.LANTHANIDE || element.kind == ElementKind.ACTINIDE) {
                    assertEquals(
                        "Unexpected group $group for f-block element ${element.name}",
                        3,
                        group
                    )
                }
            }
        }
    }

    @Test
    fun electronConfigurationsSumToAtomicNumberAndAreFormatted() {
        val subshellRegex = Regex("[spdf](\\d+)")
        val missingSpaceRegex = Regex("\\d[spdf]\\d+\\d[spdf]")

        elements.forEach { element ->
            val electronSum = subshellRegex.findAll(element.electronConfiguration)
                .sumOf { it.groupValues[1].toInt() }
            assertEquals(
                "Electron configuration sum mismatch for ${element.name}: ${element.electronConfiguration}",
                element.atomicNumber,
                electronSum
            )
            assertFalse(
                "Missing space in electron configuration for ${element.name}: ${element.electronConfiguration}",
                missingSpaceRegex.containsMatchIn(element.electronConfiguration)
            )
        }
    }

    @Test
    fun atomicMassAndNeutronCountAreValid() {
        elements.forEach { element ->
            val mass = element.atomicMass
            assertNotNull("Missing atomic mass for ${element.name}", mass)
            assertTrue(
                "Atomic mass $mass too small for ${element.name} (Z=${element.atomicNumber})",
                mass!! >= element.atomicNumber.toDouble()
            )
            val neutrons = element.neutronCount
            assertNotNull("Missing neutron count for ${element.name}", neutrons)
            assertTrue(
                "Negative neutron count $neutrons for ${element.name}",
                neutrons!! >= 0
            )
        }

        // Spot-check rounded neutron counts that previously failed due to truncation or bad masses
        assertEquals(0, elements.first { it.symbol == "H" }.neutronCount)
        assertEquals(8, elements.first { it.symbol == "O" }.neutronCount)
        assertEquals(10, elements.first { it.symbol == "F" }.neutronCount)
        assertEquals(12, elements.first { it.symbol == "Na" }.neutronCount)
        assertEquals(14, elements.first { it.symbol == "Al" }.neutronCount)
        assertEquals(16, elements.first { it.symbol == "P" }.neutronCount)
        assertEquals(52, elements.first { it.symbol == "Nb" }.neutronCount)
        assertEquals(61, elements.first { it.symbol == "Ag" }.neutronCount)
    }

    @Test
    fun categoriesMatchExpectedBlocks() {
        elements.forEach { element ->
            when (element.atomicNumber) {
                in 57..71 -> assertEquals(ElementKind.LANTHANIDE, element.kind)
                in 89..103 -> assertEquals(ElementKind.ACTINIDE, element.kind)
                81, 82, 83, 84 -> assertEquals(ElementKind.POST_TRANSITION_METAL, element.kind)
                else -> {
                    assertFalse(
                        "${element.name} should not be Lanthanide",
                        element.kind == ElementKind.LANTHANIDE
                    )
                    assertFalse(
                        "${element.name} should not be Actinide",
                        element.kind == ElementKind.ACTINIDE
                    )
                }
            }
        }
    }
}
