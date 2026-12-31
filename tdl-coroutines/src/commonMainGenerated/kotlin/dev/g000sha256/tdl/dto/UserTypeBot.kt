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
 * A bot (see https://core.telegram.org/bots).
 *
 * @property canBeEdited True, if the bot is owned by the current user and can be edited using the methods toggleBotUsernameIsActive, reorderBotActiveUsernames, setBotProfilePhoto, setBotName, setBotInfoDescription, and setBotInfoShortDescription.
 * @property canJoinGroups True, if the bot can be invited to basic group and supergroup chats.
 * @property canReadAllGroupMessages True, if the bot can read all messages in basic group or supergroup chats and not just those addressed to the bot. In private and channel chats a bot can always read all messages.
 * @property hasMainWebApp True, if the bot has the main Web App.
 * @property hasTopics True, if the bot has topics.
 * @property hasTopicSidebar True, if the bot has topics, which are shown in a sidebar.
 * @property allowsUsersToCreateTopics True, if users can create and delete topics in the chat with the bot.
 * @property canManageBots True, if the bot can manage other bots.
 * @property isInline True, if the bot supports inline queries.
 * @property inlineQueryPlaceholder Placeholder for inline queries (displayed in the application input field).
 * @property supportsGuestQueries True, if the bot can be queried by username from any non-secret chat.
 * @property isGuard True, if the bot can be set as a guard bot in supergroup chats.
 * @property needLocation True, if the location of the user is expected to be sent with every inline query to this bot.
 * @property canConnectToBusiness True, if the bot supports connection to user accounts for chat automation.
 * @property canBeAddedToAttachmentMenu True, if the bot can be added to the attachment or side menu.
 * @property activeUserCount The number of recently active users of the bot.
 */
public class UserTypeBot public constructor(
    public val canBeEdited: Boolean,
    public val canJoinGroups: Boolean,
    public val canReadAllGroupMessages: Boolean,
    public val hasMainWebApp: Boolean,
    public val hasTopics: Boolean,
    public val hasTopicSidebar: Boolean,
    public val allowsUsersToCreateTopics: Boolean,
    public val canManageBots: Boolean,
    public val isInline: Boolean,
    public val inlineQueryPlaceholder: String,
    public val supportsGuestQueries: Boolean,
    public val isGuard: Boolean,
    public val needLocation: Boolean,
    public val canConnectToBusiness: Boolean,
    public val canBeAddedToAttachmentMenu: Boolean,
    public val activeUserCount: Int,
) : UserType() {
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
        other as UserTypeBot
        if (other.canBeEdited != canBeEdited) {
            return false
        }
        if (other.canJoinGroups != canJoinGroups) {
            return false
        }
        if (other.canReadAllGroupMessages != canReadAllGroupMessages) {
            return false
        }
        if (other.hasMainWebApp != hasMainWebApp) {
            return false
        }
        if (other.hasTopics != hasTopics) {
            return false
        }
        if (other.hasTopicSidebar != hasTopicSidebar) {
            return false
        }
        if (other.allowsUsersToCreateTopics != allowsUsersToCreateTopics) {
            return false
        }
        if (other.canManageBots != canManageBots) {
            return false
        }
        if (other.isInline != isInline) {
            return false
        }
        if (other.inlineQueryPlaceholder != inlineQueryPlaceholder) {
            return false
        }
        if (other.supportsGuestQueries != supportsGuestQueries) {
            return false
        }
        if (other.isGuard != isGuard) {
            return false
        }
        if (other.needLocation != needLocation) {
            return false
        }
        if (other.canConnectToBusiness != canConnectToBusiness) {
            return false
        }
        if (other.canBeAddedToAttachmentMenu != canBeAddedToAttachmentMenu) {
            return false
        }
        return other.activeUserCount == activeUserCount
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + canBeEdited.hashCode()
        hashCode = 31 * hashCode + canJoinGroups.hashCode()
        hashCode = 31 * hashCode + canReadAllGroupMessages.hashCode()
        hashCode = 31 * hashCode + hasMainWebApp.hashCode()
        hashCode = 31 * hashCode + hasTopics.hashCode()
        hashCode = 31 * hashCode + hasTopicSidebar.hashCode()
        hashCode = 31 * hashCode + allowsUsersToCreateTopics.hashCode()
        hashCode = 31 * hashCode + canManageBots.hashCode()
        hashCode = 31 * hashCode + isInline.hashCode()
        hashCode = 31 * hashCode + inlineQueryPlaceholder.hashCode()
        hashCode = 31 * hashCode + supportsGuestQueries.hashCode()
        hashCode = 31 * hashCode + isGuard.hashCode()
        hashCode = 31 * hashCode + needLocation.hashCode()
        hashCode = 31 * hashCode + canConnectToBusiness.hashCode()
        hashCode = 31 * hashCode + canBeAddedToAttachmentMenu.hashCode()
        hashCode = 31 * hashCode + activeUserCount.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UserTypeBot")
            append("(")
            append("canBeEdited=")
            append(canBeEdited)
            append(", ")
            append("canJoinGroups=")
            append(canJoinGroups)
            append(", ")
            append("canReadAllGroupMessages=")
            append(canReadAllGroupMessages)
            append(", ")
            append("hasMainWebApp=")
            append(hasMainWebApp)
            append(", ")
            append("hasTopics=")
            append(hasTopics)
            append(", ")
            append("hasTopicSidebar=")
            append(hasTopicSidebar)
            append(", ")
            append("allowsUsersToCreateTopics=")
            append(allowsUsersToCreateTopics)
            append(", ")
            append("canManageBots=")
            append(canManageBots)
            append(", ")
            append("isInline=")
            append(isInline)
            append(", ")
            append("inlineQueryPlaceholder=")
            append(inlineQueryPlaceholder)
            append(", ")
            append("supportsGuestQueries=")
            append(supportsGuestQueries)
            append(", ")
            append("isGuard=")
            append(isGuard)
            append(", ")
            append("needLocation=")
            append(needLocation)
            append(", ")
            append("canConnectToBusiness=")
            append(canConnectToBusiness)
            append(", ")
            append("canBeAddedToAttachmentMenu=")
            append(canBeAddedToAttachmentMenu)
            append(", ")
            append("activeUserCount=")
            append(activeUserCount)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        canBeEdited: Boolean = this.canBeEdited,
        canJoinGroups: Boolean = this.canJoinGroups,
        canReadAllGroupMessages: Boolean = this.canReadAllGroupMessages,
        hasMainWebApp: Boolean = this.hasMainWebApp,
        hasTopics: Boolean = this.hasTopics,
        hasTopicSidebar: Boolean = this.hasTopicSidebar,
        allowsUsersToCreateTopics: Boolean = this.allowsUsersToCreateTopics,
        canManageBots: Boolean = this.canManageBots,
        isInline: Boolean = this.isInline,
        inlineQueryPlaceholder: String = this.inlineQueryPlaceholder,
        supportsGuestQueries: Boolean = this.supportsGuestQueries,
        isGuard: Boolean = this.isGuard,
        needLocation: Boolean = this.needLocation,
        canConnectToBusiness: Boolean = this.canConnectToBusiness,
        canBeAddedToAttachmentMenu: Boolean = this.canBeAddedToAttachmentMenu,
        activeUserCount: Int = this.activeUserCount,
    ): UserTypeBot {
        return UserTypeBot(
            canBeEdited = canBeEdited,
            canJoinGroups = canJoinGroups,
            canReadAllGroupMessages = canReadAllGroupMessages,
            hasMainWebApp = hasMainWebApp,
            hasTopics = hasTopics,
            hasTopicSidebar = hasTopicSidebar,
            allowsUsersToCreateTopics = allowsUsersToCreateTopics,
            canManageBots = canManageBots,
            isInline = isInline,
            inlineQueryPlaceholder = inlineQueryPlaceholder,
            supportsGuestQueries = supportsGuestQueries,
            isGuard = isGuard,
            needLocation = needLocation,
            canConnectToBusiness = canConnectToBusiness,
            canBeAddedToAttachmentMenu = canBeAddedToAttachmentMenu,
            activeUserCount = activeUserCount,
        )
    }
}
