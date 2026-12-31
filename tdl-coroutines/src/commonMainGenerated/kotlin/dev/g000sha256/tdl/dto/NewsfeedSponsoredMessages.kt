/*
 * Copyright 2026 Georgii Ippolitov (g000sha256)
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
import kotlin.String

/**
 * Contains a list of sponsored messages to be shown in the newsfeed.
 *
 * @property messages List of sponsored messages.
 * @property messagesBeforeFirst The minimum number of messages from the newsfeed to be shown before the first sponsored message.
 * @property messagesBetween The minimum number of messages from the newsfeed to be shown between sponsored messages. Sponsored messages must be shown at least two screens apart.
 */
public class NewsfeedSponsoredMessages public constructor(
    public val messages: Array<SponsoredMessage> = emptyArray(),
    public val messagesBeforeFirst: Int,
    public val messagesBetween: Int,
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
        other as NewsfeedSponsoredMessages
        val messagesEquals = other.messages.contentDeepEquals(messages)
        if (!messagesEquals) {
            return false
        }
        if (other.messagesBeforeFirst != messagesBeforeFirst) {
            return false
        }
        return other.messagesBetween == messagesBetween
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + messages.contentDeepHashCode()
        hashCode = 31 * hashCode + messagesBeforeFirst.hashCode()
        hashCode = 31 * hashCode + messagesBetween.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedSponsoredMessages")
            append("(")
            append("messages=")
            messages
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("messagesBeforeFirst=")
            append(messagesBeforeFirst)
            append(", ")
            append("messagesBetween=")
            append(messagesBetween)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        messages: Array<SponsoredMessage> = this.messages,
        messagesBeforeFirst: Int = this.messagesBeforeFirst,
        messagesBetween: Int = this.messagesBetween,
    ): NewsfeedSponsoredMessages {
        return NewsfeedSponsoredMessages(
            messages = messages,
            messagesBeforeFirst = messagesBeforeFirst,
            messagesBetween = messagesBetween,
        )
    }
}
