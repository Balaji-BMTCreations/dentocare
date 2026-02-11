# Configuration Template

This file contains templates for all configuration files needed for the DentoCare app.

## 1. Firebase Configuration

### File: `app/google-services.json`

**Location**: Download from Firebase Console  
**Path**: `app/google-services.json`

**Setup Steps**:
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or select existing
3. Add Android app with package name: `com.bmtcreations.dentocare`
4. Download `google-services.json`
5. Place in `app/` directory

**Required Firebase Services**:
- ✅ Authentication (Phone & Email)
- ✅ Cloud Firestore
- ✅ Cloud Storage
- ✅ Cloud Messaging (FCM)
- ✅ Analytics
- ✅ Crashlytics (optional but recommended)

---

## 2. Local Properties

### File: `local.properties`

**Location**: Root directory  
**Add these properties** (DO NOT commit to Git):

```properties
# SDK Location
sdk.dir=/path/to/Android/sdk

# Razorpay Configuration
razorpay.key.id=rzp_test_XXXXXXXXXXXX
razorpay.key.secret=YOUR_RAZORPAY_SECRET

# SMS Gateway (Twilio or MSG91)
sms.api.key=YOUR_SMS_API_KEY
sms.sender.id=DENTOCARE
sms.account.sid=YOUR_ACCOUNT_SID

# Google OAuth (for Calendar API)
google.client.id=YOUR_CLIENT_ID.apps.googleusercontent.com
google.client.secret=YOUR_CLIENT_SECRET

# Environment
app.environment=development
# Options: development, staging, production

# Base URLs
api.base.url=https://api.dentocare.app/v1/
```

---

## 3. Build Config

### File: `app/build.gradle.kts`

**Add BuildConfig fields** (Already done, but for reference):

```kotlin
android {
    buildFeatures {
        buildConfig = true
    }
    
    defaultConfig {
        // Load from local.properties
        val properties = Properties()
        properties.load(project.rootProject.file("local.properties").inputStream())
        
        buildConfigField("String", "RAZORPAY_KEY_ID", 
            "\"${properties.getProperty("razorpay.key.id")}\"")
        buildConfigField("String", "SMS_API_KEY", 
            "\"${properties.getProperty("sms.api.key")}\"")
        buildConfigField("String", "GOOGLE_CLIENT_ID", 
            "\"${properties.getProperty("google.client.id")}\"")
    }
}
```

---

## 4. Google Services Configuration

### File: `app/src/main/res/raw/credentials.json`

**For Google Calendar API OAuth**:

```json
{
  "installed": {
    "client_id": "YOUR_CLIENT_ID.apps.googleusercontent.com",
    "project_id": "your-project-id",
    "auth_uri": "https://accounts.google.com/o/oauth2/auth",
    "token_uri": "https://oauth2.googleapis.com/token",
    "auth_provider_x509_cert_url": "https://www.googleapis.com/oauth2/v1/certs",
    "client_secret": "YOUR_CLIENT_SECRET",
    "redirect_uris": [
      "com.bmtcreations.dentocare:/oauth2redirect"
    ]
  }
}
```

---

## 5. Firestore Security Rules

### Firebase Console > Firestore Database > Rules

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Helper functions
    function isAuthenticated() {
      return request.auth != null;
    }
    
    function isOwner(userId) {
      return isAuthenticated() && request.auth.uid == userId;
    }
    
    function isDoctor() {
      return isAuthenticated() && 
        get(/databases/$(database)/documents/users/$(request.auth.uid)).data.userType == 'DOCTOR';
    }
    
    function isPatient() {
      return isAuthenticated() && 
        get(/databases/$(database)/documents/users/$(request.auth.uid)).data.userType == 'PATIENT';
    }
    
    // Users collection
    match /users/{userId} {
      allow read: if isOwner(userId);
      allow create: if isAuthenticated();
      allow update: if isOwner(userId);
      allow delete: if false; // No deletion allowed
    }
    
    // Patients collection
    match /patients/{patientId} {
      allow read: if isOwner(resource.data.userId) || isDoctor();
      allow create, update: if isOwner(resource.data.userId);
      allow delete: if false;
    }
    
    // Doctors collection
    match /doctors/{doctorId} {
      allow read: if isAuthenticated();
      allow create, update: if isOwner(resource.data.userId);
      allow delete: if false;
    }
    
    // Appointments collection
    match /appointments/{appointmentId} {
      allow read: if isOwner(resource.data.patientId) || 
                     isOwner(resource.data.doctorId);
      allow create: if isPatient();
      allow update: if isOwner(resource.data.patientId) || 
                       isOwner(resource.data.doctorId);
      allow delete: if false;
    }
    
    // Payments collection
    match /payments/{paymentId} {
      allow read: if isOwner(resource.data.patientId) || 
                     isOwner(resource.data.doctorId);
      allow create: if isPatient();
      allow update: if isOwner(resource.data.patientId);
      allow delete: if false;
    }
    
    // Prescriptions collection
    match /prescriptions/{prescriptionId} {
      allow read: if isOwner(resource.data.patientId) || 
                     isOwner(resource.data.doctorId);
      allow create, update: if isDoctor();
      allow delete: if false;
    }
  }
}
```

---

## 6. Firebase Storage Rules

### Firebase Console > Storage > Rules

```javascript
rules_version = '2';
service firebase.storage {
  match /b/{bucket}/o {
    
    // Helper functions
    function isAuthenticated() {
      return request.auth != null;
    }
    
    function isValidSize() {
      return request.resource.size < 5 * 1024 * 1024; // 5MB
    }
    
    function isValidImageType() {
      return request.resource.contentType.matches('image/.*') ||
             request.resource.contentType == 'application/pdf';
    }
    
    // Doctor documents
    match /doctors/{doctorId}/documents/{document} {
      allow read: if isAuthenticated();
      allow write: if isAuthenticated() && 
                      request.auth.uid == doctorId &&
                      isValidSize() &&
                      isValidImageType();
    }
    
    // Profile images
    match /profiles/{userId}/{image} {
      allow read: if isAuthenticated();
      allow write: if isAuthenticated() && 
                      request.auth.uid == userId &&
                      isValidSize() &&
                      request.resource.contentType.matches('image/.*');
    }
    
    // Prescriptions
    match /prescriptions/{prescriptionId}/{file} {
      allow read: if isAuthenticated();
      allow write: if isAuthenticated();
    }
  }
}
```

---

## 7. Razorpay Configuration

### Dashboard Setup

1. Sign up at [Razorpay Dashboard](https://dashboard.razorpay.com/)
2. Get **Test API Keys** for development
3. Configure webhooks:
   - URL: `https://your-backend.com/webhooks/razorpay`
   - Events: `payment.captured`, `payment.failed`

