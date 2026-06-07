package com.enspm.monbudgetapp

data class Expense(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val amount: Double
)