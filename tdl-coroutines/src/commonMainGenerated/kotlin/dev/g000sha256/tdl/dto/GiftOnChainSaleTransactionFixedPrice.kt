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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * The transaction for a gift sold on-chain using a fixed-price sale contract. All messages must be signed and sent in one transfer in the specified order. Use sendTonWalletTransaction with regularTransactionData and gaslessTransactionData created from messages and gaslessMessages respectively to send the transaction.
 *
 * @property saleAddress Address of the sale smart contract on the TON blockchain.
 * @property messages The messages that must be sent for a regular transfer.
 * @property gaslessMessages The messages that must be sent for a gasless transfer instead of messages; empty if gasless transfer isn't available.
 */
public class GiftOnChainSaleTransactionFixedPrice public constructor(
    public val saleAddress: String,
    public val messages: Array<TonWalletMessage> = emptyArray(),
    public val gaslessMessages: Array<TonWalletMessage> = emptyArray(),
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
        other as GiftOnChainSaleTransactionFixedPrice
        if (other.saleAddress != saleAddress) {
            return false
        }
        val messagesEquals = other.messages.contentDeepEquals(messages)
        if (!messagesEquals) {
            return false
        }
        return other.gaslessMessages.contentDeepEquals(gaslessMessages)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + saleAddress.hashCode()
        hashCode = 31 * hashCode + messages.contentDeepHashCode()
        hashCode = 31 * hashCode + gaslessMessages.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftOnChainSaleTransactionFixedPrice")
            append("(")
            append("saleAddress=")
            append(saleAddress)
            append(", ")
            append("messages=")
            messages
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("gaslessMessages=")
            gaslessMessages
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        saleAddress: String = this.saleAddress,
        messages: Array<TonWalletMessage> = this.messages,
        gaslessMessages: Array<TonWalletMessage> = this.gaslessMessages,
    ): GiftOnChainSaleTransactionFixedPrice {
        return GiftOnChainSaleTransactionFixedPrice(
            saleAddress = saleAddress,
            messages = messages,
            gaslessMessages = gaslessMessages,
        )
    }
}
