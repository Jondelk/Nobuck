plugins { alias(libs.plugins.kotlin.jvm) }
dependencies {
    implementation(project(":core:common"))
    testImplementation(project(":core:testing"))
    testImplementation(libs.junit4)
    testImplementation(libs.kotlinx.coroutines.test)
}
