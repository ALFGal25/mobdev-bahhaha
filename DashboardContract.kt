package com.example.medremind.dashboard

import com.example.medremind.model.Medication

interface DashboardContract {

    interface View {
        fun showUserName(name: String)
        fun showUpcomingMedications(medications: List<Medication>)
        fun showMissedAlerts(medications: List<Medication>)
        fun navigateToProfile()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun loadDashboard()
        fun onMarkTaken(medicationId: Int)
        fun onProfileClicked()
        fun onDestroy()
    }

    interface Model {
        fun getUpcomingMedications(): List<Medication>
        fun getMissedMedications(): List<Medication>
        fun markAsTaken(medicationId: Int): Boolean
        fun getUserDisplayName(): String
    }
}