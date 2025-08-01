plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    alias(libs.plugins.kotlin.plugin.serialization)
}

group = "ru.wilddisk.ticketsystem"
version = "0.0.1"

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}
