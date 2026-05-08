plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}


apply<HelloWorldPlugin>()


class HelloWorldPlugin(): Plugin<Project>{
    override fun apply(target: Project) {
        print("Hello Wo")
    }

}

android {
    namespace = "com.example.recyclerviewesspresso"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.recyclerviewesspresso"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    flavorDimensions += "paidMode"
    productFlavors{
        create("paid"){
            dimension = "paidMode"
            applicationIdSuffix = ".paid"
        }
        create("free"){
            dimension = "paidMode"
            applicationIdSuffix = ".free"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        create("beta"){
            initWith(getByName("release"))

            isDebuggable = true            // allow debugging
            applicationIdSuffix = ".beta"  // separate install
            versionNameSuffix = "-beta"    // version label

            isMinifyEnabled = true         // usually ON for beta testing
        }

    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.espresso.idling.resource)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation ("androidx.test.espresso:espresso-contrib:3.5.1")
    androidTestImplementation("androidx.test.espresso:espresso-idling-resource:3.7.0")
    implementation(project(":socket"))
//    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")


}