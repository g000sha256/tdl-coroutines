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
 * A supergroup has been created from a basic group.
 *
 * @property title Title of the newly created supergroup.
 * @property basicGroupId The identifier of the original basic group.
 */
public class MessageChatUpgradeFrom public constructor(
    public val title: String,
    public val basicGroupId: Long,
) : MessageContent() {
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
        other as MessageChatUpgradeFrom
        if (other.title != title) {
            return false
        }
        return other.basicGroupId == basicGroupId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + basicGroupId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageChatUpgradeFrom")
            append("(")
            append("title=")
            append(title)
            append(", ")
            append("basicGroupId=")
            append(basicGroupId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(title: String = this.title, basicGroupId: Long = this.basicGroupId): MessageChatUpgradeFrom {
        return MessageChatUpgradeFrom(
            title = title,
            basicGroupId = basicGroupId,
        )
    }
}
