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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * Describes a diagnostic event for SIM card binding.
 *
 * @property id Unique identifier of the event; exactly 16 lowercase hexadecimal characters. The identifier must be kept the same when the event is sent again.
 * @property correlationId Identifier of a group of related events in the same format as the identifier of the event; pass an empty string if none.
 * @property trigger Reason for the event; one of &quot;foreground&quot;, &quot;resume&quot;, &quot;subscription&#95;changed&quot;, &quot;background&quot;, &quot;bind&quot;, &quot;recovery&quot;, &quot;login&quot;, &quot;logout&quot;.
 * @property networkType Type of the network used by the device; one of &quot;wifi&quot;, &quot;cellular&quot;, &quot;offline&quot;, &quot;other&quot;.
 * @property date Point in time (Unix timestamp) when the event happened according to the device clock.
 * @property subscriptions Current subscriptions of SIM cards in the device; up to 8. Pass an empty list if unknown.
 * @property activeSubscriptionCount Number of active subscriptions of SIM cards in the device; 0-8; pass -1 if unknown. Must be non-negative if subscriptions are unknown.
 * @property backgroundDuration The duration of the application being in the background, in seconds; 0-31536000; pass -1 if unknown.
 * @property checkDuration The duration of the check of the SIM card in the device, in milliseconds; 0-3600000; pass -1 if unknown.
 * @property reason Result of the check of the SIM card; one of &quot;bound&#95;ready&quot;, &quot;bound&#95;missing&quot;, &quot;different&#95;subscription&quot;, &quot;no&#95;subscription&quot;, &quot;permission&#95;missing&quot;, &quot;cached&#95;server&#95;state&quot;, &quot;api&#95;error&quot;, &quot;other&quot;; pass an empty string if unknown.
 * @property interfaceEvent Event in the application interface; one of &quot;main&#95;shown&quot;, &quot;verify&#95;shown&quot;, &quot;cleared&#95;auto&quot;, &quot;cleared&#95;tap&quot;, &quot;stuck&quot;; pass an empty string if unknown.
 * @property localBoundSubscriptionId Identifier of the subscription of the SIM card bound to the session as known to the application; 0 if unknown.
 * @property codeEntryType Type of entering of the code for SIM card binding; one of &quot;auto&quot;, &quot;manual&quot;, &quot;none&quot;; pass an empty string if unknown.
 * @property smsRetrieverResult Result of SMS Retriever API usage; one of &quot;received&quot;, &quot;timeout&quot;, &quot;not&#95;started&quot;, &quot;error&quot;; pass an empty string if unknown.
 * @property smsRetrieverError Status of an SMS Retriever API error; up to 32 characters; pass an empty string if unknown.
 * @property cachedStateAge Age of the state of SIM card binding cached by the application, in seconds; 0-31536000; pass -1 if unknown.
 * @property lastServerOutcome Result of the last request to the server; one of &quot;ok&quot;, &quot;restricted&quot;, or &quot;error:`<CODE>`&quot;; up to 40 characters; pass an empty string if unknown.
 * @property isSimPresent True, if the SIM card was present in the device according to the check.
 * @property isSimChanged True, if the SIM card was changed according to the check.
 * @property simInfo Information about the SIM card in the device; pass null if unknown. The field iosToken must be empty.
 */
