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
import kotlin.IntArray
import kotlin.String

/**
 * The list of quick reply shortcuts has changed.
 *
 * @property shortcutIds The new list of identifiers of quick reply shortcuts.
 */
public class UpdateQuickReplyShortcuts public constructor(
    public val shortcutIds: IntArray = intArrayOf(),
) : Update() {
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
        other as UpdateQuickReplyShortcuts
        return other.shortcutIds.contentEquals(shortcutIds)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + shortcutIds.contentHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateQuickReplyShortcuts")
            append("(")
            append("shortcutIds=")
            shortcutIds
                .contentToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(shortcutIds: IntArray = this.shortcutIds): UpdateQuickReplyShortcuts {
        return UpdateQuickReplyShortcuts(
            shortcutIds = shortcutIds,
        )
    }
}
