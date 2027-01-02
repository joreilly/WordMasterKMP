plugins {
    kotlin("jvm")
    application
    alias(libs.plugins.jetbrainsCompose)
    alias(libs.plugins.compose.compiler)
}

group = "me.joreilly"
version = "1.0-SNAPSHOT"

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(project(":shared"))
}

application {
    mainClass.set("MainKt")
}


// Compose 1.13's org.jetbrains.compose.runtime jars are empty and only point to the androidx ones,
// which have the same file names, so packaging both fails with a duplicate entry
distributions {
    main {
        contents {
            exclude { it.file.path.contains("${File.separator}org.jetbrains.compose.runtime${File.separator}") }
        }
    }
}
