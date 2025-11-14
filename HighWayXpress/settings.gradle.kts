// ---------------------------------------------------------------
// settings.gradle.kts – tells Gradle where to find plugins
// ---------------------------------------------------------------

pluginManagement {
    repositories {
        // <<<‑‑ THIS LINE IS CRITICAL – adds the Gradle Plugin Portal
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

/* -------------------------------------------------------------
   Project name – you can keep the name you already use.
   ------------------------------------------------------------- */
rootProject.name = "HighWayXpress"

/* -------------------------------------------------------------
   Include the Android module that contains all source code.
   ------------------------------------------------------------- */
include(":app")