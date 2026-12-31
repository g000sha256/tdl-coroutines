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
 * Contains privacy settings for chats with non-contacts.
 *
 * @property allowNewChatsFromUnknownUsers True, if non-contact users are able to write first to the current user. Telegram Premium subscribers are able to write first regardless of this setting.
 * @property incomingPaidMessageStarCount Number of Telegram Stars that must be paid for every incoming private message by non-contacts; 0-getOption(&quot;paid&#95;message&#95;star&#95;count&#95;max&quot;). If positive, then allowNewChatsFromUnknownUsers must be true. The current user will receive getOption(&quot;paid&#95;message&#95;earnings&#95;per&#95;mille&quot;) Telegram Stars for each 1000 Telegram Stars paid for message sending. Can be positive only if getOption(&quot;can&#95;enable&#95;paid&#95;messages&quot;) is true.
 */
public class NewChatPrivacySettings public constructor(
    public val allowNewChatsFromUnknownUsers: Boolean,
    public val incomingPaidMessageStarCount: Long,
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
        other as NewChatPrivacySettings
        if (other.allowNewChatsFromUnknownUsers != allowNewChatsFromUnknownUsers) {
            return false
        }
        return other.incomingPaidMessageStarCount == incomingPaidMessageStarCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + allowNewChatsFromUnknownUsers.hashCode()
        hashCode = 31 * hashCode + incomingPaidMessageStarCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewChatPrivacySettings")
            append("(")
            append("allowNewChatsFromUnknownUsers=")
            append(allowNewChatsFromUnknownUsers)
            append(", ")
            append("incomingPaidMessageStarCount=")
            append(incomingPaidMessageStarCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(allowNewChatsFromUnknownUsers: Boolean = this.allowNewChatsFromUnknownUsers, incomingPaidMessageStarCount: Long = this.incomingPaidMessageStarCount): NewChatPrivacySettings {
        return NewChatPrivacySettings(
            allowNewChatsFromUnknownUsers = allowNewChatsFromUnknownUsers,
            incomingPaidMessageStarCount = incomingPaidMessageStarCount,
        )
    }
}
