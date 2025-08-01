package no.nav.amt.e2e.testing.mock.kafka.mulighetsrommet

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.post
import no.nav.amt.e2e.testing.mock.MockDataStore
import no.nav.amt.lib.models.deltakerliste.tiltakstype.Tiltakstype
import java.util.UUID

fun Routing.mockDeltakerlisteHandler(deltakerlisteProducer: DeltakerlisteProducer) {
    post("kafka/mulighetsrommet/deltakerliste") {
        val req = call.receive<DeltakerlisteRequest>()
        deltakerlisteProducer.produce(MockDataStore.getOrCreateDeltakerliste(req.id, req.tiltakskode))
        call.respond(HttpStatusCode.OK)
    }
}

data class DeltakerlisteRequest(
    val id: UUID,
    val tiltakskode: Tiltakstype.Tiltakskode,
)
