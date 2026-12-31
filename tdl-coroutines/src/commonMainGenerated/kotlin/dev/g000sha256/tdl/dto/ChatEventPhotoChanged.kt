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
 * The chat photo was changed.
 *
 * @property oldPhoto Previous chat photo value; may be null.
 * @property newPhoto New chat photo value; may be null.
 */
public class ChatEventPhotoChanged public constructor(
    public val oldPhoto: ChatPhoto? = null,
    public val newPhoto: ChatPhoto? = null,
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
        other as ChatEventPhotoChanged
        if (other.oldPhoto != oldPhoto) {
            return false
        }
        return other.newPhoto == newPhoto
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + oldPhoto.hashCode()
        hashCode = 31 * hashCode + newPhoto.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventPhotoChanged")
            append("(")
            append("oldPhoto=")
            append(oldPhoto)
            append(", ")
            append("newPhoto=")
            append(newPhoto)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(oldPhoto: ChatPhoto? = this.oldPhoto, newPhoto: ChatPhoto? = this.newPhoto): ChatEventPhotoChanged {
        return ChatEventPhotoChanged(
            oldPhoto = oldPhoto,
            newPhoto = newPhoto,
        )
    }
}
