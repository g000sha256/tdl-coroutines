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
 * An offer to buy a Telegram gift was canceled by the buyer on the TON blockchain.
 *
 * @property nft The NFT for which the offer was created; may be null if unknown.
 * @property offerAddress Address of the smart contract of the offer on the TON blockchain; the same for all transactions related to the offer.
 * @property counterpartyAddress Address of the seller on the TON blockchain; may be empty if unknown.
 * @property price The offered price for the NFT without the service fee and blockchain fees, in the smallest units of TON Grams; 0 if unknown.
 * @property refundAmount The amount returned to the buyer, in the smallest units of TON Grams.
 * @property fineAmount The fine for the cancellation of the offer, in the smallest units of TON Grams; -1 if unknown.
 */
public class TonWalletTransactionTypeTelegramGiftOfferCancellation public constructor(
    public val nft: TonNft? = null,
    public val offerAddress: String,
    public val counterpartyAddress: String,
    public val price: Long,
    public val refundAmount: Long,
    public val fineAmount: Long,
) : TonWalletTransactionType() {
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
        other as TonWalletTransactionTypeTelegramGiftOfferCancellation
        if (other.nft != nft) {
            return false
        }
        if (other.offerAddress != offerAddress) {
            return false
        }
        if (other.counterpartyAddress != counterpartyAddress) {
            return false
        }
        if (other.price != price) {
            return false
        }
        if (other.refundAmount != refundAmount) {
            return false
        }
        return other.fineAmount == fineAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + nft.hashCode()
        hashCode = 31 * hashCode + offerAddress.hashCode()
        hashCode = 31 * hashCode + counterpartyAddress.hashCode()
        hashCode = 31 * hashCode + price.hashCode()
        hashCode = 31 * hashCode + refundAmount.hashCode()
        hashCode = 31 * hashCode + fineAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletTransactionTypeTelegramGiftOfferCancellation")
            append("(")
            append("nft=")
            append(nft)
            append(", ")
            append("offerAddress=")
            append(offerAddress)
            append(", ")
            append("counterpartyAddress=")
            append(counterpartyAddress)
            append(", ")
            append("price=")
            append(price)
            append(", ")
            append("refundAmount=")
            append(refundAmount)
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
        nft: TonNft? = this.nft,
        offerAddress: String = this.offerAddress,
        counterpartyAddress: String = this.counterpartyAddress,
        price: Long = this.price,
        refundAmount: Long = this.refundAmount,
        fineAmount: Long = this.fineAmount,
    ): TonWalletTransactionTypeTelegramGiftOfferCancellation {
        return TonWalletTransactionTypeTelegramGiftOfferCancellation(
            nft = nft,
            offerAddress = offerAddress,
            counterpartyAddress = counterpartyAddress,
            price = price,
            refundAmount = refundAmount,
            fineAmount = fineAmount,
        )
    }
}
