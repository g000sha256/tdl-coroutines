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
 * The user buying Telegram Stars.
 *
 * @property currency ISO 4217 currency code of the payment currency.
 * @property amount Paid amount, in the smallest units of the currency.
 * @property starCount Number of bought Telegram Stars.
 * @property chatId Identifier of the chat that is supposed to receive the Telegram Stars; pass 0 if none. If non-zero and getOption(&quot;star&#95;top&#95;up&#95;disabled&quot;), then the payment isn't allowed and the user can't buy Telegram Stars in this place.
 */
public class TelegramPaymentPurposeStars public constructor(
    public val currency: String,
    public val amount: Long,
    public val starCount: Long,
    public val chatId: Long,
) : TelegramPaymentPurpose() {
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
        other as TelegramPaymentPurposeStars
        if (other.currency != currency) {
            return false
        }
        if (other.amount != amount) {
            return false
        }
        if (other.starCount != starCount) {
            return false
        }
        return other.chatId == chatId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + currency.hashCode()
        hashCode = 31 * hashCode + amount.hashCode()
        hashCode = 31 * hashCode + starCount.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TelegramPaymentPurposeStars")
            append("(")
            append("currency=")
            append(currency)
            append(", ")
            append("amount=")
            append(amount)
            append(", ")
            append("starCount=")
            append(starCount)
            append(", ")
            append("chatId=")
            append(chatId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        currency: String = this.currency,
        amount: Long = this.amount,
        starCount: Long = this.starCount,
        chatId: Long = this.chatId,
    ): TelegramPaymentPurposeStars {
        return TelegramPaymentPurposeStars(
            currency = currency,
            amount = amount,
            starCount = starCount,
            chatId = chatId,
        )
    }
}
