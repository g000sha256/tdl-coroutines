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
 * A link from the message was opened.
 *
 * @property isInApp Pass true if the link was opened in the in-app browser; pass false if the link was opened in an external browser.
 */
public class NewsfeedActionOpenLink public constructor(
    public val isInApp: Boolean,
) : NewsfeedAction() {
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
        other as NewsfeedActionOpenLink
        return other.isInApp == isInApp
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + isInApp.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedActionOpenLink")
            append("(")
            append("isInApp=")
            append(isInApp)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(isInApp: Boolean = this.isInApp): NewsfeedActionOpenLink {
        return NewsfeedActionOpenLink(
            isInApp = isInApp,
        )
    }
}
