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
import kotlin.String

/**
 * Describes a widget that must be shown instead of the bot's profile.
 *
 * @property html HTML code of the widget.
 * @property publicData Public data of the widget.
 * @property chatData Data of the widget that is specific to the current user.
 * @property isBotStarted True, if the current user has started the bot. If false, then the widget must be initialized without information about the current user and their TON wallet, and canSendQueries is always false.
 * @property canSendQueries True, if the widget can send queries to the bot.
 * @property canSendBackgroundQueries True, if the widget can send queries to the bot in the background.
 */
public class BotProfileWidget public constructor(
    public val html: String,
    public val publicData: String,
    public val chatData: String,
    public val isBotStarted: Boolean,
    public val canSendQueries: Boolean,
    public val canSendBackgroundQueries: Boolean,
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
        other as BotProfileWidget
        if (other.html != html) {
            return false
        }
        if (other.publicData != publicData) {
            return false
        }
        if (other.chatData != chatData) {
            return false
        }
        if (other.isBotStarted != isBotStarted) {
            return false
        }
        if (other.canSendQueries != canSendQueries) {
            return false
        }
        return other.canSendBackgroundQueries == canSendBackgroundQueries
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + html.hashCode()
        hashCode = 31 * hashCode + publicData.hashCode()
        hashCode = 31 * hashCode + chatData.hashCode()
        hashCode = 31 * hashCode + isBotStarted.hashCode()
        hashCode = 31 * hashCode + canSendQueries.hashCode()
        hashCode = 31 * hashCode + canSendBackgroundQueries.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("BotProfileWidget")
            append("(")
            append("html=")
            append(html)
            append(", ")
            append("publicData=")
            append(publicData)
            append(", ")
            append("chatData=")
            append(chatData)
            append(", ")
            append("isBotStarted=")
            append(isBotStarted)
            append(", ")
            append("canSendQueries=")
            append(canSendQueries)
            append(", ")
            append("canSendBackgroundQueries=")
            append(canSendBackgroundQueries)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        html: String = this.html,
        publicData: String = this.publicData,
        chatData: String = this.chatData,
        isBotStarted: Boolean = this.isBotStarted,
        canSendQueries: Boolean = this.canSendQueries,
        canSendBackgroundQueries: Boolean = this.canSendBackgroundQueries,
    ): BotProfileWidget {
        return BotProfileWidget(
            html = html,
            publicData = publicData,
            chatData = chatData,
            isBotStarted = isBotStarted,
            canSendQueries = canSendQueries,
            canSendBackgroundQueries = canSendBackgroundQueries,
        )
    }
}
