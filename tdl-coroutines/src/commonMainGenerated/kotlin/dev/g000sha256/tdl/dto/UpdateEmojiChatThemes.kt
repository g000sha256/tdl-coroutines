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
 * The list of available emoji chat themes has changed.
 *
 * @property chatThemes The new list of emoji chat themes.
 */
public class UpdateEmojiChatThemes public constructor(
    public val chatThemes: Array<EmojiChatTheme> = emptyArray(),
) : Update() {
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
        other as UpdateEmojiChatThemes
        return other.chatThemes.contentDeepEquals(chatThemes)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatThemes.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateEmojiChatThemes")
            append("(")
            append("chatThemes=")
            chatThemes
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(chatThemes: Array<EmojiChatTheme> = this.chatThemes): UpdateEmojiChatThemes {
        return UpdateEmojiChatThemes(
            chatThemes = chatThemes,
        )
    }
}
