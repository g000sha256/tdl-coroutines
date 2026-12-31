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
 * Describes an animated or custom representation of an emoji.
 *
 * @property sticker Sticker for the emoji; may be null if yet unknown for a custom emoji. If the sticker is a custom emoji, then it can have an arbitrary format.
 * @property stickerWidth Expected width of the sticker, which can be used if the sticker is null.
 * @property stickerHeight Expected height of the sticker, which can be used if the sticker is null.
 * @property fitzpatrickType Emoji modifier Fitzpatrick type; 0-6; 0 if none.
 * @property sound File containing the sound to be played when the sticker is clicked; may be null. The sound is encoded with the Opus codec and stored inside an OGG container.
 * @property isRegularEmoji True, if the emoji is a regular emoji.
 */
public class AnimatedEmoji public constructor(
    public val sticker: Sticker? = null,
    public val stickerWidth: Int,
    public val stickerHeight: Int,
    public val fitzpatrickType: Int,
    public val sound: File? = null,
    public val isRegularEmoji: Boolean,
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
        other as AnimatedEmoji
        if (other.sticker != sticker) {
            return false
        }
        if (other.stickerWidth != stickerWidth) {
            return false
        }
        if (other.stickerHeight != stickerHeight) {
            return false
        }
        if (other.fitzpatrickType != fitzpatrickType) {
            return false
        }
        if (other.sound != sound) {
            return false
        }
        return other.isRegularEmoji == isRegularEmoji
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + sticker.hashCode()
        hashCode = 31 * hashCode + stickerWidth.hashCode()
        hashCode = 31 * hashCode + stickerHeight.hashCode()
        hashCode = 31 * hashCode + fitzpatrickType.hashCode()
        hashCode = 31 * hashCode + sound.hashCode()
        hashCode = 31 * hashCode + isRegularEmoji.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("AnimatedEmoji")
            append("(")
            append("sticker=")
            append(sticker)
            append(", ")
            append("stickerWidth=")
            append(stickerWidth)
            append(", ")
            append("stickerHeight=")
            append(stickerHeight)
            append(", ")
            append("fitzpatrickType=")
            append(fitzpatrickType)
            append(", ")
            append("sound=")
            append(sound)
            append(", ")
            append("isRegularEmoji=")
            append(isRegularEmoji)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        sticker: Sticker? = this.sticker,
        stickerWidth: Int = this.stickerWidth,
        stickerHeight: Int = this.stickerHeight,
        fitzpatrickType: Int = this.fitzpatrickType,
        sound: File? = this.sound,
        isRegularEmoji: Boolean = this.isRegularEmoji,
    ): AnimatedEmoji {
        return AnimatedEmoji(
            sticker = sticker,
            stickerWidth = stickerWidth,
            stickerHeight = stickerHeight,
            fitzpatrickType = fitzpatrickType,
            sound = sound,
            isRegularEmoji = isRegularEmoji,
        )
    }
}
