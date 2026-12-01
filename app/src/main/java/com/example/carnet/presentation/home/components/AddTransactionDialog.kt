
package com.example.carnet.presentation.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button

import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.carnet.domain.model.TransactionType

@Composable
fun AddTransactionDialog(
    onDismiss: () -> Unit,
    onSave: (String, Long, TransactionType) -> Unit
) {

    var label by remember {
        mutableStateOf("")
    }

    var amountText by remember {
        mutableStateOf("")
    }

    var selectedType by remember {
        mutableStateOf(TransactionType.INCOME)
    }

    val amount = amountText.toLongOrNull() ?: 0L

    val isFormValid = label.isNotBlank() && amount > 0L

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text("Nouvelle transaction")
        },

        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text("Type de transaction")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    FilterChip(
                        selected = selectedType == TransactionType.INCOME,
                        onClick = {
                            selectedType = TransactionType.INCOME
                        },
                        label = {
                            Text("Entrée")
                        }
                    )

                    FilterChip(
                        selected = selectedType == TransactionType.EXPENSE,
                        onClick = {
                            selectedType = TransactionType.EXPENSE
                        },
                        label = {
                            Text("Dépense")
                        }
                    )
                }

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { newValue ->
                        amountText = newValue.filter { it.isDigit() }
                    },
                    label = {
                        Text("Montant en Ariary")
                    },
                    placeholder = {
                        Text("Exemple : 50000")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = label,
                    onValueChange = {
                        label = it
                    },
                    label = {
                        Text("Libellé")
                    },
                    placeholder = {
                        Text("Exemple : Transport")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },

        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        label.trim(),
                        amount,
                        selectedType
                    )
                },
                enabled = isFormValid
            ) {
                Text("Enregistrer")
            }
        },

        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Annuler")
            }
        }
    )
}
