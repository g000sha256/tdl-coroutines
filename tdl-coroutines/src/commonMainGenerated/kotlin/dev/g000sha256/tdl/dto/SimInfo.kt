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
 * Contains information about the SIM card in the device.
 *
 * @property subscriptionId Identifier of the subscription of the SIM card on Android; 0 if unknown. The identifier changes when the SIM card is replaced.
 * @property isAmbiguous True, if the subscription of the SIM card couldn't be identified unambiguously, for example, because there are multiple SIM cards in the device.
 * @property carrier Name of the carrier of the SIM card; may be empty if unknown.
 * @property iosToken Token received from the system API for verification of the SIM card on iOS; may be empty if unknown.
 */
public class SimInfo public constructor(
    public val subscriptionId: Int,
    public val isAmbiguous: Boolean,
    public val carrier: String,
    public val iosToken: String,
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
        other as SimInfo
        if (other.subscriptionId != subscriptionId) {
            return false
        }
        if (other.isAmbiguous != isAmbiguous) {
            return false
        }
        if (other.carrier != carrier) {
            return false
        }
        return other.iosToken == iosToken
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + subscriptionId.hashCode()
        hashCode = 31 * hashCode + isAmbiguous.hashCode()
        hashCode = 31 * hashCode + carrier.hashCode()
        hashCode = 31 * hashCode + iosToken.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SimInfo")
            append("(")
            append("subscriptionId=")
            append(subscriptionId)
            append(", ")
            append("isAmbiguous=")
            append(isAmbiguous)
            append(", ")
            append("carrier=")
            append(carrier)
            append(", ")
            append("iosToken=")
            append(iosToken)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        subscriptionId: Int = this.subscriptionId,
        isAmbiguous: Boolean = this.isAmbiguous,
        carrier: String = this.carrier,
        iosToken: String = this.iosToken,
    ): SimInfo {
        return SimInfo(
            subscriptionId = subscriptionId,
            isAmbiguous = isAmbiguous,
            carrier = carrier,
            iosToken = iosToken,
        )
    }
}
