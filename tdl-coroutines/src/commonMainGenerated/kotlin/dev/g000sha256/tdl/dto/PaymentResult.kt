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
 * Contains the result of a payment request.
 *
 * @property success True, if the payment request was successful; otherwise, the verificationUrl will be non-empty.
 * @property verificationUrl URL for additional payment credentials verification.
 */
public class PaymentResult public constructor(
    public val success: Boolean,
    public val verificationUrl: String,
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
        other as PaymentResult
        if (other.success != success) {
            return false
        }
        return other.verificationUrl == verificationUrl
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + success.hashCode()
        hashCode = 31 * hashCode + verificationUrl.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PaymentResult")
            append("(")
            append("success=")
            append(success)
            append(", ")
            append("verificationUrl=")
            append(verificationUrl)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(success: Boolean = this.success, verificationUrl: String = this.verificationUrl): PaymentResult {
        return PaymentResult(
            success = success,
            verificationUrl = verificationUrl,
        )
    }
}
