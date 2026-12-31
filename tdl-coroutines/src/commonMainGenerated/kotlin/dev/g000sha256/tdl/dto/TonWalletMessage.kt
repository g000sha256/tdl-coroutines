/*
 * Copyright 2026 Georgii Ippolitov (g000sha256)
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

package dev.g000sha256.tdl.dto

import kotlin.Any
import kotlin.Boolean
import kotlin.ByteArray
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * Describes an internal message that must be sent from the TON wallet of the current user. The message must be signed and sent without any changes.
 *
 * @property destinationAddress Address on the TON blockchain to which the message must be sent.
 * @property gramAmount The amount that must be attached to the message, in the smallest units of TON Grams; already includes all the required amounts.
 * @property sendMode Send mode of the message.
 * @property body Body of the message.
 * @property initialState Initial state of the smart contract that must be deployed with the message; may be null if none.
 */
public class TonWalletMessage public constructor(
    public val destinationAddress: String,
    public val gramAmount: Long,
    public val sendMode: Int,
    public val body: ByteArray = byteArrayOf(),
    public val initialState: TonSmartContractInitialState? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (other === this) {
            return true
        }
        if (other == null) {
            return false
        }
        if (other::class != this::class) {
            return false
        }
        other as TonWalletMessage
        if (other.destinationAddress != destinationAddress) {
            return false
        }
        if (other.gramAmount != gramAmount) {
            return false
        }
        if (other.sendMode != sendMode) {
            return false
        }
        val bodyEquals = other.body.contentEquals(body)
        if (!bodyEquals) {
            return false
        }
        return other.initialState == initialState
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + destinationAddress.hashCode()
        hashCode = 31 * hashCode + gramAmount.hashCode()
        hashCode = 31 * hashCode + sendMode.hashCode()
        hashCode = 31 * hashCode + body.contentHashCode()
        hashCode = 31 * hashCode + initialState.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletMessage")
            append("(")
            append("destinationAddress=")
            append(destinationAddress)
            append(", ")
            append("gramAmount=")
            append(gramAmount)
            append(", ")
            append("sendMode=")
            append(sendMode)
            append(", ")
            append("body=")
            body
                .contentToString()
                .also { append(it) }
            append(", ")
            append("initialState=")
            append(initialState)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        destinationAddress: String = this.destinationAddress,
        gramAmount: Long = this.gramAmount,
        sendMode: Int = this.sendMode,
        body: ByteArray = this.body,
        initialState: TonSmartContractInitialState? = this.initialState,
    ): TonWalletMessage {
        return TonWalletMessage(
            destinationAddress = destinationAddress,
            gramAmount = gramAmount,
            sendMode = sendMode,
            body = body,
            initialState = initialState,
        )
    }
}
