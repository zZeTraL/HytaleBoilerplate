plugins {
    id("java")
    id("com.gradleup.shadow") version "9.3.1"
}

group = "com.zzetral.hytaleboilerplate"
version = "1.0.0"

repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    // Hytale Server API (provided by server at runtime)
    compileOnly(files("libs/HytaleServer.jar"))

    // Dependencies to be included in the final JAR
    //implementation("com.google.code.gson:gson:2.13.2")
    //implementation("org.projectlombok:lombok:1.18.42")

    // Test dependencies
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks {
    compileJava {
        options.encoding = "UTF-8"
        options.release = 25
    }

    shadowJar {
        archiveBaseName.set(rootProject.name)
        archiveClassifier.set("")
        //relocate("com.google.gson", "com.zzetral.hytaleboilerplate.libs.gson")
        //relocate("lombok", "com.zzetral.hytaleboilerplate.libs.lombok")
        minimize()
    }

    // Correction ici : on utilise le Provider (sans .get())
    val moveJarToServerModsFolder by registering(Copy::class) {
        group = "hytale"
        // Use named("jar") to correctly reference the built-in jar task
        dependsOn(shadowJar, named("jar"))

        from(shadowJar.flatMap { it.archiveFile })
        into("C:/Users/XXX")

        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }

    val runServer by registering(JavaExec::class) {
        group = "hytale"
        description = "Starts the Hytale server with assets."

        dependsOn(moveJarToServerModsFolder)

        // Set the folder where HytaleServer.jar and Assets.zip are located
        workingDir = file("C:/Users/XXX")

        // In Kotlin DSL, use mainClass.set for the command and add the rest to args
        mainClass.set("-jar")

        // The first argument must be the JAR name, followed by your Hytale flags
        args("HytaleServer.jar", "--assets", "Assets.zip")

        // JVM Arguments
        jvmArgs("-Xms3G", "-Xmx6G", "-Dfile.encoding=UTF-8")

        // Connects your terminal to the server console for input
        standardInput = System.`in`
    }

    build {
        // finalizedBy lancera le serveur APRES un build réussi
        finalizedBy(runServer)
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}