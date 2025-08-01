package no.nav.amt.e2e.testing.mock.servers.amt.person.response

import no.nav.amt.e2e.testing.mock.MockDataStore
import no.nav.amt.lib.models.deltaker.Innsatsgruppe
import java.time.LocalDateTime
import java.util.UUID

fun randomIdent() = (10_00_00_00_000..31_12_00_99_999).random().toString()

data class NavBrukerResponse(
    val personId: UUID,
    val personident: String,
    val fornavn: String,
    val mellomnavn: String?,
    val etternavn: String,
    val navVeilederId: UUID?,
    val navEnhetId: UUID?,
    val telefon: String?,
    val epost: String?,
    val erSkjermet: Boolean,
    val adresse: Adresse?,
    val adressebeskyttelse: Adressebeskyttelse?,
    val oppfolgingsperioder: List<Oppfolgingsperiode>,
    val innsatsgruppe: Innsatsgruppe?,
) {
    companion object {
        fun mock(
            personId: UUID = UUID.randomUUID(),
            personident: String = randomIdent(),
            fornavn: String = "Fornavn",
            mellomnavn: String? = "Mellomnavn",
            etternavn: String = "Etternavn",
            navVeilederId: UUID? = UUID.randomUUID(),
            navEnhetId: UUID? = UUID.randomUUID(),
            telefon: String? = "77788999",
            epost: String? = "nav_bruker@gmail.com",
            erSkjermet: Boolean = false,
            adresse: Adresse? = lagAdresse(),
            adressebeskyttelse: Adressebeskyttelse? = null,
            oppfolgingsperioder: List<Oppfolgingsperiode> = listOf(lagOppfolgingsperiode()),
            innsatsgruppe: Innsatsgruppe = Innsatsgruppe.VARIG_TILPASSET_INNSATS,
        ) = NavBrukerResponse(
            personId,
            personident,
            fornavn,
            mellomnavn,
            etternavn,
            navVeilederId?.let { MockDataStore.getOrCreateNavAnsatt(it).id },
            navEnhetId?.let { MockDataStore.getOrCreateNavEnhet(it).id },
            telefon,
            epost,
            erSkjermet,
            adresse,
            adressebeskyttelse,
            oppfolgingsperioder,
            innsatsgruppe,
        )
    }
}

data class Oppfolgingsperiode(
    val id: UUID,
    val startdato: LocalDateTime,
    val sluttdato: LocalDateTime?,
)

enum class Adressebeskyttelse {
    STRENGT_FORTROLIG,
    FORTROLIG,
    STRENGT_FORTROLIG_UTLAND,
}

data class Adresse(
    val bostedsadresse: Bostedsadresse?,
    val oppholdsadresse: Oppholdsadresse?,
    val kontaktadresse: Kontaktadresse?,
)

data class Bostedsadresse(
    val coAdressenavn: String?,
    val vegadresse: Vegadresse?,
    val matrikkeladresse: Matrikkeladresse?,
)

data class Oppholdsadresse(
    val coAdressenavn: String?,
    val vegadresse: Vegadresse?,
    val matrikkeladresse: Matrikkeladresse?,
)

data class Kontaktadresse(
    val coAdressenavn: String?,
    val vegadresse: Vegadresse?,
    val postboksadresse: Postboksadresse?,
)

data class Vegadresse(
    val husnummer: String?,
    val husbokstav: String?,
    val adressenavn: String?,
    val tilleggsnavn: String?,
    val postnummer: String,
    val poststed: String,
)

data class Matrikkeladresse(
    val tilleggsnavn: String?,
    val postnummer: String,
    val poststed: String,
)

data class Postboksadresse(
    val postboks: String,
    val postnummer: String,
    val poststed: String,
)

fun lagAdresse(): Adresse = Adresse(
    bostedsadresse = Bostedsadresse(
        coAdressenavn = "C/O Gutterommet",
        vegadresse = null,
        matrikkeladresse = Matrikkeladresse(
            tilleggsnavn = "Gården",
            postnummer = "0484",
            poststed = "OSLO",
        ),
    ),
    oppholdsadresse = null,
    kontaktadresse = Kontaktadresse(
        coAdressenavn = null,
        vegadresse = Vegadresse(
            husnummer = "1",
            husbokstav = null,
            adressenavn = "Gate",
            tilleggsnavn = null,
            postnummer = "1234",
            poststed = "MOSS",
        ),
        postboksadresse = null,
    ),
)

fun lagOppfolgingsperiode(
    id: UUID = UUID.randomUUID(),
    startdato: LocalDateTime = LocalDateTime.now().minusMonths(1),
    sluttdato: LocalDateTime? = null,
) = Oppfolgingsperiode(
    id,
    startdato,
    sluttdato,
)