public class SimBindingDiagnosticEvent public constructor(
    public val id: String,
    public val correlationId: String,
    public val trigger: String,
    public val networkType: String,
    public val date: Int,
    public val subscriptions: Array<SimBindingDiagnosticSubscription> = emptyArray(),
    public val activeSubscriptionCount: Int,
    public val backgroundDuration: Int,
    public val checkDuration: Int,
    public val reason: String,
    public val interfaceEvent: String,
    public val localBoundSubscriptionId: Int,
    public val codeEntryType: String,
    public val smsRetrieverResult: String,
    public val smsRetrieverError: String,
    public val cachedStateAge: Int,
    public val lastServerOutcome: String,
    public val isSimPresent: Boolean,
    public val isSimChanged: Boolean,
    public val simInfo: SimInfo? = null,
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
        other as SimBindingDiagnosticEvent
        if (other.id != id) {
            return false
        }
        if (other.correlationId != correlationId) {
            return false
        }
        if (other.trigger != trigger) {
            return false
        }
        if (other.networkType != networkType) {
            return false
        }
        if (other.date != date) {
            return false
        }
        val subscriptionsEquals = other.subscriptions.contentDeepEquals(subscriptions)
        if (!subscriptionsEquals) {
            return false
        }
        if (other.activeSubscriptionCount != activeSubscriptionCount) {
            return false
        }
        if (other.backgroundDuration != backgroundDuration) {
            return false
        }
        if (other.checkDuration != checkDuration) {
            return false
        }
        if (other.reason != reason) {
            return false
        }
        if (other.interfaceEvent != interfaceEvent) {
            return false
        }
        if (other.localBoundSubscriptionId != localBoundSubscriptionId) {
            return false
        }
        if (other.codeEntryType != codeEntryType) {
            return false
        }
        if (other.smsRetrieverResult != smsRetrieverResult) {
            return false
        }
        if (other.smsRetrieverError != smsRetrieverError) {
            return false
        }
        if (other.cachedStateAge != cachedStateAge) {
            return false
        }
        if (other.lastServerOutcome != lastServerOutcome) {
            return false
        }
        if (other.isSimPresent != isSimPresent) {
            return false
        }
        if (other.isSimChanged != isSimChanged) {
            return false
        }
        return other.simInfo == simInfo
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + correlationId.hashCode()
        hashCode = 31 * hashCode + trigger.hashCode()
        hashCode = 31 * hashCode + networkType.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        hashCode = 31 * hashCode + subscriptions.contentDeepHashCode()
        hashCode = 31 * hashCode + activeSubscriptionCount.hashCode()
        hashCode = 31 * hashCode + backgroundDuration.hashCode()
        hashCode = 31 * hashCode + checkDuration.hashCode()
        hashCode = 31 * hashCode + reason.hashCode()
        hashCode = 31 * hashCode + interfaceEvent.hashCode()
        hashCode = 31 * hashCode + localBoundSubscriptionId.hashCode()
        hashCode = 31 * hashCode + codeEntryType.hashCode()
        hashCode = 31 * hashCode + smsRetrieverResult.hashCode()
        hashCode = 31 * hashCode + smsRetrieverError.hashCode()
        hashCode = 31 * hashCode + cachedStateAge.hashCode()
        hashCode = 31 * hashCode + lastServerOutcome.hashCode()
        hashCode = 31 * hashCode + isSimPresent.hashCode()
        hashCode = 31 * hashCode + isSimChanged.hashCode()
        hashCode = 31 * hashCode + simInfo.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SimBindingDiagnosticEvent")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("correlationId=")
            append(correlationId)
            append(", ")
            append("trigger=")
            append(trigger)
            append(", ")
            append("networkType=")
            append(networkType)
            append(", ")
            append("date=")
            append(date)
            append(", ")
            append("subscriptions=")
            subscriptions
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("activeSubscriptionCount=")
            append(activeSubscriptionCount)
            append(", ")
            append("backgroundDuration=")
            append(backgroundDuration)
            append(", ")
            append("checkDuration=")
            append(checkDuration)
            append(", ")
            append("reason=")
            append(reason)
            append(", ")
            append("interfaceEvent=")
            append(interfaceEvent)
            append(", ")
            append("localBoundSubscriptionId=")
            append(localBoundSubscriptionId)
            append(", ")
            append("codeEntryType=")
            append(codeEntryType)
            append(", ")
            append("smsRetrieverResult=")
            append(smsRetrieverResult)
            append(", ")
            append("smsRetrieverError=")
            append(smsRetrieverError)
            append(", ")
            append("cachedStateAge=")
            append(cachedStateAge)
            append(", ")
            append("lastServerOutcome=")
            append(lastServerOutcome)
            append(", ")
            append("isSimPresent=")
            append(isSimPresent)
            append(", ")
            append("isSimChanged=")
            append(isSimChanged)
            append(", ")
            append("simInfo=")
            append(simInfo)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: String = this.id,
        correlationId: String = this.correlationId,
        trigger: String = this.trigger,
        networkType: String = this.networkType,
        date: Int = this.date,
        subscriptions: Array<SimBindingDiagnosticSubscription> = this.subscriptions,
        activeSubscriptionCount: Int = this.activeSubscriptionCount,
        backgroundDuration: Int = this.backgroundDuration,
        checkDuration: Int = this.checkDuration,
        reason: String = this.reason,
        interfaceEvent: String = this.interfaceEvent,
        localBoundSubscriptionId: Int = this.localBoundSubscriptionId,
        codeEntryType: String = this.codeEntryType,
        smsRetrieverResult: String = this.smsRetrieverResult,
        smsRetrieverError: String = this.smsRetrieverError,
        cachedStateAge: Int = this.cachedStateAge,
        lastServerOutcome: String = this.lastServerOutcome,
        isSimPresent: Boolean = this.isSimPresent,
        isSimChanged: Boolean = this.isSimChanged,
        simInfo: SimInfo? = this.simInfo,
    ): SimBindingDiagnosticEvent {
        return SimBindingDiagnosticEvent(
            id = id,
            correlationId = correlationId,
            trigger = trigger,
            networkType = networkType,
            date = date,
            subscriptions = subscriptions,
            activeSubscriptionCount = activeSubscriptionCount,
            backgroundDuration = backgroundDuration,
            checkDuration = checkDuration,
            reason = reason,
            interfaceEvent = interfaceEvent,
            localBoundSubscriptionId = localBoundSubscriptionId,
            codeEntryType = codeEntryType,
            smsRetrieverResult = smsRetrieverResult,
            smsRetrieverError = smsRetrieverError,
            cachedStateAge = cachedStateAge,
            lastServerOutcome = lastServerOutcome,
            isSimPresent = isSimPresent,
            isSimChanged = isSimChanged,
            simInfo = simInfo,
        )
    }
}
