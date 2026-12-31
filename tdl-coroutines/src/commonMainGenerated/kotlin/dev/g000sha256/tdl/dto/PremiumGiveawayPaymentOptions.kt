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
 * Contains a list of options for creating a Telegram Premium giveaway or manual distribution of Telegram Premium among chat members.
 *
 * @property options The list of options.
 */
public class PremiumGiveawayPaymentOptions public constructor(
    public val options: Array<PremiumGiveawayPaymentOption> = emptyArray(),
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
        other as PremiumGiveawayPaymentOptions
        return other.options.contentDeepEquals(options)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + options.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PremiumGiveawayPaymentOptions")
            append("(")
            append("options=")
            options
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(options: Array<PremiumGiveawayPaymentOption> = this.options): PremiumGiveawayPaymentOptions {
        return PremiumGiveawayPaymentOptions(
            options = options,
        )
    }
}
