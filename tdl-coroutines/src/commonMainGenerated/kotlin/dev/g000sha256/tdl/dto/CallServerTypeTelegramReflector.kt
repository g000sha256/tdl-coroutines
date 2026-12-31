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
import kotlin.ByteArray
import kotlin.Int
import kotlin.String

/**
 * A Telegram call reflector.
 *
 * @property peerTag A peer tag to be used with the reflector.
 * @property isTcp True, if the server uses TCP instead of UDP.
 */
public class CallServerTypeTelegramReflector public constructor(
    public val peerTag: ByteArray = byteArrayOf(),
    public val isTcp: Boolean,
) : CallServerType() {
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
        other as CallServerTypeTelegramReflector
        val peerTagEquals = other.peerTag.contentEquals(peerTag)
        if (!peerTagEquals) {
            return false
        }
        return other.isTcp == isTcp
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + peerTag.contentHashCode()
        hashCode = 31 * hashCode + isTcp.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CallServerTypeTelegramReflector")
            append("(")
            append("peerTag=")
            peerTag
                .contentToString()
                .also { append(it) }
            append(", ")
            append("isTcp=")
            append(isTcp)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(peerTag: ByteArray = this.peerTag, isTcp: Boolean = this.isTcp): CallServerTypeTelegramReflector {
        return CallServerTypeTelegramReflector(
            peerTag = peerTag,
            isTcp = isTcp,
        )
    }
}
