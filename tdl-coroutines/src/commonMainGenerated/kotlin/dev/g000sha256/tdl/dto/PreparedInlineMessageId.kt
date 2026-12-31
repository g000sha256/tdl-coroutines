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
 * Represents an inline message that can be sent via the bot.
 *
 * @property id Unique identifier for the message.
 * @property expirationDate Point in time (Unix timestamp) when the message can't be used anymore.
 */
public class PreparedInlineMessageId public constructor(
    public val id: String,
    public val expirationDate: Int,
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
        other as PreparedInlineMessageId
        if (other.id != id) {
            return false
        }
        return other.expirationDate == expirationDate
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + expirationDate.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PreparedInlineMessageId")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("expirationDate=")
            append(expirationDate)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(id: String = this.id, expirationDate: Int = this.expirationDate): PreparedInlineMessageId {
        return PreparedInlineMessageId(
            id = id,
            expirationDate = expirationDate,
        )
    }
}
