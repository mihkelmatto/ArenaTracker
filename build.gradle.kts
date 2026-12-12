import org.gradle.api.tasks.SourceSetContainer

subprojects {
    plugins.withId("java") {
        extensions.configure<SourceSetContainer> {
            named("main") {
                java.setSrcDirs(listOf("src/java"))
                resources.setSrcDirs(listOf("src/resources"))
            }
        }
    }
}

project(":shared") {
    plugins.withId("java") {
        extensions.configure<SourceSetContainer> {
            named("test") {
                java.setSrcDirs(listOf("test"))
            }
        }
    }
}