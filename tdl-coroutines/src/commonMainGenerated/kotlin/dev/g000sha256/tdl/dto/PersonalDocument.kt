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
 * A personal document containing some information about a user.
 *
 * @property files List of files containing the pages of the document.
 * @property translation List of files containing a certified English translation of the document.
 */
public class PersonalDocument public constructor(
    public val files: Array<DatedFile> = emptyArray(),
    public val translation: Array<DatedFile> = emptyArray(),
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
        other as PersonalDocument
        val filesEquals = other.files.contentDeepEquals(files)
        if (!filesEquals) {
            return false
        }
        return other.translation.contentDeepEquals(translation)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + files.contentDeepHashCode()
        hashCode = 31 * hashCode + translation.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PersonalDocument")
            append("(")
            append("files=")
            files
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("translation=")
            translation
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(files: Array<DatedFile> = this.files, translation: Array<DatedFile> = this.translation): PersonalDocument {
        return PersonalDocument(
            files = files,
            translation = translation,
        )
    }
}
