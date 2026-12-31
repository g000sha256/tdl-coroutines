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
 * A text fixed using fixTextWithAi.
 *
 * @property text The resulting text.
 * @property diffText Changes made to the original text.
 */
public class FixedText public constructor(
    public val text: FormattedText,
    public val diffText: DiffText,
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
        other as FixedText
        if (other.text != text) {
            return false
        }
        return other.diffText == diffText
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + diffText.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("FixedText")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("diffText=")
            append(diffText)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(text: FormattedText = this.text, diffText: DiffText = this.diffText): FixedText {
        return FixedText(
            text = text,
            diffText = diffText,
        )
    }
}
