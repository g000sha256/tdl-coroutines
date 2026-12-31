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
 * A user was invited to the private chat with a bot by the owner of the bot.
 *
 * @property inviterUserId Identifier of the user who sent the invitation.
 */
public class MessageBotInvite public constructor(
    public val inviterUserId: Long,
) : MessageContent() {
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
        other as MessageBotInvite
        return other.inviterUserId == inviterUserId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + inviterUserId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageBotInvite")
            append("(")
            append("inviterUserId=")
            append(inviterUserId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(inviterUserId: Long = this.inviterUserId): MessageBotInvite {
        return MessageBotInvite(
            inviterUserId = inviterUserId,
        )
    }
}
