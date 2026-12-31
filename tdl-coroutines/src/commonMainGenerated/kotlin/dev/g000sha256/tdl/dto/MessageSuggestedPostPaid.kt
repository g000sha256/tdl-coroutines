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
 * A suggested post was published for getOption(&quot;suggested&#95;post&#95;lifetime&#95;min&quot;) seconds and payment for the post was received.
 *
 * @property suggestedPostMessageId Identifier of the message with the suggested post; may be 0 or an identifier of a deleted message.
 * @property starAmount The amount of received Telegram Stars.
 * @property gramAmount The received amount, in the smallest units of TON Grams.
 */
public class MessageSuggestedPostPaid public constructor(
    public val suggestedPostMessageId: Long,
    public val starAmount: StarAmount,
    public val gramAmount: Long,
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
        other as MessageSuggestedPostPaid
        if (other.suggestedPostMessageId != suggestedPostMessageId) {
            return false
        }
        if (other.starAmount != starAmount) {
            return false
        }
        return other.gramAmount == gramAmount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + suggestedPostMessageId.hashCode()
        hashCode = 31 * hashCode + starAmount.hashCode()
        hashCode = 31 * hashCode + gramAmount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageSuggestedPostPaid")
            append("(")
            append("suggestedPostMessageId=")
            append(suggestedPostMessageId)
            append(", ")
            append("starAmount=")
            append(starAmount)
            append(", ")
            append("gramAmount=")
            append(gramAmount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        suggestedPostMessageId: Long = this.suggestedPostMessageId,
        starAmount: StarAmount = this.starAmount,
        gramAmount: Long = this.gramAmount,
    ): MessageSuggestedPostPaid {
        return MessageSuggestedPostPaid(
            suggestedPostMessageId = suggestedPostMessageId,
            starAmount = starAmount,
            gramAmount = gramAmount,
        )
    }
}
