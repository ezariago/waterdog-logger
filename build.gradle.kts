plugins {
    kotlin("jvm") version "2.3.20"
    id("com.gradleup.shadow") version "9.4.1"
}

group = "me.apip"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://repo.waterdog.dev/main")
    maven("https://repo.opencollab.dev/maven-snapshots/")
    maven("https://repo.minebench.de/")
}

dependencies {
    testImplementation(kotlin("test"))
    compileOnly("dev.waterdog.waterdogpe:waterdog:2.0.4-SNAPSHOT")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

kotlin {
    jvmToolchain(22)
}

tasks.test {
    useJUnitPlatform()
}