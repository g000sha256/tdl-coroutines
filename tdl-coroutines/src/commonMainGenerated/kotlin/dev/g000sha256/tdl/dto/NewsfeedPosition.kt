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
 * Describes a position in the newsfeed.
 *
 * @property date Point in time (Unix timestamp) when the message was sent.
 * @property chatId Identifier of the channel chat that sent the message.
 * @property messageId Identifier of the message.
 */
public class NewsfeedPosition public constructor(
    public val date: Int,
    public val chatId: Long,
    public val messageId: Long,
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
        other as NewsfeedPosition
        if (other.date != date) {
            return false
        }
        if (other.chatId != chatId) {
            return false
        }
        return other.messageId == messageId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + messageId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedPosition")
            append("(")
            append("date=")
            append(date)
            append(", ")
            append("chatId=")
            append(chatId)
            append(", ")
            append("messageId=")
            append(messageId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        date: Int = this.date,
        chatId: Long = this.chatId,
        messageId: Long = this.messageId,
    ): NewsfeedPosition {
        return NewsfeedPosition(
            date = date,
            chatId = chatId,
            messageId = messageId,
        )
    }
}
