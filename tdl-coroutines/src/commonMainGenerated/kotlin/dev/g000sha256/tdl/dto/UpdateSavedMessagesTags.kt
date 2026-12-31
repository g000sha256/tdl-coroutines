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
 * Tags used in Saved Messages or a Saved Messages topic have changed.
 *
 * @property savedMessagesTopicId Identifier of the Saved Messages topic whose tags were changed; 0 if tags for the whole chat have changed.
 * @property tags The new tags.
 */
public class UpdateSavedMessagesTags public constructor(
    public val savedMessagesTopicId: Long,
    public val tags: SavedMessagesTags,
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
        other as UpdateSavedMessagesTags
        if (other.savedMessagesTopicId != savedMessagesTopicId) {
            return false
        }
        return other.tags == tags
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + savedMessagesTopicId.hashCode()
        hashCode = 31 * hashCode + tags.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateSavedMessagesTags")
            append("(")
            append("savedMessagesTopicId=")
            append(savedMessagesTopicId)
            append(", ")
            append("tags=")
            append(tags)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(savedMessagesTopicId: Long = this.savedMessagesTopicId, tags: SavedMessagesTags = this.tags): UpdateSavedMessagesTags {
        return UpdateSavedMessagesTags(
            savedMessagesTopicId = savedMessagesTopicId,
            tags = tags,
        )
    }
}
