import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
    id("androidx.room")
}

android {
    namespace = "com.example.repro1"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.repro1"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    sourceSets["androidTest"].assets.srcDirs("$projectDir/schemas")
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {

    // Simulate a library that pulls in old serialization verison
//    implementation(project(":anchor-serializer-16"))


    // Simulate a library that pulls in old serialization verison
//    implementation("io.intercom.android:intercom-sdk-base:17.3.0")

    // Simulate a library that pulls in old serialization verison
    implementation("io.ktor:ktor-serialization-kotlinx-json:3.0.0")

    // Optional: anchor main runtime to 1.9.0 as a workaround
//    implementation(platform("org.jetbrains.kotlinx:kotlinx-serialization-bom:1.9.0"))

    // Room in main (any minimal use)
    implementation("androidx.room:room-runtime:2.8.3")
    ksp("androidx.room:room-compiler:2.8.3")

    // Test pulls the "newer" side indirectly
    androidTestImplementation("androidx.room:room-testing:2.8.3")
    androidTestImplementation("androidx.test:runner:1.7.0")
}
