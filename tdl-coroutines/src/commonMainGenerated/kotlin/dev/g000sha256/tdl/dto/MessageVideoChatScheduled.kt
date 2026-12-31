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
 * A new video chat was scheduled.
 *
 * @property groupCallId Identifier of the video chat. The video chat can be received through the method getGroupCall.
 * @property startDate Point in time (Unix timestamp) when the group call is expected to be started by an administrator.
 */
public class MessageVideoChatScheduled public constructor(
    public val groupCallId: Int,
    public val startDate: Int,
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
        other as MessageVideoChatScheduled
        if (other.groupCallId != groupCallId) {
            return false
        }
        return other.startDate == startDate
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + groupCallId.hashCode()
        hashCode = 31 * hashCode + startDate.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageVideoChatScheduled")
            append("(")
            append("groupCallId=")
            append(groupCallId)
            append(", ")
            append("startDate=")
            append(startDate)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(groupCallId: Int = this.groupCallId, startDate: Int = this.startDate): MessageVideoChatScheduled {
        return MessageVideoChatScheduled(
            groupCallId = groupCallId,
            startDate = startDate,
        )
    }
}
