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
 * Basic information about a quick reply shortcut has changed. This update is guaranteed to come before the quick shortcut name is returned to the application.
 *
 * @property shortcut New data about the shortcut.
 */
public class UpdateQuickReplyShortcut public constructor(
    public val shortcut: QuickReplyShortcut,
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
        other as UpdateQuickReplyShortcut
        return other.shortcut == shortcut
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + shortcut.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateQuickReplyShortcut")
            append("(")
            append("shortcut=")
            append(shortcut)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(shortcut: QuickReplyShortcut = this.shortcut): UpdateQuickReplyShortcut {
        return UpdateQuickReplyShortcut(
            shortcut = shortcut,
        )
    }
}
