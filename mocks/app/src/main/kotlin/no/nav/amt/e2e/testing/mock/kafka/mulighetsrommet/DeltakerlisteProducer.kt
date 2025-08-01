package no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet

import no.nav.amt.e2e.testing.config.Environment
import no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet.record.DeltakerlisteRecord
import no.nav.amt.lib.kafka.Producer
import no.nav.amt.lib.utils.objectMapper

class DeltakerlisteProducer(
    private val producer: Producer<String, String>,
) {
    fun produce(record: DeltakerlisteRecord) {
        producer.produce(
            topic = Environment.deltakerlisteTopic,
            key = record.id.toString(),
            value = objectMapper.writeValueAsString(record),
        )
    }
}
