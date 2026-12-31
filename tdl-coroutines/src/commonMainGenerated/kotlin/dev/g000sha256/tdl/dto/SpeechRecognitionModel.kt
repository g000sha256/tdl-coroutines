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
 * Describes a model for on-device speech recognition.
 *
 * @property document The file with the model.
 * @property languageCodes IETF language tags of the languages supported by the model.
 * @property version The minimum version of the speech recognition library that supports the model.
 */
public class SpeechRecognitionModel public constructor(
    public val document: Document,
    public val languageCodes: Array<String> = emptyArray(),
    public val version: Int,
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
        other as SpeechRecognitionModel
        if (other.document != document) {
            return false
        }
        val languageCodesEquals = other.languageCodes.contentDeepEquals(languageCodes)
        if (!languageCodesEquals) {
            return false
        }
        return other.version == version
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + document.hashCode()
        hashCode = 31 * hashCode + languageCodes.contentDeepHashCode()
        hashCode = 31 * hashCode + version.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SpeechRecognitionModel")
            append("(")
            append("document=")
            append(document)
            append(", ")
            append("languageCodes=")
            languageCodes
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("version=")
            append(version)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        document: Document = this.document,
        languageCodes: Array<String> = this.languageCodes,
        version: Int = this.version,
    ): SpeechRecognitionModel {
        return SpeechRecognitionModel(
            document = document,
            languageCodes = languageCodes,
            version = version,
        )
    }
}
