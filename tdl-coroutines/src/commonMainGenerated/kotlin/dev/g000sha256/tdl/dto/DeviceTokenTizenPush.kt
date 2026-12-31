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
 * A token for Tizen Push Service.
 *
 * @property regId Push service registration identifier; may be empty to deregister a device.
 */
public class DeviceTokenTizenPush public constructor(
    public val regId: String,
) : DeviceToken() {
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
        other as DeviceTokenTizenPush
        return other.regId == regId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + regId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("DeviceTokenTizenPush")
            append("(")
            append("regId=")
            append(regId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(regId: String = this.regId): DeviceTokenTizenPush {
        return DeviceTokenTizenPush(
            regId = regId,
        )
    }
}
