pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories { mavenCentral() }
    versionCatalogs {
        create("libs") { from(files("../../gradle/libs.versions.toml")) }
    }
}

rootProject.name = "accelerate-linkage-consumer"
// Local source-consumer evidence only; this does not publish or claim Maven acceptance.
includeBuild("../..") {
    dependencySubstitution {
        substitute(module("io.github.kotlinmania:accelerate-src-kotlin")).using(project(":"))
    }
}
