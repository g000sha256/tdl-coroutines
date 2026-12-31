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
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * Contains information about staking of TON Grams from the TON wallet of the current user.
 *
 * @property isHalted True, if staking is temporarily halted; all staking operations are unavailable.
 * @property areDepositsClosed True, if new deposits aren't accepted; staked TON Grams can still be withdrawn.
 * @property annualRate Estimated annual rate of return for the current staking round as a fraction; for example, 0.114 means 11.4% per year. The rate isn't guaranteed.
 * @property stakedAmount The current value of staked TON Grams, in the smallest units of TON Grams; grows automatically as staking rewards are received.
 * @property availableAmount The part of stakedAmount that can be withdrawn immediately, in the smallest units of TON Grams.
 * @property pendingAmount The amount that will be automatically received after the end of the current staking round, in the smallest units of TON Grams.
 * @property roundCloseDate Point in time (Unix timestamp) when the current staking round ends.
 * @property expectedDailyProfitAmount Expected profit from the current staking position in a day at the current rate, in the smallest units of TON Grams; -1 if unknown.
 * @property expectedMonthlyProfitAmount Expected profit from the current staking position in 30 days at the current rate, in the smallest units of TON Grams; -1 if unknown.
 * @property totalProfitAmount Total profit received from staking for all time, including the current position and the pending amount, in the smallest units of TON Grams; -1 if unknown.
 */
public class TonWalletStakingInfo public constructor(
    public val isHalted: Boolean,
    public val areDepositsClosed: Boolean,
    public val annualRate: Double,
    public val stakedAmount: Long,
    public val availableAmount: Long,
    public val pendingAmount: Long,
    public val roundCloseDate: Int,
    public val expectedDailyProfitAmount: Long,
    public val expectedMonthlyProfitAmount: Long,
    public val totalProfitAmount: Long,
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
        other as TonWalletStakingInfo
        if (other.isHalted != isHalted) {
            return false
        }
        if (other.areDepositsClosed != areDepositsClosed) {
            return false
        }
        val annualRateEquals = other.annualRate.compareTo(other = annualRate) == 0
        if (!annualRateEquals) {
            return false
        }
        if (other.stakedAmount != stakedAmount) {
            return false
        }
        if (other.availableAmount != availableAmount) {
            return false
        }
        if (other.pendingAmount != pendingAmount) {
            return false
        }
        if (other.roundCloseDate != roundCloseDate) {
            return false
        }
        if (other.expectedDailyProfitAmount != expectedDailyProfitAmount) {
            return false
        }
        if (other.expectedMonthlyProfitAmount != expectedMonthlyProfitAmount) {
            return false
        }
        return other.totalProfitAmount == totalProfitAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + isHalted.hashCode()
        hashCode = 31 * hashCode + areDepositsClosed.hashCode()
        hashCode = 31 * hashCode + annualRate.hashCode()
        hashCode = 31 * hashCode + stakedAmount.hashCode()
        hashCode = 31 * hashCode + availableAmount.hashCode()
        hashCode = 31 * hashCode + pendingAmount.hashCode()
        hashCode = 31 * hashCode + roundCloseDate.hashCode()
        hashCode = 31 * hashCode + expectedDailyProfitAmount.hashCode()
        hashCode = 31 * hashCode + expectedMonthlyProfitAmount.hashCode()
        hashCode = 31 * hashCode + totalProfitAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletStakingInfo")
            append("(")
            append("isHalted=")
            append(isHalted)
            append(", ")
            append("areDepositsClosed=")
            append(areDepositsClosed)
            append(", ")
            append("annualRate=")
            append(annualRate)
            append(", ")
            append("stakedAmount=")
            append(stakedAmount)
            append(", ")
            append("availableAmount=")
            append(availableAmount)
            append(", ")
            append("pendingAmount=")
            append(pendingAmount)
            append(", ")
            append("roundCloseDate=")
            append(roundCloseDate)
            append(", ")
            append("expectedDailyProfitAmount=")
            append(expectedDailyProfitAmount)
            append(", ")
            append("expectedMonthlyProfitAmount=")
            append(expectedMonthlyProfitAmount)
            append(", ")
            append("totalProfitAmount=")
            append(totalProfitAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        isHalted: Boolean = this.isHalted,
        areDepositsClosed: Boolean = this.areDepositsClosed,
        annualRate: Double = this.annualRate,
        stakedAmount: Long = this.stakedAmount,
        availableAmount: Long = this.availableAmount,
        pendingAmount: Long = this.pendingAmount,
        roundCloseDate: Int = this.roundCloseDate,
        expectedDailyProfitAmount: Long = this.expectedDailyProfitAmount,
        expectedMonthlyProfitAmount: Long = this.expectedMonthlyProfitAmount,
        totalProfitAmount: Long = this.totalProfitAmount,
    ): TonWalletStakingInfo {
        return TonWalletStakingInfo(
            isHalted = isHalted,
            areDepositsClosed = areDepositsClosed,
            annualRate = annualRate,
            stakedAmount = stakedAmount,
            availableAmount = availableAmount,
            pendingAmount = pendingAmount,
            roundCloseDate = roundCloseDate,
            expectedDailyProfitAmount = expectedDailyProfitAmount,
            expectedMonthlyProfitAmount = expectedMonthlyProfitAmount,
            totalProfitAmount = totalProfitAmount,
        )
    }
}
