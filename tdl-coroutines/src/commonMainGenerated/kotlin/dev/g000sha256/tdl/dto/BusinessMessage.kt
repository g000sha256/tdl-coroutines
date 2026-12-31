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
 * Describes a message from a business account as received by a bot.
 *
 * @property message The message.
 * @property replyToMessage Message that is replied to by the message in the same chat; may be null if none.
 */
public class BusinessMessage public constructor(
    public val message: Message,
    public val replyToMessage: Message? = null,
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
        other as BusinessMessage
        if (other.message != message) {
            return false
        }
        return other.replyToMessage == replyToMessage
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + message.hashCode()
        hashCode = 31 * hashCode + replyToMessage.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("BusinessMessage")
            append("(")
            append("message=")
            append(message)
            append(", ")
            append("replyToMessage=")
            append(replyToMessage)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(message: Message = this.message, replyToMessage: Message? = this.replyToMessage): BusinessMessage {
        return BusinessMessage(
            message = message,
            replyToMessage = replyToMessage,
        )
    }
}
