package com.bmtcreations.dentocare.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bmtcreations.dentocare.data.model.User
import com.bmtcreations.dentocare.data.model.UserType
import com.bmtcreations.dentocare.util.Resource
import com.bmtcreations.dentocare.util.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for authentication operations
 */
class AuthViewModel : ViewModel() {
    
    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()
    
    private val _otpState = MutableStateFlow<OTPState>(OTPState.Idle)
    val otpState: StateFlow<OTPState> = _otpState.asStateFlow()
    
    // Registration form state
    private val _registrationForm = MutableStateFlow(RegistrationForm())
    val registrationForm: StateFlow<RegistrationForm> = _registrationForm.asStateFlow()
    
    /**
     * Register new user
     */
    fun register(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        userType: UserType
    ) {
        viewModelScope.launch {
            // Validate inputs
            val validation = Validators.validateRegistration(email, phone, password, fullName)
            if (!validation.isValid) {
                _authState.value = AuthState.Error(validation.errorMessage ?: "Validation failed")
                return@launch
            }
            
            _authState.value = AuthState.Loading
            
            try {
                // TODO: Implement Firebase registration
                // For now, simulate success
                kotlinx.coroutines.delay(1500)
                
                val user = User(
                    id = "temp_${System.currentTimeMillis()}",
                    email = email,
                    phoneNumber = phone,
                    fullName = fullName,
                    userType = userType,
                    isEmailVerified = false,
                    isPhoneVerified = false
                )
                
                _authState.value = AuthState.OTPRequired(phone, user)
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Registration failed")
            }
        }
    }
    
    /**
     * Send OTP
     */
    fun sendOTP(phoneNumber: String) {
        viewModelScope.launch {
            if (!Validators.isValidPhoneNumber(phoneNumber)) {
                _otpState.value = OTPState.Error("Invalid phone number")
                return@launch
            }
            
            _otpState.value = OTPState.Loading
            
            try {
                // TODO: Implement Firebase Phone Auth
                kotlinx.coroutines.delay(1000)
                _otpState.value = OTPState.Sent(phoneNumber)
            } catch (e: Exception) {
                _otpState.value = OTPState.Error(e.message ?: "Failed to send OTP")
            }
        }
    }
    
    /**
     * Verify OTP
     */
    fun verifyOTP(otp: String, phoneNumber: String) {
        viewModelScope.launch {
            if (!Validators.isValidOTP(otp)) {
                _otpState.value = OTPState.Error("Invalid OTP format")
                return@launch
            }
            
            _otpState.value = OTPState.Verifying
            
            try {
                // TODO: Implement Firebase OTP verification
                kotlinx.coroutines.delay(1500)
                
                // Simulate success for demo
                _otpState.value = OTPState.Verified
                _authState.value = AuthState.Authenticated(null)
            } catch (e: Exception) {
                _otpState.value = OTPState.Error(e.message ?: "OTP verification failed")
            }
        }
    }
    
    /**
     * Login with email/phone and password
     */
    fun login(emailOrPhone: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            
            try {
                // TODO: Implement Firebase login
                kotlinx.coroutines.delay(1500)
                
                // Simulate success
                val user = User(
                    id = "demo_user",
                    email = emailOrPhone,
                    phoneNumber = "+919876543210",
                    fullName = "Demo User",
                    userType = UserType.PATIENT,
                    isEmailVerified = true,
                    isPhoneVerified = true
                )
                
                _authState.value = AuthState.Authenticated(user)
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Login failed")
            }
        }
    }
    
    /**
     * Logout
     */
    fun logout() {
        viewModelScope.launch {
            try {
                // TODO: Implement Firebase logout
                _authState.value = AuthState.Idle
                _otpState.value = OTPState.Idle
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Logout failed")
            }
        }
    }
    
    /**
     * Update registration form
     */
    fun updateRegistrationForm(form: RegistrationForm) {
        _registrationForm.value = form
    }
    
    /**
     * Reset auth state
     */
    fun resetAuthState() {
        _authState.value = AuthState.Idle
    }
    
    /**
     * Reset OTP state
     */
    fun resetOTPState() {
        _otpState.value = OTPState.Idle
    }
}

/**
 * Authentication state
 */
sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class OTPRequired(val phoneNumber: String, val user: User?) : AuthState()
    data class Authenticated(val user: User?) : AuthState()
    data class Error(val message: String) : AuthState()
}

/**
 * OTP state
 */
sealed class OTPState {
    object Idle : OTPState()
    object Loading : OTPState()
    data class Sent(val phoneNumber: String) : OTPState()
    object Verifying : OTPState()
    object Verified : OTPState()
    data class Error(val message: String) : OTPState()
}

/**
 * Registration form data
 */
data class RegistrationForm(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val userType: UserType = UserType.PATIENT,
    val termsAccepted: Boolean = false
)
