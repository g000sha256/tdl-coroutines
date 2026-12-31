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
 * Contains a list of recommended messages from the newsfeed.
 *
 * @property recommendationId Unique identifier of the list of recommendations.
 * @property items The list of recommended items.
 */
public class NewsfeedRecommendations public constructor(
    public val recommendationId: Long,
    public val items: Array<NewsfeedItem> = emptyArray(),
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
        other as NewsfeedRecommendations
        if (other.recommendationId != recommendationId) {
            return false
        }
        return other.items.contentDeepEquals(items)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + recommendationId.hashCode()
        hashCode = 31 * hashCode + items.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedRecommendations")
            append("(")
            append("recommendationId=")
            append(recommendationId)
            append(", ")
            append("items=")
            items
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(recommendationId: Long = this.recommendationId, items: Array<NewsfeedItem> = this.items): NewsfeedRecommendations {
        return NewsfeedRecommendations(
            recommendationId = recommendationId,
            items = items,
        )
    }
}
