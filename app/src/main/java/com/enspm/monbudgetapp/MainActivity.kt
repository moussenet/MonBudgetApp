package com.enspm.monbudgetapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BudgetApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetApp() {
    // Liste d'état dynamique et réactive pour Jetpack Compose
    val expenses = remember { mutableStateListOf<Expense>() }
    var titleInput by remember { mutableStateOf("") }
    var amountInput by remember { mutableStateOf("") }

    // Calcul automatique du total des dépenses
    val totalBudget = expenses.sumOf { it.amount }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestion de Dépenses") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // 1. Carte du Budget Total
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Total des dépenses :", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = String.format(Locale.FRANCE, "%.2f FCFA", totalBudget),
                        style = MaterialTheme.typography.headlineLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Formulaire d'Ajout (Champs de saisie)
            OutlinedTextField(
                value = titleInput,
                onValueChange = { titleInput = it },
                label = { Text("Titre de la dépense") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = amountInput,
                onValueChange = { amountInput = it },
                label = { Text("Montant (FCFA)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Bouton de validation (activé uniquement si les champs sont valides)
            Button(
                onClick = {
                    val amount = amountInput.toDoubleOrNull()
                    if (titleInput.isNotBlank() && amount != null) {
                        expenses.add(Expense(title = titleInput, amount = amount))
                        titleInput = ""
                        amountInput = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = titleInput.isNotBlank() && amountInput.toDoubleOrNull() != null
            ) {
                Text("Ajouter la dépense")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Historique des Dépenses (Liste Optimisée)
            Text(text = "Historique", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(expenses, key = { it.id }) { expense ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = expense.title,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Text(
                                    text = String.format(Locale.FRANCE, "%.2f €", expense.amount),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            IconButton(onClick = { expenses.remove(expense) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Supprimer"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// 4. L'aperçu pour tester directement dans Android Studio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BudgetAppPreview() {
    MaterialTheme {
        BudgetApp()
    }
}