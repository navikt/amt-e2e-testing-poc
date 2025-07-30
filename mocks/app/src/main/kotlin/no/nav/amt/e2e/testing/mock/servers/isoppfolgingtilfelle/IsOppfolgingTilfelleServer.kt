package no.nav.amt.e2e.testing.mock.servers.isoppfolgingtilfelle

import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import no.nav.amt.e2e.testing.mock.servers.isoppfolgingtilfelle.response.OppfolgingstilfelleListResponse
import no.nav.amt.e2e.testing.mock.servers.isoppfolgingtilfelle.response.OppfolgingstilfelleResponse
import java.time.LocalDate

fun Routing.mockIsOppfolgingTilfelle() {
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
