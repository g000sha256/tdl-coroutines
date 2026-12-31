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
 * Returns users who can be mentioned in the supergroup.
 *
 * @property query Query to search for.
 * @property topicId Identifier of the topic in which the users will be mentioned; pass null if none.
 */
public class SupergroupMembersFilterMention public constructor(
    public val query: String,
    public val topicId: MessageTopic? = null,
) : SupergroupMembersFilter() {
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
        other as SupergroupMembersFilterMention
        if (other.query != query) {
            return false
        }
        return other.topicId == topicId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + query.hashCode()
        hashCode = 31 * hashCode + topicId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SupergroupMembersFilterMention")
            append("(")
            append("query=")
            append(query)
            append(", ")
            append("topicId=")
            append(topicId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(query: String = this.query, topicId: MessageTopic? = this.topicId): SupergroupMembersFilterMention {
        return SupergroupMembersFilterMention(
            query = query,
            topicId = topicId,
        )
    }
}
