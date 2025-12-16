package com.munsi.pro

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity
data class Labour(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val name: String,
    val category: String,
    val wagePerDay: Int,
    val siteId: String
)

@Entity
data class Attendance(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val labourId: String,
    val date: String,
    val present: Boolean,
    val siteId: String
)

@Entity
data class Advance(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val labourId: String,
    val amount: Int,
    val date: String,
    val siteId: String
)

@Entity
data class Expense(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val vendor: String,
    val reason: String,
    val amount: Int,
    val mode: String, // cash/credit
    val date: String,
    val siteId: String
)
