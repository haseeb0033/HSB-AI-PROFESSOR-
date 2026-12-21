package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.data.model.ReviewCard
import com.example.data.model.ReviewRound
import com.example.ui.theme.TealAccent

@Composable
fun ReviewPanel(deck: List<ReviewCard>) {
    if (deck.isEmpty()) return
    var round by remember(deck) { mutableStateOf(ReviewRound(deck)) }
    var revealed by remember(deck) { mutableStateOf(false) }
    var copied by remember(deck) { mutableStateOf(false) }
    val clipboard = LocalClipboardManager.current
    val card = round.current

    fun grade(known: Boolean) {
        round = round.grade(known)
        revealed = false
    }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Text("ACTIVE RECALL   /   ${round.position} of ${round.cards.size} reviewed", color = TealAccent)
        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { round.position.toFloat() / round.cards.size },
            modifier = Modifier.fillMaxWidth(),
            color = TealAccent
        )
        Spacer(Modifier.height(16.dp))
        if (card != null) {
            Text(card.prompt, style = MaterialTheme.typography.titleLarge, color = Color.White)
            Spacer(Modifier.height(12.dp))
            if (!revealed) {
                Button(onClick = { revealed = true }) { Text("Reveal answer") }
            } else {
                Text(card.solution, color = Color.White)
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { grade(false) }) { Text("Review again", color = Color.White) }
                    Button(onClick = { grade(true) }) { Text("Got it") }
                }
            }
        } else {
            Text("Recalled ${round.recalled} of ${round.position}", color = Color.White,
                style = MaterialTheme.typography.titleLarge)
            if (round.missed.isNotEmpty()) {
                Button(onClick = { round = round.retry(); copied = false }) {
                    Text("Retry missed cards (${round.missed.size})")
                }
            }
            TextButton(onClick = {
                clipboard.setText(AnnotatedString(round.report()))
                copied = true
            }) { Text(if (copied) "Copied" else "Copy score and missed cards", color = TealAccent) }
            TextButton(onClick = { round = ReviewRound(deck); copied = false }) {
                Text("Restart full deck", color = TealAccent)
            }
        }
    }
}
