import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "me.ikirby.pixelutils"
    compileSdk = 37

    defaultConfig {
        applicationId = "me.ikirby.pixelutils"
        minSdk = 34
        targetSdk = 37
        versionCode = 14
        versionName = "14"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        aidl = true
        viewBinding = true
        buildConfig = true
    }
}

base {
    archivesName = "PixelCarrierSettings"
}

dependencies {
    compileOnly(project(":stub"))
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.hiddenapibypass)
    implementation(libs.porter.sdk)
    implementation(libs.porter.sdk.shizuku.compat)
}

gradle.projectsEvaluated {
    tasks.withType<KotlinCompile>().configureEach {
        val variant = if (name.contains("Release")) "Release" else "Debug"
        val stubJar = project(":stub").tasks.named("bundleLibCompileToJar$variant")
        val original = libraries.from.toList()
        libraries.setFrom(listOf(stubJar) + original)
    }
    tasks.withType<JavaCompile>().configureEach {
        val variant = if (name.contains("Release")) "Release" else "Debug"
        val stubJar = project(":stub").tasks.named("bundleLibCompileToJar$variant")
        options.bootstrapClasspath = files(stubJar, options.bootstrapClasspath)
    }
}