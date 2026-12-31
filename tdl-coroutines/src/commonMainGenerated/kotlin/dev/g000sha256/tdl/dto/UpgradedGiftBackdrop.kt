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
 * Describes a backdrop of an upgraded gift.
 *
 * @property id Unique identifier of the backdrop.
 * @property name Name of the backdrop.
 * @property colors Colors of the backdrop.
 * @property rarity The rarity of the backdrop.
 */
public class UpgradedGiftBackdrop public constructor(
    public val id: Int,
    public val name: String,
    public val colors: UpgradedGiftBackdropColors,
    public val rarity: UpgradedGiftAttributeRarity,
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
        other as UpgradedGiftBackdrop
        if (other.id != id) {
            return false
        }
        if (other.name != name) {
            return false
        }
        if (other.colors != colors) {
            return false
        }
        return other.rarity == rarity
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + colors.hashCode()
        hashCode = 31 * hashCode + rarity.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpgradedGiftBackdrop")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("name=")
            append(name)
            append(", ")
            append("colors=")
            append(colors)
            append(", ")
            append("rarity=")
            append(rarity)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Int = this.id,
        name: String = this.name,
        colors: UpgradedGiftBackdropColors = this.colors,
        rarity: UpgradedGiftAttributeRarity = this.rarity,
    ): UpgradedGiftBackdrop {
        return UpgradedGiftBackdrop(
            id = id,
            name = name,
            colors = colors,
            rarity = rarity,
        )
    }
}
