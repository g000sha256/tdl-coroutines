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
 * An area pointing to a location.
 *
 * @property location The location.
 * @property address Address of the location; pass null if unknown.
 */
public class InputStoryAreaTypeLocation public constructor(
    public val location: Location,
    public val address: LocationAddress? = null,
) : InputStoryAreaType() {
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
        other as InputStoryAreaTypeLocation
        if (other.location != location) {
            return false
        }
        return other.address == address
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + location.hashCode()
        hashCode = 31 * hashCode + address.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputStoryAreaTypeLocation")
            append("(")
            append("location=")
            append(location)
            append(", ")
            append("address=")
            append(address)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(location: Location = this.location, address: LocationAddress? = this.address): InputStoryAreaTypeLocation {
        return InputStoryAreaTypeLocation(
            location = location,
            address = address,
        )
    }
}
