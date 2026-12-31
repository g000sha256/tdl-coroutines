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
 * The media is hidden until the invoice is paid.
 *
 * @property width Media width; 0 if unknown.
 * @property height Media height; 0 if unknown.
 * @property duration Media duration, in seconds; 0 if unknown.
 * @property minithumbnail Media minithumbnail; may be null.
 */
public class PaidMediaPreview public constructor(
    public val width: Int,
    public val height: Int,
    public val duration: Int,
    public val minithumbnail: Minithumbnail? = null,
) : PaidMedia() {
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
        other as PaidMediaPreview
        if (other.width != width) {
            return false
        }
        if (other.height != height) {
            return false
        }
        if (other.duration != duration) {
            return false
        }
        return other.minithumbnail == minithumbnail
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + width.hashCode()
        hashCode = 31 * hashCode + height.hashCode()
        hashCode = 31 * hashCode + duration.hashCode()
        hashCode = 31 * hashCode + minithumbnail.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PaidMediaPreview")
            append("(")
            append("width=")
            append(width)
            append(", ")
            append("height=")
            append(height)
            append(", ")
            append("duration=")
            append(duration)
            append(", ")
            append("minithumbnail=")
            append(minithumbnail)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        width: Int = this.width,
        height: Int = this.height,
        duration: Int = this.duration,
        minithumbnail: Minithumbnail? = this.minithumbnail,
    ): PaidMediaPreview {
        return PaidMediaPreview(
            width = width,
            height = height,
            duration = duration,
            minithumbnail = minithumbnail,
        )
    }
}
