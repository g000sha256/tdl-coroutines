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
import kotlin.String

/**
 * Contains a list of sessions.
 *
 * @property sessions List of sessions.
 * @property inactiveSessionTtlDays Number of days of inactivity before sessions will automatically be terminated; 1-366 days.
 */
public class Sessions public constructor(
    public val sessions: Array<Session> = emptyArray(),
    public val inactiveSessionTtlDays: Int,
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
        other as Sessions
        val sessionsEquals = other.sessions.contentDeepEquals(sessions)
        if (!sessionsEquals) {
            return false
        }
        return other.inactiveSessionTtlDays == inactiveSessionTtlDays
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + sessions.contentDeepHashCode()
        hashCode = 31 * hashCode + inactiveSessionTtlDays.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Sessions")
            append("(")
            append("sessions=")
            sessions
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("inactiveSessionTtlDays=")
            append(inactiveSessionTtlDays)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(sessions: Array<Session> = this.sessions, inactiveSessionTtlDays: Int = this.inactiveSessionTtlDays): Sessions {
        return Sessions(
            sessions = sessions,
            inactiveSessionTtlDays = inactiveSessionTtlDays,
        )
    }
}
