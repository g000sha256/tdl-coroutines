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
 * Describes theme settings.
 *
 * @property baseTheme Base theme for this theme.
 * @property accentColor Theme accent color in ARGB format.
 * @property background The background to be used in chats; may be null.
 * @property outgoingMessageFill The fill to be used as a background for outgoing messages; may be null if the fill from the base theme must be used instead.
 * @property animateOutgoingMessageFill If true, the freeform gradient fill needs to be animated on every sent message.
 * @property hasOutgoingMessageAccentColor True, if there is a chosen accent color for outgoing messages; otherwise, the color must be deduced from other theme settings.
 * @property outgoingMessageAccentColor Accent color of outgoing messages in ARGB format; must be ignored if hasOutgoingMessageAccentColor is false.
 */
public class ThemeSettings public constructor(
    public val baseTheme: BuiltInTheme,
    public val accentColor: Int,
    public val background: Background? = null,
    public val outgoingMessageFill: BackgroundFill? = null,
    public val animateOutgoingMessageFill: Boolean,
    public val hasOutgoingMessageAccentColor: Boolean,
    public val outgoingMessageAccentColor: Int,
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
        other as ThemeSettings
        if (other.baseTheme != baseTheme) {
            return false
        }
        if (other.accentColor != accentColor) {
            return false
        }
        if (other.background != background) {
            return false
        }
        if (other.outgoingMessageFill != outgoingMessageFill) {
            return false
        }
        if (other.animateOutgoingMessageFill != animateOutgoingMessageFill) {
            return false
        }
        if (other.hasOutgoingMessageAccentColor != hasOutgoingMessageAccentColor) {
            return false
        }
        return other.outgoingMessageAccentColor == outgoingMessageAccentColor
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + baseTheme.hashCode()
        hashCode = 31 * hashCode + accentColor.hashCode()
        hashCode = 31 * hashCode + background.hashCode()
        hashCode = 31 * hashCode + outgoingMessageFill.hashCode()
        hashCode = 31 * hashCode + animateOutgoingMessageFill.hashCode()
        hashCode = 31 * hashCode + hasOutgoingMessageAccentColor.hashCode()
        hashCode = 31 * hashCode + outgoingMessageAccentColor.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ThemeSettings")
            append("(")
            append("baseTheme=")
            append(baseTheme)
            append(", ")
            append("accentColor=")
            append(accentColor)
            append(", ")
            append("background=")
            append(background)
            append(", ")
            append("outgoingMessageFill=")
            append(outgoingMessageFill)
            append(", ")
            append("animateOutgoingMessageFill=")
            append(animateOutgoingMessageFill)
            append(", ")
            append("hasOutgoingMessageAccentColor=")
            append(hasOutgoingMessageAccentColor)
            append(", ")
            append("outgoingMessageAccentColor=")
            append(outgoingMessageAccentColor)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        baseTheme: BuiltInTheme = this.baseTheme,
        accentColor: Int = this.accentColor,
        background: Background? = this.background,
        outgoingMessageFill: BackgroundFill? = this.outgoingMessageFill,
        animateOutgoingMessageFill: Boolean = this.animateOutgoingMessageFill,
        hasOutgoingMessageAccentColor: Boolean = this.hasOutgoingMessageAccentColor,
        outgoingMessageAccentColor: Int = this.outgoingMessageAccentColor,
    ): ThemeSettings {
        return ThemeSettings(
            baseTheme = baseTheme,
            accentColor = accentColor,
            background = background,
            outgoingMessageFill = outgoingMessageFill,
            animateOutgoingMessageFill = animateOutgoingMessageFill,
            hasOutgoingMessageAccentColor = hasOutgoingMessageAccentColor,
            outgoingMessageAccentColor = outgoingMessageAccentColor,
        )
    }
}
