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
 * The transaction for a gift sold on-chain on Fragment. The transaction consists of one message, which must be sent to nftAddress with gramAmount attached and with payload as the message body. Use sendTonWalletTransaction to send the transaction.
 *
 * @property nftAddress Address on the TON blockchain to which the transaction must be sent.
 * @property payload Body of the transaction message; may be empty.
 * @property gramAmount The amount that must be sent with the transaction, in the smallest units of TON Grams.
 * @property isGaslessTransferAvailable True, if the transaction can be sent as a gasless transfer.
 */
public class GiftOnChainSaleTransactionFragment public constructor(
    public val nftAddress: String,
    public val payload: ByteArray = byteArrayOf(),
    public val gramAmount: Long,
    public val isGaslessTransferAvailable: Boolean,
) : GiftOnChainSaleTransaction() {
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
        other as GiftOnChainSaleTransactionFragment
        if (other.nftAddress != nftAddress) {
            return false
        }
        val payloadEquals = other.payload.contentEquals(payload)
        if (!payloadEquals) {
            return false
        }
        if (other.gramAmount != gramAmount) {
            return false
        }
        return other.isGaslessTransferAvailable == isGaslessTransferAvailable
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + nftAddress.hashCode()
        hashCode = 31 * hashCode + payload.contentHashCode()
        hashCode = 31 * hashCode + gramAmount.hashCode()
        hashCode = 31 * hashCode + isGaslessTransferAvailable.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftOnChainSaleTransactionFragment")
            append("(")
            append("nftAddress=")
            append(nftAddress)
            append(", ")
            append("payload=")
            payload
                .contentToString()
                .also { append(it) }
            append(", ")
            append("gramAmount=")
            append(gramAmount)
            append(", ")
            append("isGaslessTransferAvailable=")
            append(isGaslessTransferAvailable)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        nftAddress: String = this.nftAddress,
        payload: ByteArray = this.payload,
        gramAmount: Long = this.gramAmount,
        isGaslessTransferAvailable: Boolean = this.isGaslessTransferAvailable,
    ): GiftOnChainSaleTransactionFragment {
        return GiftOnChainSaleTransactionFragment(
            nftAddress = nftAddress,
            payload = payload,
            gramAmount = gramAmount,
            isGaslessTransferAvailable = isGaslessTransferAvailable,
        )
    }
}
