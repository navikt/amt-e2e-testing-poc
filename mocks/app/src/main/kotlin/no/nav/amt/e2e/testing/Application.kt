package no.nav.amt.e2e.testing

import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import no.nav.amt.e2e.testing.config.configureLogging
import no.nav.amt.e2e.testing.config.configureRouting
import no.nav.amt.e2e.testing.config.configureSerialization
import no.nav.amt.e2e.testing.mock.MockDataStore
import no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.DeltakerlisteProducer
import no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.TiltakstypeProducer
import no.nav.amt.lib.kafka.Producer
import no.nav.amt.lib.kafka.config.LocalKafkaConfig
import no.nav.amt.lib.models.deltakerliste.tiltakstype.Tiltakstype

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

    val kafkaProducer = Producer<String, String>(LocalKafkaConfig())
    val deltakerlisteProducer = DeltakerlisteProducer(kafkaProducer)
    val tiltakstypeProducer = TiltakstypeProducer(kafkaProducer)

    seedInitialData(tiltakstypeProducer)
    configureRouting(deltakerlisteProducer)
}

private fun seedInitialData(tiltakstypeProducer: TiltakstypeProducer) {
    Tiltakstype.Tiltakskode.entries.forEach {
        tiltakstypeProducer.produce(MockDataStore.getTiltakstype(it))
    }
}
