package no.nav.amt.e2e.testing.mock.servers.poao.tilgang.response

import java.util.UUID

data class PoaoTilgangResponse(
    val results: List<PolicyEvaluationResultDto>,
) {
    companion object {
        fun mock(decision: DecisionType = DecisionType.PERMIT) = PoaoTilgangResponse(
            listOf(
                PolicyEvaluationResultDto(
                    requestId = UUID.randomUUID(),
                    decision = DecisionDto(
                        type = decision,
                        message = null,
                        reason = null,
                    ),
                ),
            ),
        )
    }
}

data class PolicyEvaluationResultDto(
    val requestId: UUID,
    val decision: DecisionDto,
)

data class DecisionDto(
    val type: DecisionType,
    val message: String?,
    val reason: String?,
)

enum class DecisionType {
    PERMIT,
    DENY,
}
