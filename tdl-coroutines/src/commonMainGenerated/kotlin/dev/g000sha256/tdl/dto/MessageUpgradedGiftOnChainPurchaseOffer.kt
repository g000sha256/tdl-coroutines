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
 * An on-chain offer to purchase an upgraded gift was sent or received.
 *
 * @property gift The gift.
 * @property isBuyer True, if the offer was sent by the current user; otherwise, the offer was received by the current user as the owner of the gift.
 * @property state State of the offer.
 * @property offerAddress Address of the smart contract of the offer on the TON blockchain; can be used to match TON wallet transactions related to the offer.
 * @property gramAmount The price offered for the gift, in the smallest units of TON Grams; the owner of the gift receives the full price if the offer is accepted.
 * @property feeBasisPoints The fee paid by the buyer in addition to the price, in basis points; 1 basis point is 0.01%.
 * @property expirationDate Point in time (Unix timestamp) when the offer will expire or has expired.
 * @property offerMessageId Identifier of the message with the offer if this message was received after the offer has ended; otherwise, 0. May be an identifier of a deleted message.
 */
public class MessageUpgradedGiftOnChainPurchaseOffer public constructor(
    public val gift: UpgradedGift,
    public val isBuyer: Boolean,
    public val state: GiftOnChainPurchaseOfferState,
    public val offerAddress: String,
    public val gramAmount: Long,
    public val feeBasisPoints: Int,
    public val expirationDate: Int,
    public val offerMessageId: Long,
) : MessageContent() {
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
        other as MessageUpgradedGiftOnChainPurchaseOffer
        if (other.gift != gift) {
            return false
        }
        if (other.isBuyer != isBuyer) {
            return false
        }
        if (other.state != state) {
            return false
        }
        if (other.offerAddress != offerAddress) {
            return false
        }
        if (other.gramAmount != gramAmount) {
            return false
        }
        if (other.feeBasisPoints != feeBasisPoints) {
            return false
        }
        if (other.expirationDate != expirationDate) {
            return false
        }
        return other.offerMessageId == offerMessageId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + gift.hashCode()
        hashCode = 31 * hashCode + isBuyer.hashCode()
        hashCode = 31 * hashCode + state.hashCode()
        hashCode = 31 * hashCode + offerAddress.hashCode()
        hashCode = 31 * hashCode + gramAmount.hashCode()
        hashCode = 31 * hashCode + feeBasisPoints.hashCode()
        hashCode = 31 * hashCode + expirationDate.hashCode()
        hashCode = 31 * hashCode + offerMessageId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageUpgradedGiftOnChainPurchaseOffer")
            append("(")
            append("gift=")
            append(gift)
            append(", ")
            append("isBuyer=")
            append(isBuyer)
            append(", ")
            append("state=")
            append(state)
            append(", ")
            append("offerAddress=")
            append(offerAddress)
            append(", ")
            append("gramAmount=")
            append(gramAmount)
            append(", ")
            append("feeBasisPoints=")
            append(feeBasisPoints)
            append(", ")
            append("expirationDate=")
            append(expirationDate)
            append(", ")
            append("offerMessageId=")
            append(offerMessageId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        gift: UpgradedGift = this.gift,
        isBuyer: Boolean = this.isBuyer,
        state: GiftOnChainPurchaseOfferState = this.state,
        offerAddress: String = this.offerAddress,
        gramAmount: Long = this.gramAmount,
        feeBasisPoints: Int = this.feeBasisPoints,
        expirationDate: Int = this.expirationDate,
        offerMessageId: Long = this.offerMessageId,
    ): MessageUpgradedGiftOnChainPurchaseOffer {
        return MessageUpgradedGiftOnChainPurchaseOffer(
            gift = gift,
            isBuyer = isBuyer,
            state = state,
            offerAddress = offerAddress,
            gramAmount = gramAmount,
            feeBasisPoints = feeBasisPoints,
            expirationDate = expirationDate,
            offerMessageId = offerMessageId,
        )
    }
}
