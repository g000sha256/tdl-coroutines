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
import kotlin.Long
import kotlin.String

/**
 * A topic in a channel direct messages chat administered by the current user.
 *
 * @property directMessagesChatTopicId Unique identifier of the topic.
 */
public class MessageTopicDirectMessages public constructor(
    public val directMessagesChatTopicId: Long,
) : MessageTopic() {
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
        other as MessageTopicDirectMessages
        return other.directMessagesChatTopicId == directMessagesChatTopicId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + directMessagesChatTopicId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageTopicDirectMessages")
            append("(")
            append("directMessagesChatTopicId=")
            append(directMessagesChatTopicId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(directMessagesChatTopicId: Long = this.directMessagesChatTopicId): MessageTopicDirectMessages {
        return MessageTopicDirectMessages(
            directMessagesChatTopicId = directMessagesChatTopicId,
        )
    }
}
