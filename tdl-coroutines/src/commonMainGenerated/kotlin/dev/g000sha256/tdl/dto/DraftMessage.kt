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
 * Contains information about a message draft.
 *
 * @property replyTo Information about the message to be replied to; inputMessageReplyToStory is unsupported; may be null if none.
 * @property date Point in time (Unix timestamp) when the draft was created.
 * @property content Content of the message draft.
 * @property effectId Identifier of the effect to apply to the message when it is sent; 0 if none.
 * @property suggestedPostInfo Information about the suggested post; may be null if none.
 */
public class DraftMessage public constructor(
    public val replyTo: InputMessageReplyTo? = null,
    public val date: Int,
    public val content: DraftMessageContent,
    public val effectId: Long,
    public val suggestedPostInfo: InputSuggestedPostInfo? = null,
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
        other as DraftMessage
        if (other.replyTo != replyTo) {
            return false
        }
        if (other.date != date) {
            return false
        }
        if (other.content != content) {
            return false
        }
        if (other.effectId != effectId) {
            return false
        }
        return other.suggestedPostInfo == suggestedPostInfo
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + replyTo.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        hashCode = 31 * hashCode + content.hashCode()
        hashCode = 31 * hashCode + effectId.hashCode()
        hashCode = 31 * hashCode + suggestedPostInfo.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("DraftMessage")
            append("(")
            append("replyTo=")
            append(replyTo)
            append(", ")
            append("date=")
            append(date)
            append(", ")
            append("content=")
            append(content)
            append(", ")
            append("effectId=")
            append(effectId)
            append(", ")
            append("suggestedPostInfo=")
            append(suggestedPostInfo)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        replyTo: InputMessageReplyTo? = this.replyTo,
        date: Int = this.date,
        content: DraftMessageContent = this.content,
        effectId: Long = this.effectId,
        suggestedPostInfo: InputSuggestedPostInfo? = this.suggestedPostInfo,
    ): DraftMessage {
        return DraftMessage(
            replyTo = replyTo,
            date = date,
            content = content,
            effectId = effectId,
            suggestedPostInfo = suggestedPostInfo,
        )
    }
}
