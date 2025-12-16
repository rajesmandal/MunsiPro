package com.munsi.pro.dataModel

sealed class LoginResult {
    data object Loading : LoginResult()
    data class Success(val user: User) : LoginResult()
    data class Error(val message: String) : LoginResult()
}