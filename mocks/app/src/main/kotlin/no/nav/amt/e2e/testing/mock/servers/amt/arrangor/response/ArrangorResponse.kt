package no.nav.amt.e2e.testing.mock.servers.amt.arrangor.response

import java.util.UUID

data class ArrangorResponse(
    val id: UUID,
    val navn: String,
    val organisasjonsnummer: String,
    val overordnetArrangor: ArrangorResponse?,
) {
    companion object {
        fun mock(
            id: UUID = UUID.randomUUID(),
            navn: String = "Arrangør Navn",
            organisasjonsnummer: String = (100000000..999999999).random().toString(),
            overordnetArrangor: ArrangorResponse? = null,
        ) = ArrangorResponse(
            id = id,
            navn = navn,
            organisasjonsnummer = organisasjonsnummer,
            overordnetArrangor = overordnetArrangor,
        )
    }
}
