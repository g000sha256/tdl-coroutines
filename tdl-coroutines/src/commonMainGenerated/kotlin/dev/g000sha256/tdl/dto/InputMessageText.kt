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
 * A text message.
 *
 * @property text Formatted text to be sent; 0-getOption(&quot;message&#95;text&#95;length&#95;max&quot;) characters. Only Bold, Italic, Underline, Strikethrough, Spoiler, CustomEmoji, BlockQuote, ExpandableBlockQuote, Code, Pre, PreCode, TextUrl, MentionName, and DateTime entities are allowed to be specified manually.
 * @property linkPreviewOptions Options to be used for generation of a link preview; may be null if none; pass null to use default link preview options.
 * @property clearDraft Pass true to delete the message draft in the chat.
 */
public class InputMessageText public constructor(
    public val text: FormattedText,
    public val linkPreviewOptions: LinkPreviewOptions? = null,
    public val clearDraft: Boolean,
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
        other as InputMessageText
        if (other.text != text) {
            return false
        }
        if (other.linkPreviewOptions != linkPreviewOptions) {
            return false
        }
        return other.clearDraft == clearDraft
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + linkPreviewOptions.hashCode()
        hashCode = 31 * hashCode + clearDraft.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputMessageText")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("linkPreviewOptions=")
            append(linkPreviewOptions)
            append(", ")
            append("clearDraft=")
            append(clearDraft)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        text: FormattedText = this.text,
        linkPreviewOptions: LinkPreviewOptions? = this.linkPreviewOptions,
        clearDraft: Boolean = this.clearDraft,
    ): InputMessageText {
        return InputMessageText(
            text = text,
            linkPreviewOptions = linkPreviewOptions,
            clearDraft = clearDraft,
        )
    }
}
