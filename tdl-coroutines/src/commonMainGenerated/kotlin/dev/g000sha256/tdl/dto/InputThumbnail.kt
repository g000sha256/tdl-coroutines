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
 * A thumbnail to be sent along with a file; must be in JPEG or WEBP format for stickers, and less than 200 KB in size.
 *
 * @property thumbnail Thumbnail file to send. Sending thumbnails by inputFileId or inputFileRemote is currently not supported.
 * @property width Thumbnail width; usually shouldn't exceed 320. Use 0 if unknown.
 * @property height Thumbnail height; usually shouldn't exceed 320. Use 0 if unknown.
 */
public class InputThumbnail public constructor(
    public val thumbnail: InputFile,
    public val width: Int,
    public val height: Int,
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
        other as InputThumbnail
        if (other.thumbnail != thumbnail) {
            return false
        }
        if (other.width != width) {
            return false
        }
        return other.height == height
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + thumbnail.hashCode()
        hashCode = 31 * hashCode + width.hashCode()
        hashCode = 31 * hashCode + height.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputThumbnail")
            append("(")
            append("thumbnail=")
            append(thumbnail)
            append(", ")
            append("width=")
            append(width)
            append(", ")
            append("height=")
            append(height)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        thumbnail: InputFile = this.thumbnail,
        width: Int = this.width,
        height: Int = this.height,
    ): InputThumbnail {
        return InputThumbnail(
            thumbnail = thumbnail,
            width = width,
            height = height,
        )
    }
}
