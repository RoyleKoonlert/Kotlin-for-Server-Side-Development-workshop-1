package org.example

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Workshop3Test {
    @Test
    fun `valid checksum returns true`() {
        assertTrue(validateCitizenId("1101700185206"))
        assertTrue(validateCitizenId("3509900547250"))
        assertTrue(validateCitizenId("1234567890121"))
    }

    @Test
    fun `invalid length returns false`() {
        assertFalse(validateCitizenId("12345"))
        assertFalse(validateCitizenId("11017001852066"))
        assertFalse(validateCitizenId(""))
    }

    @Test
    fun `non-digit characters return false`() {
        assertFalse(validateCitizenId("1101700A85206"))
        assertFalse(validateCitizenId("1101700 85206"))
        assertFalse(validateCitizenId("12345-6789012"))
    }

    @Test
    fun `wrong checksum returns false`() {
        assertFalse(validateCitizenId("1101700185207"))
        assertFalse(validateCitizenId("1234567890129"))
    }

    @Test
    fun `Thai numerals are normalized before validation`() {
        assertTrue(validateCitizenId("๑๑๐๑๗๐๐๑๘๕๒๐๖"))
    }

    @Test
    fun `CitizenId wrapper delegates to top-level validator`() {
        assertTrue(CitizenId().validateCitizenId("๑๑๐๑๗๐๐๑๘๕๒๐๖"))
    }
}
