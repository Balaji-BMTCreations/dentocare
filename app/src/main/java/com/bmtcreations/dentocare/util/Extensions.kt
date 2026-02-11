package com.bmtcreations.dentocare.util

import android.content.Context
import android.widget.Toast
import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*

/**
 * Extension functions for common operations
 */

// Context Extensions
fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

fun Context.showLongToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}

// String Extensions
fun String.isValidEmail(): Boolean = Validators.isValidEmail(this)
fun String.isValidPhone(): Boolean = Validators.isValidPhoneNumber(this)
fun String.isValidPassword(): Boolean = Validators.isValidPassword(this)
fun String.isValidOTP(): Boolean = Validators.isValidOTP(this)

fun String.capitalizeWords(): String {
    return split(" ").joinToString(" ") { word ->
        word.replaceFirstChar { it.uppercase() }
    }
}

// Date/Time Extensions
fun Timestamp.toFormattedDate(): String {
    val formatter = SimpleDateFormat(Constants.DATE_FORMAT_DISPLAY, Locale.getDefault())
    return formatter.format(this.toDate())
}

fun Timestamp.toFormattedTime(): String {
    val formatter = SimpleDateFormat(Constants.TIME_FORMAT_DISPLAY, Locale.getDefault())
    return formatter.format(this.toDate())
}

fun Timestamp.toFormattedDateTime(): String {
    val formatter = SimpleDateFormat(Constants.DATE_TIME_FORMAT, Locale.getDefault())
    return formatter.format(this.toDate())
}

fun Date.toTimestamp(): Timestamp {
    return Timestamp(this)
}

fun Long.toFormattedDate(): String {
    val formatter = SimpleDateFormat(Constants.DATE_FORMAT_DISPLAY, Locale.getDefault())
    return formatter.format(Date(this))
}

// Number Extensions
fun Int.toCurrency(): String {
    return "₹$this"
}

fun Int.toMinutes(): String {
    return "$this min"
}

// List Extensions
fun <T> List<T>.toSeparatedString(separator: String = ", "): String {
    return this.joinToString(separator)
}

// Phone Number Formatting
fun String.formatPhoneNumber(): String {
    // Format: +91 XXXXX XXXXX
    return if (this.length == 10) {
        "+91 ${this.substring(0, 5)} ${this.substring(5)}"
    } else {
        this
    }
}

// File Size Formatting
fun Long.toReadableFileSize(): String {
    if (this <= 0) return "0 B"
    val units = arrayOf("B", "KB", "MB", "GB")
    val digitGroups = (Math.log10(this.toDouble()) / Math.log10(1024.0)).toInt()
    return String.format("%.2f %s", this / Math.pow(1024.0, digitGroups.toDouble()), units[digitGroups])
}

// Null Safety
fun <T> T?.orDefault(default: T): T {
    return this ?: default
}

// Collection Extensions
fun <T> List<T>?.orEmpty(): List<T> {
    return this ?: emptyList()
}

fun <K, V> Map<K, V>?.orEmpty(): Map<K, V> {
    return this ?: emptyMap()
}
