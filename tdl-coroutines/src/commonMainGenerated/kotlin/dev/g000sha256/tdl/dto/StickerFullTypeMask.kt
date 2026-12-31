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
 * The sticker is a mask in WEBP format to be placed on photos or videos.
 *
 * @property maskPosition Position where the mask is placed; may be null.
 */
public class StickerFullTypeMask public constructor(
    public val maskPosition: MaskPosition? = null,
) : StickerFullType() {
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
        other as StickerFullTypeMask
        return other.maskPosition == maskPosition
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + maskPosition.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StickerFullTypeMask")
            append("(")
            append("maskPosition=")
            append(maskPosition)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(maskPosition: MaskPosition? = this.maskPosition): StickerFullTypeMask {
        return StickerFullTypeMask(
            maskPosition = maskPosition,
        )
    }
}
