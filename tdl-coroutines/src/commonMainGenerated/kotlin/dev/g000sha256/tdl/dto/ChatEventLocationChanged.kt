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
 * The supergroup location was changed.
 *
 * @property oldLocation Previous location; may be null.
 * @property newLocation New location; may be null.
 */
public class ChatEventLocationChanged public constructor(
    public val oldLocation: ChatLocation? = null,
    public val newLocation: ChatLocation? = null,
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
        other as ChatEventLocationChanged
        if (other.oldLocation != oldLocation) {
            return false
        }
        return other.newLocation == newLocation
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + oldLocation.hashCode()
        hashCode = 31 * hashCode + newLocation.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventLocationChanged")
            append("(")
            append("oldLocation=")
            append(oldLocation)
            append(", ")
            append("newLocation=")
            append(newLocation)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(oldLocation: ChatLocation? = this.oldLocation, newLocation: ChatLocation? = this.newLocation): ChatEventLocationChanged {
        return ChatEventLocationChanged(
            oldLocation = oldLocation,
            newLocation = newLocation,
        )
    }
}
