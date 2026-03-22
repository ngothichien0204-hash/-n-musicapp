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
        // Nếu dùng các thư viện từ JitPack (như một số bản Glide cũ), hãy thêm dòng dưới:
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "musicapp"
include(":app")