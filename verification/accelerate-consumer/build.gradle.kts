plugins { alias(libs.plugins.kotlin.multiplatform) }

val includeProducer = providers.gradleProperty("probe.includeProducer").map(String::toBoolean).getOrElse(true)

kotlin {
    macosArm64 {
        compilations.getByName("main").cinterops.create("linkageProbe") {
            defFile(project.file("src/native/interop/cinterop/LinkageProbe.def"))
        }
    }
    sourceSets {
        commonMain.dependencies {
            if (includeProducer) implementation("io.github.kotlinmania:accelerate-src-kotlin:0.1.1")
        }
        commonTest.dependencies { implementation(kotlin("test")) }
    }
}
