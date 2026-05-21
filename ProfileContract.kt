package com.example.medremind.profile

interface ProfileContract {

    interface View {
        fun showUserName(name: String)
        fun showUserEmail(email: String)
        fun showCaregiver(name: String)
        fun navigateToLogin()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun loadProfile()
        fun onLogoutClicked()
        fun onDestroy()
    }

    interface Model {
        fun getUserName(): String
        fun getUserEmail(): String
        fun getLinkedCaregiver(): String
        fun logout()
    }
}