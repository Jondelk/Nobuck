plugins { alias(libs.plugins.kotlin.jvm) }
dependencies {
    implementation(project(":core:common"))
    implementation(project(":feature:cart:domain"))
    testImplementation(libs.junit4)
}
