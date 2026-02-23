plugins { alias(libs.plugins.android.library); alias(libs.plugins.kotlin.android); alias(libs.plugins.kotlin.kapt) }
android { namespace = "com.nobuck.core.database"; compileSdk = 34; defaultConfig { minSdk = 24 } }
dependencies {
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)
}
