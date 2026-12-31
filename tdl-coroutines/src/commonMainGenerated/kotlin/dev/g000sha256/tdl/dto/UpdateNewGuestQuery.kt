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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * A new incoming guest query; for bots only.
 *
 * @property id Unique query identifier.
 * @property message The message with the query.
 * @property referenceMessages The list of reference messages.
 */
public class UpdateNewGuestQuery public constructor(
    public val id: Long,
    public val message: Message,
    public val referenceMessages: Array<Message> = emptyArray(),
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
        other as UpdateNewGuestQuery
        if (other.id != id) {
            return false
        }
        if (other.message != message) {
            return false
        }
        return other.referenceMessages.contentDeepEquals(referenceMessages)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + message.hashCode()
        hashCode = 31 * hashCode + referenceMessages.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateNewGuestQuery")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("message=")
            append(message)
            append(", ")
            append("referenceMessages=")
            referenceMessages
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        message: Message = this.message,
        referenceMessages: Array<Message> = this.referenceMessages,
    ): UpdateNewGuestQuery {
        return UpdateNewGuestQuery(
            id = id,
            message = message,
            referenceMessages = referenceMessages,
        )
    }
}
