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
 * Describes a chat in a community.
 *
 * @property chatId Identifier of the chat in the community.
 * @property canViewHistory True, if the message history of the chat can be viewed.
 * @property isHidden True, if the chat is hidden in the list of community chats; for community administrators only.
 */
public class CommunityChat public constructor(
    public val chatId: Long,
    public val canViewHistory: Boolean,
    public val isHidden: Boolean,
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
        other as CommunityChat
        if (other.chatId != chatId) {
            return false
        }
        if (other.canViewHistory != canViewHistory) {
            return false
        }
        return other.isHidden == isHidden
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + canViewHistory.hashCode()
        hashCode = 31 * hashCode + isHidden.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CommunityChat")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("canViewHistory=")
            append(canViewHistory)
            append(", ")
            append("isHidden=")
            append(isHidden)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        chatId: Long = this.chatId,
        canViewHistory: Boolean = this.canViewHistory,
        isHidden: Boolean = this.isHidden,
    ): CommunityChat {
        return CommunityChat(
            chatId = chatId,
            canViewHistory = canViewHistory,
            isHidden = isHidden,
        )
    }
}
