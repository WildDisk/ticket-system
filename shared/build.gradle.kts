plugins {
    kotlin("jvm")
}

group = "ru.wilddisk.ticketsystem"
version = "0.0.1"

repositories {
    mavenCentral()
}

dependencies {
    api(libs.ktor.server.core)
    api(libs.ktor.server.swagger)
    api(libs.ktor.serialization.kotlinx.json)
    api(libs.ktor.server.content.negotiation)
    api(libs.ktor.server.sessions)
    api(libs.exposed.core)
    api(libs.exposed.jdbc)
    api(libs.h2)
    api(libs.postgresql)
    api(libs.ktor.client.kafka)
    api(libs.ktor.client.core)
    api(libs.ktor.server.netty)
    api(libs.logback.classic)
    api(libs.ktor.server.config.yaml)
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(23)
}