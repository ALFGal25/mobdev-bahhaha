package com.example.medremind.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.medremind.model.User

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME = "MediMinderSession"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USER_NAME = "userName"
        private const val KEY_USER_EMAIL = "userEmail"
        private const val KEY_CAREGIVER = "caregiver"
    }

    fun saveLoginSession(user: User) {
        val editor = prefs.edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.putString(KEY_USER_NAME, user.fullName)
        editor.putString(KEY_USER_EMAIL, user.email)
        editor.putString(KEY_CAREGIVER, user.linkedCaregiver)
        editor.apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun getUserName(): String = prefs.getString(KEY_USER_NAME, "User") ?: "User"

    fun getUserEmail(): String = prefs.getString(KEY_USER_EMAIL, "") ?: ""

    fun getCaregiver(): String = prefs.getString(KEY_CAREGIVER, "Dr. Chen") ?: "Dr. Chen"

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}