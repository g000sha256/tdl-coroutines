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
 * The offer was canceled.
 *
 * @property refundAmount The amount returned to the buyer, in the smallest units of TON Grams; -1 if unknown.
 * @property fineAmount The fine for the cancellation of the offer, in the smallest units of TON Grams; -1 if unknown.
 */
public class GiftOnChainPurchaseOfferStateCanceled public constructor(
    public val refundAmount: Long,
    public val fineAmount: Long,
) : GiftOnChainPurchaseOfferState() {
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
        other as GiftOnChainPurchaseOfferStateCanceled
        if (other.refundAmount != refundAmount) {
            return false
        }
        return other.fineAmount == fineAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + refundAmount.hashCode()
        hashCode = 31 * hashCode + fineAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftOnChainPurchaseOfferStateCanceled")
            append("(")
            append("refundAmount=")
            append(refundAmount)
            append(", ")
            append("fineAmount=")
            append(fineAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(refundAmount: Long = this.refundAmount, fineAmount: Long = this.fineAmount): GiftOnChainPurchaseOfferStateCanceled {
        return GiftOnChainPurchaseOfferStateCanceled(
            refundAmount = refundAmount,
            fineAmount = fineAmount,
        )
    }
}
