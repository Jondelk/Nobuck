plugins { alias(libs.plugins.kotlin.jvm) }
dependencies {
    implementation(project(":core:common"))
    implementation(libs.junit4)
    implementation(libs.kotlinx.coroutines.test)
    implementation(libs.turbine)
}
