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
import kotlin.String

/**
 * Describes the maximum number of times that a specific gift can be purchased.
 *
 * @property totalCount The maximum number of times the gift can be purchased.
 * @property remainingCount Number of remaining times the gift can be purchased.
 */
public class GiftPurchaseLimits public constructor(
    public val totalCount: Int,
    public val remainingCount: Int,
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
        other as GiftPurchaseLimits
        if (other.totalCount != totalCount) {
            return false
        }
        return other.remainingCount == remainingCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + totalCount.hashCode()
        hashCode = 31 * hashCode + remainingCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftPurchaseLimits")
            append("(")
            append("totalCount=")
            append(totalCount)
            append(", ")
            append("remainingCount=")
            append(remainingCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(totalCount: Int = this.totalCount, remainingCount: Int = this.remainingCount): GiftPurchaseLimits {
        return GiftPurchaseLimits(
            totalCount = totalCount,
            remainingCount = remainingCount,
        )
    }
}
