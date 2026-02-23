pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Nobuck"

include(
    ":app",
    ":core:common",
    ":core:designsystem",
    ":core:ui",
    ":core:navigation",
    ":core:network",
    ":core:database",
    ":core:testing",
    ":feature:home:data",
    ":feature:home:domain",
    ":feature:home:ui",
    ":feature:catalog:data",
    ":feature:catalog:domain",
    ":feature:catalog:ui",
    ":feature:productdetail:data",
    ":feature:productdetail:domain",
    ":feature:productdetail:ui",
    ":feature:cart:data",
    ":feature:cart:domain",
    ":feature:cart:ui",
    ":feature:checkout:data",
    ":feature:checkout:domain",
    ":feature:checkout:ui",
    ":feature:orders:data",
    ":feature:orders:domain",
    ":feature:orders:ui",
    ":feature:orderdetail:data",
    ":feature:orderdetail:domain",
    ":feature:orderdetail:ui",
    ":feature:support:data",
    ":feature:support:domain",
    ":feature:support:ui",
    ":feature:profile:data",
    ":feature:profile:domain",
    ":feature:profile:ui",
    ":feature:sizing:data",
    ":feature:sizing:domain",
    ":feature:sizing:ui"
)
