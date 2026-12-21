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

package dev.g000sha256.tdl.function

import dev.g000sha256.tdl.dto.GiftForResaleOrder
import dev.g000sha256.tdl.dto.UpgradedGiftAttributeId
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.LongArray
import kotlin.String

internal class SearchGiftsForResale internal constructor(
    internal val giftIds: LongArray,
    internal val query: String,
    internal val order: GiftForResaleOrder,
    internal val reverseOrder: Boolean,
    internal val forCrafting: Boolean,
    internal val forStars: Boolean,
    internal val forGrams: Boolean,
    internal val forFragment: Boolean,
    internal val attributes: Array<UpgradedGiftAttributeId>,
    internal val offset: String,
    internal val limit: Int,
)
