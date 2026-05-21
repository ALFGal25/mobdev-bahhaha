package com.example.medremind.login

import android.content.Context
import com.example.medremind.utils.SessionManager
import com.example.medremind.model.User

class LoginModel(private val context: Context) : LoginContract.Model {

    private val registeredUsers = mutableListOf(
        User(1, "Sarah J.", "sarah@email.com", "password123", "Dr. Chen")
    )

    override fun login(email: String, password: String): Boolean {
        val user = registeredUsers.find {
            it.email.equals(email, ignoreCase = true) && it.password == password
        }
        if (user != null) {
            SessionManager(context).saveLoginSession(user)
            return true
        }
        return false
    }

    fun addUser(user: User) {
        registeredUsers.add(user)
    }

    companion object {
        @Volatile private var INSTANCE: LoginModel? = null

        fun getInstance(context: Context): LoginModel {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: LoginModel(context).also { INSTANCE = it }
            }
        }
    }
}