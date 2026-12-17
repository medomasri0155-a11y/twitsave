plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.mo.twitsave"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.mo.twitsave"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        buildConfigField("String", "DEV_NAME", "\"${System.getenv("DEV_NAME") ?: ""}\"")
        buildConfigField("String", "DEV_WHATSAPP", "\"${System.getenv("DEV_WHATSAPP") ?: ""}\"")
        buildConfigField("String", "DEV_FACEBOOK", "\"${System.getenv("DEV_FACEBOOK") ?: ""}\"")
        buildConfigField("String", "DEV_INSTAGRAM", "\"${System.getenv("DEV_INSTAGRAM") ?: ""}\"")
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.json:json:20240303")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.material3:material3:1.3.0")
    implementation("androidx.compose.ui:ui:1.7.0")
    implementation("com.arthenica:ffmpeg-kit-min:6.0-2")
}
