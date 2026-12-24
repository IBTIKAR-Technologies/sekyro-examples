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
        // The Sekyro Android SDK (ai.sekyro:*) is on maven.sekyro.ai.
        maven("https://maven.sekyro.ai") {
            content { includeGroup("ai.sekyro") }
        }
    }
}

rootProject.name = "sekyro-example-android-compose"
include(":app")
