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
 * A gift whose purchase, upgrade, or transfer was refunded.
 *
 * @property gift The gift.
 * @property senderId Sender of the gift.
 * @property receiverId Receiver of the gift.
 * @property origin Origin of the upgraded gift.
 */
public class MessageRefundedUpgradedGift public constructor(
    public val gift: Gift,
    public val senderId: MessageSender,
    public val receiverId: MessageSender,
    public val origin: UpgradedGiftOrigin,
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
        other as MessageRefundedUpgradedGift
        if (other.gift != gift) {
            return false
        }
        if (other.senderId != senderId) {
            return false
        }
        if (other.receiverId != receiverId) {
            return false
        }
        return other.origin == origin
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + gift.hashCode()
        hashCode = 31 * hashCode + senderId.hashCode()
        hashCode = 31 * hashCode + receiverId.hashCode()
        hashCode = 31 * hashCode + origin.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageRefundedUpgradedGift")
            append("(")
            append("gift=")
            append(gift)
            append(", ")
            append("senderId=")
            append(senderId)
            append(", ")
            append("receiverId=")
            append(receiverId)
            append(", ")
            append("origin=")
            append(origin)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        gift: Gift = this.gift,
        senderId: MessageSender = this.senderId,
        receiverId: MessageSender = this.receiverId,
        origin: UpgradedGiftOrigin = this.origin,
    ): MessageRefundedUpgradedGift {
        return MessageRefundedUpgradedGift(
            gift = gift,
            senderId = senderId,
            receiverId = receiverId,
            origin = origin,
        )
    }
}
