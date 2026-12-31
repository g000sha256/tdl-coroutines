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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * A chat; can be a private chat, basic group, supergroup, or secret chat.
 *
 * @property id Chat unique identifier.
 * @property type Type of the chat.
 * @property title Chat title.
 * @property photo Chat photo; may be null.
 * @property accentColorId Identifier of the accent color for message sender name, and backgrounds of chat photo, reply header, and link preview.
 * @property backgroundCustomEmojiId Identifier of a custom emoji to be shown on the reply header and link preview background for messages sent by the chat; 0 if none.
 * @property upgradedGiftColors Color scheme based on an upgraded gift to be used for the chat instead of accentColorId and backgroundCustomEmojiId; may be null if none.
 * @property profileAccentColorId Identifier of the profile accent color for the chat's profile; -1 if none.
 * @property profileBackgroundCustomEmojiId Identifier of a custom emoji to be shown on the background of the chat's profile; 0 if none.
 * @property permissions Actions that non-administrator chat members are allowed to take in the chat.
 * @property lastMessage Last message in the chat; may be null if none or unknown.
 * @property positions Positions of the chat in chat lists.
 * @property chatLists Chat lists to which the chat belongs. A chat can have a non-zero position in a chat list even if it doesn't belong to the chat list and have no position in a chat list even if it belongs to the chat list.
 * @property messageSenderId Identifier of a user or chat that is selected to send messages in the chat; may be null if the user can't change the message sender.
 * @property blockList Block list to which the chat is added; may be null if none.
 * @property hasProtectedContent True, if chat content can't be saved locally, forwarded, or copied.
 * @property isTranslatable True, if translation of all messages in the chat must be suggested to the user.
 * @property isMarkedAsUnread True, if the chat is marked as unread.
 * @property isMarkedAsSpam True, if the chat was automatically marked as spam. The mark can be removed using markChatAsNotSpam.
 * @property viewAsTopics True, if the chat is a forum supergroup that must be shown in the &quot;View as topics&quot; mode, or the Saved Messages chat that must be shown in the &quot;View as chats&quot; mode.
 * @property hasScheduledMessages True, if the chat has scheduled messages.
 * @property hasWelcomeMessages True, if the chat has welcome messages; for chat administrators with canChangeInfo administrator right only.
 * @property canBeDeletedOnlyForSelf True, if the chat messages can be deleted only for the current user while other users will continue to see the messages.
 * @property canBeDeletedForAllUsers True, if the chat messages can be deleted for all users.
 * @property canBeReported True, if the chat can be reported to Telegram moderators through reportChat or reportChatPhoto.
 * @property defaultDisableNotification Default value of the disableNotification parameter, used when a message is sent to the chat.
 * @property unreadCount Number of unread messages in the chat.
 * @property lastReadInboxMessageId Identifier of the last read incoming message.
 * @property lastReadOutboxMessageId Identifier of the last read outgoing message.
 * @property unreadMentionCount Number of unread messages with a mention/reply in the chat.
 * @property unreadReactionCount Number of messages with unread reactions in the chat.
 * @property unreadPollVoteCount Number of messages with unread poll votes in the chat.
 * @property notificationSettings Notification settings for the chat.
 * @property availableReactions Types of reaction available in the chat.
 * @property messageAutoDeleteTime Current message auto-delete or self-destruct timer setting for the chat, in seconds; 0 if disabled. The self-destruct timer in secret chats starts after the message or its content is viewed. The auto-delete timer in other chats starts from the send date.
 * @property emojiStatus Emoji status to be shown along with the chat title; may be null.
 * @property background Background set for the chat; may be null if none.
 * @property theme Theme set for the chat; may be null if none.
 * @property actionBar Information about actions that must be possible to do through the chat action bar; may be null if none.
 * @property businessBotManageBar Information about the bar for managing a business bot in the chat; may be null if none.
 * @property videoChat Information about the video chat of the chat.
 * @property pendingJoinRequests Information about pending join requests; may be null if none.
 * @property replyMarkupMessageId Identifier of the message from which the reply markup needs to be used; 0 if there is no reply markup in the chat.
 * @property draftMessage A draft of a message in the chat; may be null if none.
 * @property textCompositionParameters Default parameters for text composition with AI in the chat; may be null if none.
 * @property clientData Application-specific data associated with the chat, for example, the chat scroll position or local chat notification settings. Persistent if the message database is used.
 */
