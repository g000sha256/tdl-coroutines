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
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * An approval from a guard bot through a Web App is required to join the chat.
 *
 * @property botUserId Identifier of the guard bot.
 * @property queryId Unique identifier of the join request, which will be used in getGuardBotWebAppUrl and updateChatJoinResult.
 */
public class ChatJoinResultGuardBotApprovalRequired public constructor(
    public val botUserId: Long,
    public val queryId: Long,
) : ChatJoinResult() {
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
        other as ChatJoinResultGuardBotApprovalRequired
        if (other.botUserId != botUserId) {
            return false
        }
        return other.queryId == queryId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + botUserId.hashCode()
        hashCode = 31 * hashCode + queryId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatJoinResultGuardBotApprovalRequired")
            append("(")
            append("botUserId=")
            append(botUserId)
            append(", ")
            append("queryId=")
            append(queryId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(botUserId: Long = this.botUserId, queryId: Long = this.queryId): ChatJoinResultGuardBotApprovalRequired {
        return ChatJoinResultGuardBotApprovalRequired(
            botUserId = botUserId,
            queryId = queryId,
        )
    }
}
