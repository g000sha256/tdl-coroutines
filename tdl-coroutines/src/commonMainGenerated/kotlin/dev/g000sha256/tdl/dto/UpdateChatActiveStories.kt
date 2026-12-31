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
 * The list of active stories posted by a specific chat has changed.
 *
 * @property activeStories The new list of active stories.
 */
public class UpdateChatActiveStories public constructor(
    public val activeStories: ChatActiveStories,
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
        other as UpdateChatActiveStories
        return other.activeStories == activeStories
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + activeStories.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateChatActiveStories")
            append("(")
            append("activeStories=")
            append(activeStories)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(activeStories: ChatActiveStories = this.activeStories): UpdateChatActiveStories {
        return UpdateChatActiveStories(
            activeStories = activeStories,
        )
    }
}
