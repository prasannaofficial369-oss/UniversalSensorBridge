import java.io.File

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// A fixed signing key keeps every APK upgrade-compatible with the previous
// install. CI provides it through env vars (see .github/workflows/build-apk.yml);
// without them the build falls back to the default debug key.
val stableKeystore = System.getenv("USB_KEYSTORE")?.let { File(it) }?.takeIf { it.isFile }

android {
    namespace = "com.example.universalsensorbridge"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.universalsensorbridge"
        minSdk = 26
        targetSdk = 34
        versionCode = 2
        versionName = "1.1"
    }

    signingConfigs {
        if (stableKeystore != null) {
            create("stable") {
                storeFile = stableKeystore
                storePassword = System.getenv("USB_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("USB_KEY_ALIAS")
                keyPassword = System.getenv("USB_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (stableKeystore != null) {
                signingConfig = signingConfigs.getByName("stable")
            }
        }
        debug {
            if (stableKeystore != null) {
                signingConfig = signingConfigs.getByName("stable")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity-ktx:1.9.2")
}
