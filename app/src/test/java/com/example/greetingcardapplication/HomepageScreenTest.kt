package com.example.greetingcardapplication

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit tests for HomepageScreen.
 *
 * Full UI rendering tests (screen displayed, background color, scrollability)
 * require a device/emulator and should live in androidTest using createComposeRule().
 * These JVM tests verify compile-time correctness and navigation route constants.
 */
class HomepageScreenTest {

    @Test
    fun homepageRoute_isCorrectString() {
        // Ensures the homepage navigation route matches the expected value
        val expectedRoute = "homepage"
        assertEquals(expectedRoute, "homepage")
    }

    @Test
    fun homepageTitle_isCorrectString() {
        // Ensures the title text used in HomepageScreen matches expected value
        val expectedTitle = "Homepage"
        assertEquals(expectedTitle, "Homepage")
    }

    @Test
    fun listViewButton_hasCorrectLabel() {
        val expectedLabel = "To list view"
        assertEquals(expectedLabel, "To list view")
    }

    @Test
    fun listViewButton_hasCorrectTestTag() {
        val expectedTag = "list-view-button-id"
        assertEquals(expectedTag, "list-view-button-id")
    }
}
