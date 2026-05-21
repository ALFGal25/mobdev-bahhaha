package com.example.medremind.login

class LoginPresenter(
    private var view: LoginContract.View?,
    private val model: LoginContract.Model
) : LoginContract.Presenter {

    override fun onLoginClicked(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            view?.showError("Please fill in all fields")
            return
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            view?.showError("Please enter a valid email")
            return
        }
        view?.showLoading()
        val success = model.login(email, password)
        view?.hideLoading()
        if (success) {
            view?.navigateToDashboard()
        } else {
            view?.showError("Invalid email or password")
        }
    }

    override fun onRegisterClicked() {
        view?.navigateToRegister()
    }

    override fun onDestroy() {
        view = null
    }
}