plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.knoxsmicx"
    compileSdk = 36
    defaultConfig { applicationId = "com.knoxsmicx"; minSdk = 29; targetSdk = 35; versionCode = 1; versionName = "0.1-scaffold" }
}