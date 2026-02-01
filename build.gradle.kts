plugins {
    id("application")
}

group = "project"
version = "latest"

java.toolchain.languageVersion = JavaLanguageVersion.of(25)
application.mainClass = "project.Game"

repositories.mavenCentral()

tasks {
    withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.compilerArgs.add("--enable-preview")
    }

    withType<JavaExec> {
        jvmArgs("--enable-preview")
        systemProperties(mapOf("file.encoding" to "UTF-8", "console.encoding" to "UTF-8"))
        standardInput = System.`in`
    }
    jar {
        manifest { attributes["Main-Class"] = "project.Game" }
    }
}