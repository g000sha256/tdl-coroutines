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
 * A pinned forum topic was changed.
 *
 * @property oldTopicInfo Information about the old pinned topic; may be null.
 * @property newTopicInfo Information about the new pinned topic; may be null.
 */
public class ChatEventForumTopicPinned public constructor(
    public val oldTopicInfo: ForumTopicInfo? = null,
    public val newTopicInfo: ForumTopicInfo? = null,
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
        other as ChatEventForumTopicPinned
        if (other.oldTopicInfo != oldTopicInfo) {
            return false
        }
        return other.newTopicInfo == newTopicInfo
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + oldTopicInfo.hashCode()
        hashCode = 31 * hashCode + newTopicInfo.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventForumTopicPinned")
            append("(")
            append("oldTopicInfo=")
            append(oldTopicInfo)
            append(", ")
            append("newTopicInfo=")
            append(newTopicInfo)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(oldTopicInfo: ForumTopicInfo? = this.oldTopicInfo, newTopicInfo: ForumTopicInfo? = this.newTopicInfo): ChatEventForumTopicPinned {
        return ChatEventForumTopicPinned(
            oldTopicInfo = oldTopicInfo,
            newTopicInfo = newTopicInfo,
        )
    }
}
