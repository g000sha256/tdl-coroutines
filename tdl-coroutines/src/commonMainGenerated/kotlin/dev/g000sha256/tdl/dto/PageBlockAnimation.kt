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
 * An animation.
 *
 * @property animation Animation file; may be null.
 * @property caption Animation caption; may be null if none.
 * @property needAutoplay True, if the animation must be played automatically.
 * @property hasSpoiler True, if the animation preview must be covered by a spoiler animation.
 */
public class PageBlockAnimation public constructor(
    public val animation: Animation? = null,
    public val caption: PageBlockCaption? = null,
    public val needAutoplay: Boolean,
    public val hasSpoiler: Boolean,
) : PageBlock() {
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
        other as PageBlockAnimation
        if (other.animation != animation) {
            return false
        }
        if (other.caption != caption) {
            return false
        }
        if (other.needAutoplay != needAutoplay) {
            return false
        }
        return other.hasSpoiler == hasSpoiler
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + animation.hashCode()
        hashCode = 31 * hashCode + caption.hashCode()
        hashCode = 31 * hashCode + needAutoplay.hashCode()
        hashCode = 31 * hashCode + hasSpoiler.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PageBlockAnimation")
            append("(")
            append("animation=")
            append(animation)
            append(", ")
            append("caption=")
            append(caption)
            append(", ")
            append("needAutoplay=")
            append(needAutoplay)
            append(", ")
            append("hasSpoiler=")
            append(hasSpoiler)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        animation: Animation? = this.animation,
        caption: PageBlockCaption? = this.caption,
        needAutoplay: Boolean = this.needAutoplay,
        hasSpoiler: Boolean = this.hasSpoiler,
    ): PageBlockAnimation {
        return PageBlockAnimation(
            animation = animation,
            caption = caption,
            needAutoplay = needAutoplay,
            hasSpoiler = hasSpoiler,
        )
    }
}
