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
 * An upgraded gift set as emoji status.
 *
 * @property upgradedGiftId Identifier of the upgraded gift.
 * @property giftTitle The title of the upgraded gift.
 * @property giftName Unique name of the upgraded gift that can be used with internalLinkTypeUpgradedGift.
 * @property modelCustomEmojiId Custom emoji identifier of the model of the upgraded gift.
 * @property symbolCustomEmojiId Custom emoji identifier of the symbol of the upgraded gift.
 * @property backdropColors Colors of the backdrop of the upgraded gift.
 */
public class EmojiStatusTypeUpgradedGift public constructor(
    public val upgradedGiftId: Long,
    public val giftTitle: String,
    public val giftName: String,
    public val modelCustomEmojiId: Long,
    public val symbolCustomEmojiId: Long,
    public val backdropColors: UpgradedGiftBackdropColors,
) : EmojiStatusType() {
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
        other as EmojiStatusTypeUpgradedGift
        if (other.upgradedGiftId != upgradedGiftId) {
            return false
        }
        if (other.giftTitle != giftTitle) {
            return false
        }
        if (other.giftName != giftName) {
            return false
        }
        if (other.modelCustomEmojiId != modelCustomEmojiId) {
            return false
        }
        if (other.symbolCustomEmojiId != symbolCustomEmojiId) {
            return false
        }
        return other.backdropColors == backdropColors
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + upgradedGiftId.hashCode()
        hashCode = 31 * hashCode + giftTitle.hashCode()
        hashCode = 31 * hashCode + giftName.hashCode()
        hashCode = 31 * hashCode + modelCustomEmojiId.hashCode()
        hashCode = 31 * hashCode + symbolCustomEmojiId.hashCode()
        hashCode = 31 * hashCode + backdropColors.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("EmojiStatusTypeUpgradedGift")
            append("(")
            append("upgradedGiftId=")
            append(upgradedGiftId)
            append(", ")
            append("giftTitle=")
            append(giftTitle)
            append(", ")
            append("giftName=")
            append(giftName)
            append(", ")
            append("modelCustomEmojiId=")
            append(modelCustomEmojiId)
            append(", ")
            append("symbolCustomEmojiId=")
            append(symbolCustomEmojiId)
            append(", ")
            append("backdropColors=")
            append(backdropColors)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        upgradedGiftId: Long = this.upgradedGiftId,
        giftTitle: String = this.giftTitle,
        giftName: String = this.giftName,
        modelCustomEmojiId: Long = this.modelCustomEmojiId,
        symbolCustomEmojiId: Long = this.symbolCustomEmojiId,
        backdropColors: UpgradedGiftBackdropColors = this.backdropColors,
    ): EmojiStatusTypeUpgradedGift {
        return EmojiStatusTypeUpgradedGift(
            upgradedGiftId = upgradedGiftId,
            giftTitle = giftTitle,
            giftName = giftName,
            modelCustomEmojiId = modelCustomEmojiId,
            symbolCustomEmojiId = symbolCustomEmojiId,
            backdropColors = backdropColors,
        )
    }
}
