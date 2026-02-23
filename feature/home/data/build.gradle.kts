plugins { alias(libs.plugins.kotlin.jvm) }
dependencies {
    implementation(project(":core:common"))
    implementation(project(":feature:home:domain"))
    testImplementation(libs.junit4)
}
