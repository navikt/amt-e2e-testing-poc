package no.nav.amt.e2e.testing.config

object Environment {
    val deltakerlisteTopic = getEnvVar("DELTAKERLISTE_TOPIC")
    val tiltakstypeTopic = getEnvVar("TILTAKSTYPE_TOPIC")
}

private fun getEnvVar(varName: String) = System.getenv(varName)
    ?: System.getProperty(varName)
    ?: error("Environment variable $varName is not set")
