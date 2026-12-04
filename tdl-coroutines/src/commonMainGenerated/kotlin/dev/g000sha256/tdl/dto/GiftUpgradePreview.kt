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
 * Contains examples of possible upgraded gifts for the given regular gift.
 *
 * @property models Examples of possible models that can be chosen for the gift after upgrade.
 * @property symbols Examples of possible symbols that can be chosen for the gift after upgrade.
 * @property backdrops Examples of possible backdrops that can be chosen for the gift after upgrade.
 * @property prices Examples of price for gift upgrade from the maximum price to the minimum price.
 * @property nextPrices Next changes for the price for gift upgrade with more granularity than in prices.
 */
public class GiftUpgradePreview public constructor(
    public val models: List<UpgradedGiftModel>,
    public val symbols: List<UpgradedGiftSymbol>,
    public val backdrops: List<UpgradedGiftBackdrop>,
    public val prices: List<GiftUpgradePrice>,
    public val nextPrices: List<GiftUpgradePrice>,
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
        other as GiftUpgradePreview
        if (other.models != models) {
            return false
        }
        if (other.symbols != symbols) {
            return false
        }
        if (other.backdrops != backdrops) {
            return false
        }
        if (other.prices != prices) {
            return false
        }
        return other.nextPrices == nextPrices
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + models.hashCode()
        hashCode = 31 * hashCode + symbols.hashCode()
        hashCode = 31 * hashCode + backdrops.hashCode()
        hashCode = 31 * hashCode + prices.hashCode()
        hashCode = 31 * hashCode + nextPrices.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftUpgradePreview")
            append("(")
            append("models=")
            append(models)
            append(", ")
            append("symbols=")
            append(symbols)
            append(", ")
            append("backdrops=")
            append(backdrops)
            append(", ")
            append("prices=")
            append(prices)
            append(", ")
            append("nextPrices=")
            append(nextPrices)
            append(")")
        }
    }
}
