package com.nobuck.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ProtectedPurchaseCard() {
    Card { Text("Compra protegida") }
}

@Composable
fun OrderTimeline(states: List<String>) {
    Column { states.forEach { Text(it) } }
}

@Composable
fun SizeConversionCard(content: String) { Card { Text(content) } }

@Composable
fun FilterBottomSheet(content: String) { Card { Text(content) } }
