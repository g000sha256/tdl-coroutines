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
import kotlin.String

/**
 * The transaction is a purchase of an upgrade of a gift owned by another user or channel; relevant for regular users only.
 *
 * @property ownerId Owner of the upgraded gift.
 * @property gift The gift.
 */
public class StarTransactionTypeGiftUpgradePurchase public constructor(
    public val ownerId: MessageSender,
    public val gift: Gift,
) : StarTransactionType() {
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
        other as StarTransactionTypeGiftUpgradePurchase
        if (other.ownerId != ownerId) {
            return false
        }
        return other.gift == gift
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + ownerId.hashCode()
        hashCode = 31 * hashCode + gift.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StarTransactionTypeGiftUpgradePurchase")
            append("(")
            append("ownerId=")
            append(ownerId)
            append(", ")
            append("gift=")
            append(gift)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(ownerId: MessageSender = this.ownerId, gift: Gift = this.gift): StarTransactionTypeGiftUpgradePurchase {
        return StarTransactionTypeGiftUpgradePurchase(
            ownerId = ownerId,
            gift = gift,
        )
    }
}
