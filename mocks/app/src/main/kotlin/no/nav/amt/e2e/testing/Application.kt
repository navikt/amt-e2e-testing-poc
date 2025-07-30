package no.nav.amt.e2e.testing

import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import no.nav.amt.e2e.testing.config.configureLogging
import no.nav.amt.e2e.testing.config.configureRouting
import no.nav.amt.e2e.testing.config.configureSerialization

fun main() {
    val port = System.getenv("PORT")?.toInt() ?: 8085
    val server = embeddedServer(
        Netty,
        port = port,
        host = "0.0.0.0",
        module = Application::module,
    )
    println("Starting mocks server on port $port")

    server.start(wait = true)
}

fun Application.module() {
    configureLogging()
    configureSerialization()
    configureRouting()
}