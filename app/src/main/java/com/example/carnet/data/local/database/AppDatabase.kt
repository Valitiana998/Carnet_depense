package com.example.carnet.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.carnet.data.local.dao.TransactionDao
import com.example.carnet.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun transactionDao(): TransactionDao
}