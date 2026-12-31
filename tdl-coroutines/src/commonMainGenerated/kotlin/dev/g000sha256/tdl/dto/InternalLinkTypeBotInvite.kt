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
import kotlin.String

/**
 * The link is a link to invite users to private chats with a bot. Call searchPublicChat with the given bot username. If the chat is found, the chat is a chat with a bot, and the bot has canBeEdited == true, then ask the current user to select up to 10 users to invite and call inviteUsersToBot. Otherwise, show an error message.
 *
 * @property botUsername Username of the bot.
 */
public class InternalLinkTypeBotInvite public constructor(
    public val botUsername: String,
) : InternalLinkType() {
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
        other as InternalLinkTypeBotInvite
        return other.botUsername == botUsername
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + botUsername.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InternalLinkTypeBotInvite")
            append("(")
            append("botUsername=")
            append(botUsername)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(botUsername: String = this.botUsername): InternalLinkTypeBotInvite {
        return InternalLinkTypeBotInvite(
            botUsername = botUsername,
        )
    }
}
