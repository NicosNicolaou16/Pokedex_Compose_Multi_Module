pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "Pokedex_Compose_Multi_Module"
include(":app")
include(":database")
include(":network")
include(":navigation")
include(":compose_ui")
include(":core")
include(":baselineprofile")
// The folder is "baselineProfile". Linux (CI) is case-sensitive, so the path has to be explicit.
project(":baselineprofile").projectDir = file("baselineProfile")
