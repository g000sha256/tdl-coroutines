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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * Contains information about a request to connect the user's TON wallet to a dApp using TON Connect.
 *
 * @property manifestUrl URL of the manifest of the dApp.
 * @property items Items requested from the wallet.
 */
public class TonConnectConnectRequest public constructor(
    public val manifestUrl: String,
    public val items: Array<TonConnectConnectItem> = emptyArray(),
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
        other as TonConnectConnectRequest
        if (other.manifestUrl != manifestUrl) {
            return false
        }
        return other.items.contentDeepEquals(items)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + manifestUrl.hashCode()
        hashCode = 31 * hashCode + items.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonConnectConnectRequest")
            append("(")
            append("manifestUrl=")
            append(manifestUrl)
            append(", ")
            append("items=")
            items
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(manifestUrl: String = this.manifestUrl, items: Array<TonConnectConnectItem> = this.items): TonConnectConnectRequest {
        return TonConnectConnectRequest(
            manifestUrl = manifestUrl,
            items = items,
        )
    }
}
