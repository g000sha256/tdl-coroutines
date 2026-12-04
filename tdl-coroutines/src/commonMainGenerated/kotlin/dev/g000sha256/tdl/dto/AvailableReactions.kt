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
import kotlin.collections.List

/**
 * Represents a list of reactions that can be added to a message.
 *
 * @property topReactions List of reactions to be shown at the top.
 * @property recentReactions List of recently used reactions.
 * @property popularReactions List of popular reactions.
 * @property allowCustomEmoji True, if any custom emoji reaction can be added by Telegram Premium subscribers.
 * @property areTags True, if the reactions will be tags and the message can be found by them.
 * @property unavailabilityReason The reason why the current user can't add reactions to the message, even though some other users can; may be null if none.
 */
public class AvailableReactions public constructor(
    public val topReactions: List<AvailableReaction>,
    public val recentReactions: List<AvailableReaction>,
    public val popularReactions: List<AvailableReaction>,
    public val allowCustomEmoji: Boolean,
    public val areTags: Boolean,
    public val unavailabilityReason: ReactionUnavailabilityReason?,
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
        other as AvailableReactions
        if (other.topReactions != topReactions) {
            return false
        }
        if (other.recentReactions != recentReactions) {
            return false
        }
        if (other.popularReactions != popularReactions) {
            return false
        }
        if (other.allowCustomEmoji != allowCustomEmoji) {
            return false
        }
        if (other.areTags != areTags) {
            return false
        }
        return other.unavailabilityReason == unavailabilityReason
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + topReactions.hashCode()
        hashCode = 31 * hashCode + recentReactions.hashCode()
        hashCode = 31 * hashCode + popularReactions.hashCode()
        hashCode = 31 * hashCode + allowCustomEmoji.hashCode()
        hashCode = 31 * hashCode + areTags.hashCode()
        hashCode = 31 * hashCode + unavailabilityReason.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("AvailableReactions")
            append("(")
            append("topReactions=")
            append(topReactions)
            append(", ")
            append("recentReactions=")
            append(recentReactions)
            append(", ")
            append("popularReactions=")
            append(popularReactions)
            append(", ")
            append("allowCustomEmoji=")
            append(allowCustomEmoji)
            append(", ")
            append("areTags=")
            append(areTags)
            append(", ")
            append("unavailabilityReason=")
            append(unavailabilityReason)
            append(")")
        }
    }
}
