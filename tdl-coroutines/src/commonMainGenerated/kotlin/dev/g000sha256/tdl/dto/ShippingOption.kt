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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * One shipping option.
 *
 * @property id Shipping option identifier.
 * @property title Option title.
 * @property priceParts A list of objects used to calculate the total shipping costs.
 */
public class ShippingOption public constructor(
    public val id: String,
    public val title: String,
    public val priceParts: Array<LabeledPricePart> = emptyArray(),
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
        other as ShippingOption
        if (other.id != id) {
            return false
        }
        if (other.title != title) {
            return false
        }
        return other.priceParts.contentDeepEquals(priceParts)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + priceParts.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ShippingOption")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("priceParts=")
            priceParts
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: String = this.id,
        title: String = this.title,
        priceParts: Array<LabeledPricePart> = this.priceParts,
    ): ShippingOption {
        return ShippingOption(
            id = id,
            title = title,
            priceParts = priceParts,
        )
    }
}
