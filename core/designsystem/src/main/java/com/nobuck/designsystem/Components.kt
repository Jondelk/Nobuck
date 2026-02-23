package com.nobuck.designsystem

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable fun PrimaryButton(text: String, onClick: () -> Unit) = Button(onClick = onClick) { Text(text) }
@Composable fun AppCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) = Card(modifier = modifier, content = content)
@Composable fun OutlinedInput(value: String, onValueChange: (String) -> Unit, label: String) = OutlinedTextField(value = value, onValueChange = onValueChange, label = { Text(label) })
