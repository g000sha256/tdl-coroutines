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
 * A Telegram gift was put up for sale on the TON blockchain or its price was changed.
 *
 * @property nft The NFT put up for sale; may be null if unknown.
 * @property oldPrice The previous price of the gift, in the smallest units of TON Grams; 0 if the gift wasn't on sale before.
 * @property price The new price of the gift, in the smallest units of TON Grams.
 * @property amount The cost of the action including refunds, in the smallest units of TON Grams; negative for outgoing transactions.
 */
public class TonWalletTransactionTypeTelegramGiftListing public constructor(
    public val nft: TonNft? = null,
    public val oldPrice: Long,
    public val price: Long,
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
        other as TonWalletTransactionTypeTelegramGiftListing
        if (other.nft != nft) {
            return false
        }
        if (other.oldPrice != oldPrice) {
            return false
        }
        if (other.price != price) {
            return false
        }
        return other.amount == amount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + nft.hashCode()
        hashCode = 31 * hashCode + oldPrice.hashCode()
        hashCode = 31 * hashCode + price.hashCode()
        hashCode = 31 * hashCode + amount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletTransactionTypeTelegramGiftListing")
            append("(")
            append("nft=")
            append(nft)
            append(", ")
            append("oldPrice=")
            append(oldPrice)
            append(", ")
            append("price=")
            append(price)
            append(", ")
            append("amount=")
            append(amount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        nft: TonNft? = this.nft,
        oldPrice: Long = this.oldPrice,
        price: Long = this.price,
        amount: Long = this.amount,
    ): TonWalletTransactionTypeTelegramGiftListing {
        return TonWalletTransactionTypeTelegramGiftListing(
            nft = nft,
            oldPrice = oldPrice,
            price = price,
            amount = amount,
        )
    }
}
