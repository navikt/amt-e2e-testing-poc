package no.nav.amt.e2e.testing.mock.servers.amt.person

import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import no.nav.amt.e2e.testing.mock.servers.amt.person.request.NavAnsattRequest
import no.nav.amt.e2e.testing.mock.servers.amt.person.request.NavEnhetRequest
import no.nav.amt.e2e.testing.mock.servers.amt.person.response.NavAnsattResponse
import no.nav.amt.e2e.testing.mock.servers.amt.person.response.NavEnhetResponse
import java.util.UUID

fun Routing.mockAmtPersonService() {
    val urlBase: String = "/amt-person-service"

    get("$urlBase/api/nav-ansatt/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(NavAnsattResponse.mock(id))
    }

    post("$urlBase/api/nav-ansatt") {
        val req = call.receive<NavAnsattRequest>()
        call.respond(NavAnsattResponse.mock(navIdent = req.navIdent))
    }

    get("$urlBase/api/nav-enhet/{id}") {
        val id = UUID.fromString(call.parameters["id"])
        call.respond(NavEnhetResponse.mock(id))
    }

    post("$urlBase/api/nav-enhet") {
        val req = call.receive<NavEnhetRequest>()
        call.respond(NavEnhetResponse.mock(enhetId = req.enhetId))
    }
}

