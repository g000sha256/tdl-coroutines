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
 * Represents a reaction applied to a message.
 *
 * @property type Type of the reaction.
 * @property senderId Identifier of the chat member who applied the reaction.
 * @property isOutgoing True, if the reaction was added by the current user.
 * @property date Point in time (Unix timestamp) when the reaction was added.
 */
public class AddedReaction public constructor(
    public val type: ReactionType,
    public val senderId: MessageSender,
    public val isOutgoing: Boolean,
    public val date: Int,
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
        other as AddedReaction
        if (other.type != type) {
            return false
        }
        if (other.senderId != senderId) {
            return false
        }
        if (other.isOutgoing != isOutgoing) {
            return false
        }
        return other.date == date
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + type.hashCode()
        hashCode = 31 * hashCode + senderId.hashCode()
        hashCode = 31 * hashCode + isOutgoing.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("AddedReaction")
            append("(")
            append("type=")
            append(type)
            append(", ")
            append("senderId=")
            append(senderId)
            append(", ")
            append("isOutgoing=")
            append(isOutgoing)
            append(", ")
            append("date=")
            append(date)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        type: ReactionType = this.type,
        senderId: MessageSender = this.senderId,
        isOutgoing: Boolean = this.isOutgoing,
        date: Int = this.date,
    ): AddedReaction {
        return AddedReaction(
            type = type,
            senderId = senderId,
            isOutgoing = isOutgoing,
            date = date,
        )
    }
}
