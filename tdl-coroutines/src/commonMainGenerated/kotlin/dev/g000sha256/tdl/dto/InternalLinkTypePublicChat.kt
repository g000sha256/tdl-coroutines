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
 * The link is a link to a chat by its username. Call searchPublicChat with the given chat username to process the link. If the chat is found, open its profile information screen or the chat itself. If the draft text isn't empty and the chat is a private chat with a regular user, then put the draft text in the input field.
 *
 * @property chatUsername Username of the chat.
 * @property draftText Draft text for the message to send in the chat.
 * @property openProfile True, if the chat profile information screen must be opened; otherwise, the chat itself must be opened.
 * @property unpaidMessagesToken Token that allows the current user to send unpaid messages; may be empty if none. If the token isn't empty and the chat is a private chat with a regular user, then call applyUnpaidMessagesToken with the user and the token.
 */
public class InternalLinkTypePublicChat public constructor(
    public val chatUsername: String,
    public val draftText: String,
    public val openProfile: Boolean,
    public val unpaidMessagesToken: String,
) : InternalLinkType() {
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
        other as InternalLinkTypePublicChat
        if (other.chatUsername != chatUsername) {
            return false
        }
        if (other.draftText != draftText) {
            return false
        }
        if (other.openProfile != openProfile) {
            return false
        }
        return other.unpaidMessagesToken == unpaidMessagesToken
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatUsername.hashCode()
        hashCode = 31 * hashCode + draftText.hashCode()
        hashCode = 31 * hashCode + openProfile.hashCode()
        hashCode = 31 * hashCode + unpaidMessagesToken.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InternalLinkTypePublicChat")
            append("(")
            append("chatUsername=")
            append(chatUsername)
            append(", ")
            append("draftText=")
            append(draftText)
            append(", ")
            append("openProfile=")
            append(openProfile)
            append(", ")
            append("unpaidMessagesToken=")
            append(unpaidMessagesToken)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        chatUsername: String = this.chatUsername,
        draftText: String = this.draftText,
        openProfile: Boolean = this.openProfile,
        unpaidMessagesToken: String = this.unpaidMessagesToken,
    ): InternalLinkTypePublicChat {
        return InternalLinkTypePublicChat(
            chatUsername = chatUsername,
            draftText = draftText,
            openProfile = openProfile,
            unpaidMessagesToken = unpaidMessagesToken,
        )
    }
}
