plugins {
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

dependencies {
    implementation(project(":shared"))
}

javafx {
    version = "21.0.11"
    modules("javafx.controls", "javafx.fxml")
}

application {
    mainClass.set("ArenaTracker")
    applicationDefaultJvmArgs = listOf("--enable-native-access=javafx.graphics")
}

tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
}