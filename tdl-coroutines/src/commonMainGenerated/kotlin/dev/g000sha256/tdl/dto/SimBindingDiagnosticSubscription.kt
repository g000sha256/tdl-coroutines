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
 * Describes a subscription of a SIM card in the device for a diagnostic event.
 *
 * @property subscriptionId Identifier of the subscription.
 * @property slotIndex 0-based index of the SIM card slot; 0-7; pass -1 if unknown.
 * @property simState State of the SIM card as returned by the system API; pass -1 if unknown.
 * @property homeMobileNetworkCode Mobile country code and mobile network code of the home network of the SIM card; 5-6 digits; pass an empty string if unknown.
 */
public class SimBindingDiagnosticSubscription public constructor(
    public val subscriptionId: Int,
    public val slotIndex: Int,
    public val simState: Int,
    public val homeMobileNetworkCode: String,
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
        other as SimBindingDiagnosticSubscription
        if (other.subscriptionId != subscriptionId) {
            return false
        }
        if (other.slotIndex != slotIndex) {
            return false
        }
        if (other.simState != simState) {
            return false
        }
        return other.homeMobileNetworkCode == homeMobileNetworkCode
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + subscriptionId.hashCode()
        hashCode = 31 * hashCode + slotIndex.hashCode()
        hashCode = 31 * hashCode + simState.hashCode()
        hashCode = 31 * hashCode + homeMobileNetworkCode.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SimBindingDiagnosticSubscription")
            append("(")
            append("subscriptionId=")
            append(subscriptionId)
            append(", ")
            append("slotIndex=")
            append(slotIndex)
            append(", ")
            append("simState=")
            append(simState)
            append(", ")
            append("homeMobileNetworkCode=")
            append(homeMobileNetworkCode)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        subscriptionId: Int = this.subscriptionId,
        slotIndex: Int = this.slotIndex,
        simState: Int = this.simState,
        homeMobileNetworkCode: String = this.homeMobileNetworkCode,
    ): SimBindingDiagnosticSubscription {
        return SimBindingDiagnosticSubscription(
            subscriptionId = subscriptionId,
            slotIndex = slotIndex,
            simState = simState,
            homeMobileNetworkCode = homeMobileNetworkCode,
        )
    }
}
