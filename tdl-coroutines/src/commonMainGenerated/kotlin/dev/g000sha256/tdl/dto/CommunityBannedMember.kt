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
 * Describes a member banned in a community.
 *
 * @property memberId Identifier of the banned member.
 * @property bannedByUserId Identifier of the user who banned the member.
 * @property banDate Point in time (Unix timestamp) when the member was banned.
 */
public class CommunityBannedMember public constructor(
    public val memberId: MessageSender,
    public val bannedByUserId: Long,
    public val banDate: Int,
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
        other as CommunityBannedMember
        if (other.memberId != memberId) {
            return false
        }
        if (other.bannedByUserId != bannedByUserId) {
            return false
        }
        return other.banDate == banDate
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + memberId.hashCode()
        hashCode = 31 * hashCode + bannedByUserId.hashCode()
        hashCode = 31 * hashCode + banDate.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CommunityBannedMember")
            append("(")
            append("memberId=")
            append(memberId)
            append(", ")
            append("bannedByUserId=")
            append(bannedByUserId)
            append(", ")
            append("banDate=")
            append(banDate)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        memberId: MessageSender = this.memberId,
        bannedByUserId: Long = this.bannedByUserId,
        banDate: Int = this.banDate,
    ): CommunityBannedMember {
        return CommunityBannedMember(
            memberId = memberId,
            bannedByUserId = bannedByUserId,
            banDate = banDate,
        )
    }
}
