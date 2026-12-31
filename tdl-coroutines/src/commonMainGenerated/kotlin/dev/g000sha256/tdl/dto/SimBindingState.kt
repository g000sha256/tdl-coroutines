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
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * Describes the state of binding of the SIM card with the phone number of the account to a session.
 *
 * @property isRequired True, if binding of the SIM card is required for the account. If false, then the interface for SIM card binding must not be shown.
 * @property isBound True, if the SIM card is bound to a session of the account.
 * @property isCurrentSessionPrimary True, if the SIM card is bound to the current session. Other sessions of the account follow the state of the primary session.
 * @property isWeak True, if the bound SIM card couldn't be identified unambiguously or was bound using a weak proof.
 * @property expirationDate Point in time (Unix timestamp) until which the current verification of the SIM card is valid; 0 if unknown.
 * @property isRestricted True, if the session can't be used until the SIM card is verified in the primary session. Most requests will be postponed until the restriction is lifted. The app must show a screen asking to verify the SIM card on the primary device.
 */
public class SimBindingState public constructor(
    public val isRequired: Boolean,
    public val isBound: Boolean,
    public val isCurrentSessionPrimary: Boolean,
    public val isWeak: Boolean,
    public val expirationDate: Int,
    public val isRestricted: Boolean,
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
        other as SimBindingState
        if (other.isRequired != isRequired) {
            return false
        }
        if (other.isBound != isBound) {
            return false
        }
        if (other.isCurrentSessionPrimary != isCurrentSessionPrimary) {
            return false
        }
        if (other.isWeak != isWeak) {
            return false
        }
        if (other.expirationDate != expirationDate) {
            return false
        }
        return other.isRestricted == isRestricted
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + isRequired.hashCode()
        hashCode = 31 * hashCode + isBound.hashCode()
        hashCode = 31 * hashCode + isCurrentSessionPrimary.hashCode()
        hashCode = 31 * hashCode + isWeak.hashCode()
        hashCode = 31 * hashCode + expirationDate.hashCode()
        hashCode = 31 * hashCode + isRestricted.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SimBindingState")
            append("(")
            append("isRequired=")
            append(isRequired)
            append(", ")
            append("isBound=")
            append(isBound)
            append(", ")
            append("isCurrentSessionPrimary=")
            append(isCurrentSessionPrimary)
            append(", ")
            append("isWeak=")
            append(isWeak)
            append(", ")
            append("expirationDate=")
            append(expirationDate)
            append(", ")
            append("isRestricted=")
            append(isRestricted)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        isRequired: Boolean = this.isRequired,
        isBound: Boolean = this.isBound,
        isCurrentSessionPrimary: Boolean = this.isCurrentSessionPrimary,
        isWeak: Boolean = this.isWeak,
        expirationDate: Int = this.expirationDate,
        isRestricted: Boolean = this.isRestricted,
    ): SimBindingState {
        return SimBindingState(
            isRequired = isRequired,
            isBound = isBound,
            isCurrentSessionPrimary = isCurrentSessionPrimary,
            isWeak = isWeak,
            expirationDate = expirationDate,
            isRestricted = isRestricted,
        )
    }
}
