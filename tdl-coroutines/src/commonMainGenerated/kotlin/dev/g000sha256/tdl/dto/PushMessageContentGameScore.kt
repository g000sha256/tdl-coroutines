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
 * A new high score was achieved in a game.
 *
 * @property title Game title; empty for a pinned message.
 * @property score New score; 0 for a pinned message.
 * @property isPinned True, if the message is a pinned message with the specified content.
 */
public class PushMessageContentGameScore public constructor(
    public val title: String,
    public val score: Int,
    public val isPinned: Boolean,
) : PushMessageContent() {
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
        other as PushMessageContentGameScore
        if (other.title != title) {
            return false
        }
        if (other.score != score) {
            return false
        }
        return other.isPinned == isPinned
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + score.hashCode()
        hashCode = 31 * hashCode + isPinned.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PushMessageContentGameScore")
            append("(")
            append("title=")
            append(title)
            append(", ")
            append("score=")
            append(score)
            append(", ")
            append("isPinned=")
            append(isPinned)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        title: String = this.title,
        score: Int = this.score,
        isPinned: Boolean = this.isPinned,
    ): PushMessageContentGameScore {
        return PushMessageContentGameScore(
            title = title,
            score = score,
            isPinned = isPinned,
        )
    }
}
