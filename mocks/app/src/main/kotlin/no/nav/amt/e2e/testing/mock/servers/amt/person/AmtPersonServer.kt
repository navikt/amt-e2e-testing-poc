package no.nav.amt.e2e.testing.mock.servers.amt.person

import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import no.nav.amt.e2e.testing.mock.MockDataStore
import no.nav.amt.e2e.testing.mock.servers.amt.person.request.NavAnsattRequest
import no.nav.amt.e2e.testing.mock.servers.amt.person.request.NavBrukerRequest
import no.nav.amt.e2e.testing.mock.servers.amt.person.request.NavEnhetRequest
import java.util.UUID

fun Routing.mockAmtPersonService() {
    val urlBase: String = "/amt-person-service"

    get("$urlBase/api/nav-ansatt/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(MockDataStore.getOrCreateNavAnsatt(id))
    }

    post("$urlBase/api/nav-ansatt") {
        val req = call.receive<NavAnsattRequest>()
        call.respond(MockDataStore.getOrCreateNavAnsatt(req.navIdent))
    }

    get("$urlBase/api/nav-enhet/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(MockDataStore.getOrCreateNavEnhet(id))
    }

    post("$urlBase/api/nav-enhet") {
        val req = call.receive<NavEnhetRequest>()
        call.respond(MockDataStore.getOrCreateNavEnhet(req.enhetId))
    }

    post("$urlBase/api/nav-bruker") {
        val req = call.receive<NavBrukerRequest>()
        call.respond(MockDataStore.getOrCreateNavBruker(req.personident))
    }
}
