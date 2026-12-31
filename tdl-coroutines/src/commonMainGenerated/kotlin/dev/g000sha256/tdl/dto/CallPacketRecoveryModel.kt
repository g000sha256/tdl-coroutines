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
 * Describes a model for recovery of lost packets in calls.
 *
 * @property version Version of the model.
 * @property model File with the model.
 */
public class CallPacketRecoveryModel public constructor(
    public val version: Int,
    public val model: Document,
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
        other as CallPacketRecoveryModel
        if (other.version != version) {
            return false
        }
        return other.model == model
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + version.hashCode()
        hashCode = 31 * hashCode + model.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("CallPacketRecoveryModel")
            append("(")
            append("version=")
            append(version)
            append(", ")
            append("model=")
            append(model)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(version: Int = this.version, model: Document = this.model): CallPacketRecoveryModel {
        return CallPacketRecoveryModel(
            version = version,
            model = model,
        )
    }
}
