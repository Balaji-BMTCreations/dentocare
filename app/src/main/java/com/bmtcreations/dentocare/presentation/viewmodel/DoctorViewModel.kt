package com.bmtcreations.dentocare.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bmtcreations.dentocare.data.model.Doctor
import com.bmtcreations.dentocare.data.model.DoctorAvailability
import com.bmtcreations.dentocare.data.model.DoctorDocuments
import com.bmtcreations.dentocare.data.model.TimeSlot
import com.bmtcreations.dentocare.data.model.VerificationStatus
import com.google.firebase.Timestamp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for doctor-related operations
 */
class DoctorViewModel : ViewModel() {
    
    private val _doctorsState = MutableStateFlow<DoctorsState>(DoctorsState.Loading)
    val doctorsState: StateFlow<DoctorsState> = _doctorsState.asStateFlow()
    
    private val _selectedDoctor = MutableStateFlow<Doctor?>(null)
    val selectedDoctor: StateFlow<Doctor?> = _selectedDoctor.asStateFlow()
    
    init {
        loadDoctors()
    }
    
    /**
     * Load all verified doctors
     */
    fun loadDoctors() {
        viewModelScope.launch {
            _doctorsState.value = DoctorsState.Loading
            
            try {
                // TODO: Implement Firebase fetch
                kotlinx.coroutines.delay(1000)
                
                // Demo data
                val doctors = getDemoDoctors()
                _doctorsState.value = DoctorsState.Success(doctors)
            } catch (e: Exception) {
                _doctorsState.value = DoctorsState.Error(e.message ?: "Failed to load doctors")
            }
        }
    }
    
    /**
     * Get doctor by ID
     */
    fun getDoctorById(doctorId: String) {
        viewModelScope.launch {
            try {
                // TODO: Implement Firebase fetch
                kotlinx.coroutines.delay(500)
                
                val doctor = getDemoDoctors().find { it.id == doctorId }
                _selectedDoctor.value = doctor
            } catch (e: Exception) {
                _doctorsState.value = DoctorsState.Error(e.message ?: "Doctor not found")
            }
        }
    }
    
    /**
     * Search doctors
     */
    fun searchDoctors(query: String) {
        viewModelScope.launch {
            try {
                val allDoctors = getDemoDoctors()
                val filtered = allDoctors.filter {
                    it.userId.contains(query, ignoreCase = true) ||
                    it.qualification.contains(query, ignoreCase = true) ||
                    it.specialization.any { spec -> spec.contains(query, ignoreCase = true) }
                }
                _doctorsState.value = DoctorsState.Success(filtered)
            } catch (e: Exception) {
                _doctorsState.value = DoctorsState.Error(e.message ?: "Search failed")
            }
        }
    }
    
