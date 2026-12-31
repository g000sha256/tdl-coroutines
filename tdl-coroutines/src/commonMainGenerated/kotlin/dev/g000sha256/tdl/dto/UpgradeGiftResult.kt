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
import kotlin.Long
import kotlin.String

/**
 * Contains result of gift upgrading.
 *
 * @property gift The upgraded gift; may be null for bots.
 * @property receivedGiftId Unique identifier of the received gift for the current user.
 * @property isSaved True, if the gift is displayed on the user's or the channel's profile page.
 * @property canBeTransferred True, if the gift can be transferred to another owner.
 * @property transferStarCount Number of Telegram Stars that must be paid to transfer the upgraded gift.
 * @property dropOriginalDetailsStarCount Number of Telegram Stars that must be paid to drop the original details of the upgraded gift; 0 if not available.
 * @property nextTransferDate Point in time (Unix timestamp) when the gift can be transferred to another owner; can be in the past; 0 if the gift can be transferred immediately or transfer isn't possible.
 * @property nextResaleDate Point in time (Unix timestamp) when the gift can be resold to another user; can be in the past; 0 if the gift can't be resold; only for the receiver of the gift.
 * @property mintDate Point in time (Unix timestamp) when the gift can be minted as an NFT; can be in the past.
 */
public class UpgradeGiftResult public constructor(
    public val gift: UpgradedGift? = null,
    public val receivedGiftId: String,
    public val isSaved: Boolean,
    public val canBeTransferred: Boolean,
    public val transferStarCount: Long,
    public val dropOriginalDetailsStarCount: Long,
    public val nextTransferDate: Int,
    public val nextResaleDate: Int,
    public val mintDate: Int,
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
        other as UpgradeGiftResult
        if (other.gift != gift) {
            return false
        }
        if (other.receivedGiftId != receivedGiftId) {
            return false
        }
        if (other.isSaved != isSaved) {
            return false
        }
        if (other.canBeTransferred != canBeTransferred) {
            return false
        }
        if (other.transferStarCount != transferStarCount) {
            return false
        }
        if (other.dropOriginalDetailsStarCount != dropOriginalDetailsStarCount) {
            return false
        }
        if (other.nextTransferDate != nextTransferDate) {
            return false
        }
        if (other.nextResaleDate != nextResaleDate) {
            return false
        }
        return other.mintDate == mintDate
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + gift.hashCode()
        hashCode = 31 * hashCode + receivedGiftId.hashCode()
        hashCode = 31 * hashCode + isSaved.hashCode()
        hashCode = 31 * hashCode + canBeTransferred.hashCode()
        hashCode = 31 * hashCode + transferStarCount.hashCode()
        hashCode = 31 * hashCode + dropOriginalDetailsStarCount.hashCode()
        hashCode = 31 * hashCode + nextTransferDate.hashCode()
        hashCode = 31 * hashCode + nextResaleDate.hashCode()
        hashCode = 31 * hashCode + mintDate.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpgradeGiftResult")
            append("(")
            append("gift=")
            append(gift)
            append(", ")
            append("receivedGiftId=")
            append(receivedGiftId)
            append(", ")
            append("isSaved=")
            append(isSaved)
            append(", ")
            append("canBeTransferred=")
            append(canBeTransferred)
            append(", ")
            append("transferStarCount=")
            append(transferStarCount)
            append(", ")
            append("dropOriginalDetailsStarCount=")
            append(dropOriginalDetailsStarCount)
            append(", ")
            append("nextTransferDate=")
            append(nextTransferDate)
            append(", ")
            append("nextResaleDate=")
            append(nextResaleDate)
            append(", ")
            append("mintDate=")
            append(mintDate)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        gift: UpgradedGift? = this.gift,
        receivedGiftId: String = this.receivedGiftId,
        isSaved: Boolean = this.isSaved,
        canBeTransferred: Boolean = this.canBeTransferred,
        transferStarCount: Long = this.transferStarCount,
        dropOriginalDetailsStarCount: Long = this.dropOriginalDetailsStarCount,
        nextTransferDate: Int = this.nextTransferDate,
        nextResaleDate: Int = this.nextResaleDate,
        mintDate: Int = this.mintDate,
    ): UpgradeGiftResult {
        return UpgradeGiftResult(
            gift = gift,
            receivedGiftId = receivedGiftId,
            isSaved = isSaved,
            canBeTransferred = canBeTransferred,
            transferStarCount = transferStarCount,
            dropOriginalDetailsStarCount = dropOriginalDetailsStarCount,
            nextTransferDate = nextTransferDate,
            nextResaleDate = nextResaleDate,
            mintDate = mintDate,
        )
    }
}
