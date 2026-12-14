plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.meowkotoba.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.meowkotoba.android"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":shared:core-model"))
    implementation(project(":shared:core-domain"))
    implementation(project(":shared:core-data"))
    implementation(project(":shared:core-sync"))
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.compose.material3:material3:1.3.2")
    implementation("androidx.compose.ui:ui:1.8.0")
}
