plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.example.mykmp.android"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.example.mykmp.android"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        jvmToolchain(17)
    }
    /*kotlinOptions {
        jvmTarget = "1.8"
    }*/
}

dependencies {
    implementation(projects.shared)
    implementation(libs.compose.ui)
    //implementation(libs.activity.ktx)

    implementation(libs.androidx.activity.compose)

    //implementation("com.kmpnetwork:shared:0.0.1")
}