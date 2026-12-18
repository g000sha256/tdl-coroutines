package dev.g000sha256.tdl.internal

import kotlinx.cinterop.toKString

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
internal actual class JsonClient {

    actual fun createClientId(): Int {
        return td_create_client_id()
    }

    actual fun send(clientId: Int, request: String) {
        td_send(clientId, request)
    }

    actual fun receive(timeoutInSeconds: Double): String? {
        val cPointer = td_receive(timeoutInSeconds)
        return cPointer?.toKString()
    }

    actual fun execute(request: String): String? {
        val cPointer = td_execute(request)
        return cPointer?.toKString()
    }

}
