package com.munsi.pro.repository

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.munsi.pro.dataModel.LoginResult
import com.munsi.pro.dataModel.User
import kotlinx.coroutines.tasks.await

// AuthRepository.kt
class AuthRepository {
    private val auth = Firebase.auth
    private val db = Firebase.firestore

    // Current user check karna
    fun getCurrentUser(): FirebaseUser? {
        return auth.currentUser
    }

    // Login function
    suspend fun login(email: String, password: String): LoginResult {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val user = result.user

            if (user != null) {
                // Firestore se user data fetch karo
                val userData = getUserDataFromFirestore(user.uid)
                LoginResult.Success(userData)
            } else {
                LoginResult.Error("Login failed")
            }
        } catch (e: Exception) {
            LoginResult.Error(e.message ?: "Login failed")
        }
    }

    // Register function
    suspend fun register(email: String, password: String, name: String, role: String): LoginResult {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val user = result.user

            if (user != null) {
                // Firestore mein user data save karo
                val newUser = User(
                    userId = user.uid,
                    email = email,
                    name = name,
                    role = role,
                    companyId = generateCompanyId(role)
                )
                saveUserToFirestore(newUser)
                LoginResult.Success(newUser)
            } else {
                LoginResult.Error("Registration failed")
            }
        } catch (e: Exception) {
            LoginResult.Error(e.message ?: "Registration failed")
        }
    }

    // Logout function
    fun logout() {
        auth.signOut()
    }

    suspend fun getUserDataFromFirestore(userId: String): User {
        return try {
            val document = db.collection("users").document(userId).get().await()
            document.toObject(User::class.java) ?: throw Exception("User data not found")
        } catch (e: Exception) {
            throw Exception("Failed to get user data")
        }
    }

    private suspend fun saveUserToFirestore(user: User) {
        db.collection("users").document(user.userId).set(user).await()
    }

    private fun generateCompanyId(role: String): String {
        return when (role) {
            "admin" -> "admin_${System.currentTimeMillis()}"
            else -> "default_company"
        }
    }
}