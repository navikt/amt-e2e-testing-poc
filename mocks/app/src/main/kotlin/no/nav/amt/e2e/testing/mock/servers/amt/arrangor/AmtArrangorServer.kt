package no.nav.amt.e2e.testing.mock.servers.amt.arrangor

import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import no.nav.amt.e2e.testing.mock.MockDataStore
import java.util.UUID

fun Routing.mockAmtArrangor() {
    val urlBase: String = "/amt-arrangor"

    get("$urlBase/api/service/arrangor/organisasjonsnummer/{orgnummer}") {
        val orgnummer = call.parameters["orgnummer"] ?: error("Mangler orgnummer i path")
        call.respond(MockDataStore.getOrCreateArrangor(orgnummer))
    }

    get("$urlBase/api/service/arrangor/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(MockDataStore.getOrCreateArrangor(id))
    }
}
