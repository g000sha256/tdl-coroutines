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
 * Describes a payment method of an on-ramp provider.
 *
 * @property name Name of the method.
 * @property isAvailable True, if the method is available to the user.
 */
public class OnRampPaymentMethod public constructor(
    public val name: String,
    public val isAvailable: Boolean,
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
        other as OnRampPaymentMethod
        if (other.name != name) {
            return false
        }
        return other.isAvailable == isAvailable
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + isAvailable.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("OnRampPaymentMethod")
            append("(")
            append("name=")
            append(name)
            append(", ")
            append("isAvailable=")
            append(isAvailable)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(name: String = this.name, isAvailable: Boolean = this.isAvailable): OnRampPaymentMethod {
        return OnRampPaymentMethod(
            name = name,
            isAvailable = isAvailable,
        )
    }
}
