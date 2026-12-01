
package com.example.carnet.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carnet.data.local.entity.TransactionEntity
import com.example.carnet.data.repository.TransactionRepository
import com.example.carnet.domain.model.Transaction
import com.example.carnet.domain.model.TransactionType
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> =
        repository.getAllTransactions()
            .map { entities ->

                val transactions = entities.map { entity ->
                    Transaction(
                        id = entity.id,
                        label = entity.label,
                        amount = entity.amount,
                        type = TransactionType.valueOf(entity.type),
                        date = entity.date
                    )
                }

                val income = transactions
                    .filter { it.type == TransactionType.INCOME }
                    .sumOf { it.amount }

                val expenses = transactions
                    .filter { it.type == TransactionType.EXPENSE }
                    .sumOf { it.amount }

                HomeUiState(
                    balance = income - expenses,
                    totalIncome = income,
                    totalExpenses = expenses,
                    latestTransactions = transactions.take(20),
                    isLoading = false
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = HomeUiState()
            )

    fun addTransaction(
        label: String,
        amount: Long,
        type: TransactionType
    ) {
        viewModelScope.launch {
            val transaction = TransactionEntity(
                label = label.trim(),
                amount = amount,
                type = type.name,
                date = System.currentTimeMillis()
            )

            repository.insertTransaction(transaction)
        }
    }
}
