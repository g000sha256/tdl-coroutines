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
 * Represents a bot that can be added to the attachment or side menu.
 *
 * @property botUserId User identifier of the bot.
 * @property supportsSelfChat True, if the bot supports opening from the attachment menu in the chat with the bot.
 * @property supportsUserChats True, if the bot supports opening from the attachment menu in private chats with ordinary users.
 * @property supportsBotChats True, if the bot supports opening from the attachment menu in private chats with other bots.
 * @property supportsGroupChats True, if the bot supports opening from the attachment menu in basic group and supergroup chats.
 * @property supportsChannelChats True, if the bot supports opening from the attachment menu in channel chats.
 * @property requestWriteAccess True, if the user must be asked for the permission to send messages to the bot.
 * @property isAdded True, if the bot was explicitly added by the user. If the bot isn't added, then, on the first bot launch, toggleBotIsAddedToAttachmentMenu must be called and the bot must be added or removed.
 * @property showInAttachmentMenu True, if the bot must be shown in the attachment menu.
 * @property showInSideMenu True, if the bot must be shown in the side menu.
 * @property showDisclaimerInSideMenu True, if a disclaimer explaining why the bot is shown in the side menu is needed.
 * @property name Name for the bot in the attachment menu.
 * @property nameColor Color to highlight the selected name of the bot if appropriate; may be null.
 * @property defaultIcon Default icon for the bot in SVG format; may be null.
 * @property iosStaticIcon Icon for the bot in SVG format for the official iOS app; may be null.
 * @property iosAnimatedIcon Icon for the bot in TGS format for the official iOS app; may be null.
 * @property iosSideMenuIcon Icon for the bot in PNG format for the official iOS app side menu; may be null.
 * @property androidIcon Icon for the bot in TGS format for the official Android app; may be null.
 * @property androidSideMenuIcon Icon for the bot in SVG format for the official Android app side menu; may be null.
 * @property macosIcon Icon for the bot in TGS format for the official native macOS app; may be null.
 * @property macosSideMenuIcon Icon for the bot in PNG format for the official macOS app side menu; may be null.
 * @property iconColor Color to highlight the selected icon of the bot if appropriate; may be null.
 * @property webAppPlaceholder Default placeholder for opened Web Apps in SVG format; may be null.
 */
