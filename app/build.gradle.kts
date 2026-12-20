import java.util.Properties

plugins {
    id("com.android.application")
}

// Release signing: pass -PsigningProps=/path/to/signing.properties
// (storeFile / storePassword / keyAlias / keyPassword). Never commit the keystore or that file.
val signingProps = (project.findProperty("signingProps") as String?)?.let { path ->
    Properties().apply { file(path).inputStream().use { load(it) } }
}

android {
    namespace = "com.knoxsmicx.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.knoxsmicx.app"
        minSdk = 29          // mic injection (AudioPolicy loopback for recorders) needs Android 10+
        targetSdk = 35
        versionCode = 3
        versionName = "1.0.2-knox"
    }
    signingConfigs {
        if (signingProps != null) create("release") {
            storeFile = file(signingProps.getProperty("storeFile"))
            storePassword = signingProps.getProperty("storePassword")
            keyAlias = signingProps.getProperty("keyAlias")
            keyPassword = signingProps.getProperty("keyPassword")
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = if (signingProps != null) signingConfigs.getByName("release") else signingConfigs.getByName("debug")
        }
    }
    buildFeatures { buildConfig = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) }
}

dependencies {
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("dev.rikka.shizuku:api:13.1.5")
    implementation("dev.rikka.shizuku:provider:13.1.5")
}
