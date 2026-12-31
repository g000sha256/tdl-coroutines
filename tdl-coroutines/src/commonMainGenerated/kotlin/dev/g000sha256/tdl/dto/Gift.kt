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
 * Describes a gift that can be sent to another user or channel chat.
 *
 * @property id Unique identifier of the gift.
 * @property publisherChatId Identifier of the chat that published the gift; 0 if none.
 * @property sticker The sticker representing the gift.
 * @property starCount Number of Telegram Stars that must be paid for the gift.
 * @property defaultSellStarCount Number of Telegram Stars that can be claimed by the receiver instead of the regular gift by default. If the gift was paid for with just bought Telegram Stars, then the full value can be claimed.
 * @property upgradeStarCount Number of Telegram Stars that must be paid to upgrade the gift; 0 if upgrade isn't possible.
 * @property upgradeVariantCount Number of unique gift variants that are available for the upgraded gift; 0 if unknown.
 * @property hasColors True, if the gift can be used to customize the user's name, and backgrounds of profile photo, reply header, and link preview.
 * @property isForBirthday True, if the gift is a birthday gift.
 * @property isPremium True, if the gift can be bought only by Telegram Premium subscribers.
 * @property isNew True, if the gift is new and must be marked with a &quot;NEW&quot; badge.
 * @property auctionInfo Information about the auction at which the gift can be purchased; may be null if the gift can be purchased directly.
 * @property nextSendDate Point in time (Unix timestamp) when the gift can next be sent by the current user; may be 0 or a date in the past. If the date is in the future, then call canSendGift to get the reason why the gift can't be sent now.
 * @property userLimits Number of times the gift can be purchased by the current user; may be null if not limited.
 * @property overallLimits Number of times the gift can be purchased by all users; may be null if not limited.
 * @property background Background of the gift; may be null if the gift has no background.
 * @property firstSendDate Point in time (Unix timestamp) when the gift was sent for the first time; for sold-out gifts only.
 * @property lastSendDate Point in time (Unix timestamp) when the gift was sent for the last time; for sold-out gifts only.
 */
