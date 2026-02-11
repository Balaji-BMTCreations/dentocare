package com.bmtcreations.dentocare.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

/**
 * Base user model for both patients and doctors
 */
data class User(
    @DocumentId
    val id: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val fullName: String = "",
    val userType: UserType = UserType.PATIENT,
    val profileImageUrl: String = "",
    val isEmailVerified: Boolean = false,
    val isPhoneVerified: Boolean = false,
    val createdAt: Timestamp = Timestamp.now(),
    val updatedAt: Timestamp = Timestamp.now(),
    val fcmToken: String = "" // For push notifications
)

enum class UserType {
    PATIENT,
    DOCTOR,
    ADMIN
}
