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
 * A TON Connect session has changed.
 *
 * @property session The new state of the session.
 */
public class UpdateTonWalletTonConnectSession public constructor(
    public val session: TonConnectSession,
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
        other as UpdateTonWalletTonConnectSession
        return other.session == session
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + session.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateTonWalletTonConnectSession")
            append("(")
            append("session=")
            append(session)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(session: TonConnectSession = this.session): UpdateTonWalletTonConnectSession {
        return UpdateTonWalletTonConnectSession(
            session = session,
        )
    }
}
