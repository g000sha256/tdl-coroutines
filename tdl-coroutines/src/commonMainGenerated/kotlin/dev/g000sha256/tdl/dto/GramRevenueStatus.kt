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
import kotlin.Long
import kotlin.String

/**
 * Contains information about TON Grams earned by the current user.
 *
 * @property totalAmount Total amount earned, in the smallest units of TON Grams.
 * @property balanceAmount The amount that isn't withdrawn yet, in the smallest units of TON Grams.
 * @property availableAmount The amount that is available for withdrawal, in the smallest units of TON Grams.
 * @property withdrawalEnabled True, if Grams can be withdrawn.
 */
public class GramRevenueStatus public constructor(
    public val totalAmount: Long,
    public val balanceAmount: Long,
    public val availableAmount: Long,
    public val withdrawalEnabled: Boolean,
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
        other as GramRevenueStatus
        if (other.totalAmount != totalAmount) {
            return false
        }
        if (other.balanceAmount != balanceAmount) {
            return false
        }
        if (other.availableAmount != availableAmount) {
            return false
        }
        return other.withdrawalEnabled == withdrawalEnabled
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + totalAmount.hashCode()
        hashCode = 31 * hashCode + balanceAmount.hashCode()
        hashCode = 31 * hashCode + availableAmount.hashCode()
        hashCode = 31 * hashCode + withdrawalEnabled.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GramRevenueStatus")
            append("(")
            append("totalAmount=")
            append(totalAmount)
            append(", ")
            append("balanceAmount=")
            append(balanceAmount)
            append(", ")
            append("availableAmount=")
            append(availableAmount)
            append(", ")
            append("withdrawalEnabled=")
            append(withdrawalEnabled)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        totalAmount: Long = this.totalAmount,
        balanceAmount: Long = this.balanceAmount,
        availableAmount: Long = this.availableAmount,
        withdrawalEnabled: Boolean = this.withdrawalEnabled,
    ): GramRevenueStatus {
        return GramRevenueStatus(
            totalAmount = totalAmount,
            balanceAmount = balanceAmount,
            availableAmount = availableAmount,
            withdrawalEnabled = withdrawalEnabled,
        )
    }
}
