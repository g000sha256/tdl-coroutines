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
 * The message was originally a post in a channel.
 *
 * @property chatId Identifier of the channel chat to which the message was originally sent.
 * @property messageId Message identifier of the original message.
 * @property authorSignature Original post author signature.
 */
public class MessageOriginChannel public constructor(
    public val chatId: Long,
    public val messageId: Long,
    public val authorSignature: String,
) : MessageOrigin() {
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
        other as MessageOriginChannel
        if (other.chatId != chatId) {
            return false
        }
        if (other.messageId != messageId) {
            return false
        }
        return other.authorSignature == authorSignature
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + messageId.hashCode()
        hashCode = 31 * hashCode + authorSignature.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageOriginChannel")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("messageId=")
            append(messageId)
            append(", ")
            append("authorSignature=")
            append(authorSignature)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        chatId: Long = this.chatId,
        messageId: Long = this.messageId,
        authorSignature: String = this.authorSignature,
    ): MessageOriginChannel {
        return MessageOriginChannel(
            chatId = chatId,
            messageId = messageId,
            authorSignature = authorSignature,
        )
    }
}
