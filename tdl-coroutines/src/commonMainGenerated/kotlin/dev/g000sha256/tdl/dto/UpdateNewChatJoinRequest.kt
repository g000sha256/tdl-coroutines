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
 * A user sent a join request to a chat; for bots only.
 *
 * @property chatId Chat identifier.
 * @property request Join request.
 * @property userChatId Chat identifier of the private chat with the user.
 * @property inviteLink The invite link that was used to send the join request; may be null.
 * @property queryId Identifier of the join request query, which can be used in answerChatJoinRequestQuery; 0 if none.
 */
public class UpdateNewChatJoinRequest public constructor(
    public val chatId: Long,
    public val request: ChatJoinRequest,
    public val userChatId: Long,
    public val inviteLink: ChatInviteLink? = null,
    public val queryId: Long,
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
        other as UpdateNewChatJoinRequest
        if (other.chatId != chatId) {
            return false
        }
        if (other.request != request) {
            return false
        }
        if (other.userChatId != userChatId) {
            return false
        }
        if (other.inviteLink != inviteLink) {
            return false
        }
        return other.queryId == queryId
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + request.hashCode()
        hashCode = 31 * hashCode + userChatId.hashCode()
        hashCode = 31 * hashCode + inviteLink.hashCode()
        hashCode = 31 * hashCode + queryId.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateNewChatJoinRequest")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("request=")
            append(request)
            append(", ")
            append("userChatId=")
            append(userChatId)
            append(", ")
            append("inviteLink=")
            append(inviteLink)
            append(", ")
            append("queryId=")
            append(queryId)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        chatId: Long = this.chatId,
        request: ChatJoinRequest = this.request,
        userChatId: Long = this.userChatId,
        inviteLink: ChatInviteLink? = this.inviteLink,
        queryId: Long = this.queryId,
    ): UpdateNewChatJoinRequest {
        return UpdateNewChatJoinRequest(
            chatId = chatId,
            request = request,
            userChatId = userChatId,
            inviteLink = inviteLink,
            queryId = queryId,
        )
    }
}
