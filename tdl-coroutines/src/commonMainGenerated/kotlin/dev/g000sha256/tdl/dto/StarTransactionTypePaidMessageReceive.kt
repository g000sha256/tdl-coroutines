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
 * The transaction is the receiving of a paid message; relevant for regular users and supergroup and channel chats only.
 *
 * @property senderId Identifier of the sender of the message.
 * @property messageCount Number of received paid messages.
 * @property commissionPerMille The number of Telegram Stars received by Telegram for each 1000 Telegram Stars paid for message sending.
 * @property commissionStarAmount The Telegram Star amount that was received by Telegram; can be negative for refunds.
 */
public class StarTransactionTypePaidMessageReceive public constructor(
    public val senderId: MessageSender,
    public val messageCount: Int,
    public val commissionPerMille: Int,
    public val commissionStarAmount: StarAmount,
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
        other as StarTransactionTypePaidMessageReceive
        if (other.senderId != senderId) {
            return false
        }
        if (other.messageCount != messageCount) {
            return false
        }
        if (other.commissionPerMille != commissionPerMille) {
            return false
        }
        return other.commissionStarAmount == commissionStarAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + senderId.hashCode()
        hashCode = 31 * hashCode + messageCount.hashCode()
        hashCode = 31 * hashCode + commissionPerMille.hashCode()
        hashCode = 31 * hashCode + commissionStarAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StarTransactionTypePaidMessageReceive")
            append("(")
            append("senderId=")
            append(senderId)
            append(", ")
            append("messageCount=")
            append(messageCount)
            append(", ")
            append("commissionPerMille=")
            append(commissionPerMille)
            append(", ")
            append("commissionStarAmount=")
            append(commissionStarAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        senderId: MessageSender = this.senderId,
        messageCount: Int = this.messageCount,
        commissionPerMille: Int = this.commissionPerMille,
        commissionStarAmount: StarAmount = this.commissionStarAmount,
    ): StarTransactionTypePaidMessageReceive {
        return StarTransactionTypePaidMessageReceive(
            senderId = senderId,
            messageCount = messageCount,
            commissionPerMille = commissionPerMille,
            commissionStarAmount = commissionStarAmount,
        )
    }
}
