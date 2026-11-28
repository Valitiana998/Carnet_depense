package com.example.carnet.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.carnet.data.local.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    // Enregistrer une nouvelle transaction
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)

    // Récupérer les 20 dernières transactions
    @Query("""
        SELECT * FROM transactions
        ORDER BY date DESC, id DESC
        LIMIT 20
    """)
    fun getLatestTransactions(): Flow<List<TransactionEntity>>

    // Récupérer toutes les transactions
    @Query("""
        SELECT * FROM transactions
        ORDER BY date DESC, id DESC
    """)
    fun getAllTransactions(): Flow<List<TransactionEntity>>
}