### Webhook Secret

Store in your backend:
```
RAZORPAY_WEBHOOK_SECRET=your_webhook_secret
```

---

## 8. SMS Gateway Configuration

### Option A: Twilio

```properties
sms.provider=twilio
sms.account.sid=AC_XXXXXXXXXXXX
sms.auth.token=your_auth_token
sms.phone.number=+1234567890
```

### Option B: MSG91 (India)

```properties
sms.provider=msg91
sms.api.key=YOUR_MSG91_API_KEY
sms.sender.id=DENTOCARE
sms.route=4
```

---

## 9. Google Calendar API Setup

### Steps:

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create project or select existing
3. Enable **Google Calendar API**
4. Create **OAuth 2.0 credentials**
5. Add **Authorized redirect URIs**:
   - `com.bmtcreations.dentocare:/oauth2redirect`
   - `http://localhost` (for testing)

### Scopes Required:
```
https://www.googleapis.com/auth/calendar
https://www.googleapis.com/auth/calendar.events
```

---

## 10. Environment Variables

### For CI/CD (GitHub Actions, etc.)

```yaml
env:
  RAZORPAY_KEY_ID: ${{ secrets.RAZORPAY_KEY_ID }}
  RAZORPAY_KEY_SECRET: ${{ secrets.RAZORPAY_KEY_SECRET }}
  SMS_API_KEY: ${{ secrets.SMS_API_KEY }}
  GOOGLE_CLIENT_ID: ${{ secrets.GOOGLE_CLIENT_ID }}
  GOOGLE_CLIENT_SECRET: ${{ secrets.GOOGLE_CLIENT_SECRET }}
```

---

## 11. ProGuard Rules

### File: `app/proguard-rules.pro`

```proguard
# Firebase
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# Retrofit
-keepattributes Signature
-keepattributes Exceptions
-keep class retrofit2.** { *; }

# Razorpay
-keep class com.razorpay.** { *; }

# Models
-keep class com.bmtcreations.dentocare.data.model.** { *; }
```

---

## 12. Version Catalog (libs.versions.toml)

Update if needed:

```toml
[versions]
kotlin = "1.9.0"
compose = "1.6.0"
firebase = "32.7.0"
razorpay = "1.6.33"

[libraries]
firebase-bom = { module = "com.google.firebase:firebase-bom", version.ref = "firebase" }
razorpay-checkout = { module = "com.razorpay:checkout", version.ref = "razorpay" }
```

---

## Security Checklist

- [ ] Never commit API keys to Git
- [ ] Use `.gitignore` for sensitive files
- [ ] Use BuildConfig for secrets in production
- [ ] Enable ProGuard/R8 for release builds
- [ ] Use environment-specific configs
- [ ] Rotate keys regularly
- [ ] Use Firebase Remote Config for feature flags
- [ ] Enable SSL certificate pinning (production)

---

## Testing Configuration

### Test Mode Settings

```kotlin
object TestConfig {
    const val USE_TEST_PAYMENT_GATEWAY = true
    const val SKIP_OTP_IN_DEBUG = true
    const val MOCK_CALENDAR_API = true
}
```

---

**Last Updated**: Initial setup
**Status**: Template ready for configuration
