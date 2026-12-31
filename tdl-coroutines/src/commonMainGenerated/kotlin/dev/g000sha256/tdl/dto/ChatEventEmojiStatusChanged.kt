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
 * The chat emoji status was changed.
 *
 * @property oldEmojiStatus Previous emoji status; may be null if none.
 * @property newEmojiStatus New emoji status; may be null if none.
 */
public class ChatEventEmojiStatusChanged public constructor(
    public val oldEmojiStatus: EmojiStatus? = null,
    public val newEmojiStatus: EmojiStatus? = null,
) : ChatEventAction() {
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
        other as ChatEventEmojiStatusChanged
        if (other.oldEmojiStatus != oldEmojiStatus) {
            return false
        }
        return other.newEmojiStatus == newEmojiStatus
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + oldEmojiStatus.hashCode()
        hashCode = 31 * hashCode + newEmojiStatus.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventEmojiStatusChanged")
            append("(")
            append("oldEmojiStatus=")
            append(oldEmojiStatus)
            append(", ")
            append("newEmojiStatus=")
            append(newEmojiStatus)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(oldEmojiStatus: EmojiStatus? = this.oldEmojiStatus, newEmojiStatus: EmojiStatus? = this.newEmojiStatus): ChatEventEmojiStatusChanged {
        return ChatEventEmojiStatusChanged(
            oldEmojiStatus = oldEmojiStatus,
            newEmojiStatus = newEmojiStatus,
        )
    }
}
