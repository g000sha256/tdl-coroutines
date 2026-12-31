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
 * Describes settings for a business account start page to set.
 *
 * @property title Title text of the start page; 0-getOption(&quot;business&#95;start&#95;page&#95;title&#95;length&#95;max&quot;) characters.
 * @property message Message text of the start page; 0-getOption(&quot;business&#95;start&#95;page&#95;message&#95;length&#95;max&quot;) characters.
 * @property sticker Greeting sticker of the start page; pass null if none. The sticker must belong to a sticker set and must not be a custom emoji.
 */
public class InputBusinessStartPage public constructor(
    public val title: String,
    public val message: String,
    public val sticker: InputFile? = null,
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
        other as InputBusinessStartPage
        if (other.title != title) {
            return false
        }
        if (other.message != message) {
            return false
        }
        return other.sticker == sticker
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + message.hashCode()
        hashCode = 31 * hashCode + sticker.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputBusinessStartPage")
            append("(")
            append("title=")
            append(title)
            append(", ")
            append("message=")
            append(message)
            append(", ")
            append("sticker=")
            append(sticker)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        title: String = this.title,
        message: String = this.message,
        sticker: InputFile? = this.sticker,
    ): InputBusinessStartPage {
        return InputBusinessStartPage(
            title = title,
            message = message,
            sticker = sticker,
        )
    }
}
