package com.example.data.model

data class ReviewCard(val prompt: String, val solution: String)

fun parseDeck(notes: String): List<ReviewCard> =
    notes.lineSequence().mapNotNull { line ->
        val parts = line.split(':', limit = 2).map { it.trim() }
        if (parts.size == 2 && parts.all { it.isNotEmpty() }) ReviewCard(parts[0], parts[1])
        else null
    }.distinct().take(100).toList()

data class ReviewRound(
    val cards: List<ReviewCard>,
    val position: Int = 0,
    val missed: List<ReviewCard> = emptyList()
) {
    val current get() = cards.getOrNull(position)
    val recalled get() = position - missed.size

    fun grade(known: Boolean): ReviewRound {
        val card = current ?: return this
        return copy(position = position + 1, missed = if (known) missed else missed + card)
    }

    fun retry() = ReviewRound(missed)

    fun report(): String = buildString {
        append("HSB Professor AI • Recalled $recalled of $position")
        if (missed.isNotEmpty()) append("\n\nReview next")
        missed.forEach { append("\n${it.prompt}: ${it.solution}") }
    }
}
