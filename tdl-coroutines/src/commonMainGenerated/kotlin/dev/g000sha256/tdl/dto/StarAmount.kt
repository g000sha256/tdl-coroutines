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
 * Describes a possibly non-integer Telegram Star amount.
 *
 * @property starCount The integer Telegram Star amount rounded to 0.
 * @property nanostarCount The number of 1/1000000000 shares of Telegram Stars; from -999999999 to 999999999.
 */
public class StarAmount public constructor(
    public val starCount: Long,
    public val nanostarCount: Int,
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
        other as StarAmount
        if (other.starCount != starCount) {
            return false
        }
        return other.nanostarCount == nanostarCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + starCount.hashCode()
        hashCode = 31 * hashCode + nanostarCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StarAmount")
            append("(")
            append("starCount=")
            append(starCount)
            append(", ")
            append("nanostarCount=")
            append(nanostarCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(starCount: Long = this.starCount, nanostarCount: Int = this.nanostarCount): StarAmount {
        return StarAmount(
            starCount = starCount,
            nanostarCount = nanostarCount,
        )
    }
}
