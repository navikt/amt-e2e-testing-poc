package no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet

import no.nav.amt.e2e.testing.config.Environment
import no.nav.amt.lib.kafka.Producer
import no.nav.amt.lib.models.deltakerliste.tiltakstype.kafka.TiltakstypeDto
import no.nav.amt.lib.utils.objectMapper

class TiltakstypeProducer(
    private val producer: Producer<String, String>,
) {
    fun produce(tiltakstype: TiltakstypeDto) {
        producer.produce(
            topic = Environment.tiltakstypeTopic,
            key = tiltakstype.id.toString(),
            value = objectMapper.writeValueAsString(tiltakstype),
        )
    }
}
