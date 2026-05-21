package com.example.medremind.model

data class Medication(
    val id: Int = 0,
    val name: String = "",
    val dosage: String = "",
    val time: String = "",
    val status: MedicationStatus = MedicationStatus.UPCOMING
)

enum class MedicationStatus {
    TAKEN, UPCOMING, MISSED
}