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
 * Contains information about pending join requests for a chat.
 *
 * @property totalCount Total number of pending join requests.
 * @property userIds Identifiers of at most 3 users who sent the newest pending join requests.
 */
public class ChatJoinRequestsInfo public constructor(
    public val totalCount: Int,
    public val userIds: LongArray = longArrayOf(),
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
        other as ChatJoinRequestsInfo
        if (other.totalCount != totalCount) {
            return false
        }
        return other.userIds.contentEquals(userIds)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + totalCount.hashCode()
        hashCode = 31 * hashCode + userIds.contentHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatJoinRequestsInfo")
            append("(")
            append("totalCount=")
            append(totalCount)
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
    public fun copy(totalCount: Int = this.totalCount, userIds: LongArray = this.userIds): ChatJoinRequestsInfo {
        return ChatJoinRequestsInfo(
            totalCount = totalCount,
            userIds = userIds,
        )
    }
}
