package com.bmtcreations.dentocare.util

import android.util.Patterns
import java.util.regex.Pattern

/**
 * Input validation utilities
 */
object Validators {
    
    /**
     * Validates email address format
     */
    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    /**
     * Validates Indian phone number (10 digits)
     */
    fun isValidPhoneNumber(phone: String): Boolean {
        val phonePattern = "^[6-9]\\d{9}$"
        return phone.matches(Regex(phonePattern))
    }
    
    /**
     * Validates password strength
     * Must contain:
     * - At least 8 characters
     * - At least one uppercase letter
     * - At least one lowercase letter
     * - At least one digit
     * - At least one special character
     */
    fun isValidPassword(password: String): Boolean {
        if (password.length < Constants.MIN_PASSWORD_LENGTH) return false
        
        val passwordPattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$"
        return password.matches(Regex(passwordPattern))
    }
    
    /**
     * Validates OTP (6 digits)
     */
    fun isValidOTP(otp: String): Boolean {
        return otp.matches(Regex("^\\d{${Constants.OTP_LENGTH}}$"))
    }
    
    /**
     * Validates Indian pincode (6 digits)
     */
    fun isValidPincode(pincode: String): Boolean {
        return pincode.matches(Regex("^[1-9][0-9]{5}$"))
    }
    
    /**
     * Validates doctor registration number
     */
    fun isValidRegistrationNumber(regNo: String): Boolean {
        // Basic validation - should be alphanumeric with 5-20 characters
        return regNo.matches(Regex("^[A-Z0-9]{5,20}$"))
    }
    
    /**
     * Validates name (alphabets and spaces only)
     */
    fun isValidName(name: String): Boolean {
        return name.isNotBlank() && name.matches(Regex("^[a-zA-Z\\s]{2,50}$"))
    }
    
    /**
     * Validates file size (in bytes)
     */
    fun isValidFileSize(sizeInBytes: Long): Boolean {
        val maxSizeInBytes = Constants.MAX_FILE_SIZE_MB * 1024 * 1024
        return sizeInBytes <= maxSizeInBytes
    }
    
    /**
     * Validates file extension
     */
    fun isValidFileExtension(filename: String, allowedExtensions: List<String>): Boolean {
        val extension = filename.substringAfterLast(".", "")
        return extension.lowercase() in allowedExtensions.map { it.lowercase() }
    }
    
    /**
     * Password strength level
     */
    enum class PasswordStrength {
        WEAK,
        MEDIUM,
        STRONG
    }
    
    /**
     * Gets password strength
     */
    fun getPasswordStrength(password: String): PasswordStrength {
        var strength = 0
        
        if (password.length >= 8) strength++
        if (password.length >= 12) strength++
        if (password.any { it.isUpperCase() }) strength++
        if (password.any { it.isLowerCase() }) strength++
        if (password.any { it.isDigit() }) strength++
        if (password.any { !it.isLetterOrDigit() }) strength++
        
        return when {
            strength <= 2 -> PasswordStrength.WEAK
            strength <= 4 -> PasswordStrength.MEDIUM
            else -> PasswordStrength.STRONG
        }
    }
    
    /**
     * Validation result
     */
    data class ValidationResult(
        val isValid: Boolean,
        val errorMessage: String? = null
    )
    
    /**
     * Validates all registration fields
     */
    fun validateRegistration(
        email: String,
        phone: String,
        password: String,
        name: String
    ): ValidationResult {
        return when {
            name.isBlank() -> ValidationResult(false, "Name is required")
            !isValidName(name) -> ValidationResult(false, "Please enter a valid name")
            email.isBlank() -> ValidationResult(false, "Email is required")
            !isValidEmail(email) -> ValidationResult(false, "Please enter a valid email")
            phone.isBlank() -> ValidationResult(false, "Phone number is required")
            !isValidPhoneNumber(phone) -> ValidationResult(false, "Please enter a valid 10-digit phone number")
            password.isBlank() -> ValidationResult(false, "Password is required")
            !isValidPassword(password) -> ValidationResult(
                false,
                "Password must be at least 8 characters with uppercase, lowercase, digit and special character"
            )
            else -> ValidationResult(true)
        }
    }
}
