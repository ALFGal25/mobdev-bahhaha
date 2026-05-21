package com.example.medremind.login

interface LoginContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun showError(message: String)
        fun navigateToDashboard()
        fun navigateToRegister()
    }

    interface Presenter {
        fun onLoginClicked(email: String, password: String)
        fun onRegisterClicked()
        fun onDestroy()
    }

    interface Model {
        fun login(email: String, password: String): Boolean
    }
}