package no.nav.amt.e2e.testing

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import io.ktor.serialization.jackson.jackson
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.request.httpMethod
import io.ktor.server.request.path
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import no.nav.amt.e2e.testing.request.amt.person.NavAnsattRequest
import no.nav.amt.e2e.testing.request.amt.person.NavEnhetRequest
import no.nav.amt.e2e.testing.response.amt.arrangor.ArrangorResponse
import no.nav.amt.e2e.testing.response.amt.person.NavAnsatt
import no.nav.amt.e2e.testing.response.amt.person.NavEnhet
import no.nav.amt.e2e.testing.response.isoppfolgingtilfelle.OppfolgingstilfelleListResponse
import no.nav.amt.e2e.testing.response.isoppfolgingtilfelle.OppfolgingstilfelleResponse
import no.nav.amt.e2e.testing.response.poaotilgang.DecisionType
import no.nav.amt.e2e.testing.response.poaotilgang.PoaoTilgangResponse
import org.slf4j.event.Level
import java.time.LocalDate
import java.util.UUID

fun main() {
    val port = System.getenv("PORT")?.toInt() ?: 8085
    val server = embeddedServer(
        Netty,
        port = port,
        host = "0.0.0.0",
        module = Application::module,
    )
    println("Starting mocks server on port $port")
    server.start(
        wait = true,
    )
}

fun Application.module() {
    configureLogging()
    configureSerialization()
    configureRouting()
}

fun Application.configureRouting() {
    routing {
        mockAmtPersonService()
        mockAmtArrangor()
        mockPoaoTilgang()
        mockIsOppfolgingTilfelle()
    }
}

private fun Routing.mockAmtPersonService() {
    val urlBase: String = "/amt-person-service"

    get("$urlBase/api/nav-ansatt/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(NavAnsatt.mock(id))
    }

    post("$urlBase/api/nav-ansatt") {
        val req = call.receive<NavAnsattRequest>()
        call.respond(NavAnsatt.mock(navIdent = req.navIdent))
    }

    get("$urlBase/api/nav-enhet/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(NavEnhet.mock(id))
    }

    post("$urlBase/api/nav-enhet") {
        val req = call.receive<NavEnhetRequest>()
        call.respond(NavEnhet.mock(enhetId = req.enhetId))
    }
}

private fun Routing.mockIsOppfolgingTilfelle() {
    val urlBase: String = "/is-oppfolging-tilfelle"
    get("$urlBase/api/v1/oppfolgingstilfelle/personident") {
        call.respond(
            OppfolgingstilfelleListResponse(
                listOf(
                    OppfolgingstilfelleResponse(
                        arbeidstakerAtTilfelleEnd = true,
                        start = LocalDate.now().minusMonths(6),
                        end = LocalDate.now().plusMonths(18),
                    ),
                ),
            ),
        )
    }
}

private fun Routing.mockAmtArrangor() {
    val urlBase: String = "/amt-arrangor"
    get("$urlBase/api/service/arrangor/organisasjonsnummer/{orgnummer}") {
        val orgnummer = call.parameters["orgnummer"] ?: error("Mangler orgnummer i path")
        call.respond(ArrangorResponse.mock(organisasjonsnummer = orgnummer))
    }

    get("$urlBase/api/service/arrangor/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(ArrangorResponse.mock(id))
    }
}

private fun Routing.mockPoaoTilgang() {
    val urlBase: String = "/poao-tilgang"

    post("$urlBase/api/v1/policy/evaluate") {
        call.respond(PoaoTilgangResponse.mock(DecisionType.PERMIT))
    }
}

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        jackson { applicationConfig() }
    }
}

fun ObjectMapper.applicationConfig() {
    registerModule(JavaTimeModule())
    registerKotlinModule()
    enable(SerializationFeature.INDENT_OUTPUT)
    disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
    disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
}

val objectMapper = jacksonObjectMapper().apply { applicationConfig() }

fun Application.configureLogging() {
    install(CallLogging) {
        level = Level.INFO
        format { call ->
            val status = call.response.status()
            val httpMethod = call.request.httpMethod.value
            val path = call.request.path()
            "$status: $httpMethod $path"
        }
    }
}
