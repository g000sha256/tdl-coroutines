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
import kotlin.collections.List

/**
 * A personal document to be saved to Telegram Passport.
 *
 * @property files List of files containing the pages of the document.
 * @property translation List of files containing a certified English translation of the document.
 */
public class InputPersonalDocument public constructor(
    public val files: List<InputFile>,
    public val translation: List<InputFile>,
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
        other as InputPersonalDocument
        if (other.files != files) {
            return false
        }
        return other.translation == translation
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + files.hashCode()
        hashCode = 31 * hashCode + translation.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputPersonalDocument")
            append("(")
            append("files=")
            append(files)
            append(", ")
            append("translation=")
            append(translation)
            append(")")
        }
    }
}
