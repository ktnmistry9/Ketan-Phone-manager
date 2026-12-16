plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android { namespace = "com.kas.organizer"; compileSdk = 35
 defaultConfig { applicationId = "com.kas.organizer"; minSdk = 29; targetSdk = 35; versionCode = 2; versionName = "0.2" }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("androidx.documentfile:documentfile:1.0.1"); implementation("androidx.work:work-runtime-ktx:2.9.1"); implementation("com.google.mlkit:text-recognition:16.0.1"); implementation("com.google.mlkit:image-labeling:17.0.9") }
