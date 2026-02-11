package com.bmtcreations.dentocare.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

/**
 * Patient-specific data
 */
data class Patient(
    @DocumentId
    val id: String = "",
    val userId: String = "",
    val dateOfBirth: Timestamp? = null,
    val gender: Gender = Gender.NOT_SPECIFIED,
    val address: Address? = null,
    val medicalHistory: List<String> = emptyList(),
    val allergies: List<String> = emptyList(),
    val emergencyContact: EmergencyContact? = null,
    val consentRecords: List<ConsentRecord> = emptyList()
)

data class Address(
    val street: String = "",
    val city: String = "",
    val state: String = "",
    val pincode: String = "",
    val country: String = "India"
)

data class EmergencyContact(
    val name: String = "",
    val relationship: String = "",
    val phoneNumber: String = ""
)

data class ConsentRecord(
    val consentType: ConsentType,
    val timestamp: Timestamp = Timestamp.now(),
    val ipAddress: String = "",
    val accepted: Boolean = true
)

enum class Gender {
    MALE,
    FEMALE,
    OTHER,
    NOT_SPECIFIED
}

enum class ConsentType {
    TERMS_OF_SERVICE,
    PRIVACY_POLICY,
    TELEMEDICINE_CONSENT,
    DATA_SHARING
}
