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
 * Contains a list of media previews of a bot for the given language and the list of languages for which the bot has dedicated previews.
 *
 * @property previews List of media previews.
 * @property languageCodes List of language codes for which the bot has dedicated previews.
 */
public class BotMediaPreviewInfo public constructor(
    public val previews: List<BotMediaPreview>,
    public val languageCodes: List<String>,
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
        other as BotMediaPreviewInfo
        if (other.previews != previews) {
            return false
        }
        return other.languageCodes == languageCodes
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + previews.hashCode()
        hashCode = 31 * hashCode + languageCodes.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("BotMediaPreviewInfo")
            append("(")
            append("previews=")
            append(previews)
            append(", ")
            append("languageCodes=")
            append(languageCodes)
            append(")")
        }
    }
}
