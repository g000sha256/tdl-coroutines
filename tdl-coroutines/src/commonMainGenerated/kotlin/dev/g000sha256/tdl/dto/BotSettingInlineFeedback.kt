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
 * A setting for managing the share of chosen inline query results that are received by the bot in updateNewChosenInlineResult.
 *
 * @property shareDenominator Denominator of the share of chosen inline query results that are received by the bot; the bot receives 1 out of shareDenominator chosen results. Must be one of 1, 10, 100, or 1000; pass 0 to stop receiving chosen inline query results.
 */
public class BotSettingInlineFeedback public constructor(
    public val shareDenominator: Int,
) : BotSetting() {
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
        other as BotSettingInlineFeedback
        return other.shareDenominator == shareDenominator
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + shareDenominator.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("BotSettingInlineFeedback")
            append("(")
            append("shareDenominator=")
            append(shareDenominator)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(shareDenominator: Int = this.shareDenominator): BotSettingInlineFeedback {
        return BotSettingInlineFeedback(
            shareDenominator = shareDenominator,
        )
    }
}
