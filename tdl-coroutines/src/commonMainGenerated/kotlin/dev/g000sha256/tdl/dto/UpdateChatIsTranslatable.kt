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
 * Translation of chat messages was enabled or disabled.
 *
 * @property chatId Chat identifier.
 * @property isTranslatable New value of isTranslatable.
 */
public class UpdateChatIsTranslatable public constructor(
    public val chatId: Long,
    public val isTranslatable: Boolean,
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
        other as UpdateChatIsTranslatable
        if (other.chatId != chatId) {
            return false
        }
        return other.isTranslatable == isTranslatable
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + isTranslatable.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateChatIsTranslatable")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("isTranslatable=")
            append(isTranslatable)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(chatId: Long = this.chatId, isTranslatable: Boolean = this.isTranslatable): UpdateChatIsTranslatable {
        return UpdateChatIsTranslatable(
            chatId = chatId,
            isTranslatable = isTranslatable,
        )
    }
}
