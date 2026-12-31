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
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * The message failed to be sent.
 *
 * @property error The cause of the message sending failure.
 * @property canRetry True, if the message can be re-sent using resendMessages or readdQuickReplyShortcutMessages.
 * @property needAnotherSender True, if the message can be re-sent only on behalf of a different sender.
 * @property needAnotherReplyQuote True, if the message can be re-sent only if another quote is chosen in the message that is replied to by the given message.
 * @property needDropReply True, if the message can be re-sent only if the message to be replied to is removed. This will be done automatically by resendMessages.
 * @property requiredPaidMessageStarCount The number of Telegram Stars that must be paid to send the message; 0 if the current amount is correct.
 * @property retryAfter Time left before the message can be re-sent, in seconds. No update is sent when this field changes.
 */
public class MessageSendingStateFailed public constructor(
    public val error: Error,
    public val canRetry: Boolean,
    public val needAnotherSender: Boolean,
    public val needAnotherReplyQuote: Boolean,
    public val needDropReply: Boolean,
    public val requiredPaidMessageStarCount: Long,
    public val retryAfter: Double,
) : MessageSendingState() {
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
        other as MessageSendingStateFailed
        if (other.error != error) {
            return false
        }
        if (other.canRetry != canRetry) {
            return false
        }
        if (other.needAnotherSender != needAnotherSender) {
            return false
        }
        if (other.needAnotherReplyQuote != needAnotherReplyQuote) {
            return false
        }
        if (other.needDropReply != needDropReply) {
            return false
        }
        if (other.requiredPaidMessageStarCount != requiredPaidMessageStarCount) {
            return false
        }
        return other.retryAfter.compareTo(other = retryAfter) == 0
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + error.hashCode()
        hashCode = 31 * hashCode + canRetry.hashCode()
        hashCode = 31 * hashCode + needAnotherSender.hashCode()
        hashCode = 31 * hashCode + needAnotherReplyQuote.hashCode()
        hashCode = 31 * hashCode + needDropReply.hashCode()
        hashCode = 31 * hashCode + requiredPaidMessageStarCount.hashCode()
        hashCode = 31 * hashCode + retryAfter.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageSendingStateFailed")
            append("(")
            append("error=")
            append(error)
            append(", ")
            append("canRetry=")
            append(canRetry)
            append(", ")
            append("needAnotherSender=")
            append(needAnotherSender)
            append(", ")
            append("needAnotherReplyQuote=")
            append(needAnotherReplyQuote)
            append(", ")
            append("needDropReply=")
            append(needDropReply)
            append(", ")
            append("requiredPaidMessageStarCount=")
            append(requiredPaidMessageStarCount)
            append(", ")
            append("retryAfter=")
            append(retryAfter)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        error: Error = this.error,
        canRetry: Boolean = this.canRetry,
        needAnotherSender: Boolean = this.needAnotherSender,
        needAnotherReplyQuote: Boolean = this.needAnotherReplyQuote,
        needDropReply: Boolean = this.needDropReply,
        requiredPaidMessageStarCount: Long = this.requiredPaidMessageStarCount,
        retryAfter: Double = this.retryAfter,
    ): MessageSendingStateFailed {
        return MessageSendingStateFailed(
            error = error,
            canRetry = canRetry,
            needAnotherSender = needAnotherSender,
            needAnotherReplyQuote = needAnotherReplyQuote,
            needDropReply = needDropReply,
            requiredPaidMessageStarCount = requiredPaidMessageStarCount,
            retryAfter = retryAfter,
        )
    }
}
