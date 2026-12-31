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
 * Information about a bank card.
 *
 * @property title Title of the bank card description.
 * @property actions Actions that can be done with the bank card number.
 */
public class BankCardInfo public constructor(
    public val title: String,
    public val actions: Array<BankCardActionOpenUrl> = emptyArray(),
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
        other as BankCardInfo
        if (other.title != title) {
            return false
        }
        return other.actions.contentDeepEquals(actions)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + actions.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("BankCardInfo")
            append("(")
            append("title=")
            append(title)
            append(", ")
            append("actions=")
            actions
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(title: String = this.title, actions: Array<BankCardActionOpenUrl> = this.actions): BankCardInfo {
        return BankCardInfo(
            title = title,
            actions = actions,
        )
    }
}
