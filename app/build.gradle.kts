plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt")
}

android {
    namespace = "com.leondrolio.britishrailclock"
    compileSdk {
        version = release(36)
    }
    defaultConfig {
        applicationId = "com.leondrolio.britishrailclock"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.play.services.wearable)

    implementation(libs.androidx.core.ktx)

    // Kotlin components
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)

    implementation(libs.androidx.activity.ktx)

    // Lifecycle components
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)

    // Material components
    implementation(libs.android.material)

    // Wear libraries
    implementation(libs.androidx.wear)

    // Watch face specific libraries
    implementation(libs.wear.watchface.complications.data)
    implementation(libs.wear.watchface.complications.data.source)

    implementation(libs.wear.watchface)
    implementation(libs.wear.watchface.client)
    implementation(libs.wear.watchface.complications.rendering)
    implementation(libs.wear.watchface.data)
    implementation(libs.wear.watchface.editor)
    implementation(libs.wear.watchface.style)
}