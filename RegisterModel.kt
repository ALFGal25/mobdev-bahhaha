package com.example.medremind.register

import android.content.Context
import com.example.medremind.login.LoginModel
import com.example.medremind.model.User

class RegisterModel(private val context: Context) : RegisterContract.Model {

    override fun register(fullName: String, email: String, password: String): Boolean {
        val newUser = User(
            id = System.currentTimeMillis().toInt(),
            fullName = fullName,
            email = email,
            password = password,
            linkedCaregiver = "Dr. Chen"
        )
        LoginModel.getInstance(context).addUser(newUser)
        return true
    }
}