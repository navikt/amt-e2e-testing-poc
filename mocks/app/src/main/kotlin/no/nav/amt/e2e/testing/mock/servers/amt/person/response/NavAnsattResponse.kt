package no.nav.amt.e2e.testing.mock.servers.amt.person.response

import java.util.UUID

data class NavAnsattResponse(
    val id: UUID,
    val navIdent: String,
    val navn: String,
    val epost: String?,
    val telefon: String?,
    val navEnhetId: UUID?,
) {
    companion object {
        private fun randomNavIdent() = ('A'..'Z').random().toString() + (100_000..999_999).random().toString()

        fun mock(
            id: UUID = UUID.randomUUID(),
            navIdent: String = randomNavIdent(),
            navn: String = "Veileder Veiledersen",
            telefon: String = "99988777",
            epost: String = "ansatt@nav.no",
            navEnhetId: UUID? = UUID.randomUUID(),
        ) = NavAnsattResponse(id, navIdent, navn, epost, telefon, navEnhetId)
    }
}
