package com.example.medremind.profile

class ProfilePresenter(
    private var view: ProfileContract.View?,
    private val model: ProfileContract.Model
) : ProfileContract.Presenter {

    override fun loadProfile() {
        view?.showUserName(model.getUserName())
        view?.showUserEmail(model.getUserEmail())
        view?.showCaregiver(model.getLinkedCaregiver())
    }

    override fun onLogoutClicked() {
        model.logout()
        view?.showMessage("Logged out successfully")
        view?.navigateToLogin()
    }

    override fun onDestroy() {
        view = null
    }
}