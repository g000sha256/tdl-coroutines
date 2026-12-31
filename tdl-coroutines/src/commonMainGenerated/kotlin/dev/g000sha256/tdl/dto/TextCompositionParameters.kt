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
 * Describes parameters of text composition with AI.
 *
 * @property translateToLanguageCode Language code to which the text will be translated; may be empty if none. See translateText.toLanguageCode for the list of supported values.
 * @property styleName Name of the style of the resulting text; may be empty if none. Handle updateTextCompositionStyles to get the list of supported styles.
 * @property addEmojis True, if emoji will be added to the text.
 * @property fixText True, if the text will be fixed in the same way as by fixTextWithAi.
 */
public class TextCompositionParameters public constructor(
    public val translateToLanguageCode: String,
    public val styleName: String,
    public val addEmojis: Boolean,
    public val fixText: Boolean,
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
        other as TextCompositionParameters
        if (other.translateToLanguageCode != translateToLanguageCode) {
            return false
        }
        if (other.styleName != styleName) {
            return false
        }
        if (other.addEmojis != addEmojis) {
            return false
        }
        return other.fixText == fixText
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + translateToLanguageCode.hashCode()
        hashCode = 31 * hashCode + styleName.hashCode()
        hashCode = 31 * hashCode + addEmojis.hashCode()
        hashCode = 31 * hashCode + fixText.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TextCompositionParameters")
            append("(")
            append("translateToLanguageCode=")
            append(translateToLanguageCode)
            append(", ")
            append("styleName=")
            append(styleName)
            append(", ")
            append("addEmojis=")
            append(addEmojis)
            append(", ")
            append("fixText=")
            append(fixText)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        translateToLanguageCode: String = this.translateToLanguageCode,
        styleName: String = this.styleName,
        addEmojis: Boolean = this.addEmojis,
        fixText: Boolean = this.fixText,
    ): TextCompositionParameters {
        return TextCompositionParameters(
            translateToLanguageCode = translateToLanguageCode,
            styleName = styleName,
            addEmojis = addEmojis,
            fixText = fixText,
        )
    }
}
