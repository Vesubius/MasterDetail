
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // Serialización de Kotlin
    alias(libs.plugins.kotlin.serialization) apply false
    // Hilt
    alias(libs.plugins.hilt) apply false
    // KSP
    alias(libs.plugins.ksp) apply false

}