public class Chat public constructor(
    public val id: Long,
    public val type: ChatType,
    public val title: String,
    public val photo: ChatPhotoInfo? = null,
    public val accentColorId: Int,
    public val backgroundCustomEmojiId: Long,
    public val upgradedGiftColors: UpgradedGiftColors? = null,
    public val profileAccentColorId: Int,
    public val profileBackgroundCustomEmojiId: Long,
    public val permissions: ChatPermissions,
    public val lastMessage: Message? = null,
    public val positions: Array<ChatPosition> = emptyArray(),
    public val chatLists: Array<ChatList> = emptyArray(),
    public val messageSenderId: MessageSender? = null,
    public val blockList: BlockList? = null,
    public val hasProtectedContent: Boolean,
    public val isTranslatable: Boolean,
    public val isMarkedAsUnread: Boolean,
    public val isMarkedAsSpam: Boolean,
    public val viewAsTopics: Boolean,
    public val hasScheduledMessages: Boolean,
    public val hasWelcomeMessages: Boolean,
    public val canBeDeletedOnlyForSelf: Boolean,
    public val canBeDeletedForAllUsers: Boolean,
    public val canBeReported: Boolean,
    public val defaultDisableNotification: Boolean,
    public val unreadCount: Int,
    public val lastReadInboxMessageId: Long,
    public val lastReadOutboxMessageId: Long,
    public val unreadMentionCount: Int,
    public val unreadReactionCount: Int,
    public val unreadPollVoteCount: Int,
    public val notificationSettings: ChatNotificationSettings,
    public val availableReactions: ChatAvailableReactions,
    public val messageAutoDeleteTime: Int,
    public val emojiStatus: EmojiStatus? = null,
    public val background: ChatBackground? = null,
    public val theme: ChatTheme? = null,
    public val actionBar: ChatActionBar? = null,
    public val businessBotManageBar: BusinessBotManageBar? = null,
    public val videoChat: VideoChat,
    public val pendingJoinRequests: ChatJoinRequestsInfo? = null,
    public val replyMarkupMessageId: Long,
    public val draftMessage: DraftMessage? = null,
    public val textCompositionParameters: TextCompositionParameters? = null,
    public val clientData: String,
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
        other as Chat
        if (other.id != id) {
            return false
        }
        if (other.type != type) {
            return false
        }
        if (other.title != title) {
            return false
        }
        if (other.photo != photo) {
            return false
        }
        if (other.accentColorId != accentColorId) {
            return false
        }
        if (other.backgroundCustomEmojiId != backgroundCustomEmojiId) {
            return false
        }
        if (other.upgradedGiftColors != upgradedGiftColors) {
            return false
        }
        if (other.profileAccentColorId != profileAccentColorId) {
            return false
        }
        if (other.profileBackgroundCustomEmojiId != profileBackgroundCustomEmojiId) {
            return false
        }
        if (other.permissions != permissions) {
            return false
        }
        if (other.lastMessage != lastMessage) {
            return false
        }
        val positionsEquals = other.positions.contentDeepEquals(positions)
        if (!positionsEquals) {
            return false
        }
        val chatListsEquals = other.chatLists.contentDeepEquals(chatLists)
        if (!chatListsEquals) {
            return false
        }
        if (other.messageSenderId != messageSenderId) {
            return false
        }
        if (other.blockList != blockList) {
            return false
        }
        if (other.hasProtectedContent != hasProtectedContent) {
            return false
        }
        if (other.isTranslatable != isTranslatable) {
            return false
        }
        if (other.isMarkedAsUnread != isMarkedAsUnread) {
            return false
        }
        if (other.isMarkedAsSpam != isMarkedAsSpam) {
            return false
        }
        if (other.viewAsTopics != viewAsTopics) {
            return false
        }
        if (other.hasScheduledMessages != hasScheduledMessages) {
            return false
        }
        if (other.hasWelcomeMessages != hasWelcomeMessages) {
            return false
        }
        if (other.canBeDeletedOnlyForSelf != canBeDeletedOnlyForSelf) {
            return false
        }
        if (other.canBeDeletedForAllUsers != canBeDeletedForAllUsers) {
            return false
        }
        if (other.canBeReported != canBeReported) {
            return false
        }
        if (other.defaultDisableNotification != defaultDisableNotification) {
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
        if (other.unreadMentionCount != unreadMentionCount) {
            return false
        }
        if (other.unreadReactionCount != unreadReactionCount) {
            return false
        }
        if (other.unreadPollVoteCount != unreadPollVoteCount) {
            return false
        }
        if (other.notificationSettings != notificationSettings) {
            return false
        }
        if (other.availableReactions != availableReactions) {
            return false
        }
        if (other.messageAutoDeleteTime != messageAutoDeleteTime) {
            return false
        }
        if (other.emojiStatus != emojiStatus) {
            return false
        }
        if (other.background != background) {
            return false
        }
        if (other.theme != theme) {
            return false
        }
        if (other.actionBar != actionBar) {
            return false
        }
        if (other.businessBotManageBar != businessBotManageBar) {
            return false
        }
        if (other.videoChat != videoChat) {
            return false
        }
        if (other.pendingJoinRequests != pendingJoinRequests) {
            return false
        }
        if (other.replyMarkupMessageId != replyMarkupMessageId) {
            return false
        }
        if (other.draftMessage != draftMessage) {
            return false
        }
        if (other.textCompositionParameters != textCompositionParameters) {
            return false
        }
        return other.clientData == clientData
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + type.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + photo.hashCode()
        hashCode = 31 * hashCode + accentColorId.hashCode()
        hashCode = 31 * hashCode + backgroundCustomEmojiId.hashCode()
        hashCode = 31 * hashCode + upgradedGiftColors.hashCode()
        hashCode = 31 * hashCode + profileAccentColorId.hashCode()
        hashCode = 31 * hashCode + profileBackgroundCustomEmojiId.hashCode()
        hashCode = 31 * hashCode + permissions.hashCode()
        hashCode = 31 * hashCode + lastMessage.hashCode()
        hashCode = 31 * hashCode + positions.contentDeepHashCode()
        hashCode = 31 * hashCode + chatLists.contentDeepHashCode()
        hashCode = 31 * hashCode + messageSenderId.hashCode()
        hashCode = 31 * hashCode + blockList.hashCode()
        hashCode = 31 * hashCode + hasProtectedContent.hashCode()
        hashCode = 31 * hashCode + isTranslatable.hashCode()
        hashCode = 31 * hashCode + isMarkedAsUnread.hashCode()
        hashCode = 31 * hashCode + isMarkedAsSpam.hashCode()
        hashCode = 31 * hashCode + viewAsTopics.hashCode()
        hashCode = 31 * hashCode + hasScheduledMessages.hashCode()
        hashCode = 31 * hashCode + hasWelcomeMessages.hashCode()
        hashCode = 31 * hashCode + canBeDeletedOnlyForSelf.hashCode()
        hashCode = 31 * hashCode + canBeDeletedForAllUsers.hashCode()
        hashCode = 31 * hashCode + canBeReported.hashCode()
        hashCode = 31 * hashCode + defaultDisableNotification.hashCode()
        hashCode = 31 * hashCode + unreadCount.hashCode()
        hashCode = 31 * hashCode + lastReadInboxMessageId.hashCode()
        hashCode = 31 * hashCode + lastReadOutboxMessageId.hashCode()
        hashCode = 31 * hashCode + unreadMentionCount.hashCode()
        hashCode = 31 * hashCode + unreadReactionCount.hashCode()
        hashCode = 31 * hashCode + unreadPollVoteCount.hashCode()
        hashCode = 31 * hashCode + notificationSettings.hashCode()
        hashCode = 31 * hashCode + availableReactions.hashCode()
        hashCode = 31 * hashCode + messageAutoDeleteTime.hashCode()
        hashCode = 31 * hashCode + emojiStatus.hashCode()
        hashCode = 31 * hashCode + background.hashCode()
        hashCode = 31 * hashCode + theme.hashCode()
        hashCode = 31 * hashCode + actionBar.hashCode()
        hashCode = 31 * hashCode + businessBotManageBar.hashCode()
        hashCode = 31 * hashCode + videoChat.hashCode()
        hashCode = 31 * hashCode + pendingJoinRequests.hashCode()
        hashCode = 31 * hashCode + replyMarkupMessageId.hashCode()
        hashCode = 31 * hashCode + draftMessage.hashCode()
        hashCode = 31 * hashCode + textCompositionParameters.hashCode()
        hashCode = 31 * hashCode + clientData.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Chat")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("type=")
            append(type)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("photo=")
            append(photo)
            append(", ")
            append("accentColorId=")
            append(accentColorId)
            append(", ")
            append("backgroundCustomEmojiId=")
            append(backgroundCustomEmojiId)
            append(", ")
            append("upgradedGiftColors=")
            append(upgradedGiftColors)
            append(", ")
            append("profileAccentColorId=")
            append(profileAccentColorId)
            append(", ")
            append("profileBackgroundCustomEmojiId=")
            append(profileBackgroundCustomEmojiId)
            append(", ")
            append("permissions=")
            append(permissions)
            append(", ")
            append("lastMessage=")
            append(lastMessage)
            append(", ")
            append("positions=")
            positions
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("chatLists=")
            chatLists
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("messageSenderId=")
            append(messageSenderId)
            append(", ")
            append("blockList=")
            append(blockList)
            append(", ")
            append("hasProtectedContent=")
            append(hasProtectedContent)
            append(", ")
            append("isTranslatable=")
            append(isTranslatable)
            append(", ")
            append("isMarkedAsUnread=")
            append(isMarkedAsUnread)
            append(", ")
            append("isMarkedAsSpam=")
            append(isMarkedAsSpam)
            append(", ")
            append("viewAsTopics=")
            append(viewAsTopics)
            append(", ")
            append("hasScheduledMessages=")
            append(hasScheduledMessages)
            append(", ")
            append("hasWelcomeMessages=")
            append(hasWelcomeMessages)
            append(", ")
            append("canBeDeletedOnlyForSelf=")
            append(canBeDeletedOnlyForSelf)
            append(", ")
            append("canBeDeletedForAllUsers=")
            append(canBeDeletedForAllUsers)
            append(", ")
            append("canBeReported=")
            append(canBeReported)
            append(", ")
            append("defaultDisableNotification=")
            append(defaultDisableNotification)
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
            append("unreadMentionCount=")
            append(unreadMentionCount)
            append(", ")
            append("unreadReactionCount=")
            append(unreadReactionCount)
            append(", ")
            append("unreadPollVoteCount=")
            append(unreadPollVoteCount)
            append(", ")
            append("notificationSettings=")
            append(notificationSettings)
            append(", ")
            append("availableReactions=")
            append(availableReactions)
            append(", ")
            append("messageAutoDeleteTime=")
            append(messageAutoDeleteTime)
            append(", ")
            append("emojiStatus=")
            append(emojiStatus)
            append(", ")
            append("background=")
            append(background)
            append(", ")
            append("theme=")
            append(theme)
            append(", ")
            append("actionBar=")
            append(actionBar)
            append(", ")
            append("businessBotManageBar=")
            append(businessBotManageBar)
            append(", ")
            append("videoChat=")
            append(videoChat)
            append(", ")
            append("pendingJoinRequests=")
            append(pendingJoinRequests)
            append(", ")
            append("replyMarkupMessageId=")
            append(replyMarkupMessageId)
            append(", ")
            append("draftMessage=")
            append(draftMessage)
            append(", ")
            append("textCompositionParameters=")
            append(textCompositionParameters)
            append(", ")
            append("clientData=")
            append(clientData)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        type: ChatType = this.type,
        title: String = this.title,
        photo: ChatPhotoInfo? = this.photo,
        accentColorId: Int = this.accentColorId,
        backgroundCustomEmojiId: Long = this.backgroundCustomEmojiId,
        upgradedGiftColors: UpgradedGiftColors? = this.upgradedGiftColors,
        profileAccentColorId: Int = this.profileAccentColorId,
        profileBackgroundCustomEmojiId: Long = this.profileBackgroundCustomEmojiId,
        permissions: ChatPermissions = this.permissions,
        lastMessage: Message? = this.lastMessage,
        positions: Array<ChatPosition> = this.positions,
        chatLists: Array<ChatList> = this.chatLists,
        messageSenderId: MessageSender? = this.messageSenderId,
        blockList: BlockList? = this.blockList,
        hasProtectedContent: Boolean = this.hasProtectedContent,
        isTranslatable: Boolean = this.isTranslatable,
        isMarkedAsUnread: Boolean = this.isMarkedAsUnread,
        isMarkedAsSpam: Boolean = this.isMarkedAsSpam,
        viewAsTopics: Boolean = this.viewAsTopics,
        hasScheduledMessages: Boolean = this.hasScheduledMessages,
        hasWelcomeMessages: Boolean = this.hasWelcomeMessages,
        canBeDeletedOnlyForSelf: Boolean = this.canBeDeletedOnlyForSelf,
        canBeDeletedForAllUsers: Boolean = this.canBeDeletedForAllUsers,
        canBeReported: Boolean = this.canBeReported,
        defaultDisableNotification: Boolean = this.defaultDisableNotification,
        unreadCount: Int = this.unreadCount,
        lastReadInboxMessageId: Long = this.lastReadInboxMessageId,
        lastReadOutboxMessageId: Long = this.lastReadOutboxMessageId,
        unreadMentionCount: Int = this.unreadMentionCount,
        unreadReactionCount: Int = this.unreadReactionCount,
        unreadPollVoteCount: Int = this.unreadPollVoteCount,
        notificationSettings: ChatNotificationSettings = this.notificationSettings,
        availableReactions: ChatAvailableReactions = this.availableReactions,
        messageAutoDeleteTime: Int = this.messageAutoDeleteTime,
        emojiStatus: EmojiStatus? = this.emojiStatus,
        background: ChatBackground? = this.background,
        theme: ChatTheme? = this.theme,
        actionBar: ChatActionBar? = this.actionBar,
        businessBotManageBar: BusinessBotManageBar? = this.businessBotManageBar,
        videoChat: VideoChat = this.videoChat,
        pendingJoinRequests: ChatJoinRequestsInfo? = this.pendingJoinRequests,
        replyMarkupMessageId: Long = this.replyMarkupMessageId,
        draftMessage: DraftMessage? = this.draftMessage,
        textCompositionParameters: TextCompositionParameters? = this.textCompositionParameters,
        clientData: String = this.clientData,
    ): Chat {
        return Chat(
            id = id,
            type = type,
            title = title,
            photo = photo,
            accentColorId = accentColorId,
            backgroundCustomEmojiId = backgroundCustomEmojiId,
            upgradedGiftColors = upgradedGiftColors,
            profileAccentColorId = profileAccentColorId,
            profileBackgroundCustomEmojiId = profileBackgroundCustomEmojiId,
            permissions = permissions,
            lastMessage = lastMessage,
            positions = positions,
            chatLists = chatLists,
            messageSenderId = messageSenderId,
            blockList = blockList,
            hasProtectedContent = hasProtectedContent,
            isTranslatable = isTranslatable,
            isMarkedAsUnread = isMarkedAsUnread,
            isMarkedAsSpam = isMarkedAsSpam,
            viewAsTopics = viewAsTopics,
            hasScheduledMessages = hasScheduledMessages,
            hasWelcomeMessages = hasWelcomeMessages,
            canBeDeletedOnlyForSelf = canBeDeletedOnlyForSelf,
            canBeDeletedForAllUsers = canBeDeletedForAllUsers,
            canBeReported = canBeReported,
            defaultDisableNotification = defaultDisableNotification,
            unreadCount = unreadCount,
            lastReadInboxMessageId = lastReadInboxMessageId,
            lastReadOutboxMessageId = lastReadOutboxMessageId,
            unreadMentionCount = unreadMentionCount,
            unreadReactionCount = unreadReactionCount,
            unreadPollVoteCount = unreadPollVoteCount,
            notificationSettings = notificationSettings,
            availableReactions = availableReactions,
            messageAutoDeleteTime = messageAutoDeleteTime,
            emojiStatus = emojiStatus,
            background = background,
            theme = theme,
            actionBar = actionBar,
            businessBotManageBar = businessBotManageBar,
            videoChat = videoChat,
            pendingJoinRequests = pendingJoinRequests,
            replyMarkupMessageId = replyMarkupMessageId,
            draftMessage = draftMessage,
            textCompositionParameters = textCompositionParameters,
            clientData = clientData,
        )
    }
}
