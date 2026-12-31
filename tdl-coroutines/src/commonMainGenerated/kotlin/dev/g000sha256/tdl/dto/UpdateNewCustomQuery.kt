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
import kotlin.Long
import kotlin.String

/**
 * A new incoming query; for bots only.
 *
 * @property id The query identifier.
 * @property data JSON-serialized query data.
 * @property timeout Query timeout.
 */
public class UpdateNewCustomQuery public constructor(
    public val id: Long,
    public val data: String,
    public val timeout: Int,
) : Update() {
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
        other as UpdateNewCustomQuery
        if (other.id != id) {
            return false
        }
        if (other.data != data) {
            return false
        }
        return other.timeout == timeout
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + data.hashCode()
        hashCode = 31 * hashCode + timeout.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateNewCustomQuery")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("data=")
            append(data)
            append(", ")
            append("timeout=")
            append(timeout)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        data: String = this.data,
        timeout: Int = this.timeout,
    ): UpdateNewCustomQuery {
        return UpdateNewCustomQuery(
            id = id,
            data = data,
            timeout = timeout,
        )
    }
}
