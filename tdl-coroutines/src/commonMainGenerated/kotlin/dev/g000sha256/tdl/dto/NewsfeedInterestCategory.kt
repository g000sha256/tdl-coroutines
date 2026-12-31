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
 * Describes an interest category used to recommend messages for the newsfeed.
 *
 * @property id Unique identifier of the category.
 * @property title Title of the category.
 * @property emoji Emoji corresponding to the category; may be empty.
 * @property customEmojiId Identifier of the custom emoji corresponding to the category; 0 if none.
 */
public class NewsfeedInterestCategory public constructor(
    public val id: Int,
    public val title: String,
    public val emoji: String,
    public val customEmojiId: Long,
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
        other as NewsfeedInterestCategory
        if (other.id != id) {
            return false
        }
        if (other.title != title) {
            return false
        }
        if (other.emoji != emoji) {
            return false
        }
        return other.customEmojiId == customEmojiId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + emoji.hashCode()
        hashCode = 31 * hashCode + customEmojiId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedInterestCategory")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("emoji=")
            append(emoji)
            append(", ")
            append("customEmojiId=")
            append(customEmojiId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Int = this.id,
        title: String = this.title,
        emoji: String = this.emoji,
        customEmojiId: Long = this.customEmojiId,
    ): NewsfeedInterestCategory {
        return NewsfeedInterestCategory(
            id = id,
            title = title,
            emoji = emoji,
            customEmojiId = customEmojiId,
        )
    }
}
