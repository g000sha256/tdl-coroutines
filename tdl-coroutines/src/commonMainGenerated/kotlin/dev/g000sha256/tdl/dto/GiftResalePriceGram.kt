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
 * Describes price of a resold gift in TON Grams.
 *
 * @property gramCentCount The amount of 1/100 of a Gram expected to be paid for the gift. Must be in the range getOption(&quot;gift&#95;resale&#95;gram&#95;cent&#95;count&#95;min&quot;)-getOption(&quot;gift&#95;resale&#95;gram&#95;cent&#95;count&#95;max&quot;).
 */
public class GiftResalePriceGram public constructor(
    public val gramCentCount: Long,
) : GiftResalePrice() {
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
        other as GiftResalePriceGram
        return other.gramCentCount == gramCentCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + gramCentCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftResalePriceGram")
            append("(")
            append("gramCentCount=")
            append(gramCentCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(gramCentCount: Long = this.gramCentCount): GiftResalePriceGram {
        return GiftResalePriceGram(
            gramCentCount = gramCentCount,
        )
    }
}
