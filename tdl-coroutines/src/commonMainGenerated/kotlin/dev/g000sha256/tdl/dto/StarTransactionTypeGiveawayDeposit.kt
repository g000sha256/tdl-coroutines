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
 * The transaction is a deposit of Telegram Stars from a giveaway; relevant for regular users only.
 *
 * @property chatId Identifier of a supergroup or a channel chat that created the giveaway.
 * @property giveawayMessageId Identifier of the message with the giveaway; may be 0 or an identifier of a deleted message.
 */
public class StarTransactionTypeGiveawayDeposit public constructor(
    public val chatId: Long,
    public val giveawayMessageId: Long,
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
        other as StarTransactionTypeGiveawayDeposit
        if (other.chatId != chatId) {
            return false
        }
        return other.giveawayMessageId == giveawayMessageId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + giveawayMessageId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StarTransactionTypeGiveawayDeposit")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("giveawayMessageId=")
            append(giveawayMessageId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(chatId: Long = this.chatId, giveawayMessageId: Long = this.giveawayMessageId): StarTransactionTypeGiveawayDeposit {
        return StarTransactionTypeGiveawayDeposit(
            chatId = chatId,
            giveawayMessageId = giveawayMessageId,
        )
    }
}
