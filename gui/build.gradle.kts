plugins {
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(26))
    }
}

dependencies {
    implementation(project(":shared"))
}

javafx {
    version = "26.0.2"
    modules("javafx.controls", "javafx.fxml")
}

application {
    mainClass.set("ArenaTracker")
    applicationDefaultJvmArgs = listOf("--enable-native-access=javafx.graphics")
}

tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
}