package com.example.carnet.presentation.home

import com.example.carnet.domain.model.Transaction

data class HomeUiState(

    val balance: Long = 0L,

    val totalIncome: Long = 0L,

    val totalExpenses: Long = 0L,

    val latestTransactions: List<Transaction> = emptyList(),

    val isLoading: Boolean = true
)