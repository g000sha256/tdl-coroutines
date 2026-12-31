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
import kotlin.String

/**
 * Describes a sticker on a TON wallet card.
 *
 * @property position Position of the sticker on the card.
 * @property nft The NFT shown as the sticker. If nft.gift is non-null, then it is enough to draw the sticker and there is no need to download the media of the NFT.
 */
public class TonWalletCardSticker public constructor(
    public val position: AreaPosition,
    public val nft: TonNft,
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
        other as TonWalletCardSticker
        if (other.position != position) {
            return false
        }
        return other.nft == nft
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + position.hashCode()
        hashCode = 31 * hashCode + nft.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonWalletCardSticker")
            append("(")
            append("position=")
            append(position)
            append(", ")
            append("nft=")
            append(nft)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(position: AreaPosition = this.position, nft: TonNft = this.nft): TonWalletCardSticker {
        return TonWalletCardSticker(
            position = position,
            nft = nft,
        )
    }
}
