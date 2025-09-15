plugins {
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

}

android {
    namespace = "com.example.aula15_09"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.aula15_09"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.4.3"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {

    // Dependência para a navegação no Jetpack Compose
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Dependência para o Gson (converter objetos para JSON)
    implementation("com.google.code.gson:gson:2.10.1")

    // para android 2023.3.1, manter a versão das dependências abaixo
    implementation("androidx.core:core-ktx:1.9.0") // precisa ser 1.9.0
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1") // precisa ser 2.6.1
    implementation("androidx.activity:activity-compose:1.7.0") // precisa ser 1.7.0
    // NÃO ATUALIZAR AS DEPENDENCIAS ACIMA! SE NECESSÁRIO, CASO VENHA UMA VERSÃO SUPERIOR POR PADRÃO
    // ALTERE PARA AS VERSÕES ACIMA

    implementation(platform("androidx.compose:compose-bom:2023.03.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation(libs.androidx.navigation.runtime.android)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.03.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

}