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
 * Contains information about a transaction that must be sent from the TON wallet of the current user to send, accept, or cancel an on-chain gift purchase offer. Use sendTonWalletTransaction with regularTransactionData and gaslessTransactionData created from message and gaslessMessage respectively to send the transaction. Successful sending of the transaction doesn't mean that the operation was completed; the result of the operation must be checked in the corresponding messageUpgradedGiftOnChainPurchaseOffer message in the chat 777000.
 *
 * @property offerAddress Address of the smart contract of the offer on the TON blockchain.
 * @property expirationDate Point in time (Unix timestamp) when the offer will expire.
 * @property message The message that must be sent for a regular transfer.
 * @property gaslessMessage The message that must be sent for a gasless transfer; may be null if gasless transfer isn't available.
 * @property rentBudgetAmount The amount included in the message for rent of the offer smart contract, in the smallest units of TON Grams; 0 if none.
 * @property executionAllowanceAmount The amount included in the message for execution of the offer smart contract, in the smallest units of TON Grams; 0 if none.
 * @property forwardAmount The amount forwarded with the gift transfer on acceptance of the offer, in the smallest units of TON Grams; 0 if none.
 * @property fineAmount The expected fine for cancellation of the offer, in the smallest units of TON Grams; 0 if none. The final fine will be known after the cancellation is executed on the TON blockchain.
 */
public class GiftOnChainPurchaseOfferTransaction public constructor(
    public val offerAddress: String,
    public val expirationDate: Int,
    public val message: TonWalletMessage,
    public val gaslessMessage: TonWalletMessage? = null,
    public val rentBudgetAmount: Long,
    public val executionAllowanceAmount: Long,
    public val forwardAmount: Long,
    public val fineAmount: Long,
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
        other as GiftOnChainPurchaseOfferTransaction
        if (other.offerAddress != offerAddress) {
            return false
        }
        if (other.expirationDate != expirationDate) {
            return false
        }
        if (other.message != message) {
            return false
        }
        if (other.gaslessMessage != gaslessMessage) {
            return false
        }
        if (other.rentBudgetAmount != rentBudgetAmount) {
            return false
        }
        if (other.executionAllowanceAmount != executionAllowanceAmount) {
            return false
        }
        if (other.forwardAmount != forwardAmount) {
            return false
        }
        return other.fineAmount == fineAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + offerAddress.hashCode()
        hashCode = 31 * hashCode + expirationDate.hashCode()
        hashCode = 31 * hashCode + message.hashCode()
        hashCode = 31 * hashCode + gaslessMessage.hashCode()
        hashCode = 31 * hashCode + rentBudgetAmount.hashCode()
        hashCode = 31 * hashCode + executionAllowanceAmount.hashCode()
        hashCode = 31 * hashCode + forwardAmount.hashCode()
        hashCode = 31 * hashCode + fineAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiftOnChainPurchaseOfferTransaction")
            append("(")
            append("offerAddress=")
            append(offerAddress)
            append(", ")
            append("expirationDate=")
            append(expirationDate)
            append(", ")
            append("message=")
            append(message)
            append(", ")
            append("gaslessMessage=")
            append(gaslessMessage)
            append(", ")
            append("rentBudgetAmount=")
            append(rentBudgetAmount)
            append(", ")
            append("executionAllowanceAmount=")
            append(executionAllowanceAmount)
            append(", ")
            append("forwardAmount=")
            append(forwardAmount)
            append(", ")
            append("fineAmount=")
            append(fineAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        offerAddress: String = this.offerAddress,
        expirationDate: Int = this.expirationDate,
        message: TonWalletMessage = this.message,
        gaslessMessage: TonWalletMessage? = this.gaslessMessage,
        rentBudgetAmount: Long = this.rentBudgetAmount,
        executionAllowanceAmount: Long = this.executionAllowanceAmount,
        forwardAmount: Long = this.forwardAmount,
        fineAmount: Long = this.fineAmount,
    ): GiftOnChainPurchaseOfferTransaction {
        return GiftOnChainPurchaseOfferTransaction(
            offerAddress = offerAddress,
            expirationDate = expirationDate,
            message = message,
            gaslessMessage = gaslessMessage,
            rentBudgetAmount = rentBudgetAmount,
            executionAllowanceAmount = executionAllowanceAmount,
            forwardAmount = forwardAmount,
            fineAmount = fineAmount,
        )
    }
}
