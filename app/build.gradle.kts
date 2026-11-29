plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.northstar.gta6trailer"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.northstar.gta6trailer"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