public class Gift public constructor(
    public val id: Long,
    public val publisherChatId: Long,
    public val sticker: Sticker,
    public val starCount: Long,
    public val defaultSellStarCount: Long,
    public val upgradeStarCount: Long,
    public val upgradeVariantCount: Int,
    public val hasColors: Boolean,
    public val isForBirthday: Boolean,
    public val isPremium: Boolean,
    public val isNew: Boolean,
    public val auctionInfo: GiftAuction? = null,
    public val nextSendDate: Int,
    public val userLimits: GiftPurchaseLimits? = null,
    public val overallLimits: GiftPurchaseLimits? = null,
    public val background: GiftBackground? = null,
    public val firstSendDate: Int,
    public val lastSendDate: Int,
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
        other as Gift
        if (other.id != id) {
            return false
        }
        if (other.publisherChatId != publisherChatId) {
            return false
        }
        if (other.sticker != sticker) {
            return false
        }
        if (other.starCount != starCount) {
            return false
        }
        if (other.defaultSellStarCount != defaultSellStarCount) {
            return false
        }
        if (other.upgradeStarCount != upgradeStarCount) {
            return false
        }
        if (other.upgradeVariantCount != upgradeVariantCount) {
            return false
        }
        if (other.hasColors != hasColors) {
            return false
        }
        if (other.isForBirthday != isForBirthday) {
            return false
        }
        if (other.isPremium != isPremium) {
            return false
        }
        if (other.isNew != isNew) {
            return false
        }
        if (other.auctionInfo != auctionInfo) {
            return false
        }
        if (other.nextSendDate != nextSendDate) {
            return false
        }
        if (other.userLimits != userLimits) {
            return false
        }
        if (other.overallLimits != overallLimits) {
            return false
        }
        if (other.background != background) {
            return false
        }
        if (other.firstSendDate != firstSendDate) {
            return false
        }
        return other.lastSendDate == lastSendDate
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + publisherChatId.hashCode()
        hashCode = 31 * hashCode + sticker.hashCode()
        hashCode = 31 * hashCode + starCount.hashCode()
        hashCode = 31 * hashCode + defaultSellStarCount.hashCode()
        hashCode = 31 * hashCode + upgradeStarCount.hashCode()
        hashCode = 31 * hashCode + upgradeVariantCount.hashCode()
        hashCode = 31 * hashCode + hasColors.hashCode()
        hashCode = 31 * hashCode + isForBirthday.hashCode()
        hashCode = 31 * hashCode + isPremium.hashCode()
        hashCode = 31 * hashCode + isNew.hashCode()
        hashCode = 31 * hashCode + auctionInfo.hashCode()
        hashCode = 31 * hashCode + nextSendDate.hashCode()
        hashCode = 31 * hashCode + userLimits.hashCode()
        hashCode = 31 * hashCode + overallLimits.hashCode()
        hashCode = 31 * hashCode + background.hashCode()
        hashCode = 31 * hashCode + firstSendDate.hashCode()
        hashCode = 31 * hashCode + lastSendDate.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Gift")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("publisherChatId=")
            append(publisherChatId)
            append(", ")
            append("sticker=")
            append(sticker)
            append(", ")
            append("starCount=")
            append(starCount)
            append(", ")
            append("defaultSellStarCount=")
            append(defaultSellStarCount)
            append(", ")
            append("upgradeStarCount=")
            append(upgradeStarCount)
            append(", ")
            append("upgradeVariantCount=")
            append(upgradeVariantCount)
            append(", ")
            append("hasColors=")
            append(hasColors)
            append(", ")
            append("isForBirthday=")
            append(isForBirthday)
            append(", ")
            append("isPremium=")
            append(isPremium)
            append(", ")
            append("isNew=")
            append(isNew)
            append(", ")
            append("auctionInfo=")
            append(auctionInfo)
            append(", ")
            append("nextSendDate=")
            append(nextSendDate)
            append(", ")
            append("userLimits=")
            append(userLimits)
            append(", ")
            append("overallLimits=")
            append(overallLimits)
            append(", ")
            append("background=")
            append(background)
            append(", ")
            append("firstSendDate=")
            append(firstSendDate)
            append(", ")
            append("lastSendDate=")
            append(lastSendDate)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        publisherChatId: Long = this.publisherChatId,
        sticker: Sticker = this.sticker,
        starCount: Long = this.starCount,
        defaultSellStarCount: Long = this.defaultSellStarCount,
        upgradeStarCount: Long = this.upgradeStarCount,
        upgradeVariantCount: Int = this.upgradeVariantCount,
        hasColors: Boolean = this.hasColors,
        isForBirthday: Boolean = this.isForBirthday,
        isPremium: Boolean = this.isPremium,
        isNew: Boolean = this.isNew,
        auctionInfo: GiftAuction? = this.auctionInfo,
        nextSendDate: Int = this.nextSendDate,
        userLimits: GiftPurchaseLimits? = this.userLimits,
        overallLimits: GiftPurchaseLimits? = this.overallLimits,
        background: GiftBackground? = this.background,
        firstSendDate: Int = this.firstSendDate,
        lastSendDate: Int = this.lastSendDate,
    ): Gift {
        return Gift(
            id = id,
            publisherChatId = publisherChatId,
            sticker = sticker,
            starCount = starCount,
            defaultSellStarCount = defaultSellStarCount,
            upgradeStarCount = upgradeStarCount,
            upgradeVariantCount = upgradeVariantCount,
            hasColors = hasColors,
            isForBirthday = isForBirthday,
            isPremium = isPremium,
            isNew = isNew,
            auctionInfo = auctionInfo,
            nextSendDate = nextSendDate,
            userLimits = userLimits,
            overallLimits = overallLimits,
            background = background,
            firstSendDate = firstSendDate,
            lastSendDate = lastSendDate,
        )
    }
}
