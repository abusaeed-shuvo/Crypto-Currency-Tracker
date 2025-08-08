import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
	alias(libs.plugins.android.application)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.kotlin.ksp)
	alias(libs.plugins.android.hilt)
//	id("org.jetbrains.kotlin.plugin.serialization") version "2.2.0"
}

android {
	namespace = "com.github.abusaeed_shuvo.cryptocurrencytracker"
	compileSdk = 36

	defaultConfig {
		applicationId = "com.github.abusaeed_shuvo.cryptocurrencytracker"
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
		sourceCompatibility = JavaVersion.VERSION_21
		targetCompatibility = JavaVersion.VERSION_21
	}

	buildFeatures {
		compose = true
	}
	buildToolsVersion = "36.0.0"
	ndkVersion = "29.0.13599879 rc2"
}
kotlin {
	compilerOptions {
		jvmTarget.set(JvmTarget.JVM_21)
	}
}
dependencies {

	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.lifecycle.runtime.ktx)
	implementation(libs.androidx.activity.compose)
	implementation(platform(libs.androidx.compose.bom))
	implementation(libs.androidx.ui)
	implementation(libs.androidx.ui.graphics)
	implementation(libs.androidx.ui.tooling.preview)
	implementation(libs.androidx.material3)
	testImplementation(libs.junit)
	androidTestImplementation(libs.androidx.junit)
	androidTestImplementation(libs.androidx.espresso.core)
	androidTestImplementation(platform(libs.androidx.compose.bom))
	androidTestImplementation(libs.androidx.ui.test.junit4)
	debugImplementation(libs.androidx.ui.tooling)
	debugImplementation(libs.androidx.ui.test.manifest)
//	implementation(libs.kotlinx.serialization.json)
//	implementation(libs.retrofit2.kotlinx.serialization.converter)


	//hilt
	implementation(libs.androidx.hilt.dagger)
	ksp(libs.androidx.hilt.compiler)
	implementation(libs.androidx.hilt.navigation.compose)

	//coil
	implementation(libs.coil.compose)
	implementation(libs.coil.network.okhttp)


	// Retrofit
	implementation(libs.retrofit)
//	implementation(libs.gson)
	implementation(libs.converter.gson)
	implementation(libs.okhttp)
	implementation(libs.logging.interceptor)

	//implementation("com.google.accompanist:accompanist-swiperefresh:0.34.0") // or latest

	implementation("androidx.compose.material:material:1.6.7") // for pullRefresh

}