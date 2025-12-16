package com.munsi.pro.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.munsi.pro.dataModel.LoginResult
import com.munsi.pro.dataModel.User
import com.munsi.pro.repository.AuthRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.State

// AuthViewModel.kt
class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _loginState = mutableStateOf<LoginResult?>(null)
    val loginState: State<LoginResult?> = _loginState

    private val _currentUser = mutableStateOf<User?>(null)
    val currentUser: State<User?> = _currentUser

    init {
        checkCurrentUser()
    }

    fun login(email: String, password: String) {
        _loginState.value = LoginResult.Loading
        viewModelScope.launch {
            _loginState.value = repository.login(email, password)
        }
    }

    fun register(email: String, password: String, name: String, role: String) {
        _loginState.value = LoginResult.Loading
        viewModelScope.launch {
            _loginState.value = repository.register(email, password, name, role)
        }
    }

    fun logout() {
        repository.logout()
        _currentUser.value = null
        _loginState.value = null
    }

    private fun checkCurrentUser() {
        val firebaseUser = repository.getCurrentUser()
        if (firebaseUser != null) {
            viewModelScope.launch {
                try {
                    _currentUser.value = repository.getUserDataFromFirestore(firebaseUser.uid)
                } catch (e: Exception) {
                    logout()
                }
            }
        }
    }
}