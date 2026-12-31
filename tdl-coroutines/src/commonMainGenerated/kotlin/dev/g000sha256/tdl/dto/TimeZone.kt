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
 * Describes a time zone.
 *
 * @property id Unique time zone identifier.
 * @property name Time zone name.
 * @property utcTimeOffset Current UTC time offset for the time zone.
 */
public class TimeZone public constructor(
    public val id: String,
    public val name: String,
    public val utcTimeOffset: Int,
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
        other as TimeZone
        if (other.id != id) {
            return false
        }
        if (other.name != name) {
            return false
        }
        return other.utcTimeOffset == utcTimeOffset
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + utcTimeOffset.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TimeZone")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("name=")
            append(name)
            append(", ")
            append("utcTimeOffset=")
            append(utcTimeOffset)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: String = this.id,
        name: String = this.name,
        utcTimeOffset: Int = this.utcTimeOffset,
    ): TimeZone {
        return TimeZone(
            id = id,
            name = name,
            utcTimeOffset = utcTimeOffset,
        )
    }
}
