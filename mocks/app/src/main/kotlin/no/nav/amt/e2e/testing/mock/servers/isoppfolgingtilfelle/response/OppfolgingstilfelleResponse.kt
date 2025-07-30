package no.nav.amt.e2e.testing.mock.servers.isoppfolgingtilfelle.response

import java.time.LocalDate

data class OppfolgingstilfelleListResponse(
    val oppfolgingstilfelleList: List<OppfolgingstilfelleResponse>,
)

data class OppfolgingstilfelleResponse(
    val arbeidstakerAtTilfelleEnd: Boolean,
    val start: LocalDate,
    val end: LocalDate,
)
