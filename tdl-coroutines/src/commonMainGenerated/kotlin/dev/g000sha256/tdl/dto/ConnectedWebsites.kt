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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * Contains a list of websites the current user is logged in to with Telegram.
 *
 * @property websites List of connected websites.
 */
public class ConnectedWebsites public constructor(
    public val websites: Array<ConnectedWebsite> = emptyArray(),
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
        other as ConnectedWebsites
        return other.websites.contentDeepEquals(websites)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + websites.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ConnectedWebsites")
            append("(")
            append("websites=")
            websites
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(websites: Array<ConnectedWebsite> = this.websites): ConnectedWebsites {
        return ConnectedWebsites(
            websites = websites,
        )
    }
}
