plugins {
    kotlin("jvm") version "2.2.20"
}

group = "com.grudge"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

val ktor_version: String by project
val logback_version: String by project
val telegram_bot_version: String by project

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.ktor:ktor-client-core:${ktor_version}")
    implementation("io.ktor:ktor-client-cio:${ktor_version}")
    implementation("ch.qos.logback:logback-classic:${logback_version}")
    implementation("com.github.kotlin-telegram-bot:kotlin-telegram-bot:${telegram_bot_version}")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(22)
}