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
 * The category contains a list of similar emoji to search for in getStickers and searchStickers for stickers, or getInlineQueryResults with the bot getOption(&quot;animation&#95;search&#95;bot&#95;username&quot;) for animations.
 *
 * @property emojis List of emojis to search for.
 */
public class EmojiCategorySourceSearch public constructor(
    public val emojis: Array<String> = emptyArray(),
) : EmojiCategorySource() {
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
        other as EmojiCategorySourceSearch
        return other.emojis.contentDeepEquals(emojis)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + emojis.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("EmojiCategorySourceSearch")
            append("(")
            append("emojis=")
            emojis
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(emojis: Array<String> = this.emojis): EmojiCategorySourceSearch {
        return EmojiCategorySourceSearch(
            emojis = emojis,
        )
    }
}
