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
 * The user is a member of the chat and has some additional privileges. In basic groups, administrators have all applicable rights. In supergroups and channels, any subset of the rights can be chosen for an administrator.
 *
 * @property canBeEdited True, if the current user can edit the administrator privileges for the called user.
 * @property rights Rights of the administrator.
 */
public class ChatMemberStatusAdministrator public constructor(
    public val canBeEdited: Boolean,
    public val rights: ChatAdministratorRights,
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
        other as ChatMemberStatusAdministrator
        if (other.canBeEdited != canBeEdited) {
            return false
        }
        return other.rights == rights
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + canBeEdited.hashCode()
        hashCode = 31 * hashCode + rights.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatMemberStatusAdministrator")
            append("(")
            append("canBeEdited=")
            append(canBeEdited)
            append(", ")
            append("rights=")
            append(rights)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(canBeEdited: Boolean = this.canBeEdited, rights: ChatAdministratorRights = this.rights): ChatMemberStatusAdministrator {
        return ChatMemberStatusAdministrator(
            canBeEdited = canBeEdited,
            rights = rights,
        )
    }
}
