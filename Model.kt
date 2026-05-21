package com.example.medremind.model

data class User(
    val id: Int = 0,
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val linkedCaregiver: String = ""
)