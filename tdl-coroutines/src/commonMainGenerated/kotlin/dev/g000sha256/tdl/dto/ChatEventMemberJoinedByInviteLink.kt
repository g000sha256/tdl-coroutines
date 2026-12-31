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
 * A new member joined the chat via an invite link.
 *
 * @property inviteLink Invite link used to join the chat.
 * @property viaChatFolderInviteLink True, if the user has joined the chat using an invite link for a chat folder.
 */
public class ChatEventMemberJoinedByInviteLink public constructor(
    public val inviteLink: ChatInviteLink,
    public val viaChatFolderInviteLink: Boolean,
) : ChatEventAction() {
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
        other as ChatEventMemberJoinedByInviteLink
        if (other.inviteLink != inviteLink) {
            return false
        }
        return other.viaChatFolderInviteLink == viaChatFolderInviteLink
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + inviteLink.hashCode()
        hashCode = 31 * hashCode + viaChatFolderInviteLink.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatEventMemberJoinedByInviteLink")
            append("(")
            append("inviteLink=")
            append(inviteLink)
            append(", ")
            append("viaChatFolderInviteLink=")
            append(viaChatFolderInviteLink)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(inviteLink: ChatInviteLink = this.inviteLink, viaChatFolderInviteLink: Boolean = this.viaChatFolderInviteLink): ChatEventMemberJoinedByInviteLink {
        return ChatEventMemberJoinedByInviteLink(
            inviteLink = inviteLink,
            viaChatFolderInviteLink = viaChatFolderInviteLink,
        )
    }
}
