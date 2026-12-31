/*
 * Copyright 2025-2026 Georgii Ippolitov (g000sha256)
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
 * Describes parameters of a unique gift available for resale.
 *
 * @property starCount Resale price of the gift in Telegram Stars.
 * @property gramCentCount Resale price of the gift in 1/100 of a TON Gram.
 * @property gramAmount Exact resale price of the gift, in the smallest units of TON Grams; must be passed to getGiftOnChainPurchaseTransaction if upgradedGift.usesOnChainResale is true.
 * @property gramOnly True, if the gift can be bought only using Grams.
 * @property isFixedOnChain True, if the gift is sold on-chain using a fixed-price sale contract.
 * @property canBeManaged True, if the sale of the gift is managed by the current user. If upgradedGift.usesOnChainResale is true, then the sale can be canceled using getGiftOnChainDelistingTransaction, and the price can be changed using getGiftOnChainListingTransaction if isFixedOnChain is true. Otherwise, the price can be changed and the sale can be canceled using setGiftResalePrice.
 */
public class GiftResaleParameters public constructor(
    public val starCount: Long,
    public val gramCentCount: Long,
    public val gramAmount: Long,
    public val gramOnly: Boolean,
    public val isFixedOnChain: Boolean,
    public val canBeManaged: Boolean,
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
        other as GiftResaleParameters
        if (other.starCount != starCount) {
            return false
        }
        if (other.gramCentCount != gramCentCount) {
            return false
        }
        if (other.gramAmount != gramAmount) {
            return false
        }
        if (other.gramOnly != gramOnly) {
            return false
        }
        if (other.isFixedOnChain != isFixedOnChain) {
            return false
        }
        return other.canBeManaged == canBeManaged
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + starCount.hashCode()
        hashCode = 31 * hashCode + gramCentCount.hashCode()
        hashCode = 31 * hashCode + gramAmount.hashCode()
        hashCode = 31 * hashCode + gramOnly.hashCode()
        hashCode = 31 * hashCode + isFixedOnChain.hashCode()
        hashCode = 31 * hashCode + canBeManaged.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftResaleParameters")
            append("(")
            append("starCount=")
            append(starCount)
            append(", ")
            append("gramCentCount=")
            append(gramCentCount)
            append(", ")
            append("gramAmount=")
            append(gramAmount)
            append(", ")
            append("gramOnly=")
            append(gramOnly)
            append(", ")
            append("isFixedOnChain=")
            append(isFixedOnChain)
            append(", ")
            append("canBeManaged=")
            append(canBeManaged)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        starCount: Long = this.starCount,
        gramCentCount: Long = this.gramCentCount,
        gramAmount: Long = this.gramAmount,
        gramOnly: Boolean = this.gramOnly,
        isFixedOnChain: Boolean = this.isFixedOnChain,
        canBeManaged: Boolean = this.canBeManaged,
    ): GiftResaleParameters {
        return GiftResaleParameters(
            starCount = starCount,
            gramCentCount = gramCentCount,
            gramAmount = gramAmount,
            gramOnly = gramOnly,
            isFixedOnChain = isFixedOnChain,
            canBeManaged = canBeManaged,
        )
    }
}
