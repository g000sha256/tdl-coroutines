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
 * Describes a user profile photo.
 *
 * @property id Photo identifier; 0 for an empty photo. Can be used to find a photo in a list of user profile photos.
 * @property small A small (160x160) user profile photo. The file can be downloaded only before the photo is changed.
 * @property big A big (640x640) user profile photo. The file can be downloaded only before the photo is changed.
 * @property minithumbnail User profile photo minithumbnail; may be null.
 * @property hasAnimation True, if the photo has an animated variant.
 * @property isPersonal True, if the photo is visible only to the current user.
 */
public class ProfilePhoto public constructor(
    public val id: Long,
    public val small: File,
    public val big: File,
    public val minithumbnail: Minithumbnail? = null,
    public val hasAnimation: Boolean,
    public val isPersonal: Boolean,
) {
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
        other as ProfilePhoto
        if (other.id != id) {
            return false
        }
        if (other.small != small) {
            return false
        }
        if (other.big != big) {
            return false
        }
        if (other.minithumbnail != minithumbnail) {
            return false
        }
        if (other.hasAnimation != hasAnimation) {
            return false
        }
        return other.isPersonal == isPersonal
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + small.hashCode()
        hashCode = 31 * hashCode + big.hashCode()
        hashCode = 31 * hashCode + minithumbnail.hashCode()
        hashCode = 31 * hashCode + hasAnimation.hashCode()
        hashCode = 31 * hashCode + isPersonal.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ProfilePhoto")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("small=")
            append(small)
            append(", ")
            append("big=")
            append(big)
            append(", ")
            append("minithumbnail=")
            append(minithumbnail)
            append(", ")
            append("hasAnimation=")
            append(hasAnimation)
            append(", ")
            append("isPersonal=")
            append(isPersonal)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        small: File = this.small,
        big: File = this.big,
        minithumbnail: Minithumbnail? = this.minithumbnail,
        hasAnimation: Boolean = this.hasAnimation,
        isPersonal: Boolean = this.isPersonal,
    ): ProfilePhoto {
        return ProfilePhoto(
            id = id,
            small = small,
            big = big,
            minithumbnail = minithumbnail,
            hasAnimation = hasAnimation,
            isPersonal = isPersonal,
        )
    }
}
