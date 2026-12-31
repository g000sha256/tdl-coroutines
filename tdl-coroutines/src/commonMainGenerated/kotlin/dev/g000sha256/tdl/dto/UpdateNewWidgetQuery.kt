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
import kotlin.ByteArray
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * A new incoming widget query; for bots only.
 *
 * @property id Unique query identifier.
 * @property senderUserId Identifier of the user who sent the query.
 * @property chatId Identifier of the chat where the query was sent.
 * @property messageId Identifier of the message from which the query originated.
 * @property chatInstance Identifier that uniquely corresponds to the chat to which the message was sent.
 * @property chatType Type of the chat to which the message was sent.
 * @property queryType Type of the query.
 * @property data Data of the query.
 * @property widgetId Identifier of the shared widget from which the query originated; 0 if the widget isn't shared.
 * @property walletCard TON wallet card of the user who sent the query; may be null if none.
 */
public class UpdateNewWidgetQuery public constructor(
    public val id: Long,
    public val senderUserId: Long,
    public val chatId: Long,
    public val messageId: Long,
    public val chatInstance: Long,
    public val chatType: String,
    public val queryType: WidgetQueryType,
    public val data: ByteArray = byteArrayOf(),
    public val widgetId: Long,
    public val walletCard: TonWalletCard? = null,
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
        other as UpdateNewWidgetQuery
        if (other.id != id) {
            return false
        }
        if (other.senderUserId != senderUserId) {
            return false
        }
        if (other.chatId != chatId) {
            return false
        }
        if (other.messageId != messageId) {
            return false
        }
        if (other.chatInstance != chatInstance) {
            return false
        }
        if (other.chatType != chatType) {
            return false
        }
        if (other.queryType != queryType) {
            return false
        }
        val dataEquals = other.data.contentEquals(data)
        if (!dataEquals) {
            return false
        }
        if (other.widgetId != widgetId) {
            return false
        }
        return other.walletCard == walletCard
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + senderUserId.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + messageId.hashCode()
        hashCode = 31 * hashCode + chatInstance.hashCode()
        hashCode = 31 * hashCode + chatType.hashCode()
        hashCode = 31 * hashCode + queryType.hashCode()
        hashCode = 31 * hashCode + data.contentHashCode()
        hashCode = 31 * hashCode + widgetId.hashCode()
        hashCode = 31 * hashCode + walletCard.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateNewWidgetQuery")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("senderUserId=")
            append(senderUserId)
            append(", ")
            append("chatId=")
            append(chatId)
            append(", ")
            append("messageId=")
            append(messageId)
            append(", ")
            append("chatInstance=")
            append(chatInstance)
            append(", ")
            append("chatType=")
            append(chatType)
            append(", ")
            append("queryType=")
            append(queryType)
            append(", ")
            append("data=")
            data
                .contentToString()
                .also { append(it) }
            append(", ")
            append("widgetId=")
            append(widgetId)
            append(", ")
            append("walletCard=")
            append(walletCard)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        senderUserId: Long = this.senderUserId,
        chatId: Long = this.chatId,
        messageId: Long = this.messageId,
        chatInstance: Long = this.chatInstance,
        chatType: String = this.chatType,
        queryType: WidgetQueryType = this.queryType,
        data: ByteArray = this.data,
        widgetId: Long = this.widgetId,
        walletCard: TonWalletCard? = this.walletCard,
    ): UpdateNewWidgetQuery {
        return UpdateNewWidgetQuery(
            id = id,
            senderUserId = senderUserId,
            chatId = chatId,
            messageId = messageId,
            chatInstance = chatInstance,
            chatType = chatType,
            queryType = queryType,
            data = data,
            widgetId = widgetId,
            walletCard = walletCard,
        )
    }
}
