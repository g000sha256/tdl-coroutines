/*
 * Copyright 2026 Georgii Ippolitov (g000sha256)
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
 * The chat hasProtectedContent setting was requested to be disabled.
 *
 * @property isExpired True, if the request has expired.
 */
public class MessageChatHasProtectedContentDisableRequested public constructor(
    public val isExpired: Boolean,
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
        other as MessageChatHasProtectedContentDisableRequested
        return other.isExpired == isExpired
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + isExpired.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageChatHasProtectedContentDisableRequested")
            append("(")
            append("isExpired=")
            append(isExpired)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(isExpired: Boolean = this.isExpired): MessageChatHasProtectedContentDisableRequested {
        return MessageChatHasProtectedContentDisableRequested(
            isExpired = isExpired,
        )
    }
}
