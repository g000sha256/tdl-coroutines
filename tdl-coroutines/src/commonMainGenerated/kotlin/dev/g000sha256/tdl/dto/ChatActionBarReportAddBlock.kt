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
 * The chat is a private or secret chat, which can be reported using the method reportChat, or the other user can be blocked using the method setMessageSenderBlockList, or the other user can be added to the contact list using the method addContact. If the chat is a private chat with a user with an emoji status, then a notice about emoji status usage must be shown.
 *
 * @property canUnarchive If true, the chat was automatically archived and can be moved back to the main chat list using addChatToList simultaneously with setting chat notification settings to default using setChatNotificationSettings.
 * @property accountInfo Basic information about the other user in the chat; may be null if unknown.
 */
public class ChatActionBarReportAddBlock public constructor(
    public val canUnarchive: Boolean,
    public val accountInfo: AccountInfo? = null,
) : ChatActionBar() {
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
        other as ChatActionBarReportAddBlock
        if (other.canUnarchive != canUnarchive) {
            return false
        }
        return other.accountInfo == accountInfo
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + canUnarchive.hashCode()
        hashCode = 31 * hashCode + accountInfo.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatActionBarReportAddBlock")
            append("(")
            append("canUnarchive=")
            append(canUnarchive)
            append(", ")
            append("accountInfo=")
            append(accountInfo)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(canUnarchive: Boolean = this.canUnarchive, accountInfo: AccountInfo? = this.accountInfo): ChatActionBarReportAddBlock {
        return ChatActionBarReportAddBlock(
            canUnarchive = canUnarchive,
            accountInfo = accountInfo,
        )
    }
}
