plugins {
    id("com.android.application")
    kotlin("android")
    kotlin("kapt")                     // <-- enables the `kapt` DSL
    id("dagger.hilt.android.plugin")   // <-- Hilt DI plugin
    id("com.google.gms.google-services") // <-- Firebase/Google‑Services plugin
}

/* -----------------------------------------------------------------
   Android configuration (compileSdk, defaultConfig, etc.)
   ----------------------------------------------------------------- */
android {
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.highwayxpress"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // Enable Jetpack Compose
    buildFeatures { compose = true }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.8" }

    // Java 17 (required by recent libraries)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

/* -----------------------------------------------------------------
   Dependencies – keep everything you already had; just be sure the
   Hilt and Room annotation processors use `kapt`.
   ----------------------------------------------------------------- */
dependencies {
    // Core AndroidX
    implementation("androidx.core:core-ktx:1.13.0")
    implementation("androidx.activity:activity-compose:1.9.0")

    // Compose UI
    implementation("androidx.compose.ui:ui:1.6.7")
    implementation("androidx.compose.material3:material3:1.2.1")
    implementation("androidx.compose.ui:ui-tooling-preview:1.6.7")
    debugImplementation("androidx.compose.ui:ui-tooling:1.6.7")

    // Navigation (Compose)
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Hilt (DI)
    implementation("com.google.dagger:hilt-android:2.51")
    kapt("com.google.dagger:hilt-compiler:2.51")          // <-- kapt line for Hilt
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // Firebase (Auth + FCM)
    implementation(platform("com.google.firebase:firebase-bom:33.2.0"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-messaging-ktx")

    // Google Sign‑In (SSO)
    implementation("com.google.android.gms:play-services-auth:21.2.0")

    // Retrofit + Moshi
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-moshi:2.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // Room (offline DB)
    implementation("androidx.room:room-runtime:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")             // <-- kapt line for Room
    implementation("androidx.room:room-ktx:2.6.1")

    // WorkManager (sync)
    implementation("androidx.work:work-runtime-ktx:2.9.0")

    // Security (AES‑GCM encryption)
    implementation("androidx.security:security-crypto:1.1.0-alpha06")

    // Coil (image loading – optional)
    implementation("io.coil-kt:coil-compose:2.6.0")
}