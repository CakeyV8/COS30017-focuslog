// This is the MODULE-LEVEL Gradle build file for the :app module.
// It configures how the app is built (SDK versions, Compose support, packaging) and declares app dependencies.

plugins {
    id("com.android.application")    // Apply Android application plugin to this module
    id("org.jetbrains.kotlin.android") // Enable Kotlin for Android
    id("com.google.devtools.ksp")    // KSP for Room database code generation
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.parth.focuslog" // App namespace

    compileSdk = 35 // Compile against Android 14

    defaultConfig {
        applicationId = "com.parth.focuslog" // Unique app ID
        minSdk = 24     // Minimum Android version supported
        targetSdk = 35  // Target API level
        versionCode = 1 // Internal version code
        versionName = "1.0" // User-facing version
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables.useSupportLibrary = true // Vector drawable support on old devices
    }

    buildTypes {
        release {
            isMinifyEnabled = false // Keep release builds simple (no obfuscation yet)
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true // Enable Jetpack Compose
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.15"
    }

    packaging {
        resources.excludes += "/META-INF/{AL2.0,LGPL2.1}" // Exclude duplicate license files
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.09.02")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")

    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.material3:material3:1.3.0")

    implementation("androidx.navigation:navigation-compose:2.8.2")

    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    implementation("androidx.compose.material:material-icons-extended")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
}
