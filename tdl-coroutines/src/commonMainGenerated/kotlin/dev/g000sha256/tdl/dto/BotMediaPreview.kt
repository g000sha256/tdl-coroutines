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
 * Describes media previews of a bot.
 *
 * @property date Point in time (Unix timestamp) when the preview was last added or changed.
 * @property content Content of the preview; may only be of the types storyContentPhoto, storyContentVideo, or storyContentUnsupported.
 */
public class BotMediaPreview public constructor(
    public val date: Int,
    public val content: StoryContent,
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
        other as BotMediaPreview
        if (other.date != date) {
            return false
        }
        return other.content == content
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        hashCode = 31 * hashCode + content.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("BotMediaPreview")
            append("(")
            append("date=")
            append(date)
            append(", ")
            append("content=")
            append(content)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(date: Int = this.date, content: StoryContent = this.content): BotMediaPreview {
        return BotMediaPreview(
            date = date,
            content = content,
        )
    }
}
