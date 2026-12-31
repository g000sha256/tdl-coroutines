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
 * Describes a staking transaction that must be sent from the TON wallet of the current user. The transaction must be signed with the default send mode for regular transfers and sent using sendTonWalletTransaction.
 *
 * @property destinationAddress Address on the TON blockchain to which the message must be sent.
 * @property gramAmount The amount that must be attached to the message, in the smallest units of TON Grams; must be used without any changes.
 * @property body Body of the message.
 */
public class TonWalletStakingTransaction public constructor(
    public val destinationAddress: String,
    public val gramAmount: Long,
    public val body: ByteArray = byteArrayOf(),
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
        other as TonWalletStakingTransaction
        if (other.destinationAddress != destinationAddress) {
            return false
        }
        if (other.gramAmount != gramAmount) {
            return false
        }
        return other.body.contentEquals(body)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + destinationAddress.hashCode()
        hashCode = 31 * hashCode + gramAmount.hashCode()
        hashCode = 31 * hashCode + body.contentHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletStakingTransaction")
            append("(")
            append("destinationAddress=")
            append(destinationAddress)
            append(", ")
            append("gramAmount=")
            append(gramAmount)
            append(", ")
            append("body=")
            body
                .contentToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        destinationAddress: String = this.destinationAddress,
        gramAmount: Long = this.gramAmount,
        body: ByteArray = this.body,
    ): TonWalletStakingTransaction {
        return TonWalletStakingTransaction(
            destinationAddress = destinationAddress,
            gramAmount = gramAmount,
            body = body,
        )
    }
}
