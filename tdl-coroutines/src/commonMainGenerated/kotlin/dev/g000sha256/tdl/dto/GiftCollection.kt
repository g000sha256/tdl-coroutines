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
 * Describes collection of gifts.
 *
 * @property id Unique identifier of the collection.
 * @property name Name of the collection.
 * @property icon Icon of the collection; may be null if none.
 * @property giftCount Total number of gifts in the collection.
 */
public class GiftCollection public constructor(
    public val id: Int,
    public val name: String,
    public val icon: Sticker? = null,
    public val giftCount: Int,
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
        other as GiftCollection
        if (other.id != id) {
            return false
        }
        if (other.name != name) {
            return false
        }
        if (other.icon != icon) {
            return false
        }
        return other.giftCount == giftCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + icon.hashCode()
        hashCode = 31 * hashCode + giftCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftCollection")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("name=")
            append(name)
            append(", ")
            append("icon=")
            append(icon)
            append(", ")
            append("giftCount=")
            append(giftCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Int = this.id,
        name: String = this.name,
        icon: Sticker? = this.icon,
        giftCount: Int = this.giftCount,
    ): GiftCollection {
        return GiftCollection(
            id = id,
            name = name,
            icon = icon,
            giftCount = giftCount,
        )
    }
}
