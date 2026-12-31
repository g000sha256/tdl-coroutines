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
 * Describes balance of the current user in the bot https://t.me/walt.
 *
 * @property hasBalance True, if the user has a positive TON Gram balance.
 * @property url The URL to open to launch the bot; may be empty if none.
 */
public class WalletBotBalance public constructor(
    public val hasBalance: Boolean,
    public val url: String,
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
        other as WalletBotBalance
        if (other.hasBalance != hasBalance) {
            return false
        }
        return other.url == url
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + hasBalance.hashCode()
        hashCode = 31 * hashCode + url.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("WalletBotBalance")
            append("(")
            append("hasBalance=")
            append(hasBalance)
            append(", ")
            append("url=")
            append(url)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(hasBalance: Boolean = this.hasBalance, url: String = this.url): WalletBotBalance {
        return WalletBotBalance(
            hasBalance = hasBalance,
            url = url,
        )
    }
}
