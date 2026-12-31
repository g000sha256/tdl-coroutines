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
 * Describes colors of a backdrop of an upgraded gift.
 *
 * @property centerColor A color in the center of the backdrop in the RGB format.
 * @property edgeColor A color on the edges of the backdrop in the RGB format.
 * @property symbolColor A color to be applied for the symbol in the RGB format.
 * @property textColor A color for the text on the backdrop in the RGB format.
 */
public class UpgradedGiftBackdropColors public constructor(
    public val centerColor: Int,
    public val edgeColor: Int,
    public val symbolColor: Int,
    public val textColor: Int,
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
        other as UpgradedGiftBackdropColors
        if (other.centerColor != centerColor) {
            return false
        }
        if (other.edgeColor != edgeColor) {
            return false
        }
        if (other.symbolColor != symbolColor) {
            return false
        }
        return other.textColor == textColor
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + centerColor.hashCode()
        hashCode = 31 * hashCode + edgeColor.hashCode()
        hashCode = 31 * hashCode + symbolColor.hashCode()
        hashCode = 31 * hashCode + textColor.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpgradedGiftBackdropColors")
            append("(")
            append("centerColor=")
            append(centerColor)
            append(", ")
            append("edgeColor=")
            append(edgeColor)
            append(", ")
            append("symbolColor=")
            append(symbolColor)
            append(", ")
            append("textColor=")
            append(textColor)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        centerColor: Int = this.centerColor,
        edgeColor: Int = this.edgeColor,
        symbolColor: Int = this.symbolColor,
        textColor: Int = this.textColor,
    ): UpgradedGiftBackdropColors {
        return UpgradedGiftBackdropColors(
            centerColor = centerColor,
            edgeColor = edgeColor,
            symbolColor = symbolColor,
            textColor = textColor,
        )
    }
}
