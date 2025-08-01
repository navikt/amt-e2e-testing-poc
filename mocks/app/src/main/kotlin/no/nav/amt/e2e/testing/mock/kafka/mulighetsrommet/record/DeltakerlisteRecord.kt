package no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.record

import no.nav.amt.e2e.testing.mock.MockDataStore
import no.nav.amt.lib.models.deltakerliste.tiltakstype.Tiltakstype
import no.nav.amt.lib.models.deltakerliste.tiltakstype.kafka.TiltakstypeDto
import java.time.LocalDate
import java.util.UUID

data class DeltakerlisteRecord(
    val id: UUID,
    val tiltakstype: TiltakstypeDto,
    val navn: String,
    val startDato: LocalDate,
    val sluttDato: LocalDate? = null,
    val status: Status,
    val virksomhetsnummer: String,
    val oppstart: Oppstartstype,
    val apentForPamelding: Boolean?,
) {
    data class TiltakstypeDto(
        val navn: String,
        val arenaKode: Tiltakstype.ArenaKode,
        val tiltakskode: Tiltakstype.Tiltakskode,
    )

    enum class Oppstartstype {
        LOPENDE,
        FELLES,
    }

    enum class Status {
        GJENNOMFORES,
        AVBRUTT,
        AVLYST,
        AVSLUTTET,
    }

    companion object {
        fun mock(
            id: UUID = UUID.randomUUID(),
            arrangorId: UUID = UUID.randomUUID(),
            tiltakskode: Tiltakstype.Tiltakskode,
            navn: String = "Mock Deltakerliste $tiltakskode",
            status: Status = Status.GJENNOMFORES,
            startDato: LocalDate = LocalDate.now().minusMonths(1),
            sluttDato: LocalDate? = LocalDate.now().plusYears(1),
            oppstart: Oppstartstype = finnOppstartstype(tiltakskode),
            apentForPamelding: Boolean = true,
        ) = DeltakerlisteRecord(
            id = id,
            tiltakstype = MockDataStore.getTiltakstype(tiltakskode).toDeltakerlisteDto(),
            navn = navn,
            startDato = startDato,
            sluttDato = sluttDato,
            status = status,
            virksomhetsnummer = MockDataStore.getOrCreateArrangor(arrangorId).organisasjonsnummer,
            oppstart = oppstart,
            apentForPamelding = apentForPamelding,
        )
    }
}

private fun TiltakstypeDto.toDeltakerlisteDto() = DeltakerlisteRecord.TiltakstypeDto(
    navn = this.navn,
    arenaKode = Tiltakstype.ArenaKode.valueOf(this.arenaKode!!),
    tiltakskode = this.tiltakskode,
)

fun finnOppstartstype(tiltakskode: Tiltakstype.Tiltakskode) = when (tiltakskode) {
    Tiltakstype.Tiltakskode.ARBEIDSFORBEREDENDE_TRENING,
    Tiltakstype.Tiltakskode.ARBEIDSRETTET_REHABILITERING,
    Tiltakstype.Tiltakskode.AVKLARING,
    Tiltakstype.Tiltakskode.DIGITALT_OPPFOLGINGSTILTAK,
    Tiltakstype.Tiltakskode.OPPFOLGING,
    Tiltakstype.Tiltakskode.VARIG_TILRETTELAGT_ARBEID_SKJERMET,
    -> DeltakerlisteRecord.Oppstartstype.LOPENDE
    Tiltakstype.Tiltakskode.GRUPPE_FAG_OG_YRKESOPPLAERING,
    Tiltakstype.Tiltakskode.JOBBKLUBB,
    Tiltakstype.Tiltakskode.GRUPPE_ARBEIDSMARKEDSOPPLAERING,
    -> DeltakerlisteRecord.Oppstartstype.FELLES
}
