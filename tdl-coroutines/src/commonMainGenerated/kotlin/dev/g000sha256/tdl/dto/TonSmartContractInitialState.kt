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
import kotlin.ByteArray
import kotlin.Int
import kotlin.String

/**
 * Describes initial state of a smart contract on the TON blockchain.
 *
 * @property code Code of the smart contract.
 * @property data Initial data of the smart contract.
 */
public class TonSmartContractInitialState public constructor(
    public val code: ByteArray = byteArrayOf(),
    public val data: ByteArray = byteArrayOf(),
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
        other as TonSmartContractInitialState
        val codeEquals = other.code.contentEquals(code)
        if (!codeEquals) {
            return false
        }
        return other.data.contentEquals(data)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + code.contentHashCode()
        hashCode = 31 * hashCode + data.contentHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("TonSmartContractInitialState")
            append("(")
            append("code=")
            code
                .contentToString()
                .also { append(it) }
            append(", ")
            append("data=")
            data
                .contentToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(code: ByteArray = this.code, data: ByteArray = this.data): TonSmartContractInitialState {
        return TonSmartContractInitialState(
            code = code,
            data = data,
        )
    }
}
