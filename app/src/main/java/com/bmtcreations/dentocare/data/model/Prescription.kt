package com.bmtcreations.dentocare.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

/**
 * Digital prescription model (compliant with telemedicine guidelines)
 */
data class Prescription(
    @DocumentId
    val id: String = "",
    val appointmentId: String = "",
    val patientId: String = "",
    val patientName: String = "",
    val doctorId: String = "",
    val doctorName: String = "",
    val doctorRegistrationNo: String = "",
    val diagnosis: String = "",
    val medications: List<Medication> = emptyList(),
    val advice: String = "",
    val followUpRequired: Boolean = false,
    val followUpDate: Timestamp? = null,
    val createdAt: Timestamp = Timestamp.now(),
    val digitalSignature: String = "", // Base64 encoded signature
    val prescriptionUrl: String = "" // PDF URL for download
)

data class Medication(
    val name: String = "",
    val dosage: String = "",
    val frequency: String = "",
    val duration: String = "",
    val instructions: String = "",
    val medicationType: MedicationType = MedicationType.TABLET
)

enum class MedicationType {
    TABLET,
    CAPSULE,
    SYRUP,
    OINTMENT,
    DROPS,
    OTHER
}
