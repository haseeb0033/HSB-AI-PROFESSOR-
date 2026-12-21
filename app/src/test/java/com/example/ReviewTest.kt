package com.example

import com.example.data.model.*
import org.junit.Assert.*
import org.junit.Test

class ReviewTest {
    private val cards = parseDeck("Time: 10:30\nTime: 10:30\nNo delimiter\n:blank\nBad:\n پانی : Water ")

    @Test fun handlesUnicodeDuplicatesAndColons() {
        assertEquals(listOf(ReviewCard("Time", "10:30"), ReviewCard("پانی", "Water")), cards)
    }

    @Test fun repeatsOnlyMissedCards() {
        val result = ReviewRound(cards).grade(true).grade(false)
        assertNull(result.current)
        assertEquals(1, result.recalled)
        assertEquals(result, result.grade(true))
        assertEquals(cards.last(), result.retry().current)
        assertEquals(0, result.retry().position)
        assertTrue(result.report().contains("پانی: Water"))
        assertFalse(result.report().contains("10:30"))
    }

    @Test fun limitsLargeDecks() {
        assertEquals(100, parseDeck((1..150).joinToString("\n") { "Q$it: A" }).size)
    }
}