public class AttachmentMenuBot public constructor(
    public val botUserId: Long,
    public val supportsSelfChat: Boolean,
    public val supportsUserChats: Boolean,
    public val supportsBotChats: Boolean,
    public val supportsGroupChats: Boolean,
    public val supportsChannelChats: Boolean,
    public val requestWriteAccess: Boolean,
    public val isAdded: Boolean,
    public val showInAttachmentMenu: Boolean,
    public val showInSideMenu: Boolean,
    public val showDisclaimerInSideMenu: Boolean,
    public val name: String,
    public val nameColor: AttachmentMenuBotColor? = null,
    public val defaultIcon: File? = null,
    public val iosStaticIcon: File? = null,
    public val iosAnimatedIcon: File? = null,
    public val iosSideMenuIcon: File? = null,
    public val androidIcon: File? = null,
    public val androidSideMenuIcon: File? = null,
    public val macosIcon: File? = null,
    public val macosSideMenuIcon: File? = null,
    public val iconColor: AttachmentMenuBotColor? = null,
    public val webAppPlaceholder: File? = null,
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
        other as AttachmentMenuBot
        if (other.botUserId != botUserId) {
            return false
        }
        if (other.supportsSelfChat != supportsSelfChat) {
            return false
        }
        if (other.supportsUserChats != supportsUserChats) {
            return false
        }
        if (other.supportsBotChats != supportsBotChats) {
            return false
        }
        if (other.supportsGroupChats != supportsGroupChats) {
            return false
        }
        if (other.supportsChannelChats != supportsChannelChats) {
            return false
        }
        if (other.requestWriteAccess != requestWriteAccess) {
            return false
        }
        if (other.isAdded != isAdded) {
            return false
        }
        if (other.showInAttachmentMenu != showInAttachmentMenu) {
            return false
        }
        if (other.showInSideMenu != showInSideMenu) {
            return false
        }
        if (other.showDisclaimerInSideMenu != showDisclaimerInSideMenu) {
            return false
        }
        if (other.name != name) {
            return false
        }
        if (other.nameColor != nameColor) {
            return false
        }
        if (other.defaultIcon != defaultIcon) {
            return false
        }
        if (other.iosStaticIcon != iosStaticIcon) {
            return false
        }
        if (other.iosAnimatedIcon != iosAnimatedIcon) {
            return false
        }
        if (other.iosSideMenuIcon != iosSideMenuIcon) {
            return false
        }
        if (other.androidIcon != androidIcon) {
            return false
        }
        if (other.androidSideMenuIcon != androidSideMenuIcon) {
            return false
        }
        if (other.macosIcon != macosIcon) {
            return false
        }
        if (other.macosSideMenuIcon != macosSideMenuIcon) {
            return false
        }
        if (other.iconColor != iconColor) {
            return false
        }
        return other.webAppPlaceholder == webAppPlaceholder
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + botUserId.hashCode()
        hashCode = 31 * hashCode + supportsSelfChat.hashCode()
        hashCode = 31 * hashCode + supportsUserChats.hashCode()
        hashCode = 31 * hashCode + supportsBotChats.hashCode()
        hashCode = 31 * hashCode + supportsGroupChats.hashCode()
        hashCode = 31 * hashCode + supportsChannelChats.hashCode()
        hashCode = 31 * hashCode + requestWriteAccess.hashCode()
        hashCode = 31 * hashCode + isAdded.hashCode()
        hashCode = 31 * hashCode + showInAttachmentMenu.hashCode()
        hashCode = 31 * hashCode + showInSideMenu.hashCode()
        hashCode = 31 * hashCode + showDisclaimerInSideMenu.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + nameColor.hashCode()
        hashCode = 31 * hashCode + defaultIcon.hashCode()
        hashCode = 31 * hashCode + iosStaticIcon.hashCode()
        hashCode = 31 * hashCode + iosAnimatedIcon.hashCode()
        hashCode = 31 * hashCode + iosSideMenuIcon.hashCode()
        hashCode = 31 * hashCode + androidIcon.hashCode()
        hashCode = 31 * hashCode + androidSideMenuIcon.hashCode()
        hashCode = 31 * hashCode + macosIcon.hashCode()
        hashCode = 31 * hashCode + macosSideMenuIcon.hashCode()
        hashCode = 31 * hashCode + iconColor.hashCode()
        hashCode = 31 * hashCode + webAppPlaceholder.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("AttachmentMenuBot")
            append("(")
            append("botUserId=")
            append(botUserId)
            append(", ")
            append("supportsSelfChat=")
            append(supportsSelfChat)
            append(", ")
            append("supportsUserChats=")
            append(supportsUserChats)
            append(", ")
            append("supportsBotChats=")
            append(supportsBotChats)
            append(", ")
            append("supportsGroupChats=")
            append(supportsGroupChats)
            append(", ")
            append("supportsChannelChats=")
            append(supportsChannelChats)
            append(", ")
            append("requestWriteAccess=")
            append(requestWriteAccess)
            append(", ")
            append("isAdded=")
            append(isAdded)
            append(", ")
            append("showInAttachmentMenu=")
            append(showInAttachmentMenu)
            append(", ")
            append("showInSideMenu=")
            append(showInSideMenu)
            append(", ")
            append("showDisclaimerInSideMenu=")
            append(showDisclaimerInSideMenu)
            append(", ")
            append("name=")
            append(name)
            append(", ")
            append("nameColor=")
            append(nameColor)
            append(", ")
            append("defaultIcon=")
            append(defaultIcon)
            append(", ")
            append("iosStaticIcon=")
            append(iosStaticIcon)
            append(", ")
            append("iosAnimatedIcon=")
            append(iosAnimatedIcon)
            append(", ")
            append("iosSideMenuIcon=")
            append(iosSideMenuIcon)
            append(", ")
            append("androidIcon=")
            append(androidIcon)
            append(", ")
            append("androidSideMenuIcon=")
            append(androidSideMenuIcon)
            append(", ")
            append("macosIcon=")
            append(macosIcon)
            append(", ")
            append("macosSideMenuIcon=")
            append(macosSideMenuIcon)
            append(", ")
            append("iconColor=")
            append(iconColor)
            append(", ")
            append("webAppPlaceholder=")
            append(webAppPlaceholder)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        botUserId: Long = this.botUserId,
        supportsSelfChat: Boolean = this.supportsSelfChat,
        supportsUserChats: Boolean = this.supportsUserChats,
        supportsBotChats: Boolean = this.supportsBotChats,
        supportsGroupChats: Boolean = this.supportsGroupChats,
        supportsChannelChats: Boolean = this.supportsChannelChats,
        requestWriteAccess: Boolean = this.requestWriteAccess,
        isAdded: Boolean = this.isAdded,
        showInAttachmentMenu: Boolean = this.showInAttachmentMenu,
        showInSideMenu: Boolean = this.showInSideMenu,
        showDisclaimerInSideMenu: Boolean = this.showDisclaimerInSideMenu,
        name: String = this.name,
        nameColor: AttachmentMenuBotColor? = this.nameColor,
        defaultIcon: File? = this.defaultIcon,
        iosStaticIcon: File? = this.iosStaticIcon,
        iosAnimatedIcon: File? = this.iosAnimatedIcon,
        iosSideMenuIcon: File? = this.iosSideMenuIcon,
        androidIcon: File? = this.androidIcon,
        androidSideMenuIcon: File? = this.androidSideMenuIcon,
        macosIcon: File? = this.macosIcon,
        macosSideMenuIcon: File? = this.macosSideMenuIcon,
        iconColor: AttachmentMenuBotColor? = this.iconColor,
        webAppPlaceholder: File? = this.webAppPlaceholder,
    ): AttachmentMenuBot {
        return AttachmentMenuBot(
            botUserId = botUserId,
            supportsSelfChat = supportsSelfChat,
            supportsUserChats = supportsUserChats,
            supportsBotChats = supportsBotChats,
            supportsGroupChats = supportsGroupChats,
            supportsChannelChats = supportsChannelChats,
            requestWriteAccess = requestWriteAccess,
            isAdded = isAdded,
            showInAttachmentMenu = showInAttachmentMenu,
            showInSideMenu = showInSideMenu,
            showDisclaimerInSideMenu = showDisclaimerInSideMenu,
            name = name,
            nameColor = nameColor,
            defaultIcon = defaultIcon,
            iosStaticIcon = iosStaticIcon,
            iosAnimatedIcon = iosAnimatedIcon,
            iosSideMenuIcon = iosSideMenuIcon,
            androidIcon = androidIcon,
            androidSideMenuIcon = androidSideMenuIcon,
            macosIcon = macosIcon,
            macosSideMenuIcon = macosSideMenuIcon,
            iconColor = iconColor,
            webAppPlaceholder = webAppPlaceholder,
        )
    }
}
