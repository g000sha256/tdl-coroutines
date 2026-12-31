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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * The transaction is a purchase of paid media from a bot or a business account by the current user; relevant for regular users only.
 *
 * @property userId Identifier of the bot or the business account user who sent the paid media.
 * @property media The bought media if the transaction wasn't refunded.
 */
public class StarTransactionTypeBotPaidMediaPurchase public constructor(
    public val userId: Long,
    public val media: Array<PaidMedia> = emptyArray(),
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
        other as StarTransactionTypeBotPaidMediaPurchase
        if (other.userId != userId) {
            return false
        }
        return other.media.contentDeepEquals(media)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + userId.hashCode()
        hashCode = 31 * hashCode + media.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StarTransactionTypeBotPaidMediaPurchase")
            append("(")
            append("userId=")
            append(userId)
            append(", ")
            append("media=")
            media
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(userId: Long = this.userId, media: Array<PaidMedia> = this.media): StarTransactionTypeBotPaidMediaPurchase {
        return StarTransactionTypeBotPaidMediaPurchase(
            userId = userId,
            media = media,
        )
    }
}
