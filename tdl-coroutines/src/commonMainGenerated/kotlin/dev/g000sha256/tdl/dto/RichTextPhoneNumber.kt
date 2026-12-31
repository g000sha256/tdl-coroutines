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
 * A rich text phone number.
 *
 * @property text Text.
 * @property phoneNumber Phone number.
 */
public class RichTextPhoneNumber public constructor(
    public val text: RichText,
    public val phoneNumber: String,
) : RichText() {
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
        other as RichTextPhoneNumber
        if (other.text != text) {
            return false
        }
        return other.phoneNumber == phoneNumber
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + text.hashCode()
        hashCode = 31 * hashCode + phoneNumber.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("RichTextPhoneNumber")
            append("(")
            append("text=")
            append(text)
            append(", ")
            append("phoneNumber=")
            append(phoneNumber)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(text: RichText = this.text, phoneNumber: String = this.phoneNumber): RichTextPhoneNumber {
        return RichTextPhoneNumber(
            text = text,
            phoneNumber = phoneNumber,
        )
    }
}
