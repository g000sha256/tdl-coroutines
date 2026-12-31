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
 * The link must be opened in an Instant View. Call getWebPageInstantView with the given URL to process the link. If Instant View is found, then show it; otherwise, open the fallback URL in an external browser.
 *
 * @property url URL to be passed to getWebPageInstantView.
 * @property fallbackUrl A URL to open if getWebPageInstantView fails.
 */
public class InternalLinkTypeInstantView public constructor(
    public val url: String,
    public val fallbackUrl: String,
) : InternalLinkType() {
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
        other as InternalLinkTypeInstantView
        if (other.url != url) {
            return false
        }
        return other.fallbackUrl == fallbackUrl
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + url.hashCode()
        hashCode = 31 * hashCode + fallbackUrl.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InternalLinkTypeInstantView")
            append("(")
            append("url=")
            append(url)
            append(", ")
            append("fallbackUrl=")
            append(fallbackUrl)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(url: String = this.url, fallbackUrl: String = this.fallbackUrl): InternalLinkTypeInstantView {
        return InternalLinkTypeInstantView(
            url = url,
            fallbackUrl = fallbackUrl,
        )
    }
}
