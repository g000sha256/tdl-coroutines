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
 * Related articles; instant view only.
 *
 * @property header Block header.
 * @property articles List of related articles.
 */
public class PageBlockRelatedArticles public constructor(
    public val header: RichText,
    public val articles: Array<PageBlockRelatedArticle> = emptyArray(),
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
        other as PageBlockRelatedArticles
        if (other.header != header) {
            return false
        }
        return other.articles.contentDeepEquals(articles)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + header.hashCode()
        hashCode = 31 * hashCode + articles.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("PageBlockRelatedArticles")
            append("(")
            append("header=")
            append(header)
            append(", ")
            append("articles=")
            articles
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(header: RichText = this.header, articles: Array<PageBlockRelatedArticle> = this.articles): PageBlockRelatedArticles {
        return PageBlockRelatedArticles(
            header = header,
            articles = articles,
        )
    }
}
