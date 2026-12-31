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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * Contains information about Telegram Passport elements and corresponding errors.
 *
 * @property elements Telegram Passport elements.
 * @property errors Errors in the elements that are already available.
 */
public class PassportElementsWithErrors public constructor(
    public val elements: Array<PassportElement> = emptyArray(),
    public val errors: Array<PassportElementError> = emptyArray(),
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
        other as PassportElementsWithErrors
        val elementsEquals = other.elements.contentDeepEquals(elements)
        if (!elementsEquals) {
            return false
        }
        return other.errors.contentDeepEquals(errors)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + elements.contentDeepHashCode()
        hashCode = 31 * hashCode + errors.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PassportElementsWithErrors")
            append("(")
            append("elements=")
            elements
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("errors=")
            errors
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(elements: Array<PassportElement> = this.elements, errors: Array<PassportElementError> = this.errors): PassportElementsWithErrors {
        return PassportElementsWithErrors(
            elements = elements,
            errors = errors,
        )
    }
}
