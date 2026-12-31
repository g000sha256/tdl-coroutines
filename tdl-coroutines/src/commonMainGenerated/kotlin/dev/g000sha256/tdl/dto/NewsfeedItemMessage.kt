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
import kotlin.String

/**
 * A message.
 *
 * @property message The message.
 * @property recommendationRank 1-based rank of the message in the list of recommended messages.
 */
public class NewsfeedItemMessage public constructor(
    public val message: Message,
    public val recommendationRank: Int,
) : NewsfeedItem() {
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
        other as NewsfeedItemMessage
        if (other.message != message) {
            return false
        }
        return other.recommendationRank == recommendationRank
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + message.hashCode()
        hashCode = 31 * hashCode + recommendationRank.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedItemMessage")
            append("(")
            append("message=")
            append(message)
            append(", ")
            append("recommendationRank=")
            append(recommendationRank)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(message: Message = this.message, recommendationRank: Int = this.recommendationRank): NewsfeedItemMessage {
        return NewsfeedItemMessage(
            message = message,
            recommendationRank = recommendationRank,
        )
    }
}
