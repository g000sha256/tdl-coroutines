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
 * Represents a video.
 *
 * @property id Unique identifier of the query result.
 * @property video Video.
 * @property title Title of the video.
 * @property description Description of the video.
 */
public class InlineQueryResultVideo public constructor(
    public val id: String,
    public val video: Video,
    public val title: String,
    public val description: String,
) : InlineQueryResult() {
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
        other as InlineQueryResultVideo
        if (other.id != id) {
            return false
        }
        if (other.video != video) {
            return false
        }
        if (other.title != title) {
            return false
        }
        return other.description == description
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + video.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + description.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InlineQueryResultVideo")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("video=")
            append(video)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("description=")
            append(description)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: String = this.id,
        video: Video = this.video,
        title: String = this.title,
        description: String = this.description,
    ): InlineQueryResultVideo {
        return InlineQueryResultVideo(
            id = id,
            video = video,
            title = title,
            description = description,
        )
    }
}
