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
 * The manifest is available.
 *
 * @property url URL of the dApp.
 * @property name Name of the dApp.
 * @property icon App icon in PNG or ICO format; may be null if the dApp has no icon.
 */
public class TonConnectManifestInfo public constructor(
    public val url: String,
    public val name: String,
    public val icon: Document? = null,
) : TonConnectManifest() {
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
        other as TonConnectManifestInfo
        if (other.url != url) {
            return false
        }
        if (other.name != name) {
            return false
        }
        return other.icon == icon
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + url.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + icon.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonConnectManifestInfo")
            append("(")
            append("url=")
            append(url)
            append(", ")
            append("name=")
            append(name)
            append(", ")
            append("icon=")
            append(icon)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        url: String = this.url,
        name: String = this.name,
        icon: Document? = this.icon,
    ): TonConnectManifestInfo {
        return TonConnectManifestInfo(
            url = url,
            name = name,
            icon = icon,
        )
    }
}
