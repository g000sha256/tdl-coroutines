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
 * Suggests that the user set a 2-step verification password to be able to log in again.
 *
 * @property authorizationDelay The number of days to pass between consecutive authorizations if the user declines to set a password; if 0, then the user is advised to set the password for security reasons.
 */
public class SuggestedActionSetPassword public constructor(
    public val authorizationDelay: Int,
) : SuggestedAction() {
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
        other as SuggestedActionSetPassword
        return other.authorizationDelay == authorizationDelay
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + authorizationDelay.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SuggestedActionSetPassword")
            append("(")
            append("authorizationDelay=")
            append(authorizationDelay)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(authorizationDelay: Int = this.authorizationDelay): SuggestedActionSetPassword {
        return SuggestedActionSetPassword(
            authorizationDelay = authorizationDelay,
        )
    }
}
