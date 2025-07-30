package no.nav.amt.e2e.testing.mock.servers.poao.tilgang

import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.post
import no.nav.amt.e2e.testing.mock.servers.poao.tilgang.response.DecisionType
import no.nav.amt.e2e.testing.mock.servers.poao.tilgang.response.PoaoTilgangResponse

fun Routing.mockPoaoTilgang() {
    val urlBase = "/poao-tilgang"

    post("$urlBase/api/v1/policy/evaluate") {
        call.respond(PoaoTilgangResponse.mock(DecisionType.PERMIT))
    }
}
