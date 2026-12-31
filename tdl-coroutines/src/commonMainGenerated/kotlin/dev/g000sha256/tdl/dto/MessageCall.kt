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
 * A message with information about an ended call.
 *
 * @property uniqueId Persistent unique call identifier; 0 for calls from other devices, which can't be passed as inputCallFromMessage.
 * @property isVideo True, if the call was a video call.
 * @property discardReason Reason why the call was discarded.
 * @property duration Call duration, in seconds.
 */
public class MessageCall public constructor(
    public val uniqueId: Long,
    public val isVideo: Boolean,
    public val discardReason: CallDiscardReason,
    public val duration: Int,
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
        other as MessageCall
        if (other.uniqueId != uniqueId) {
            return false
        }
        if (other.isVideo != isVideo) {
            return false
        }
        if (other.discardReason != discardReason) {
            return false
        }
        return other.duration == duration
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + uniqueId.hashCode()
        hashCode = 31 * hashCode + isVideo.hashCode()
        hashCode = 31 * hashCode + discardReason.hashCode()
        hashCode = 31 * hashCode + duration.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageCall")
            append("(")
            append("uniqueId=")
            append(uniqueId)
            append(", ")
            append("isVideo=")
            append(isVideo)
            append(", ")
            append("discardReason=")
            append(discardReason)
            append(", ")
            append("duration=")
            append(duration)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        uniqueId: Long = this.uniqueId,
        isVideo: Boolean = this.isVideo,
        discardReason: CallDiscardReason = this.discardReason,
        duration: Int = this.duration,
    ): MessageCall {
        return MessageCall(
            uniqueId = uniqueId,
            isVideo = isVideo,
            discardReason = discardReason,
            duration = duration,
        )
    }
}
