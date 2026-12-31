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
 * Contains information about a user shared with a bot.
 *
 * @property userId User identifier.
 * @property firstName First name of the user; for bots only.
 * @property lastName Last name of the user; for bots only.
 * @property username Username of the user; for bots only.
 * @property photo Profile photo of the user; for bots only; may be null.
 */
public class SharedUser public constructor(
    public val userId: Long,
    public val firstName: String,
    public val lastName: String,
    public val username: String,
    public val photo: Photo? = null,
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
        other as SharedUser
        if (other.userId != userId) {
            return false
        }
        if (other.firstName != firstName) {
            return false
        }
        if (other.lastName != lastName) {
            return false
        }
        if (other.username != username) {
            return false
        }
        return other.photo == photo
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + userId.hashCode()
        hashCode = 31 * hashCode + firstName.hashCode()
        hashCode = 31 * hashCode + lastName.hashCode()
        hashCode = 31 * hashCode + username.hashCode()
        hashCode = 31 * hashCode + photo.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SharedUser")
            append("(")
            append("userId=")
            append(userId)
            append(", ")
            append("firstName=")
            append(firstName)
            append(", ")
            append("lastName=")
            append(lastName)
            append(", ")
            append("username=")
            append(username)
            append(", ")
            append("photo=")
            append(photo)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        userId: Long = this.userId,
        firstName: String = this.firstName,
        lastName: String = this.lastName,
        username: String = this.username,
        photo: Photo? = this.photo,
    ): SharedUser {
        return SharedUser(
            userId = userId,
            firstName = firstName,
            lastName = lastName,
            username = username,
            photo = photo,
        )
    }
}
