plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.kapt")
    //id("com.google.gms.google-services")
    id("org.jetbrains.kotlin.plugin.compose")

}

android {
    namespace = "com.example.wemensafetyapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.wemensafetyapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    kotlinOptions{
        jvmTarget = "21"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }
}

dependencies {
    // Compose
    implementation("androidx.compose.material3:material3:1.4.0")
    implementation("androidx.activity:activity-compose:1.11.0")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")

    //implementation(libs.androidx.activity.compose)
    //implementation(libs.androidx.core.ktx)

    implementation("androidx.compose.ui:ui:1.9.4")

    // Navigation
    implementation("androidx.navigation:navigation-compose:2.9.6")

    // Accompanist permissions
    implementation("com.google.accompanist:accompanist-permissions:0.37.3")

    // Material icons
    implementation("androidx.compose.material:material-icons-extended:1.7.8")

    // Room (if used)
    implementation("androidx.room:room-runtime:2.8.3")
    //implementation("androidx.firebase:common.ktx")
    //implementation(libs.firebase.common.ktx)
    kapt("androidx.room:room-compiler:2.8.3")
     implementation("androidx.room:room-ktx:2.8.3")

    // Coroutines + location
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    //implementation("com.google.android.gms:play-services-location:21.3.0")

    // Tasks (for addOnSuccessListener etc.)
    //implementation("com.google.android.gms:play-services-tasks:18.4.0")

    // ---------- Firebase (BOM + KTX libs) ----------
    //implementation("com.google.firebase:firebase-bom:34.5.0"))
    //implementation("com.google.firebase:firebase-auth-ktx")
   // implementation("com.google.firebase:firebase-firestore-ktx")
    //implementation("com.google.firebase:firebase-common-ktx")
    //implementation("com.google.firebase:firebase-auth")


}

