plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "me.ikirby.pixelutils.stub"
    enableKotlin = false
    compileSdk = 37

    defaultConfig {
        minSdk = 34
    }
}
