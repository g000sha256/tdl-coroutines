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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.String

/**
 * A full list of available network statistic entries.
 *
 * @property sinceDate Point in time (Unix timestamp) from which the statistics are collected.
 * @property entries Network statistics entries.
 */
public class NetworkStatistics public constructor(
    public val sinceDate: Int,
    public val entries: Array<NetworkStatisticsEntry> = emptyArray(),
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
        other as NetworkStatistics
        if (other.sinceDate != sinceDate) {
            return false
        }
        return other.entries.contentDeepEquals(entries)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + sinceDate.hashCode()
        hashCode = 31 * hashCode + entries.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NetworkStatistics")
            append("(")
            append("sinceDate=")
            append(sinceDate)
            append(", ")
            append("entries=")
            entries
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(sinceDate: Int = this.sinceDate, entries: Array<NetworkStatisticsEntry> = this.entries): NetworkStatistics {
        return NetworkStatistics(
            sinceDate = sinceDate,
            entries = entries,
        )
    }
}
