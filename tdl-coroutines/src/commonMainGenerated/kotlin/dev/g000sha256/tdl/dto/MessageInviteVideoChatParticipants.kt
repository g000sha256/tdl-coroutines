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
import kotlin.LongArray
import kotlin.String

/**
 * A message with information about an invitation to a video chat.
 *
 * @property groupCallId Identifier of the video chat. The video chat can be received through the method getGroupCall.
 * @property userIds Invited user identifiers.
 */
public class MessageInviteVideoChatParticipants public constructor(
    public val groupCallId: Int,
    public val userIds: LongArray = longArrayOf(),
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
        other as MessageInviteVideoChatParticipants
        if (other.groupCallId != groupCallId) {
            return false
        }
        return other.userIds.contentEquals(userIds)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + groupCallId.hashCode()
        hashCode = 31 * hashCode + userIds.contentHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageInviteVideoChatParticipants")
            append("(")
            append("groupCallId=")
            append(groupCallId)
            append(", ")
            append("userIds=")
            userIds
                .contentToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(groupCallId: Int = this.groupCallId, userIds: LongArray = this.userIds): MessageInviteVideoChatParticipants {
        return MessageInviteVideoChatParticipants(
            groupCallId = groupCallId,
            userIds = userIds,
        )
    }
}
