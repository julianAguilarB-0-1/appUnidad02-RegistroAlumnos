plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.appunidad02"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.appunidad02"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    // implementation(libs.androidx.core.ktx)  <- ELIMINAR ESTA LÍNEA
    implementation(libs.material)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.core:core:1.17.0")

    //nuevas
    implementation("com.google.code.gson:gson:2.13.1")
// para convertir objeto en json
    implementation("com.google.zxing:core:3.5.3")
// para generar qr
    implementation("com.journeyapps:zxing-android-embedded:4.3.0")
//realizar la imagen

    //
    implementation("com.squareup.retrofit2:retrofit:2.11.0") //realizar peticiones API
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")// regresa el valor de la peticion JSON
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    implementation("androidx.work:work-runtime-ktx:2.10.3") // genera un proceso


}