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
 * A message with a poll.
 *
 * @property poll Information about the poll.
 * @property description Description of the poll.
 * @property media Media attached to the poll; may be null if none. If present, currently, can only be of the types pollMediaAnimation, pollMediaAudio, pollMediaDocument, pollMediaLocation, pollMediaPhoto, pollMediaVenue, or pollMediaVideo.
 * @property canAddOption True, if an option can be added to the poll using addPollOption.
 */
public class MessagePoll public constructor(
    public val poll: Poll,
    public val description: FormattedText,
    public val media: PollMedia? = null,
    public val canAddOption: Boolean,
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
        other as MessagePoll
        if (other.poll != poll) {
            return false
        }
        if (other.description != description) {
            return false
        }
        if (other.media != media) {
            return false
        }
        return other.canAddOption == canAddOption
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + poll.hashCode()
        hashCode = 31 * hashCode + description.hashCode()
        hashCode = 31 * hashCode + media.hashCode()
        hashCode = 31 * hashCode + canAddOption.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessagePoll")
            append("(")
            append("poll=")
            append(poll)
            append(", ")
            append("description=")
            append(description)
            append(", ")
            append("media=")
            append(media)
            append(", ")
            append("canAddOption=")
            append(canAddOption)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        poll: Poll = this.poll,
        description: FormattedText = this.description,
        media: PollMedia? = this.media,
        canAddOption: Boolean = this.canAddOption,
    ): MessagePoll {
        return MessagePoll(
            poll = poll,
            description = description,
            media = media,
            canAddOption = canAddOption,
        )
    }
}
