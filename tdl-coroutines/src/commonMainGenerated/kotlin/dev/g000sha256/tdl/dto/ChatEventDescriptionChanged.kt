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
 * The chat description was changed.
 *
 * @property oldDescription Previous chat description.
 * @property newDescription New chat description.
 */
public class ChatEventDescriptionChanged public constructor(
    public val oldDescription: String,
    public val newDescription: String,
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
        other as ChatEventDescriptionChanged
        if (other.oldDescription != oldDescription) {
            return false
        }
        return other.newDescription == newDescription
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + oldDescription.hashCode()
        hashCode = 31 * hashCode + newDescription.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventDescriptionChanged")
            append("(")
            append("oldDescription=")
            append(oldDescription)
            append(", ")
            append("newDescription=")
            append(newDescription)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(oldDescription: String = this.oldDescription, newDescription: String = this.newDescription): ChatEventDescriptionChanged {
        return ChatEventDescriptionChanged(
            oldDescription = oldDescription,
            newDescription = newDescription,
        )
    }
}
