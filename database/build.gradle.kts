import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.androidx.room)
}

android {
    namespace = "com.nicos.database"
    buildToolsVersion = "37.0.0"
    compileSdk = 37

    defaultConfig {
        minSdk = 29
        testOptions.targetSdk = 37
        lint.targetSdk = 37

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    kotlin {
        compilerOptions {
            jvmTarget = JvmTarget.fromTarget("21")
            freeCompilerArgs = listOf("-Xannotation-default-target=param-property")
        }
    }
    testOptions {
        unitTests.all {
            // MockK (Byte Buddy) loads an agent at runtime. This hides the JVM warnings about it.
            it.jvmArgs("-XX:+EnableDynamicAgentLoading")
            if (JavaVersion.current() >= JavaVersion.VERSION_24) {
                it.jvmArgs("--sun-misc-unsafe-memory-access=allow")
            }
        }
    }
}

room3 {
    schemaDirectory("$projectDir/schemas")
}

dependencies {

    // Modules
    implementation(projects.network)
    implementation(projects.core)
    // Architecture
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    // Room Database
    api(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
    // Kotlin Serialization
    implementation(libs.kotlinx.serialization.json)
    // Coroutines
    implementation(libs.coroutine.core)
    implementation(libs.coroutine.android)
    // Material
    implementation(libs.material)
    // Hilt
    implementation(libs.dagger.android)
    ksp(libs.dagger.compiler)
    ksp(libs.hilt.compiler)
    // Unit Test
    testImplementation(libs.junit)
    testImplementation(libs.coroutine.test)
    testImplementation(libs.mockk)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}