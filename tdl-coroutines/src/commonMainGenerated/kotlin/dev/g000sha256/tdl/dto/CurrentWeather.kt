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
import kotlin.Double
import kotlin.Int
import kotlin.String

/**
 * Describes the current weather.
 *
 * @property temperature Temperature, in degrees Celsius.
 * @property emoji Emoji representing the weather.
 */
public class CurrentWeather public constructor(
    public val temperature: Double,
    public val emoji: String,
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
        other as CurrentWeather
        val temperatureEquals = other.temperature.compareTo(other = temperature) == 0
        if (!temperatureEquals) {
            return false
        }
        return other.emoji == emoji
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + temperature.hashCode()
        hashCode = 31 * hashCode + emoji.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CurrentWeather")
            append("(")
            append("temperature=")
            append(temperature)
            append(", ")
            append("emoji=")
            append(emoji)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(temperature: Double = this.temperature, emoji: String = this.emoji): CurrentWeather {
        return CurrentWeather(
            temperature = temperature,
            emoji = emoji,
        )
    }
}
