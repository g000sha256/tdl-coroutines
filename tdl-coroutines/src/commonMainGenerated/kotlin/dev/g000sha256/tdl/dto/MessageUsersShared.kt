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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * The current user shared users who were requested by the bot.
 *
 * @property users The shared users.
 * @property buttonId Identifier of the keyboard button with the request.
 */
public class MessageUsersShared public constructor(
    public val users: Array<SharedUser> = emptyArray(),
    public val buttonId: Int,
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
        other as MessageUsersShared
        val usersEquals = other.users.contentDeepEquals(users)
        if (!usersEquals) {
            return false
        }
        return other.buttonId == buttonId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + users.contentDeepHashCode()
        hashCode = 31 * hashCode + buttonId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageUsersShared")
            append("(")
            append("users=")
            users
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("buttonId=")
            append(buttonId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(users: Array<SharedUser> = this.users, buttonId: Int = this.buttonId): MessageUsersShared {
        return MessageUsersShared(
            users = users,
            buttonId = buttonId,
        )
    }
}
