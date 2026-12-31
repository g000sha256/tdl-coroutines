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
 * Information about a group call participant was changed. The updates are sent only after the group call is received through getGroupCall and only if the call is joined or being joined.
 *
 * @property groupCallId Identifier of the group call.
 * @property participant New data about the participant.
 */
public class UpdateGroupCallParticipant public constructor(
    public val groupCallId: Int,
    public val participant: GroupCallParticipant,
) : Update() {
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
        other as UpdateGroupCallParticipant
        if (other.groupCallId != groupCallId) {
            return false
        }
        return other.participant == participant
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + groupCallId.hashCode()
        hashCode = 31 * hashCode + participant.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateGroupCallParticipant")
            append("(")
            append("groupCallId=")
            append(groupCallId)
            append(", ")
            append("participant=")
            append(participant)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(groupCallId: Int = this.groupCallId, participant: GroupCallParticipant = this.participant): UpdateGroupCallParticipant {
        return UpdateGroupCallParticipant(
            groupCallId = groupCallId,
            participant = participant,
        )
    }
}
