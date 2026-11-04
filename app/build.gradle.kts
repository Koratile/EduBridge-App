plugins {
    alias(libs.plugins.android.application)
    // Keep your existing Kotlin plugin alias if you have one, e.g.:
    // alias(libs.plugins.kotlin.android)

    // ⚠️ ADD KSP PLUGIN - Change version to match your Kotlin version!
    id("com.google.devtools.ksp") version "2.0.21-1.0.28"
}
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}
android {
    namespace = "intranet.newtownhouse"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "intranet.newtownhouse"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }

    // Required for Room schema export (add this block)
    ksp {
        arg("room.schemaLocation", "$projectDir/schemas")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.ui)
    implementation(libs.material)
    implementation(libs.play.services.maps3d)

    // ── ROOM 3 (KSP-based) ──
    val roomVersion = "3.0.3" // Use latest stable Room 3
    implementation("androidx.room3:room3-runtime:$roomVersion")
    ksp("androidx.room3:room3-compiler:$roomVersion")
    // Note: There is NO room3-ktx. Flow/Coroutine support is built into room3-runtime.

    // Retrofit (network layer)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // OkHttp (HTTP client + logging interceptor)
    implementation("com.squareup.okhttp3:okhttp:4.11.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

    // Gson (JSON parsing — used by converter-gson)
    implementation("com.google.code.gson:gson:2.10.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // ── HILT (If you are using it) ──
    // Uncomment and adjust these if you don't have them in libs.versions.toml
    // implementation("com.google.dagger:hilt-android:2.51.1")
    // ksp("com.google.dagger:hilt-compiler:2.51.1")

    // ── Biometrics (Required for POE Part 3) ──
    implementation("androidx.biometric:biometric:1.1.0")

    // ── TEST DEPENDENCIES ──
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}