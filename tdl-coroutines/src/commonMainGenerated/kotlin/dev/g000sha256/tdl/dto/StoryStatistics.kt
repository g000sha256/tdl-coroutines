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
 * Detailed statistics about a story.
 *
 * @property storyInteractionGraph A graph containing the number of story views and shares.
 * @property storyReactionGraph A graph containing the number of story reactions.
 */
public class StoryStatistics public constructor(
    public val storyInteractionGraph: StatisticalGraph,
    public val storyReactionGraph: StatisticalGraph,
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
        other as StoryStatistics
        if (other.storyInteractionGraph != storyInteractionGraph) {
            return false
        }
        return other.storyReactionGraph == storyReactionGraph
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + storyInteractionGraph.hashCode()
        hashCode = 31 * hashCode + storyReactionGraph.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("StoryStatistics")
            append("(")
            append("storyInteractionGraph=")
            append(storyInteractionGraph)
            append(", ")
            append("storyReactionGraph=")
            append(storyReactionGraph)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(storyInteractionGraph: StatisticalGraph = this.storyInteractionGraph, storyReactionGraph: StatisticalGraph = this.storyReactionGraph): StoryStatistics {
        return StoryStatistics(
            storyInteractionGraph = storyInteractionGraph,
            storyReactionGraph = storyReactionGraph,
        )
    }
}
