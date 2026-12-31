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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * A text with some changes highlighted.
 *
 * @property text The text.
 * @property entities Entities describing changes in the text. Entities don't mutually intersect with each other.
 */
public class DiffText public constructor(
    public val text: String,
    public val entities: Array<DiffEntity> = emptyArray(),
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
        other as DiffText
        if (other.text != text) {
            return false
        }
        return other.entities.contentDeepEquals(entities)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + entities.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("DiffText")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("entities=")
            entities
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(text: String = this.text, entities: Array<DiffEntity> = this.entities): DiffText {
        return DiffText(
            text = text,
            entities = entities,
        )
    }
}
