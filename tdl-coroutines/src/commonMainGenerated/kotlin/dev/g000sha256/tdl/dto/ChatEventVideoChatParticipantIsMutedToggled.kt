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
 * A video chat participant was muted or unmuted.
 *
 * @property participantId Identifier of the affected group call participant.
 * @property isMuted New value of isMuted.
 */
public class ChatEventVideoChatParticipantIsMutedToggled public constructor(
    public val participantId: MessageSender,
    public val isMuted: Boolean,
) : ChatEventAction() {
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
        other as ChatEventVideoChatParticipantIsMutedToggled
        if (other.participantId != participantId) {
            return false
        }
        return other.isMuted == isMuted
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + participantId.hashCode()
        hashCode = 31 * hashCode + isMuted.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventVideoChatParticipantIsMutedToggled")
            append("(")
            append("participantId=")
            append(participantId)
            append(", ")
            append("isMuted=")
            append(isMuted)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(participantId: MessageSender = this.participantId, isMuted: Boolean = this.isMuted): ChatEventVideoChatParticipantIsMutedToggled {
        return ChatEventVideoChatParticipantIsMutedToggled(
            participantId = participantId,
            isMuted = isMuted,
        )
    }
}
