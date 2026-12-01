
package com.example.carnet.data.repository

import com.example.carnet.data.local.dao.TransactionDao
import com.example.carnet.data.local.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val transactionDao: TransactionDao
) {

    suspend fun insertTransaction(transaction: TransactionEntity) {
        transactionDao.insertTransaction(transaction)
    }

    fun getLatestTransactions(): Flow<List<TransactionEntity>> {
        return transactionDao.getLatestTransactions()
    }

    fun getAllTransactions(): Flow<List<TransactionEntity>> {
        return transactionDao.getAllTransactions()
    }
}
