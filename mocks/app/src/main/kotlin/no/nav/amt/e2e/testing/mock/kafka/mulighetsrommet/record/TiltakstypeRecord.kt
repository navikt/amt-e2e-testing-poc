package no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.record

import no.nav.amt.lib.models.deltaker.Innsatsgruppe
import no.nav.amt.lib.models.deltaker.InnsatsgruppeV2
import no.nav.amt.lib.models.deltaker.toV2
import no.nav.amt.lib.models.deltakerliste.tiltakstype.DeltakerRegistreringInnhold
import no.nav.amt.lib.models.deltakerliste.tiltakstype.Innholdselement
import no.nav.amt.lib.models.deltakerliste.tiltakstype.Tiltakstype
import no.nav.amt.lib.models.deltakerliste.tiltakstype.kafka.TiltakstypeDto
import java.util.UUID

private fun mockTiltakstypeDto(
    id: UUID = UUID.randomUUID(),
    navn: String,
    tiltakskode: Tiltakstype.Tiltakskode,
    innsatsgrupper: Set<InnsatsgruppeV2>,
    innhold: DeltakerRegistreringInnhold?,
) = TiltakstypeDto(
    id = id,
    navn = navn,
    arenaKode = tiltakskode.toArenaKode().toString(),
    tiltakskode = tiltakskode,
    innsatsgrupper = innsatsgrupper,
    deltakerRegistreringInnhold = innhold,
)

