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
 * The link is a link to a text composition style.
 *
 * @property customEmojiId Identifier of the custom emoji corresponding to the style; 0 if none.
 */
public class LinkPreviewTypeTextCompositionStyle public constructor(
    public val customEmojiId: Long,
) : LinkPreviewType() {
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
        other as LinkPreviewTypeTextCompositionStyle
        return other.customEmojiId == customEmojiId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + customEmojiId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("LinkPreviewTypeTextCompositionStyle")
            append("(")
            append("customEmojiId=")
            append(customEmojiId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(customEmojiId: Long = this.customEmojiId): LinkPreviewTypeTextCompositionStyle {
        return LinkPreviewTypeTextCompositionStyle(
            customEmojiId = customEmojiId,
        )
    }
}
