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
 * An authentication code is a phrase of multiple words delivered via an SMS message to the specified phone number; unofficial applications may not receive this type of code.
 *
 * @property firstWord The first word of the phrase if known.
 */
public class AuthenticationCodeTypeSmsPhrase public constructor(
    public val firstWord: String,
) : AuthenticationCodeType() {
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
        other as AuthenticationCodeTypeSmsPhrase
        return other.firstWord == firstWord
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + firstWord.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("AuthenticationCodeTypeSmsPhrase")
            append("(")
            append("firstWord=")
            append(firstWord)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(firstWord: String = this.firstWord): AuthenticationCodeTypeSmsPhrase {
        return AuthenticationCodeTypeSmsPhrase(
            firstWord = firstWord,
        )
    }
}
