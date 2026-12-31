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
 * A bot that can be managed by the current bot was created or updated; for bots only.
 *
 * @property userId Identifier of the user who created the bot.
 * @property botUserId Identifier of the created managed bot.
 */
public class UpdateManagedBot public constructor(
    public val userId: Long,
    public val botUserId: Long,
) : Update() {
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
        other as UpdateManagedBot
        if (other.userId != userId) {
            return false
        }
        return other.botUserId == botUserId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + userId.hashCode()
        hashCode = 31 * hashCode + botUserId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateManagedBot")
            append("(")
            append("userId=")
            append(userId)
            append(", ")
            append("botUserId=")
            append(botUserId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(userId: Long = this.userId, botUserId: Long = this.botUserId): UpdateManagedBot {
        return UpdateManagedBot(
            userId = userId,
            botUserId = botUserId,
        )
    }
}
