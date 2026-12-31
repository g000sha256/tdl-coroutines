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
import kotlin.String

/**
 * An expandable block quote.
 *
 * @property blocks Quote blocks.
 * @property credit Quote credit; may be null if none.
 */
public class PageBlockExpandableBlockQuote public constructor(
    public val blocks: Array<PageBlock> = emptyArray(),
    public val credit: RichText? = null,
) : PageBlock() {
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
        other as PageBlockExpandableBlockQuote
        val blocksEquals = other.blocks.contentDeepEquals(blocks)
        if (!blocksEquals) {
            return false
        }
        return other.credit == credit
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + blocks.contentDeepHashCode()
        hashCode = 31 * hashCode + credit.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PageBlockExpandableBlockQuote")
            append("(")
            append("blocks=")
            blocks
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("credit=")
            append(credit)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(blocks: Array<PageBlock> = this.blocks, credit: RichText? = this.credit): PageBlockExpandableBlockQuote {
        return PageBlockExpandableBlockQuote(
            blocks = blocks,
            credit = credit,
        )
    }
}
