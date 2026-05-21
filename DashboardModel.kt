package com.example.medremind.dashboard

import android.content.Context
import com.example.medremind.model.Medication
import com.example.medremind.model.MedicationStatus
import com.example.medremind.utils.SessionManager

class DashboardModel(private val context: Context) : DashboardContract.Model {

    private val medications = mutableListOf(
        Medication(1, "Lisinopril 10mg", "10mg", "10:00 AM", MedicationStatus.TAKEN),
        Medication(2, "Ibuprofen 200mg", "200mg", "1:00 PM", MedicationStatus.UPCOMING),
        Medication(3, "Multivitamin", "1 tablet", "8:00 AM", MedicationStatus.MISSED)
    )

    override fun getUpcomingMedications(): List<Medication> {
        return medications.filter {
            it.status == MedicationStatus.UPCOMING || it.status == MedicationStatus.TAKEN
        }
    }

    override fun getMissedMedications(): List<Medication> {
        return medications.filter { it.status == MedicationStatus.MISSED }
    }

    override fun markAsTaken(medicationId: Int): Boolean {
        val index = medications.indexOfFirst { it.id == medicationId }
        return if (index != -1) {
            medications[index] = medications[index].copy(status = MedicationStatus.TAKEN)
            true
        } else false
    }

    override fun getUserDisplayName(): String {
        return SessionManager(context).getUserName()
    }
}