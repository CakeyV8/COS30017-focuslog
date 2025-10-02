// This is the TOP-LEVEL Gradle build file.
// It declares which plugins are available to subprojects like :app.
// "apply false" means the plugin is declared here but actually applied in the module-level build.gradle.kts.

plugins {
    id("com.android.application") version "8.6.0" apply false   // Android application plugin
    id("org.jetbrains.kotlin.android") version "2.0.20" apply false   // Kotlin for Android
    id("com.google.devtools.ksp") version "2.0.20-1.0.25" apply false // KSP for annotation/code generation (used by Room)
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" apply false
}
