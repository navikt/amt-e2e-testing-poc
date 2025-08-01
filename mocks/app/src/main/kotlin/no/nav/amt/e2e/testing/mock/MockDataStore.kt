package no.nav.amt.e2e.testing.mock

import no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.record.DeltakerlisteRecord
import no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.record.createMockTiltakstyper
import no.nav.amt.e2e.testing.mock.servers.amt.arrangor.response.ArrangorResponse
import no.nav.amt.e2e.testing.mock.servers.amt.person.response.NavAnsattResponse
import no.nav.amt.e2e.testing.mock.servers.amt.person.response.NavBrukerResponse
import no.nav.amt.e2e.testing.mock.servers.amt.person.response.NavEnhetResponse
import no.nav.amt.lib.models.deltakerliste.tiltakstype.Tiltakstype
import no.nav.amt.lib.models.deltakerliste.tiltakstype.kafka.TiltakstypeDto
import java.util.UUID

object MockDataStore {
    private val arrangorer = mutableMapOf<UUID, ArrangorResponse>()
    private val tiltakstyper = createMockTiltakstyper()
    private val deltakerlister = mutableMapOf<UUID, DeltakerlisteRecord>()
    private val navAnsatte = mutableMapOf<UUID, NavAnsattResponse>()
    private val navEnheter = mutableMapOf<UUID, NavEnhetResponse>()
    private val navBrukere = mutableMapOf<UUID, NavBrukerResponse>()

    fun getOrCreateArrangor(arrangorId: UUID): ArrangorResponse = arrangorer.getOrPut(arrangorId) {
        ArrangorResponse.mock(id = arrangorId)
    }

    fun getOrCreateArrangor(orgnr: String): ArrangorResponse = arrangorer.values.find { it.organisasjonsnummer == orgnr }
        ?: ArrangorResponse.mock(organisasjonsnummer = orgnr).also { arrangorer[it.id] = it }

    fun getTiltakstype(tiltakskode: Tiltakstype.Tiltakskode): TiltakstypeDto =
        tiltakstyper[tiltakskode] ?: throw NoSuchElementException("Tiltakstype not found for code: $tiltakskode")

    fun getOrCreateDeltakerliste(id: UUID, tiltakskode: Tiltakstype.Tiltakskode): DeltakerlisteRecord = deltakerlister.getOrPut(id) {
        DeltakerlisteRecord.mock(id, tiltakskode = tiltakskode)
    }

    fun getOrCreateNavAnsatt(navVeilederId: UUID) = navAnsatte.getOrPut(navVeilederId) {
        NavAnsattResponse.mock(id = navVeilederId)
    }

    fun getOrCreateNavEnhet(navEnhetId: UUID) = navEnheter.getOrPut(navEnhetId) {
        NavEnhetResponse.mock(id = navEnhetId)
    }

    fun getOrCreateNavBruker(personId: UUID) = navBrukere.getOrPut(personId) {
        NavBrukerResponse.mock(personId = personId)
    }

    fun getOrCreateNavAnsatt(navident: String) =
        navAnsatte.values.find { it.navIdent == navident } ?: NavAnsattResponse.mock(navIdent = navident).also { navAnsatte[it.id] = it }

    fun getOrCreateNavEnhet(enhetsnummer: String) = navEnheter.values.find { it.enhetId == enhetsnummer }
        ?: NavEnhetResponse.mock(enhetId = enhetsnummer).also { navEnheter[it.id] = it }

    fun getOrCreateNavBruker(personident: String) = navBrukere.values.find { it.personident == personident }
        ?: NavBrukerResponse.mock(personident = personident).also {
            navBrukere[it.personId] = it
        }
}
