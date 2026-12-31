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
 * Describes an administrator of a community.
 *
 * @property userId Identifier of the user.
 * @property status Status of the user in the community; communityMemberStatusCreator or communityMemberStatusAdministrator.
 */
public class CommunityAdministrator public constructor(
    public val userId: Long,
    public val status: CommunityMemberStatus,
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
        other as CommunityAdministrator
        if (other.userId != userId) {
            return false
        }
        return other.status == status
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + userId.hashCode()
        hashCode = 31 * hashCode + status.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CommunityAdministrator")
            append("(")
            append("userId=")
            append(userId)
            append(", ")
            append("status=")
            append(status)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(userId: Long = this.userId, status: CommunityMemberStatus = this.status): CommunityAdministrator {
        return CommunityAdministrator(
            userId = userId,
            status = status,
        )
    }
}
