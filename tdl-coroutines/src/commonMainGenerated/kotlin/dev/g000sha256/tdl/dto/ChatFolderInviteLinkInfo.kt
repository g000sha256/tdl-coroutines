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
import kotlin.collections.List

/**
 * Contains information about an invite link to a chat folder.
 *
 * @property chatFolderInfo Basic information about the chat folder; the chat folder identifier will be 0 if the user doesn't have the chat folder yet.
 * @property missingChatIds Identifiers of the chats from the link that aren't added to the folder yet.
 * @property addedChatIds Identifiers of the chats from the link that are added to the folder already.
 */
public class ChatFolderInviteLinkInfo public constructor(
    public val chatFolderInfo: ChatFolderInfo,
    public val missingChatIds: List<Long>,
    public val addedChatIds: List<Long>,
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
        other as ChatFolderInviteLinkInfo
        if (other.chatFolderInfo != chatFolderInfo) {
            return false
        }
        if (other.missingChatIds != missingChatIds) {
            return false
        }
        return other.addedChatIds == addedChatIds
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatFolderInfo.hashCode()
        hashCode = 31 * hashCode + missingChatIds.hashCode()
        hashCode = 31 * hashCode + addedChatIds.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatFolderInviteLinkInfo")
            append("(")
            append("chatFolderInfo=")
            append(chatFolderInfo)
            append(", ")
            append("missingChatIds=")
            append(missingChatIds)
            append(", ")
            append("addedChatIds=")
            append(addedChatIds)
            append(")")
        }
    }
}
