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
 * Describes a subscription in a bot or a business account.
 *
 * @property isCanceledByBot True, if the subscription was canceled by the bot and can't be extended.
 * @property title Subscription invoice title.
 * @property photo Subscription invoice photo; may be null.
 * @property invoiceLink The link to the subscription invoice.
 */
public class StarSubscriptionTypeBot public constructor(
    public val isCanceledByBot: Boolean,
    public val title: String,
    public val photo: Photo? = null,
    public val invoiceLink: String,
) : StarSubscriptionType() {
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
        other as StarSubscriptionTypeBot
        if (other.isCanceledByBot != isCanceledByBot) {
            return false
        }
        if (other.title != title) {
            return false
        }
        if (other.photo != photo) {
            return false
        }
        return other.invoiceLink == invoiceLink
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + isCanceledByBot.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + photo.hashCode()
        hashCode = 31 * hashCode + invoiceLink.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StarSubscriptionTypeBot")
            append("(")
            append("isCanceledByBot=")
            append(isCanceledByBot)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("photo=")
            append(photo)
            append(", ")
            append("invoiceLink=")
            append(invoiceLink)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        isCanceledByBot: Boolean = this.isCanceledByBot,
        title: String = this.title,
        photo: Photo? = this.photo,
        invoiceLink: String = this.invoiceLink,
    ): StarSubscriptionTypeBot {
        return StarSubscriptionTypeBot(
            isCanceledByBot = isCanceledByBot,
            title = title,
            photo = photo,
            invoiceLink = invoiceLink,
        )
    }
}
