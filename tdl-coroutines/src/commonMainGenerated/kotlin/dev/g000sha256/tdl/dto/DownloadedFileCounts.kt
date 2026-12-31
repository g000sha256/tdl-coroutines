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
 * Contains the number of files being downloaded and recently downloaded files found.
 *
 * @property activeCount Number of active file downloads found, including paused.
 * @property pausedCount Number of paused file downloads found.
 * @property completedCount Number of completed file downloads found.
 */
public class DownloadedFileCounts public constructor(
    public val activeCount: Int,
    public val pausedCount: Int,
    public val completedCount: Int,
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
        other as DownloadedFileCounts
        if (other.activeCount != activeCount) {
            return false
        }
        if (other.pausedCount != pausedCount) {
            return false
        }
        return other.completedCount == completedCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + activeCount.hashCode()
        hashCode = 31 * hashCode + pausedCount.hashCode()
        hashCode = 31 * hashCode + completedCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("DownloadedFileCounts")
            append("(")
            append("activeCount=")
            append(activeCount)
            append(", ")
            append("pausedCount=")
            append(pausedCount)
            append(", ")
            append("completedCount=")
            append(completedCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        activeCount: Int = this.activeCount,
        pausedCount: Int = this.pausedCount,
        completedCount: Int = this.completedCount,
    ): DownloadedFileCounts {
        return DownloadedFileCounts(
            activeCount = activeCount,
            pausedCount = pausedCount,
            completedCount = completedCount,
        )
    }
}
