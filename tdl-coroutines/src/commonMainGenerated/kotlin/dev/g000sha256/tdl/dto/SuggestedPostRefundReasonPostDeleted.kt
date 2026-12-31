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
 * The post was refunded because it was deleted by channel administrators in less than getOption(&quot;suggested&#95;post&#95;lifetime&#95;min&quot;) seconds.
 */
public class SuggestedPostRefundReasonPostDeleted public constructor() : SuggestedPostRefundReason() {
    override fun equals(other: Any?): Boolean {
        if (other === this) {
            return true
        }
        if (other == null) {
            return false
        }
        return this::class == other::class
    }

    override fun hashCode(): Int {
        return this::class.hashCode()
    }

    override fun toString(): String {
        return "SuggestedPostRefundReasonPostDeleted()"
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(): SuggestedPostRefundReasonPostDeleted {
        return SuggestedPostRefundReasonPostDeleted()
    }
}
