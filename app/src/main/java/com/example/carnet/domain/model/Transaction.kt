package com.example.carnet.domain.model

data class Transaction(

    val id: Int = 0,

    val label: String,

    val amount: Long,

    val type: TransactionType,

    val date: Long
)