    /**
     * Demo doctors data
     */
    private fun getDemoDoctors(): List<Doctor> {
        return listOf(
            Doctor(
                id = "doc1",
                userId = "Dr. Monisha",
                qualification = "B.D.S (Bachelor of Dental Surgery)",
                specialization = listOf("General Dentistry", "Preventive Care", "Smile Makeover"),
                experience = 5,
                registrationNumber = "TN/DC/24567",
                registrationAuthority = "Tamil Nadu State Dental Council",
                verificationStatus = VerificationStatus.APPROVED,
                consultationFee = 249,
                languages = listOf("Tamil", "English", "Hindi"),
                rating = 4.9f,
                totalConsultations = 420,
                bio = "Dr. Monisha is a dedicated and compassionate dentist with 5 years of experience in general and cosmetic dentistry. She graduated with honors from a prestigious dental college in Tamil Nadu and has built a strong reputation for providing exceptional dental care with a gentle touch.\n\nDr. Monisha believes in a patient-centered approach, taking the time to understand each individual's unique needs and concerns. She specializes in preventive dentistry, smile makeovers, and pain-free treatments. Her warm demeanor and excellent communication skills have earned her the trust and appreciation of her patients.\n\nCommitted to continuous learning and professional development, Dr. Monisha stays updated with the latest advancements in dentistry. She is passionate about educating her patients on proper oral hygiene and preventive care to ensure long-lasting dental health. Fluent in Tamil, English, and Hindi, she makes her patients feel comfortable and well-informed throughout their treatment journey.",
                documents = DoctorDocuments(
                    degreeUrl = "demo_url",
                    registrationCertUrl = "demo_url",
                    idProofUrl = "demo_url",
                    uploadedAt = Timestamp.now()
                ),
                availability = getDefaultAvailability(),
                approvedAt = Timestamp.now()
            ),
            Doctor(
                id = "doc2",
                userId = "Dr. Priya Sharma",
                qualification = "BDS, MDS (Orthodontics)",
                specialization = listOf("Orthodontics", "Cosmetic Dentistry"),
                experience = 8,
                registrationNumber = "MH/DC/12345",
                registrationAuthority = "Maharashtra State Dental Council",
                verificationStatus = VerificationStatus.APPROVED,
                consultationFee = 1, // Testing fee
                languages = listOf("English", "Hindi", "Marathi"),
                rating = 4.8f,
                totalConsultations = 450,
                bio = "Specialized in orthodontics and cosmetic dentistry with 8+ years of experience. Dedicated to providing excellent dental care.",
                documents = DoctorDocuments(
                    degreeUrl = "demo_url",
                    registrationCertUrl = "demo_url",
                    idProofUrl = "demo_url",
                    uploadedAt = Timestamp.now()
                ),
                availability = getDefaultAvailability(),
                approvedAt = Timestamp.now()
            ),
            Doctor(
                id = "doc3",
                userId = "Dr. Rajesh Kumar",
                qualification = "BDS, MDS (Endodontics)",
                specialization = listOf("Root Canal", "Endodontics"),
                experience = 12,
                registrationNumber = "DL/DC/67890",
                registrationAuthority = "Delhi State Dental Council",
                verificationStatus = VerificationStatus.APPROVED,
                consultationFee = 1, // Testing fee
                languages = listOf("English", "Hindi"),
                rating = 4.9f,
                totalConsultations = 680,
                bio = "Expert in root canal treatments and endodontics. Committed to painless dental procedures.",
                documents = DoctorDocuments(
                    degreeUrl = "demo_url",
                    registrationCertUrl = "demo_url",
                    idProofUrl = "demo_url",
                    uploadedAt = Timestamp.now()
                ),
                availability = getDefaultAvailability(),
                approvedAt = Timestamp.now()
            ),
            Doctor(
                id = "doc4",
                userId = "Dr. Anjali Mehta",
                qualification = "BDS, MDS (Periodontics)",
                specialization = listOf("Gum Disease", "Periodontics"),
                experience = 6,
                registrationNumber = "GJ/DC/11223",
                registrationAuthority = "Gujarat State Dental Council",
                verificationStatus = VerificationStatus.APPROVED,
                consultationFee = 1, // Testing fee
                languages = listOf("English", "Hindi", "Gujarati"),
                rating = 4.7f,
                totalConsultations = 320,
                bio = "Specialized in treating gum diseases and periodontal care. Patient-focused approach.",
                documents = DoctorDocuments(
                    degreeUrl = "demo_url",
                    registrationCertUrl = "demo_url",
                    idProofUrl = "demo_url",
                    uploadedAt = Timestamp.now()
                ),
                availability = getDefaultAvailability(),
                approvedAt = Timestamp.now()
            )
        )
    }
    
    /**
     * Get default availability
     */
    private fun getDefaultAvailability(): List<DoctorAvailability> {
        return listOf(
            DoctorAvailability(
                dayOfWeek = 1, // Monday
                timeSlots = listOf(
                    TimeSlot(startTime = "09:00", endTime = "12:00"),
                    TimeSlot(startTime = "14:00", endTime = "18:00")
                )
            ),
            DoctorAvailability(
                dayOfWeek = 2, // Tuesday
                timeSlots = listOf(
                    TimeSlot(startTime = "09:00", endTime = "12:00"),
                    TimeSlot(startTime = "14:00", endTime = "18:00")
                )
            ),
            DoctorAvailability(
                dayOfWeek = 3, // Wednesday
                timeSlots = listOf(
                    TimeSlot(startTime = "09:00", endTime = "12:00")
                )
            ),
            DoctorAvailability(
                dayOfWeek = 4, // Thursday
                timeSlots = listOf(
                    TimeSlot(startTime = "09:00", endTime = "12:00"),
                    TimeSlot(startTime = "14:00", endTime = "18:00")
                )
            ),
            DoctorAvailability(
                dayOfWeek = 5, // Friday
                timeSlots = listOf(
                    TimeSlot(startTime = "09:00", endTime = "12:00"),
                    TimeSlot(startTime = "14:00", endTime = "17:00")
                )
            )
        )
    }
}

/**
 * Doctors list state
 */
sealed class DoctorsState {
    object Loading : DoctorsState()
    data class Success(val doctors: List<Doctor>) : DoctorsState()
    data class Error(val message: String) : DoctorsState()
}
