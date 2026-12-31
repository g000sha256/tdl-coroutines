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
 * Contains information about a topic in a channel direct messages chat administered by the current user.
 *
 * @property chatId Identifier of the chat to which the topic belongs.
 * @property id Unique topic identifier.
 * @property senderId Identifier of the user or chat that sends the messages to the topic.
 * @property order A parameter used to determine the order of the topic in the topic list. Topics must be sorted by the order in descending order.
 * @property canSendUnpaidMessages True, if the other party can send unpaid messages even if the chat has paid messages enabled.
 * @property isMarkedAsUnread True, if the topic is marked as unread.
 * @property unreadCount Number of unread messages in the chat.
 * @property lastReadInboxMessageId Identifier of the last read incoming message.
 * @property lastReadOutboxMessageId Identifier of the last read outgoing message.
 * @property unreadReactionCount Number of messages with unread reactions in the chat.
 * @property lastMessage Last message in the topic; may be null if none or unknown.
 * @property draftMessage A draft of a message in the topic; may be null if none.
 */
public class DirectMessagesChatTopic public constructor(
    public val chatId: Long,
    public val id: Long,
    public val senderId: MessageSender,
    public val order: Long,
    public val canSendUnpaidMessages: Boolean,
    public val isMarkedAsUnread: Boolean,
    public val unreadCount: Long,
    public val lastReadInboxMessageId: Long,
    public val lastReadOutboxMessageId: Long,
    public val unreadReactionCount: Long,
    public val lastMessage: Message? = null,
    public val draftMessage: DraftMessage? = null,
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
        other as DirectMessagesChatTopic
        if (other.chatId != chatId) {
            return false
        }
        if (other.id != id) {
            return false
        }
        if (other.senderId != senderId) {
            return false
        }
        if (other.order != order) {
            return false
        }
        if (other.canSendUnpaidMessages != canSendUnpaidMessages) {
            return false
        }
        if (other.isMarkedAsUnread != isMarkedAsUnread) {
            return false
        }
        if (other.unreadCount != unreadCount) {
            return false
        }
        if (other.lastReadInboxMessageId != lastReadInboxMessageId) {
            return false
        }
        if (other.lastReadOutboxMessageId != lastReadOutboxMessageId) {
            return false
        }
        if (other.unreadReactionCount != unreadReactionCount) {
            return false
        }
        if (other.lastMessage != lastMessage) {
            return false
        }
        return other.draftMessage == draftMessage
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + senderId.hashCode()
        hashCode = 31 * hashCode + order.hashCode()
        hashCode = 31 * hashCode + canSendUnpaidMessages.hashCode()
        hashCode = 31 * hashCode + isMarkedAsUnread.hashCode()
        hashCode = 31 * hashCode + unreadCount.hashCode()
        hashCode = 31 * hashCode + lastReadInboxMessageId.hashCode()
        hashCode = 31 * hashCode + lastReadOutboxMessageId.hashCode()
        hashCode = 31 * hashCode + unreadReactionCount.hashCode()
        hashCode = 31 * hashCode + lastMessage.hashCode()
        hashCode = 31 * hashCode + draftMessage.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("DirectMessagesChatTopic")
            append("(")
            append("chatId=")
            append(chatId)
            append(", ")
            append("id=")
            append(id)
            append(", ")
            append("senderId=")
            append(senderId)
            append(", ")
            append("order=")
            append(order)
            append(", ")
            append("canSendUnpaidMessages=")
            append(canSendUnpaidMessages)
            append(", ")
            append("isMarkedAsUnread=")
            append(isMarkedAsUnread)
            append(", ")
            append("unreadCount=")
            append(unreadCount)
            append(", ")
            append("lastReadInboxMessageId=")
            append(lastReadInboxMessageId)
            append(", ")
            append("lastReadOutboxMessageId=")
            append(lastReadOutboxMessageId)
            append(", ")
            append("unreadReactionCount=")
            append(unreadReactionCount)
            append(", ")
            append("lastMessage=")
            append(lastMessage)
            append(", ")
            append("draftMessage=")
            append(draftMessage)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        chatId: Long = this.chatId,
        id: Long = this.id,
        senderId: MessageSender = this.senderId,
        order: Long = this.order,
        canSendUnpaidMessages: Boolean = this.canSendUnpaidMessages,
        isMarkedAsUnread: Boolean = this.isMarkedAsUnread,
        unreadCount: Long = this.unreadCount,
        lastReadInboxMessageId: Long = this.lastReadInboxMessageId,
        lastReadOutboxMessageId: Long = this.lastReadOutboxMessageId,
        unreadReactionCount: Long = this.unreadReactionCount,
        lastMessage: Message? = this.lastMessage,
        draftMessage: DraftMessage? = this.draftMessage,
    ): DirectMessagesChatTopic {
        return DirectMessagesChatTopic(
            chatId = chatId,
            id = id,
            senderId = senderId,
            order = order,
            canSendUnpaidMessages = canSendUnpaidMessages,
            isMarkedAsUnread = isMarkedAsUnread,
            unreadCount = unreadCount,
            lastReadInboxMessageId = lastReadInboxMessageId,
            lastReadOutboxMessageId = lastReadOutboxMessageId,
            unreadReactionCount = unreadReactionCount,
            lastMessage = lastMessage,
            draftMessage = draftMessage,
        )
    }
}
