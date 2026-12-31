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
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * A Telegram gift was removed from sale on the TON blockchain.
 *
 * @property nft The NFT removed from sale; may be null if unknown.
 * @property amount The cost of the action including refunds, in the smallest units of TON Grams; negative for outgoing transactions.
 */
public class TonWalletTransactionTypeTelegramGiftDelisting public constructor(
    public val nft: TonNft? = null,
    public val amount: Long,
) : TonWalletTransactionType() {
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
        other as TonWalletTransactionTypeTelegramGiftDelisting
        if (other.nft != nft) {
            return false
        }
        return other.amount == amount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + nft.hashCode()
        hashCode = 31 * hashCode + amount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletTransactionTypeTelegramGiftDelisting")
            append("(")
            append("nft=")
            append(nft)
            append(", ")
            append("amount=")
            append(amount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(nft: TonNft? = this.nft, amount: Long = this.amount): TonWalletTransactionTypeTelegramGiftDelisting {
        return TonWalletTransactionTypeTelegramGiftDelisting(
            nft = nft,
            amount = amount,
        )
    }
}
