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
import kotlin.String

/**
 * A text message draft.
 *
 * @property text Formatted text to be saved as a draft; 0-getOption(&quot;message&#95;text&#95;length&#95;max&quot;) characters.
 * @property linkPreviewOptions Options to be used for generation of a link preview; may be null if none; pass null to use default link preview options.
 */
public class DraftMessageContentText public constructor(
    public val text: FormattedText,
    public val linkPreviewOptions: LinkPreviewOptions? = null,
) : DraftMessageContent() {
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
        other as DraftMessageContentText
        if (other.text != text) {
            return false
        }
        return other.linkPreviewOptions == linkPreviewOptions
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + linkPreviewOptions.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("DraftMessageContentText")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("linkPreviewOptions=")
            append(linkPreviewOptions)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(text: FormattedText = this.text, linkPreviewOptions: LinkPreviewOptions? = this.linkPreviewOptions): DraftMessageContentText {
        return DraftMessageContentText(
            text = text,
            linkPreviewOptions = linkPreviewOptions,
        )
    }
}
