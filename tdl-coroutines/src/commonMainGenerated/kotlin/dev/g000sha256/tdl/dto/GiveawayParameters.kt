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
import kotlin.LongArray
import kotlin.String

/**
 * Describes parameters of a giveaway.
 *
 * @property boostedChatId Identifier of the supergroup or channel chat that will be automatically boosted by the winners of the giveaway for the duration of the Telegram Premium subscription, or for the specified time. If the chat is a channel, then canPostMessages administrator right is required in the channel; otherwise, the user must be an administrator in the supergroup.
 * @property additionalChatIds Identifiers of other supergroup or channel chats to which the users must be subscribed to be eligible for the giveaway. There can be up to getOption(&quot;giveaway&#95;additional&#95;chat&#95;count&#95;max&quot;) additional chats.
 * @property winnersSelectionDate Point in time (Unix timestamp) when the giveaway is expected to be performed; must be 60-getOption(&quot;giveaway&#95;duration&#95;max&quot;) seconds in the future in scheduled giveaways.
 * @property onlyNewMembers True, if only new members of the chats will be eligible for the giveaway.
 * @property hasPublicWinners True, if the list of winners of the giveaway will be available to everyone.
 * @property countryCodes The list of two-letter ISO 3166-1 alpha-2 codes of countries whose users will be eligible for the giveaway. If empty, then all users can participate in the giveaway. There can be up to getOption(&quot;giveaway&#95;country&#95;count&#95;max&quot;) chosen countries. Users with a phone number that was bought at https://fragment.com can participate in any giveaway and the country code &quot;FT&quot; must not be specified in the list.
 * @property prizeDescription Additional description of the giveaway prize; 0-128 characters.
 */
public class GiveawayParameters public constructor(
    public val boostedChatId: Long,
    public val additionalChatIds: LongArray = longArrayOf(),
    public val winnersSelectionDate: Int,
    public val onlyNewMembers: Boolean,
    public val hasPublicWinners: Boolean,
    public val countryCodes: Array<String> = emptyArray(),
    public val prizeDescription: String,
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
        other as GiveawayParameters
        if (other.boostedChatId != boostedChatId) {
            return false
        }
        val additionalChatIdsEquals = other.additionalChatIds.contentEquals(additionalChatIds)
        if (!additionalChatIdsEquals) {
            return false
        }
        if (other.winnersSelectionDate != winnersSelectionDate) {
            return false
        }
        if (other.onlyNewMembers != onlyNewMembers) {
            return false
        }
        if (other.hasPublicWinners != hasPublicWinners) {
            return false
        }
        val countryCodesEquals = other.countryCodes.contentDeepEquals(countryCodes)
        if (!countryCodesEquals) {
            return false
        }
        return other.prizeDescription == prizeDescription
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + boostedChatId.hashCode()
        hashCode = 31 * hashCode + additionalChatIds.contentHashCode()
        hashCode = 31 * hashCode + winnersSelectionDate.hashCode()
        hashCode = 31 * hashCode + onlyNewMembers.hashCode()
        hashCode = 31 * hashCode + hasPublicWinners.hashCode()
        hashCode = 31 * hashCode + countryCodes.contentDeepHashCode()
        hashCode = 31 * hashCode + prizeDescription.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("GiveawayParameters")
            append("(")
            append("boostedChatId=")
            append(boostedChatId)
            append(", ")
            append("additionalChatIds=")
            additionalChatIds
                .contentToString()
                .also { append(it) }
            append(", ")
            append("winnersSelectionDate=")
            append(winnersSelectionDate)
            append(", ")
            append("onlyNewMembers=")
            append(onlyNewMembers)
            append(", ")
            append("hasPublicWinners=")
            append(hasPublicWinners)
            append(", ")
            append("countryCodes=")
            countryCodes
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("prizeDescription=")
            append(prizeDescription)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        boostedChatId: Long = this.boostedChatId,
        additionalChatIds: LongArray = this.additionalChatIds,
        winnersSelectionDate: Int = this.winnersSelectionDate,
        onlyNewMembers: Boolean = this.onlyNewMembers,
        hasPublicWinners: Boolean = this.hasPublicWinners,
        countryCodes: Array<String> = this.countryCodes,
        prizeDescription: String = this.prizeDescription,
    ): GiveawayParameters {
        return GiveawayParameters(
            boostedChatId = boostedChatId,
            additionalChatIds = additionalChatIds,
            winnersSelectionDate = winnersSelectionDate,
            onlyNewMembers = onlyNewMembers,
            hasPublicWinners = hasPublicWinners,
            countryCodes = countryCodes,
            prizeDescription = prizeDescription,
        )
    }
}
