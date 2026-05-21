package com.example.medremind.register

class RegisterPresenter(
    private var view: RegisterContract.View?,
    private val model: RegisterContract.Model
) : RegisterContract.Presenter {

    override fun onRegisterClicked(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        when {
            fullName.isBlank() || email.isBlank() || password.isBlank() -> {
                view?.showError("Please fill in all fields")
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                view?.showError("Please enter a valid email")
            }
            password.length < 6 -> {
                view?.showError("Password must be at least 6 characters")
            }
            password != confirmPassword -> {
                view?.showError("Passwords do not match")
            }
            else -> {
                view?.showLoading()
                val success = model.register(fullName, email, password)
                view?.hideLoading()
                if (success) {
                    view?.showSuccess("Account created! Please log in.")
                    view?.navigateToLogin()
                } else {
                    view?.showError("Registration failed. Please try again.")
                }
            }
        }
    }

    override fun onBackToLoginClicked() {
        view?.navigateToLogin()
    }

    override fun onDestroy() {
        view = null
    }
}