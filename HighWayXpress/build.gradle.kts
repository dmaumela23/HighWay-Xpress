// ---------------------------------------------------------------
// Root‑project Gradle build file (Kotlin DSL)
// ---------------------------------------------------------------

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.5.0")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.24")
        // Hilt Gradle plugin – provides the dagger.hilt.android.plugin ID
        classpath("com.google.dagger:hilt-android-gradle-plugin:2.51")
        // No classpath entry needed for Google‑Services; it will be resolved
        // from the Gradle Plugin Portal via the plugins block below.
    }
}

plugins {
    // Google Services (Firebase) – will be found on the Gradle Plugin Portal
    // because of the pluginManagement block in settings.gradle.kts
    id("com.google.gms.google-services") version "4.4.2" apply false

    kotlin("android") version "1.9.24" apply false
    kotlin("kapt")   version "1.9.24" apply false
    // Hilt – version must match the classpath entry above.
    id("dagger.hilt.android.plugin") version "2.51" apply false
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// Optional wrapper task – you can leave it empty.
tasks.register("wrapper")