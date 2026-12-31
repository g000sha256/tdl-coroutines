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
 * The bar for managing a business bot was changed in a chat.
 *
 * @property chatId Chat identifier.
 * @property businessBotManageBar The new value of the business bot manage bar; may be null.
 */
public class UpdateChatBusinessBotManageBar public constructor(
    public val chatId: Long,
    public val businessBotManageBar: BusinessBotManageBar? = null,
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
        other as UpdateChatBusinessBotManageBar
        if (other.chatId != chatId) {
            return false
        }
        return other.businessBotManageBar == businessBotManageBar
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + businessBotManageBar.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateChatBusinessBotManageBar")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("businessBotManageBar=")
            append(businessBotManageBar)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(chatId: Long = this.chatId, businessBotManageBar: BusinessBotManageBar? = this.businessBotManageBar): UpdateChatBusinessBotManageBar {
        return UpdateChatBusinessBotManageBar(
            chatId = chatId,
            businessBotManageBar = businessBotManageBar,
        )
    }
}
