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
 * Data from a Web App has been received; for bots only.
 *
 * @property buttonText Text of the keyboardButtonTypeWebApp button that opened the Web App.
 * @property data The data.
 */
public class MessageWebAppDataReceived public constructor(
    public val buttonText: String,
    public val data: String,
) : MessageContent() {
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
        other as MessageWebAppDataReceived
        if (other.buttonText != buttonText) {
            return false
        }
        return other.data == data
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + buttonText.hashCode()
        hashCode = 31 * hashCode + data.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageWebAppDataReceived")
            append("(")
            append("buttonText=")
            append(buttonText)
            append(", ")
            append("data=")
            append(data)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(buttonText: String = this.buttonText, data: String = this.data): MessageWebAppDataReceived {
        return MessageWebAppDataReceived(
            buttonText = buttonText,
            data = data,
        )
    }
}
