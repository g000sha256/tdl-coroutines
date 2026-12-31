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
 * An offer to buy a Telegram gift was accepted on the TON blockchain. The buyer received the NFT and the seller received the price.
 *
 * @property nft The NFT for which the offer was created; may be null if unknown.
 * @property isBuyer True, if the current user is the buyer of the NFT; otherwise, the current user is the seller of the NFT.
 * @property offerAddress Address of the smart contract of the offer on the TON blockchain; the same for all transactions related to the offer.
 * @property counterpartyAddress Address of the other party on the TON blockchain: the seller for the buyer and the buyer for the seller.
 * @property price The price of the NFT without the service fee and blockchain fees, in the smallest units of TON Grams.
 * @property serviceFeeAmount The service fee for the offer, in the smallest units of TON Grams.
 */
public class TonWalletTransactionTypeTelegramGiftOfferAcceptance public constructor(
    public val nft: TonNft? = null,
    public val isBuyer: Boolean,
    public val offerAddress: String,
    public val counterpartyAddress: String,
    public val price: Long,
    public val serviceFeeAmount: Long,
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
        other as TonWalletTransactionTypeTelegramGiftOfferAcceptance
        if (other.nft != nft) {
            return false
        }
        if (other.isBuyer != isBuyer) {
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
        return other.serviceFeeAmount == serviceFeeAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + nft.hashCode()
        hashCode = 31 * hashCode + isBuyer.hashCode()
        hashCode = 31 * hashCode + offerAddress.hashCode()
        hashCode = 31 * hashCode + counterpartyAddress.hashCode()
        hashCode = 31 * hashCode + price.hashCode()
        hashCode = 31 * hashCode + serviceFeeAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletTransactionTypeTelegramGiftOfferAcceptance")
            append("(")
            append("nft=")
            append(nft)
            append(", ")
            append("isBuyer=")
            append(isBuyer)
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
            append("serviceFeeAmount=")
            append(serviceFeeAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        nft: TonNft? = this.nft,
        isBuyer: Boolean = this.isBuyer,
        offerAddress: String = this.offerAddress,
        counterpartyAddress: String = this.counterpartyAddress,
        price: Long = this.price,
        serviceFeeAmount: Long = this.serviceFeeAmount,
    ): TonWalletTransactionTypeTelegramGiftOfferAcceptance {
        return TonWalletTransactionTypeTelegramGiftOfferAcceptance(
            nft = nft,
            isBuyer = isBuyer,
            offerAddress = offerAddress,
            counterpartyAddress = counterpartyAddress,
            price = price,
            serviceFeeAmount = serviceFeeAmount,
        )
    }
}
