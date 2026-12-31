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
 * Describes an upgraded gift that can be transferred to another owner or minted as an NFT on the TON blockchain.
 *
 * @property id Unique identifier of the gift.
 * @property regularGiftId Unique identifier of the regular gift from which the gift was upgraded; may be 0 for a short period of time for old gifts from the database.
 * @property publisherChatId Identifier of the chat that published the gift; 0 if none.
 * @property title The title of the upgraded gift.
 * @property name Unique name of the upgraded gift that can be used with internalLinkTypeUpgradedGift or sendResoldGift.
 * @property number Unique number of the upgraded gift among gifts upgraded from the same gift.
 * @property totalUpgradedCount Total number of gifts that were upgraded from the same gift.
 * @property maxUpgradedCount The maximum number of gifts that can be upgraded from the same gift.
 * @property isBurned True, if the gift was used to craft another gift.
 * @property isCrafted True, if the gift was crafted from other gifts.
 * @property isPremium True, if the original gift could have been bought only by Telegram Premium subscribers.
 * @property isThemeAvailable True, if the gift can be used to set a theme in a chat.
 * @property usedThemeChatId Identifier of the chat for which the gift is used to set a theme; 0 if none or the gift isn't owned by the current user.
 * @property hostId Identifier of the user or the chat to which the minted gift is linked; may be null if none or unknown.
 * @property ownerId Identifier of the user or the chat that owns the upgraded gift; may be null if none or unknown.
 * @property ownerAddress Address of the gift NFT owner on the TON blockchain; may be empty if none. Append the address to getOption(&quot;ton&#95;blockchain&#95;explorer&#95;url&quot;) to get a link with information about the address.
 * @property ownerName Name of the owner for the case when the owner identifier and address aren't known.
 * @property giftAddress Address of the gift NFT on the TON blockchain; empty if the gift isn't minted. Append the address to getOption(&quot;ton&#95;blockchain&#95;explorer&#95;url&quot;) to get a link with information about the address.
 * @property canBeTonWalletCardBackground True, if the gift NFT can be used as backgroundNftAddress in setTonWalletCardStickers.
 * @property model Model of the upgraded gift.
 * @property symbol Symbol of the upgraded gift.
 * @property backdrop Backdrop of the upgraded gift.
 * @property originalDetails Information about the originally sent gift; may be null if unknown.
 * @property colors Colors that can be set for user's name, background of empty chat photo, replies to messages, and link previews; may be null if none or unknown.
 * @property usesOnChainResale True, if the gift must be bought, put up for sale, and delisted using getGiftOnChainPurchaseTransaction, getGiftOnChainListingTransaction, and getGiftOnChainDelistingTransaction; otherwise, sendResoldGift and setGiftResalePrice must be used.
 * @property resaleParameters Resale parameters of the gift; may be null if resale isn't possible.
 * @property feeBasisPoints The fee for the sale of the gift, in basis points; 1 basis point is 0.01%; 0 if unknown. The fee is deducted from the price received by the seller.
 * @property canSendPurchaseOffer True, if an offer to purchase the gift can be sent using sendGiftPurchaseOffer.
 * @property minOnChainPurchaseOfferGramAmount The minimum price for an on-chain offer to purchase the gift, in the smallest units of TON Grams; 0 if on-chain purchase offers can't be sent for the gift.
 * @property craftProbabilityPerMille Probability that the gift adds to the chance of successful crafting of a new gift; 0 if the gift can't be used for crafting.
 * @property valueCurrency ISO 4217 currency code of the currency in which the value of the gift is represented; may be empty if unavailable.
 * @property valueAmount Estimated value of the gift, in the smallest units of the currency; 0 if unavailable.
 * @property valueUsdAmount Estimated value of the gift in USD; in USD cents; 0 if unavailable.
 */
public class UpgradedGift public constructor(
    public val id: Long,
    public val regularGiftId: Long,
    public val publisherChatId: Long,
    public val title: String,
    public val name: String,
    public val number: Int,
    public val totalUpgradedCount: Int,
    public val maxUpgradedCount: Int,
    public val isBurned: Boolean,
    public val isCrafted: Boolean,
    public val isPremium: Boolean,
    public val isThemeAvailable: Boolean,
    public val usedThemeChatId: Long,
    public val hostId: MessageSender? = null,
    public val ownerId: MessageSender? = null,
    public val ownerAddress: String,
    public val ownerName: String,
    public val giftAddress: String,
    public val canBeTonWalletCardBackground: Boolean,
    public val model: UpgradedGiftModel,
    public val symbol: UpgradedGiftSymbol,
    public val backdrop: UpgradedGiftBackdrop,
    public val originalDetails: UpgradedGiftOriginalDetails? = null,
    public val colors: UpgradedGiftColors? = null,
    public val usesOnChainResale: Boolean,
    public val resaleParameters: GiftResaleParameters? = null,
    public val feeBasisPoints: Int,
    public val canSendPurchaseOffer: Boolean,
    public val minOnChainPurchaseOfferGramAmount: Long,
    public val craftProbabilityPerMille: Int,
    public val valueCurrency: String,
    public val valueAmount: Long,
    public val valueUsdAmount: Long,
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
        other as UpgradedGift
        if (other.id != id) {
            return false
        }
        if (other.regularGiftId != regularGiftId) {
            return false
        }
        if (other.publisherChatId != publisherChatId) {
            return false
        }
        if (other.title != title) {
            return false
        }
        if (other.name != name) {
            return false
        }
        if (other.number != number) {
            return false
        }
        if (other.totalUpgradedCount != totalUpgradedCount) {
            return false
        }
        if (other.maxUpgradedCount != maxUpgradedCount) {
            return false
        }
        if (other.isBurned != isBurned) {
            return false
        }
        if (other.isCrafted != isCrafted) {
            return false
        }
        if (other.isPremium != isPremium) {
            return false
        }
        if (other.isThemeAvailable != isThemeAvailable) {
            return false
        }
        if (other.usedThemeChatId != usedThemeChatId) {
            return false
        }
        if (other.hostId != hostId) {
            return false
        }
        if (other.ownerId != ownerId) {
            return false
        }
        if (other.ownerAddress != ownerAddress) {
            return false
        }
        if (other.ownerName != ownerName) {
            return false
        }
        if (other.giftAddress != giftAddress) {
            return false
        }
        if (other.canBeTonWalletCardBackground != canBeTonWalletCardBackground) {
            return false
        }
        if (other.model != model) {
            return false
        }
        if (other.symbol != symbol) {
            return false
        }
        if (other.backdrop != backdrop) {
            return false
        }
        if (other.originalDetails != originalDetails) {
            return false
        }
        if (other.colors != colors) {
            return false
        }
        if (other.usesOnChainResale != usesOnChainResale) {
            return false
        }
        if (other.resaleParameters != resaleParameters) {
            return false
        }
        if (other.feeBasisPoints != feeBasisPoints) {
            return false
        }
        if (other.canSendPurchaseOffer != canSendPurchaseOffer) {
            return false
        }
        if (other.minOnChainPurchaseOfferGramAmount != minOnChainPurchaseOfferGramAmount) {
            return false
        }
        if (other.craftProbabilityPerMille != craftProbabilityPerMille) {
            return false
        }
        if (other.valueCurrency != valueCurrency) {
            return false
        }
        if (other.valueAmount != valueAmount) {
            return false
        }
        return other.valueUsdAmount == valueUsdAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + regularGiftId.hashCode()
        hashCode = 31 * hashCode + publisherChatId.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + number.hashCode()
        hashCode = 31 * hashCode + totalUpgradedCount.hashCode()
        hashCode = 31 * hashCode + maxUpgradedCount.hashCode()
        hashCode = 31 * hashCode + isBurned.hashCode()
        hashCode = 31 * hashCode + isCrafted.hashCode()
        hashCode = 31 * hashCode + isPremium.hashCode()
        hashCode = 31 * hashCode + isThemeAvailable.hashCode()
        hashCode = 31 * hashCode + usedThemeChatId.hashCode()
        hashCode = 31 * hashCode + hostId.hashCode()
        hashCode = 31 * hashCode + ownerId.hashCode()
        hashCode = 31 * hashCode + ownerAddress.hashCode()
        hashCode = 31 * hashCode + ownerName.hashCode()
        hashCode = 31 * hashCode + giftAddress.hashCode()
        hashCode = 31 * hashCode + canBeTonWalletCardBackground.hashCode()
        hashCode = 31 * hashCode + model.hashCode()
        hashCode = 31 * hashCode + symbol.hashCode()
        hashCode = 31 * hashCode + backdrop.hashCode()
        hashCode = 31 * hashCode + originalDetails.hashCode()
        hashCode = 31 * hashCode + colors.hashCode()
        hashCode = 31 * hashCode + usesOnChainResale.hashCode()
        hashCode = 31 * hashCode + resaleParameters.hashCode()
        hashCode = 31 * hashCode + feeBasisPoints.hashCode()
        hashCode = 31 * hashCode + canSendPurchaseOffer.hashCode()
        hashCode = 31 * hashCode + minOnChainPurchaseOfferGramAmount.hashCode()
        hashCode = 31 * hashCode + craftProbabilityPerMille.hashCode()
        hashCode = 31 * hashCode + valueCurrency.hashCode()
        hashCode = 31 * hashCode + valueAmount.hashCode()
        hashCode = 31 * hashCode + valueUsdAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpgradedGift")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("regularGiftId=")
            append(regularGiftId)
            append(", ")
            append("publisherChatId=")
            append(publisherChatId)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("name=")
            append(name)
            append(", ")
            append("number=")
            append(number)
            append(", ")
            append("totalUpgradedCount=")
            append(totalUpgradedCount)
            append(", ")
            append("maxUpgradedCount=")
            append(maxUpgradedCount)
            append(", ")
            append("isBurned=")
            append(isBurned)
            append(", ")
            append("isCrafted=")
            append(isCrafted)
            append(", ")
            append("isPremium=")
            append(isPremium)
            append(", ")
            append("isThemeAvailable=")
            append(isThemeAvailable)
            append(", ")
            append("usedThemeChatId=")
            append(usedThemeChatId)
            append(", ")
            append("hostId=")
            append(hostId)
            append(", ")
            append("ownerId=")
            append(ownerId)
            append(", ")
            append("ownerAddress=")
            append(ownerAddress)
            append(", ")
            append("ownerName=")
            append(ownerName)
            append(", ")
            append("giftAddress=")
            append(giftAddress)
            append(", ")
            append("canBeTonWalletCardBackground=")
            append(canBeTonWalletCardBackground)
            append(", ")
            append("model=")
            append(model)
            append(", ")
            append("symbol=")
            append(symbol)
            append(", ")
            append("backdrop=")
            append(backdrop)
            append(", ")
            append("originalDetails=")
            append(originalDetails)
            append(", ")
            append("colors=")
            append(colors)
            append(", ")
            append("usesOnChainResale=")
            append(usesOnChainResale)
            append(", ")
            append("resaleParameters=")
            append(resaleParameters)
            append(", ")
            append("feeBasisPoints=")
            append(feeBasisPoints)
            append(", ")
            append("canSendPurchaseOffer=")
            append(canSendPurchaseOffer)
            append(", ")
            append("minOnChainPurchaseOfferGramAmount=")
            append(minOnChainPurchaseOfferGramAmount)
            append(", ")
            append("craftProbabilityPerMille=")
            append(craftProbabilityPerMille)
            append(", ")
            append("valueCurrency=")
            append(valueCurrency)
            append(", ")
            append("valueAmount=")
            append(valueAmount)
            append(", ")
            append("valueUsdAmount=")
            append(valueUsdAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        regularGiftId: Long = this.regularGiftId,
        publisherChatId: Long = this.publisherChatId,
        title: String = this.title,
        name: String = this.name,
        number: Int = this.number,
        totalUpgradedCount: Int = this.totalUpgradedCount,
        maxUpgradedCount: Int = this.maxUpgradedCount,
        isBurned: Boolean = this.isBurned,
        isCrafted: Boolean = this.isCrafted,
        isPremium: Boolean = this.isPremium,
        isThemeAvailable: Boolean = this.isThemeAvailable,
        usedThemeChatId: Long = this.usedThemeChatId,
        hostId: MessageSender? = this.hostId,
        ownerId: MessageSender? = this.ownerId,
        ownerAddress: String = this.ownerAddress,
        ownerName: String = this.ownerName,
        giftAddress: String = this.giftAddress,
        canBeTonWalletCardBackground: Boolean = this.canBeTonWalletCardBackground,
        model: UpgradedGiftModel = this.model,
        symbol: UpgradedGiftSymbol = this.symbol,
        backdrop: UpgradedGiftBackdrop = this.backdrop,
        originalDetails: UpgradedGiftOriginalDetails? = this.originalDetails,
        colors: UpgradedGiftColors? = this.colors,
        usesOnChainResale: Boolean = this.usesOnChainResale,
        resaleParameters: GiftResaleParameters? = this.resaleParameters,
        feeBasisPoints: Int = this.feeBasisPoints,
        canSendPurchaseOffer: Boolean = this.canSendPurchaseOffer,
        minOnChainPurchaseOfferGramAmount: Long = this.minOnChainPurchaseOfferGramAmount,
        craftProbabilityPerMille: Int = this.craftProbabilityPerMille,
        valueCurrency: String = this.valueCurrency,
        valueAmount: Long = this.valueAmount,
        valueUsdAmount: Long = this.valueUsdAmount,
    ): UpgradedGift {
        return UpgradedGift(
            id = id,
            regularGiftId = regularGiftId,
            publisherChatId = publisherChatId,
            title = title,
            name = name,
            number = number,
            totalUpgradedCount = totalUpgradedCount,
            maxUpgradedCount = maxUpgradedCount,
            isBurned = isBurned,
            isCrafted = isCrafted,
            isPremium = isPremium,
            isThemeAvailable = isThemeAvailable,
            usedThemeChatId = usedThemeChatId,
            hostId = hostId,
            ownerId = ownerId,
            ownerAddress = ownerAddress,
            ownerName = ownerName,
            giftAddress = giftAddress,
            canBeTonWalletCardBackground = canBeTonWalletCardBackground,
            model = model,
            symbol = symbol,
            backdrop = backdrop,
            originalDetails = originalDetails,
            colors = colors,
            usesOnChainResale = usesOnChainResale,
            resaleParameters = resaleParameters,
            feeBasisPoints = feeBasisPoints,
            canSendPurchaseOffer = canSendPurchaseOffer,
            minOnChainPurchaseOfferGramAmount = minOnChainPurchaseOfferGramAmount,
            craftProbabilityPerMille = craftProbabilityPerMille,
            valueCurrency = valueCurrency,
            valueAmount = valueAmount,
            valueUsdAmount = valueUsdAmount,
        )
    }
}
