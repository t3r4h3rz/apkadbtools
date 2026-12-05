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
        // Kadb puede traer dependencias (spake2-java) publicadas en JitPack
        maven("https://jitpack.io")
    }
}
rootProject.name = "AdbApkManager"
include(":app")
