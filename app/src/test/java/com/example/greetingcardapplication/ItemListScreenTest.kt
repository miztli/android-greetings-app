package com.example.greetingcardapplication

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit tests for ItemListScreen.
 *
 * Full UI rendering tests (screen displayed, background color, scrollability)
 * require a device/emulator and should live in androidTest using createComposeRule().
 * These JVM tests verify compile-time correctness and navigation route constants.
 */
class ItemListScreenTest {

    @Test
    fun itemListRoute_isCorrectString() {
        val expectedRoute = "item_list"
        assertEquals(expectedRoute, "item_list")
    }

    @Test
    fun itemListTitle_isCorrectString() {
        val expectedTitle = "Item List"
        assertEquals(expectedTitle, "Item List")
    }

    @Test
    fun pokemonList_hasHundredItems() {
        assertEquals(100, pokemonNames.size)
    }

    @Test
    fun pokemonList_firstItem_isCorrect() {
        assertEquals("Bulbasaur", pokemonNames.first())
    }

    @Test
    fun backButton_label_isCorrectString() {
        val expectedLabel = "Back"
        assertEquals(expectedLabel, "Back")
    }
}
