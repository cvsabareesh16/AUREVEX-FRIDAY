plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.chaquo.python")
}

android {
    namespace = "com.aurelia.ai"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.aurelia.ai"
        minSdk = 26
        targetSdk = 36
        versionCode = 2
        versionName = "1.1-embedded-python"
        ndk { abiFilters += listOf("arm64-v8a") }
    }
    buildFeatures { compose = true }
}

chaquopy {
    defaultConfig {
        version = "3.13"
    }
}

dependencies {
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.compose.ui:ui:1.11.2")
    implementation("androidx.compose.foundation:foundation:1.11.2")
    implementation("androidx.compose.material3:material3:1.4.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.11.2")
    implementation("androidx.compose.animation:animation:1.11.2")
    implementation("com.chaquo.python.runtime:chaquopy_java:17.2.0")
}
