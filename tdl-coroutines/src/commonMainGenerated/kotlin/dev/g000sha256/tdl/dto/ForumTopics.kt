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
import kotlin.Long
import kotlin.String

/**
 * Describes a list of forum topics.
 *
 * @property totalCount Approximate total number of forum topics found.
 * @property topics List of forum topics.
 * @property nextOffsetDate Offset date for the next getForumTopics request.
 * @property nextOffsetMessageId Offset message identifier for the next getForumTopics request.
 * @property nextOffsetForumTopicId Offset forum topic identifier for the next getForumTopics request.
 */
public class ForumTopics public constructor(
    public val totalCount: Int,
    public val topics: Array<ForumTopic> = emptyArray(),
    public val nextOffsetDate: Int,
    public val nextOffsetMessageId: Long,
    public val nextOffsetForumTopicId: Int,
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
        other as ForumTopics
        if (other.totalCount != totalCount) {
            return false
        }
        val topicsEquals = other.topics.contentDeepEquals(topics)
        if (!topicsEquals) {
            return false
        }
        if (other.nextOffsetDate != nextOffsetDate) {
            return false
        }
        if (other.nextOffsetMessageId != nextOffsetMessageId) {
            return false
        }
        return other.nextOffsetForumTopicId == nextOffsetForumTopicId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + totalCount.hashCode()
        hashCode = 31 * hashCode + topics.contentDeepHashCode()
        hashCode = 31 * hashCode + nextOffsetDate.hashCode()
        hashCode = 31 * hashCode + nextOffsetMessageId.hashCode()
        hashCode = 31 * hashCode + nextOffsetForumTopicId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ForumTopics")
            append("(")
            append("totalCount=")
            append(totalCount)
            append(", ")
            append("topics=")
            topics
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("nextOffsetDate=")
            append(nextOffsetDate)
            append(", ")
            append("nextOffsetMessageId=")
            append(nextOffsetMessageId)
            append(", ")
            append("nextOffsetForumTopicId=")
            append(nextOffsetForumTopicId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        totalCount: Int = this.totalCount,
        topics: Array<ForumTopic> = this.topics,
        nextOffsetDate: Int = this.nextOffsetDate,
        nextOffsetMessageId: Long = this.nextOffsetMessageId,
        nextOffsetForumTopicId: Int = this.nextOffsetForumTopicId,
    ): ForumTopics {
        return ForumTopics(
            totalCount = totalCount,
            topics = topics,
            nextOffsetDate = nextOffsetDate,
            nextOffsetMessageId = nextOffsetMessageId,
            nextOffsetForumTopicId = nextOffsetForumTopicId,
        )
    }
}
