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
 * Represents a message sender that can be used to send messages in a chat.
 *
 * @property sender The message sender.
 * @property needsPremium True, if Telegram Premium is needed to use the message sender.
 */
public class ChatMessageSender public constructor(
    public val sender: MessageSender,
    public val needsPremium: Boolean,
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
        other as ChatMessageSender
        if (other.sender != sender) {
            return false
        }
        return other.needsPremium == needsPremium
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + sender.hashCode()
        hashCode = 31 * hashCode + needsPremium.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatMessageSender")
            append("(")
            append("sender=")
            append(sender)
            append(", ")
            append("needsPremium=")
            append(needsPremium)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(sender: MessageSender = this.sender, needsPremium: Boolean = this.needsPremium): ChatMessageSender {
        return ChatMessageSender(
            sender = sender,
            needsPremium = needsPremium,
        )
    }
}
