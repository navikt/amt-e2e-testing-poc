package no.nav.amt.e2e.testing.response.amt.person

import java.util.UUID

data class NavEnhet(
    val id: UUID,
    val enhetId: String,
    val navn: String,
) {
    companion object {
        fun mock(
            id: UUID = UUID.randomUUID(),
            enhetId: String = (100000..999999).random().toString(),
            navn: String = "Nav Enhet Navn",
        ) = NavEnhet(
            id = id,
            enhetId = enhetId,
            navn = navn,
        )
    }
}
