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
import kotlin.collections.List

/**
 * The list of actions suggested to the user has changed.
 *
 * @property addedActions Added suggested actions.
 * @property removedActions Removed suggested actions.
 */
public class UpdateSuggestedActions public constructor(
    public val addedActions: List<SuggestedAction>,
    public val removedActions: List<SuggestedAction>,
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
        other as UpdateSuggestedActions
        if (other.addedActions != addedActions) {
            return false
        }
        return other.removedActions == removedActions
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + addedActions.hashCode()
        hashCode = 31 * hashCode + removedActions.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateSuggestedActions")
            append("(")
            append("addedActions=")
            append(addedActions)
            append(", ")
            append("removedActions=")
            append(removedActions)
            append(")")
        }
    }
}
