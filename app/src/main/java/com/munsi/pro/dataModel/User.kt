package com.munsi.pro.dataModel

data class User(
    val userId: String = "",
    val email: String = "",
    val name: String = "",
    val role: String = "", // "munsi", "accountant", "admin"
    val companyId: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
