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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.IntArray
import kotlin.String

/**
 * Contains a list of interest categories.
 *
 * @property categories List of available interest categories.
 * @property selectedCategoryIds Identifiers of the interest categories chosen by the current user.
 */
public class NewsfeedInterestCategories public constructor(
    public val categories: Array<NewsfeedInterestCategory> = emptyArray(),
    public val selectedCategoryIds: IntArray = intArrayOf(),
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
        other as NewsfeedInterestCategories
        val categoriesEquals = other.categories.contentDeepEquals(categories)
        if (!categoriesEquals) {
            return false
        }
        return other.selectedCategoryIds.contentEquals(selectedCategoryIds)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + categories.contentDeepHashCode()
        hashCode = 31 * hashCode + selectedCategoryIds.contentHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedInterestCategories")
            append("(")
            append("categories=")
            categories
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("selectedCategoryIds=")
            selectedCategoryIds
                .contentToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(categories: Array<NewsfeedInterestCategory> = this.categories, selectedCategoryIds: IntArray = this.selectedCategoryIds): NewsfeedInterestCategories {
        return NewsfeedInterestCategories(
            categories = categories,
            selectedCategoryIds = selectedCategoryIds,
        )
    }
}
