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
 * A video message.
 *
 * @property video Video to be sent.
 * @property caption Video caption; pass null to use an empty caption; 0-getOption(&quot;message&#95;caption&#95;length&#95;max&quot;) characters.
 * @property showCaptionAboveMedia True, if the caption must be shown above the video; otherwise, the caption must be shown below the video; not supported in secret chats.
 * @property selfDestructType Video self-destruct type; pass null if none; private chats only.
 * @property hasSpoiler True, if the video preview must be covered by a spoiler animation; not supported in secret chats.
 */
public class InputMessageVideo public constructor(
    public val video: InputVideo,
    public val caption: FormattedText? = null,
    public val showCaptionAboveMedia: Boolean,
    public val selfDestructType: MessageSelfDestructType? = null,
    public val hasSpoiler: Boolean,
) : InputMessageContent() {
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
        other as InputMessageVideo
        if (other.video != video) {
            return false
        }
        if (other.caption != caption) {
            return false
        }
        if (other.showCaptionAboveMedia != showCaptionAboveMedia) {
            return false
        }
        if (other.selfDestructType != selfDestructType) {
            return false
        }
        return other.hasSpoiler == hasSpoiler
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + video.hashCode()
        hashCode = 31 * hashCode + caption.hashCode()
        hashCode = 31 * hashCode + showCaptionAboveMedia.hashCode()
        hashCode = 31 * hashCode + selfDestructType.hashCode()
        hashCode = 31 * hashCode + hasSpoiler.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputMessageVideo")
            append("(")
            append("video=")
            append(video)
            append(", ")
            append("caption=")
            append(caption)
            append(", ")
            append("showCaptionAboveMedia=")
            append(showCaptionAboveMedia)
            append(", ")
            append("selfDestructType=")
            append(selfDestructType)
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
        video: InputVideo = this.video,
        caption: FormattedText? = this.caption,
        showCaptionAboveMedia: Boolean = this.showCaptionAboveMedia,
        selfDestructType: MessageSelfDestructType? = this.selfDestructType,
        hasSpoiler: Boolean = this.hasSpoiler,
    ): InputMessageVideo {
        return InputMessageVideo(
            video = video,
            caption = caption,
            showCaptionAboveMedia = showCaptionAboveMedia,
            selfDestructType = selfDestructType,
            hasSpoiler = hasSpoiler,
        )
    }
}
