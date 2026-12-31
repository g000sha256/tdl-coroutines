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
 * Crafting was successful.
 *
 * @property gift The created gift.
 * @property receivedGiftId Unique identifier of the received gift for the current user.
 */
public class CraftGiftResultSuccess public constructor(
    public val gift: UpgradedGift,
    public val receivedGiftId: String,
) : CraftGiftResult() {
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
        other as CraftGiftResultSuccess
        if (other.gift != gift) {
            return false
        }
        return other.receivedGiftId == receivedGiftId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + gift.hashCode()
        hashCode = 31 * hashCode + receivedGiftId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CraftGiftResultSuccess")
            append("(")
            append("gift=")
            append(gift)
            append(", ")
            append("receivedGiftId=")
            append(receivedGiftId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(gift: UpgradedGift = this.gift, receivedGiftId: String = this.receivedGiftId): CraftGiftResultSuccess {
        return CraftGiftResultSuccess(
            gift = gift,
            receivedGiftId = receivedGiftId,
        )
    }
}
