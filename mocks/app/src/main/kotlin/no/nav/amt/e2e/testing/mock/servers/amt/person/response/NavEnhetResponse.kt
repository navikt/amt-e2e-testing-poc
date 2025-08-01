package no.nav.amt.e2e.testing.mock.servers.amt.person.response

import java.util.UUID

data class NavEnhetResponse(
    val id: UUID,
    val enhetId: String,
    val navn: String,
) {
    companion object {
        fun mock(
            id: UUID = UUID.randomUUID(),
            enhetId: String = (100000..999999).random().toString(),
            navn: String = "Nav Enhet Navn",
        ) = NavEnhetResponse(
            id = id,
            enhetId = enhetId,
            navn = navn,
        )
    }
}
