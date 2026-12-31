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
 * Some data in basicGroupFullInfo has been changed.
 *
 * @property basicGroupId Identifier of a basic group.
 * @property basicGroupFullInfo New full information about the group.
 */
public class UpdateBasicGroupFullInfo public constructor(
    public val basicGroupId: Long,
    public val basicGroupFullInfo: BasicGroupFullInfo,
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
        other as UpdateBasicGroupFullInfo
        if (other.basicGroupId != basicGroupId) {
            return false
        }
        return other.basicGroupFullInfo == basicGroupFullInfo
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + basicGroupId.hashCode()
        hashCode = 31 * hashCode + basicGroupFullInfo.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateBasicGroupFullInfo")
            append("(")
            append("basicGroupId=")
            append(basicGroupId)
            append(", ")
            append("basicGroupFullInfo=")
            append(basicGroupFullInfo)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(basicGroupId: Long = this.basicGroupId, basicGroupFullInfo: BasicGroupFullInfo = this.basicGroupFullInfo): UpdateBasicGroupFullInfo {
        return UpdateBasicGroupFullInfo(
            basicGroupId = basicGroupId,
            basicGroupFullInfo = basicGroupFullInfo,
        )
    }
}
