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
 * A join request from the user was completed.
 *
 * @property queryId Identifier of the join request query as received in chatJoinResultGuardBotApprovalRequired. If the corresponding Web App is still open, then it must be closed.
 * @property chatId Identifier of the joined chat, or 0 if the request wasn't approved.
 * @property result Result of the join.
 */
public class UpdateChatJoinResult public constructor(
    public val queryId: Long,
    public val chatId: Long,
    public val result: ChatJoinRequestResult,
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
        other as UpdateChatJoinResult
        if (other.queryId != queryId) {
            return false
        }
        if (other.chatId != chatId) {
            return false
        }
        return other.result == result
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + queryId.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + result.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateChatJoinResult")
            append("(")
            append("queryId=")
            append(queryId)
            append(", ")
            append("chatId=")
            append(chatId)
            append(", ")
            append("result=")
            append(result)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        queryId: Long = this.queryId,
        chatId: Long = this.chatId,
        result: ChatJoinRequestResult = this.result,
    ): UpdateChatJoinResult {
        return UpdateChatJoinResult(
            queryId = queryId,
            chatId = chatId,
            result = result,
        )
    }
}
