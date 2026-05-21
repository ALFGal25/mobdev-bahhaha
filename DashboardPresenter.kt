package com.example.medremind.dashboard

class DashboardPresenter(
    private var view: DashboardContract.View?,
    private val model: DashboardContract.Model
) : DashboardContract.Presenter {

    override fun loadDashboard() {
        val name = model.getUserDisplayName()
        view?.showUserName(name)

        val upcoming = model.getUpcomingMedications()
        view?.showUpcomingMedications(upcoming)

        val missed = model.getMissedMedications()
        view?.showMissedAlerts(missed)
    }

    override fun onMarkTaken(medicationId: Int) {
        val success = model.markAsTaken(medicationId)
        if (success) {
            view?.showMessage("Medication marked as taken!")
            loadDashboard()
        }
    }

    override fun onProfileClicked() {
        view?.navigateToProfile()
    }

    override fun onDestroy() {
        view = null
    }
}