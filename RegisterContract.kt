package com.example.medremind.register

interface RegisterContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun showError(message: String)
        fun showSuccess(message: String)
        fun navigateToLogin()
    }

    interface Presenter {
        fun onRegisterClicked(fullName: String, email: String, password: String, confirmPassword: String)
        fun onBackToLoginClicked()
        fun onDestroy()
    }

    interface Model {
        fun register(fullName: String, email: String, password: String): Boolean
    }
}