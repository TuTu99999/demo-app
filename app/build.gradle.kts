plugins {
    id("com.android.application")
}

// CI passes a rising number for every build; a local build stays 1 / "1.0".
val ciVersion = providers.gradleProperty("demo.versionCode").map(String::toInt).getOrElse(1)

android {
    namespace = "com.releasepass.demoapp"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.releasepass.demoapp"
        minSdk = 26
        targetSdk = 37
        versionCode = ciVersion
        versionName = if (ciVersion == 1) "1.0" else "1.0.$ciVersion"
    }

    buildFeatures { buildConfig = true }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