fun createMockTiltakstyper() = mapOf(
    Tiltakstype.Tiltakskode.JOBBKLUBB to mockTiltakstypeDto(
        navn = "Jobbklubb",
        tiltakskode = Tiltakstype.Tiltakskode.JOBBKLUBB,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.STANDARD_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SITUASJONSBESTEMT_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Du får oppfølging og støtte til jobbsøkingen. På kurset får du karriereveiledning, " +
                "hjelp til å orientere deg på arbeidsmarkedet, skrive CV og jobbsøknad og trene på jobbintervju.",
            innholdselementer = emptyList(),
        ),
    ),
    Tiltakstype.Tiltakskode.GRUPPE_ARBEIDSMARKEDSOPPLAERING to mockTiltakstypeDto(
        navn = "Arbeidsmarkedsopplæring (gruppe)",
        tiltakskode = Tiltakstype.Tiltakskode.GRUPPE_ARBEIDSMARKEDSOPPLAERING,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SITUASJONSBESTEMT_INNSATS.toV2(),
        ),
        innhold = null,
    ),
    Tiltakstype.Tiltakskode.VARIG_TILRETTELAGT_ARBEID_SKJERMET to mockTiltakstypeDto(
        navn = "Varig tilrettelagt arbeid i skjermet virksomhet",
        tiltakskode = Tiltakstype.Tiltakskode.VARIG_TILRETTELAGT_ARBEID_SKJERMET,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Varig tilrettelagt arbeid er et tilbud for deg som får uføretrygd. " +
                "Du jobber i en skjermet bedrift med arbeidsoppgaver som er tilpasset deg.",
            innholdselementer = emptyList(),
        ),
    ),
    Tiltakstype.Tiltakskode.DIGITALT_OPPFOLGINGSTILTAK to mockTiltakstypeDto(
        navn = "Digitalt jobbsøkerkurs",
        tiltakskode = Tiltakstype.Tiltakskode.DIGITALT_OPPFOLGINGSTILTAK,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.STANDARD_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SITUASJONSBESTEMT_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Du får oppfølging og støtte til jobbsøkingen. " +
                "På kurset får du karriereveiledning, hjelp til å orientere deg på arbeidsmarkedet, " +
                "skrive CV og jobbsøknad og trene på jobbintervju.",
            innholdselementer = emptyList(),
        ),
    ),
    Tiltakstype.Tiltakskode.GRUPPE_FAG_OG_YRKESOPPLAERING to mockTiltakstypeDto(
        navn = "Fag- og yrkesopplæring (gruppe)",
        tiltakskode = Tiltakstype.Tiltakskode.GRUPPE_FAG_OG_YRKESOPPLAERING,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SITUASJONSBESTEMT_INNSATS.toV2(),
        ),
        innhold = null,
    ),
    Tiltakstype.Tiltakskode.AVKLARING to mockTiltakstypeDto(
        navn = "Avklaring",
        tiltakskode = Tiltakstype.Tiltakskode.AVKLARING,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SITUASJONSBESTEMT_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Avklaring skal hjelpe deg med å se hva du kan jobbe med. Du har samtaler med en veileder. " +
                "Sammen kartlegger dere hvordan kompetanse, opplevelser fra tidligere arbeidsplass, " +
                "interesser og ferdigheter påvirker muligheten din til å jobbe.",
            innholdselementer = listOf(
                Innholdselement(tekst = "Karriereveiledning", innholdskode = "karriereveiledning"),
                Innholdselement(
                    tekst = "Kartlegge hvordan helsen din påvirker muligheten din til å jobbe",
                    innholdskode = "kartlegge-helse",
                ),
                Innholdselement(tekst = "Kartlegge dine forventninger til å jobbe", innholdskode = "kartlegge-forventninger"),
                Innholdselement(
                    tekst = "Kartlegge hvilken støtte og tilpasning du trenger på arbeidsplassen",
                    innholdskode = "kartlegge-arbeidsplassen",
                ),
                Innholdselement(
                    tekst = "Kartlegge hvilken støtte du trenger for å delta på et arbeidsmarkedstiltak",
                    innholdskode = "kartlegge-delta-tiltak",
                ),
                Innholdselement(
                    tekst = "Kartlegge grunnleggende ferdigheter som språk og hvordan du leser, skriver, regner og bruker datamaskin",
                    innholdskode = "kartlegge-grunnleggende-ferdigheter",
                ),
                Innholdselement(tekst = "Oppfølging på arbeidsplassen", innholdskode = "oppfolging-arbeidsplassen"),
                Innholdselement(tekst = "Arbeidsutprøving", innholdskode = "arbeidsutproving"),
                Innholdselement(tekst = "Arbeidspraksis", innholdskode = "arbeidspraksis"),
                Innholdselement(tekst = "Veiledning til arbeidsgiver", innholdskode = "veiledning-arbeidsgiver"),
            ),
        ),
    ),
    Tiltakstype.Tiltakskode.ARBEIDSFORBEREDENDE_TRENING to mockTiltakstypeDto(
        navn = "Arbeidsforberedende trening",
        tiltakskode = Tiltakstype.Tiltakskode.ARBEIDSFORBEREDENDE_TRENING,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Arbeidsforberedende trening er et tilbud for deg som først ønsker å jobbe i et tilrettelagt arbeidsmiljø. " +
                "Du får veiledning og støtte av en veileder. " +
                "Sammen kartlegger dere hvordan din kompetanse, interesser og ferdigheter påvirker muligheten din til å jobbe.",
            innholdselementer = listOf(
                Innholdselement(tekst = "Arbeidspraksis", innholdskode = "arbeidspraksis"),
                Innholdselement(tekst = "Karriereveiledning", innholdskode = "karriereveiledning"),
                Innholdselement(
                    tekst = "Kartlegge hvordan helsen din påvirker muligheten din til å jobbe",
                    innholdskode = "kartlegge-helse",
                ),
                Innholdselement(
                    tekst = "Kartlegge grunnleggende ferdigheter som språk og hvordan du leser, skriver, regner og bruker datamaskin",
                    innholdskode = "kartlegge-grunnleggende-ferdigheter",
                ),
                Innholdselement(tekst = "Veiledning i sosial mestring", innholdskode = "veiledning-sosialt"),
                Innholdselement(tekst = "Oppfølging på arbeidsplassen", innholdskode = "oppfolging-arbeidsplassen"),
                Innholdselement(
                    tekst = "Hjelp til å tilpasse arbeidsoppgaver og arbeidsplassen",
                    innholdskode = "tilpasse-arbeidsoppgaver",
                ),
            ),
        ),
    ),
    Tiltakstype.Tiltakskode.ARBEIDSRETTET_REHABILITERING to mockTiltakstypeDto(
        navn = "Arbeidsrettet rehabilitering",
        tiltakskode = Tiltakstype.Tiltakskode.ARBEIDSRETTET_REHABILITERING,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Arbeidsrettet rehabilitering fokuserer på din helse og muligheter i arbeidslivet. " +
                "Du får veiledning og støtte av en veileder. Sammen kartlegger dere hvordan din helse, " +
                "kompetanse, interesser og ferdigheter påvirker muligheten din til å jobbe.",
            innholdselementer = listOf(
                Innholdselement(
                    tekst = "Kartlegge hvordan helsen din påvirker muligheten din til å jobbe",
                    innholdskode = "kartlegge-helse",
                ),
                Innholdselement(tekst = "Kartlegge dine forventninger til å jobbe", innholdskode = "kartlegge-forventninger"),
                Innholdselement(
                    tekst = "Kartlegge hvilken støtte og tilpasning du trenger på arbeidsplassen",
                    innholdskode = "kartlegge-arbeidsplassen",
                ),
                Innholdselement(tekst = "Veiledning om livsstil og kosthold", innholdskode = "veiledning-livsstil"),
                Innholdselement(tekst = "Motivasjons- og mestringsaktiviteter", innholdskode = "motivasjon"),
                Innholdselement(tekst = "Veiledning i sosial mestring", innholdskode = "veiledning-sosialt"),
                Innholdselement(tekst = "Individuelt treningsopplegg med veiledning", innholdskode = "veiledning-trening"),
                Innholdselement(tekst = "Oppfølging på arbeidsplassen", innholdskode = "oppfolging-arbeidsplassen"),
                Innholdselement(tekst = "Veiledning til arbeidsgiver", innholdskode = "veiledning-arbeidsgiver"),
                Innholdselement(
                    tekst = "Hjelp til å tilpasse arbeidsoppgaver og arbeidsplassen",
                    innholdskode = "tilpasse-arbeidsoppgaver",
                ),
                Innholdselement(tekst = "Arbeidsutprøving", innholdskode = "arbeidsutproving"),
                Innholdselement(tekst = "Arbeidspraksis", innholdskode = "arbeidspraksis"),
            ),
        ),
    ),
    Tiltakstype.Tiltakskode.OPPFOLGING to mockTiltakstypeDto(
        navn = "Oppfølging",
        tiltakskode = Tiltakstype.Tiltakskode.OPPFOLGING,
        innsatsgrupper = setOf(
            Innsatsgruppe.GRADERT_VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.VARIG_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SPESIELT_TILPASSET_INNSATS.toV2(),
            Innsatsgruppe.SITUASJONSBESTEMT_INNSATS.toV2(),
        ),
        innhold = DeltakerRegistreringInnhold(
            ledetekst = "Du får tett oppfølging og støtte av en veileder for å skaffe eller beholde jobb. " +
                "Sammen ser dere på hvordan din kompetanse, interesser og ferdigheter kan gi deg jobbmuligheter.",
            innholdselementer = listOf(
                Innholdselement(tekst = "Støtte til å søke jobber", innholdskode = "jobbsoking"),
                Innholdselement(tekst = "Arbeidspraksis", innholdskode = "arbeidspraksis"),
                Innholdselement(tekst = "Karriereveiledning", innholdskode = "karriereveiledning"),
                Innholdselement(
                    tekst = "Kartlegge hvordan helsen din påvirker muligheten din til å jobbe",
                    innholdskode = "kartlegge-helse",
                ),
                Innholdselement(tekst = "Kartlegge dine forventninger til å jobbe", innholdskode = "kartlegge-forventninger"),
                Innholdselement(
                    tekst = "Kartlegge hvilken støtte og tilpasning du trenger på arbeidsplassen",
                    innholdskode = "kartlegge-arbeidsplassen",
                ),
                Innholdselement(tekst = "Veiledning i sosial mestring", innholdskode = "veiledning-sosialt"),
                Innholdselement(tekst = "Oppfølging på arbeidsplassen", innholdskode = "oppfolging-arbeidsplassen"),
                Innholdselement(tekst = "Veiledning til arbeidsgiver", innholdskode = "veiledning-arbeidsgiver"),
                Innholdselement(
                    tekst = "Hjelp til å tilpasse arbeidsoppgaver og arbeidsplassen",
                    innholdskode = "tilpasse-arbeidsoppgaver",
                ),
            ),
        ),
    ),
)
