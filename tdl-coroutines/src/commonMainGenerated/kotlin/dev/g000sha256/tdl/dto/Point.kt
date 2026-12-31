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
import kotlin.Double
import kotlin.Int
import kotlin.String

/**
 * A point on a Cartesian plane.
 *
 * @property x The point's first coordinate.
 * @property y The point's second coordinate.
 */
public class Point public constructor(
    public val x: Double,
    public val y: Double,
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
        other as Point
        val xEquals = other.x.compareTo(other = x) == 0
        if (!xEquals) {
            return false
        }
        return other.y.compareTo(other = y) == 0
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + x.hashCode()
        hashCode = 31 * hashCode + y.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Point")
            append("(")
            append("x=")
            append(x)
            append(", ")
            append("y=")
            append(y)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(x: Double = this.x, y: Double = this.y): Point {
        return Point(
            x = x,
            y = y,
        )
    }
}
