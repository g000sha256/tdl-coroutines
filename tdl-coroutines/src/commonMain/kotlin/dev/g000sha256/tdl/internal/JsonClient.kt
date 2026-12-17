package dev.g000sha256.tdl.internal

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING", "KotlinNoActualForExpect")
internal expect class JsonClient() {

    fun createClientId(): Int

    fun send(clientId: Int, request: String)

    fun receive(timeoutInSeconds: Double): String?

    fun execute(request: String): String?

}
