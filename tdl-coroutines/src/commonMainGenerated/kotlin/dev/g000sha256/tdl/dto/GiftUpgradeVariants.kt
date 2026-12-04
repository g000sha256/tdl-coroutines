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
 * Contains all possible variants of upgraded gifts for the given regular gift.
 *
 * @property models Models that can be chosen for the gift after upgrade.
 * @property symbols Symbols that can be chosen for the gift after upgrade.
 * @property backdrops Backdrops that can be chosen for the gift after upgrade.
 */
public class GiftUpgradeVariants public constructor(
    public val models: List<UpgradedGiftModel>,
    public val symbols: List<UpgradedGiftSymbol>,
    public val backdrops: List<UpgradedGiftBackdrop>,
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
        other as GiftUpgradeVariants
        if (other.models != models) {
            return false
        }
        if (other.symbols != symbols) {
            return false
        }
        return other.backdrops == backdrops
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + models.hashCode()
        hashCode = 31 * hashCode + symbols.hashCode()
        hashCode = 31 * hashCode + backdrops.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftUpgradeVariants")
            append("(")
            append("models=")
            append(models)
            append(", ")
            append("symbols=")
            append(symbols)
            append(", ")
            append("backdrops=")
            append(backdrops)
            append(")")
        }
    }
}
