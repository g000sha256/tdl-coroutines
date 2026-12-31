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
 * A link to an anchor on the same page.
 *
 * @property text The link text.
 * @property anchorName The anchor name. If the name is empty, the link must bring back to the top.
 * @property url An HTTP URL that opens the anchor.
 */
public class RichTextAnchorLink public constructor(
    public val text: RichText,
    public val anchorName: String,
    public val url: String,
) : RichText() {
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
        other as RichTextAnchorLink
        if (other.text != text) {
            return false
        }
        if (other.anchorName != anchorName) {
            return false
        }
        return other.url == url
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + anchorName.hashCode()
        hashCode = 31 * hashCode + url.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("RichTextAnchorLink")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("anchorName=")
            append(anchorName)
            append(", ")
            append("url=")
            append(url)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        text: RichText = this.text,
        anchorName: String = this.anchorName,
        url: String = this.url,
    ): RichTextAnchorLink {
        return RichTextAnchorLink(
            text = text,
            anchorName = anchorName,
            url = url,
        )
    }
}
