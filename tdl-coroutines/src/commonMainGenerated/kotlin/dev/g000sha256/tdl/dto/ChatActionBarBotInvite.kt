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
 * The chat is a private chat with a bot to which the current user was invited by another user. The chat can be reported as spam using the method reportChat with an empty optionId and messageIds; the user who sent the invitation will be reported. The bot can be blocked using the method setMessageSenderBlockList.
 *
 * @property canUnarchive If true, the chat was automatically archived and can be moved back to the main chat list using addChatToList simultaneously with setting chat notification settings to default using setChatNotificationSettings.
 * @property inviterUserId Identifier of the user who invited the current user to the bot.
 * @property ownerUserId Identifier of the current owner of the bot; 0 if unknown.
 */
public class ChatActionBarBotInvite public constructor(
    public val canUnarchive: Boolean,
    public val inviterUserId: Long,
    public val ownerUserId: Long,
) : ChatActionBar() {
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
        other as ChatActionBarBotInvite
        if (other.canUnarchive != canUnarchive) {
            return false
        }
        if (other.inviterUserId != inviterUserId) {
            return false
        }
        return other.ownerUserId == ownerUserId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + canUnarchive.hashCode()
        hashCode = 31 * hashCode + inviterUserId.hashCode()
        hashCode = 31 * hashCode + ownerUserId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatActionBarBotInvite")
            append("(")
            append("canUnarchive=")
            append(canUnarchive)
            append(", ")
            append("inviterUserId=")
            append(inviterUserId)
            append(", ")
            append("ownerUserId=")
            append(ownerUserId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        canUnarchive: Boolean = this.canUnarchive,
        inviterUserId: Long = this.inviterUserId,
        ownerUserId: Long = this.ownerUserId,
    ): ChatActionBarBotInvite {
        return ChatActionBarBotInvite(
            canUnarchive = canUnarchive,
            inviterUserId = inviterUserId,
            ownerUserId = ownerUserId,
        )
    }
}
