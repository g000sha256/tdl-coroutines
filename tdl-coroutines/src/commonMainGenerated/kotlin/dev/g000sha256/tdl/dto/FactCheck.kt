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
 * Describes a fact-check added to the message by an independent checker.
 *
 * @property text Text of the fact-check.
 * @property countryCode A two-letter ISO 3166-1 alpha-2 country code of the country for which the fact-check is shown.
 */
public class FactCheck public constructor(
    public val text: FormattedText,
    public val countryCode: String,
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
        other as FactCheck
        if (other.text != text) {
            return false
        }
        return other.countryCode == countryCode
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + countryCode.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("FactCheck")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("countryCode=")
            append(countryCode)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(text: FormattedText = this.text, countryCode: String = this.countryCode): FactCheck {
        return FactCheck(
            text = text,
            countryCode = countryCode,
        )
    }
}
