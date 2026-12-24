plugins {
    id("com.android.application")
}

val dwAppLabel = (project.findProperty("dwAppLabel") as String?)?.takeIf { it.isNotBlank() } ?: "地图工具"

android {
    namespace = "com.dw.app.motion"
    compileSdk = 37
    buildToolsVersion = "37.0.0"

    defaultConfig {
        applicationId = "com.dw.app.motion"
        manifestPlaceholders["motionLabel"] = "$dwAppLabel 运动模块"
        minSdk = 26
        targetSdk = 35
        versionCode = 8
        versionName = "1.1.3"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = null
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    testOptions {
        unitTests.isReturnDefaultValues = true
    }
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
}

dependencies {
    compileOnly("io.github.libxposed:api:102.0.0")
    testImplementation("junit:junit:4.13.2")
}
