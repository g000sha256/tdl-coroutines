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
 * An area pointing to a suggested reaction.
 *
 * @property reactionType Type of the reaction.
 * @property isDark True, if the reaction has a dark background.
 * @property isFlipped True, if the reaction corner is flipped.
 */
public class InputStoryAreaTypeSuggestedReaction public constructor(
    public val reactionType: ReactionType,
    public val isDark: Boolean,
    public val isFlipped: Boolean,
) : InputStoryAreaType() {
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
        other as InputStoryAreaTypeSuggestedReaction
        if (other.reactionType != reactionType) {
            return false
        }
        if (other.isDark != isDark) {
            return false
        }
        return other.isFlipped == isFlipped
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + reactionType.hashCode()
        hashCode = 31 * hashCode + isDark.hashCode()
        hashCode = 31 * hashCode + isFlipped.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputStoryAreaTypeSuggestedReaction")
            append("(")
            append("reactionType=")
            append(reactionType)
            append(", ")
            append("isDark=")
            append(isDark)
            append(", ")
            append("isFlipped=")
            append(isFlipped)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        reactionType: ReactionType = this.reactionType,
        isDark: Boolean = this.isDark,
        isFlipped: Boolean = this.isFlipped,
    ): InputStoryAreaTypeSuggestedReaction {
        return InputStoryAreaTypeSuggestedReaction(
            reactionType = reactionType,
            isDark = isDark,
            isFlipped = isFlipped,
        )
    }
}
