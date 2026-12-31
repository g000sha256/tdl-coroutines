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
 * A chat was automatically marked as spam or the mark was removed.
 *
 * @property chatId Chat identifier.
 * @property isMarkedAsSpam New value of isMarkedAsSpam.
 */
public class UpdateChatIsMarkedAsSpam public constructor(
    public val chatId: Long,
    public val isMarkedAsSpam: Boolean,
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
        other as UpdateChatIsMarkedAsSpam
        if (other.chatId != chatId) {
            return false
        }
        return other.isMarkedAsSpam == isMarkedAsSpam
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + isMarkedAsSpam.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateChatIsMarkedAsSpam")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("isMarkedAsSpam=")
            append(isMarkedAsSpam)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(chatId: Long = this.chatId, isMarkedAsSpam: Boolean = this.isMarkedAsSpam): UpdateChatIsMarkedAsSpam {
        return UpdateChatIsMarkedAsSpam(
            chatId = chatId,
            isMarkedAsSpam = isMarkedAsSpam,
        )
    }
}
