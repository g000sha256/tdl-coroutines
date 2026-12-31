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
 * A message was sent by an opened Web App, so the Web App needs to be closed.
 *
 * @property webAppLaunchId Identifier of the Web App launch.
 */
public class UpdateWebAppMessageSent public constructor(
    public val webAppLaunchId: Long,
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
        other as UpdateWebAppMessageSent
        return other.webAppLaunchId == webAppLaunchId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + webAppLaunchId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateWebAppMessageSent")
            append("(")
            append("webAppLaunchId=")
            append(webAppLaunchId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(webAppLaunchId: Long = this.webAppLaunchId): UpdateWebAppMessageSent {
        return UpdateWebAppMessageSent(
            webAppLaunchId = webAppLaunchId,
        )
    }
}
