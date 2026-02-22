plugins {
            alias(libs.plugins.android.application)
            alias(libs.plugins.kotlin.android)
            id("kotlin-parcelize")
            id("kotlin-kapt")
}

android {
            namespace = "com.example.skilllearn"
            compileSdk {
                        version = release(36)
            }

            defaultConfig {
                        applicationId = "com.example.skilllearn"
                        minSdk = 24
                        targetSdk = 36
                        versionCode = 1
                        versionName = "1.0"

                        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
                        sourceCompatibility = JavaVersion.VERSION_11
                        targetCompatibility = JavaVersion.VERSION_11
            }
            kotlinOptions {
                        jvmTarget = "11"
            }
            buildFeatures {
                        viewBinding = true
            }
}

dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(libs.androidx.appcompat)
            implementation(libs.material)
            implementation(libs.androidx.activity)
            implementation(libs.androidx.constraintlayout)
            implementation(libs.androidx.navigation.fragment.ktx)
            implementation(libs.androidx.navigation.ui.ktx)
            testImplementation(libs.junit)
            androidTestImplementation(libs.androidx.junit)
            androidTestImplementation(libs.androidx.espresso.core)

            implementation("com.squareup.retrofit2:retrofit:3.0.0")
            implementation("com.squareup.retrofit2:converter-gson:3.0.0")
            implementation ("com.github.bumptech.glide:glide:4.15.1")
            implementation("androidx.recyclerview:recyclerview:1.3.2")
            implementation("androidx.cardview:cardview:1.0.0")
            implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.4")
            implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4")
            implementation ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.5.1")
            implementation ("androidx.lifecycle:lifecycle-livedata-ktx:2.5.1")
            implementation ("com.google.android.material:material:1.11.0")
            implementation ("com.google.code.gson:gson:2.9.1")
           // implementation("com.pierfrancescosoffritti.androidyoutubeplayer:core:12.1.0")
            implementation("androidx.media3:media3-exoplayer:1.9.0")
            implementation("androidx.media3:media3-exoplayer-dash:1.9.0")
            implementation("androidx.media3:media3-ui:1.9.0")
            implementation(libs.androidx.room.runtime)
            implementation(libs.androidx.room.ktx)
            kapt(libs.androidx.room.compiler)
            implementation("com.squareup.okhttp3:okhttp:4.12.0")
            implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
            implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
}
