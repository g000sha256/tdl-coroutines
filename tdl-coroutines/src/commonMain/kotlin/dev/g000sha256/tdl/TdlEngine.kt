/*
 * Copyright 2025-2027 Georgii Ippolitov (g000sha256)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.g000sha256.tdl

import dev.g000sha256.tdl.dto.Error
import dev.g000sha256.tdl.dto.Update
import dev.g000sha256.tdl.serialization.serialize
import dev.g000sha256.tdl.util.buildJsonObjectString
import dev.g000sha256.tdl.util.getInt
import dev.g000sha256.tdl.util.getLong
import dev.g000sha256.tdl.util.getString
import dev.g000sha256.tdl.util.parseJsonObject
import dev.g000sha256.tdl.util.put
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.incrementAndFetch
import kotlin.time.Duration.Companion.hours
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.onSubscription
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.putJsonObject

private val MAX_TIMEOUT = 24.hours.inWholeSeconds.toDouble()

internal class TdlEngine(
    private val coroutineDispatcherSender: CoroutineDispatcher,
    private val deserializer: TdlDeserializer,
    private val native: TdlNative,
    coroutineDispatcherReceiver: CoroutineDispatcher,
    coroutineScope: CoroutineScope,
) {

    private val requestIdCounter = AtomicLong(value = 0L)
    private val receiverStarted = CompletableDeferred<Unit>()
    private val job: Job
    private val events = MutableSharedFlow<Triple<Int, Long, Any>>(extraBufferCapacity = Int.MAX_VALUE)

    init {
        native.execute(
            request = buildJsonObjectString {
                put(key = "@type", string = "setLogVerbosityLevel")
                put(key = "new_verbosity_level", int = 0)
            },
        )
        native.execute(
            request = buildJsonObjectString {
                put(key = "@type", string = "setLogStream")
                putJsonObject(key = "log_stream") {
                    put(key = "@type", string = "logStreamEmpty")
                }
            },
        )

        job = coroutineScope.launch(context = coroutineDispatcherReceiver, start = CoroutineStart.LAZY) {
            receiverStarted.complete(value = Unit)

            while (true) {
                native
                    .receive(timeoutInSeconds = MAX_TIMEOUT)
                    .let { json -> json ?: continue }
                    .let { json -> deserialize(json = json) }
                    .also { triple -> events.emit(value = triple) }
            }
        }
    }

    fun createClientId(): Int {
        return native.createClientId()
    }

    fun getUpdates(clientId: Int): Flow<Update> {
        return events.mapNotNull { triple ->
            if (triple.first != clientId) {
                return@mapNotNull null
            }

            if (triple.second > 0L) {
                return@mapNotNull null
            }

            val dto = triple.third
            if (dto !is Update) {
                return@mapNotNull null
            }

            return@mapNotNull dto
        }
    }

    suspend fun <F : Any> send(function: F, clientId: Int): Any {
        return withContext(context = coroutineDispatcherSender) {
            val requestId = requestIdCounter.incrementAndFetch()

            return@withContext events
                .onSubscription {
                    job.start()
                    receiverStarted.await()

                    val json = serialize(function = function, requestId = requestId)
                    native.send(clientId = clientId, request = json)
                }
                .first { triple -> triple.first == clientId && triple.second == requestId }
                .third
        }
    }

    private fun deserialize(json: String): Triple<Int, Long, Any> {
        val jsonObject = parseJsonObject(json = json)

        val clientId = jsonObject.getInt(key = "@client_id")
        require(value = clientId > 0) { "Invalid client ID: $clientId" }

        val requestId = jsonObject.getLong(key = "@extra")
        require(value = requestId >= 0L) { "Invalid request ID: $requestId" }

        val type = jsonObject.getString(key = "@type")
        val isTypeNotBlank = type.isNotBlank()
        require(value = isTypeNotBlank) { "DTO type must not be blank" }

        val dto = try {
            deserializer.deserialize(type = type, jsonObject = jsonObject)
        } catch (exception: Exception) {
            val detail = exception.message ?: exception::class.simpleName ?: "Unknown error"
            Error(code = 0, message = "Failed to deserialize TDLib response: $detail")
        }

        return Triple(first = clientId, second = requestId, third = dto)
    }
}
