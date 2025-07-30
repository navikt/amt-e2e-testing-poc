package no.nav.amt.e2e.testing.config

import io.ktor.server.application.Application
import io.ktor.server.routing.routing
import no.nav.amt.e2e.testing.mock.servers.amt.arrangor.mockAmtArrangor
import no.nav.amt.e2e.testing.mock.servers.amt.person.mockAmtPersonService
import no.nav.amt.e2e.testing.mock.servers.isoppfolgingtilfelle.mockIsOppfolgingTilfelle
import no.nav.amt.e2e.testing.mock.servers.poao.tilgang.mockPoaoTilgang

fun Application.configureRouting() {
    routing {
        mockAmtPersonService()
        mockAmtArrangor()
        mockPoaoTilgang()
        mockIsOppfolgingTilfelle()
    }
}
