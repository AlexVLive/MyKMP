enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
    /*plugins {
        id("org.jetbrains.compose") version "1.5.10"
    }*/
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        //maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

rootProject.name = "MyKMP"
include(":androidApp")
include(":shared")