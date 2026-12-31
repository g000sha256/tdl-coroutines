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
import kotlin.String

/**
 * An album of messages.
 *
 * @property messages The messages in the album in the order of increasing message identifiers.
 * @property firstRecommendationRank 1-based rank of the first message of the album in the list of recommended messages; the other messages of the album have consecutive ranks.
 */
public class NewsfeedItemMessageAlbum public constructor(
    public val messages: Array<Message> = emptyArray(),
    public val firstRecommendationRank: Int,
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
        other as NewsfeedItemMessageAlbum
        val messagesEquals = other.messages.contentDeepEquals(messages)
        if (!messagesEquals) {
            return false
        }
        return other.firstRecommendationRank == firstRecommendationRank
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + messages.contentDeepHashCode()
        hashCode = 31 * hashCode + firstRecommendationRank.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedItemMessageAlbum")
            append("(")
            append("messages=")
            messages
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("firstRecommendationRank=")
            append(firstRecommendationRank)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(messages: Array<Message> = this.messages, firstRecommendationRank: Int = this.firstRecommendationRank): NewsfeedItemMessageAlbum {
        return NewsfeedItemMessageAlbum(
            messages = messages,
            firstRecommendationRank = firstRecommendationRank,
        )
    }
}
