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
 * Describes a chat theme based on an upgraded gift.
 *
 * @property gift The gift.
 * @property lightSettings Theme settings for a light chat theme.
 * @property darkSettings Theme settings for a dark chat theme.
 */
public class GiftChatTheme public constructor(
    public val gift: UpgradedGift,
    public val lightSettings: ThemeSettings,
    public val darkSettings: ThemeSettings,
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
        other as GiftChatTheme
        if (other.gift != gift) {
            return false
        }
        if (other.lightSettings != lightSettings) {
            return false
        }
        return other.darkSettings == darkSettings
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + gift.hashCode()
        hashCode = 31 * hashCode + lightSettings.hashCode()
        hashCode = 31 * hashCode + darkSettings.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftChatTheme")
            append("(")
            append("gift=")
            append(gift)
            append(", ")
            append("lightSettings=")
            append(lightSettings)
            append(", ")
            append("darkSettings=")
            append(darkSettings)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        gift: UpgradedGift = this.gift,
        lightSettings: ThemeSettings = this.lightSettings,
        darkSettings: ThemeSettings = this.darkSettings,
    ): GiftChatTheme {
        return GiftChatTheme(
            gift = gift,
            lightSettings = lightSettings,
            darkSettings = darkSettings,
        )
    }
}
