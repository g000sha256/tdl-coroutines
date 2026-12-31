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
 * The user is the owner of the chat and has all the administrator privileges.
 *
 * @property isAnonymous True, if the creator isn't shown in the chat member list and sends messages anonymously; applicable to supergroups only.
 * @property isMember True, if the user is a member of the chat.
 */
public class ChatMemberStatusCreator public constructor(
    public val isAnonymous: Boolean,
    public val isMember: Boolean,
) : ChatMemberStatus() {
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
        other as ChatMemberStatusCreator
        if (other.isAnonymous != isAnonymous) {
            return false
        }
        return other.isMember == isMember
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + isAnonymous.hashCode()
        hashCode = 31 * hashCode + isMember.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatMemberStatusCreator")
            append("(")
            append("isAnonymous=")
            append(isAnonymous)
            append(", ")
            append("isMember=")
            append(isMember)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(isAnonymous: Boolean = this.isAnonymous, isMember: Boolean = this.isMember): ChatMemberStatusCreator {
        return ChatMemberStatusCreator(
            isAnonymous = isAnonymous,
            isMember = isMember,
        )
    }
}
