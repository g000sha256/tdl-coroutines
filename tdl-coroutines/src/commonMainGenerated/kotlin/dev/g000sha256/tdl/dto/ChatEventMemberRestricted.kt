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
 * A chat member was restricted/unrestricted or banned/unbanned, or the list of their restrictions has changed.
 *
 * @property memberId Affected chat member identifier.
 * @property oldStatus Previous status of the chat member.
 * @property newStatus New status of the chat member.
 */
public class ChatEventMemberRestricted public constructor(
    public val memberId: MessageSender,
    public val oldStatus: ChatMemberStatus,
    public val newStatus: ChatMemberStatus,
) : ChatEventAction() {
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
        other as ChatEventMemberRestricted
        if (other.memberId != memberId) {
            return false
        }
        if (other.oldStatus != oldStatus) {
            return false
        }
        return other.newStatus == newStatus
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + memberId.hashCode()
        hashCode = 31 * hashCode + oldStatus.hashCode()
        hashCode = 31 * hashCode + newStatus.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventMemberRestricted")
            append("(")
            append("memberId=")
            append(memberId)
            append(", ")
            append("oldStatus=")
            append(oldStatus)
            append(", ")
            append("newStatus=")
            append(newStatus)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        memberId: MessageSender = this.memberId,
        oldStatus: ChatMemberStatus = this.oldStatus,
        newStatus: ChatMemberStatus = this.newStatus,
    ): ChatEventMemberRestricted {
        return ChatEventMemberRestricted(
            memberId = memberId,
            oldStatus = oldStatus,
            newStatus = newStatus,
        )
    }
}
