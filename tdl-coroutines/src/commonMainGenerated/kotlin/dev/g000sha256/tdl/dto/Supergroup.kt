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
 * Represents a supergroup or channel with zero or more members (subscribers in the case of channels).
 *
 * @property id Supergroup or channel identifier.
 * @property usernames Usernames of the supergroup or channel; may be null.
 * @property date Point in time (Unix timestamp) when the current user joined, or the point in time when the supergroup or channel was created, in case the user is not a member.
 * @property status Status of the current user in the supergroup or channel.
 * @property memberCount Number of members in the supergroup or channel; 0 if unknown. Currently, it is guaranteed to be known only if the supergroup or channel was received through getChatSimilarChats, getChatsToPostStories, getCreatedPublicChats, getGroupsInCommon, getInactiveSupergroupChats, getRecommendedChats, getSuitableDiscussionChats, getUserPrivacySettingRules, getVideoChatAvailableParticipants, searchPublicChats, or in chatFolderInviteLinkInfo.missingChatIds, or in userFullInfo.personalChatId, or for chats with messages or stories from publicForwards and foundStories.
 * @property boostLevel Approximate boost level for the chat.
 * @property hasAutomaticTranslation True, if automatic translation of messages is enabled in the channel.
 * @property hasLinkedChat True, if the channel has a discussion group, or the supergroup is the designated discussion group for a channel.
 * @property hasLocation True, if the supergroup is connected to a location, i.e., the supergroup is a location-based supergroup.
 * @property signMessages True, if messages sent to the channel contain the name of the sender. This field is only applicable to channels.
 * @property showMessageSender True, if messages sent to the channel have information about the sender user. This field is only applicable to channels.
 * @property isHiddenFromChatLists True, if the channel isn't shown in chat lists because the current user joined it only for the newsfeed. This field is only applicable to channels.
 * @property joinToSendMessages True, if users need to join the supergroup before they can send messages. May be false only for discussion supergroups and channel direct messages groups.
 * @property joinByRequest True, if all users directly joining the supergroup need to be approved by supergroup administrators.
 * @property isSlowModeEnabled True, if the slow mode is enabled in the supergroup.
 * @property isChannel True, if the supergroup is a channel, which can have an unlimited number of subscribers, but only administrators can post there and see the list of subscribers.
 * @property isBroadcastGroup True, if the supergroup is a broadcast group, i.e., only administrators can send messages and there is no limit on the number of members.
 * @property isForum True, if the supergroup is a forum with topics.
 * @property isDirectMessagesGroup True, if the supergroup is a direct messages group for a channel chat.
 * @property isAdministeredDirectMessagesGroup True, if the supergroup is a direct messages group for a channel chat that is administered by the current user.
 * @property verificationStatus Information about the verification status of the supergroup or channel; may be null if none.
 * @property hasDirectMessagesGroup True, if the channel has a direct messages group.
 * @property hasForumTabs True, if the supergroup is a forum whose topics are shown in the same way as in channel direct messages groups.
 * @property hasForumSidebar True, if the supergroup is a forum whose topics are shown in a sidebar. If true, then hasForumTabs is false.
 * @property restrictionInfo Information about the restrictions that must be applied to the corresponding supergroup or channel chat; may be null if none.
 * @property paidMessageStarCount Number of Telegram Stars that must be paid by non-administrator users of the supergroup chat for each sent message.
 * @property activeStoryState State of active stories of the supergroup or channel; may be null if there are no active stories.
 */
public class Supergroup public constructor(
    public val id: Long,
    public val usernames: Usernames? = null,
    public val date: Int,
    public val status: ChatMemberStatus,
    public val memberCount: Int,
    public val boostLevel: Int,
    public val hasAutomaticTranslation: Boolean,
    public val hasLinkedChat: Boolean,
    public val hasLocation: Boolean,
    public val signMessages: Boolean,
    public val showMessageSender: Boolean,
    public val isHiddenFromChatLists: Boolean,
    public val joinToSendMessages: Boolean,
    public val joinByRequest: Boolean,
    public val isSlowModeEnabled: Boolean,
    public val isChannel: Boolean,
    public val isBroadcastGroup: Boolean,
    public val isForum: Boolean,
    public val isDirectMessagesGroup: Boolean,
    public val isAdministeredDirectMessagesGroup: Boolean,
    public val verificationStatus: VerificationStatus? = null,
    public val hasDirectMessagesGroup: Boolean,
    public val hasForumTabs: Boolean,
    public val hasForumSidebar: Boolean,
    public val restrictionInfo: RestrictionInfo? = null,
    public val paidMessageStarCount: Long,
    public val activeStoryState: ActiveStoryState? = null,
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
        other as Supergroup
        if (other.id != id) {
            return false
        }
        if (other.usernames != usernames) {
            return false
        }
        if (other.date != date) {
            return false
        }
        if (other.status != status) {
            return false
        }
        if (other.memberCount != memberCount) {
            return false
        }
        if (other.boostLevel != boostLevel) {
            return false
        }
        if (other.hasAutomaticTranslation != hasAutomaticTranslation) {
            return false
        }
        if (other.hasLinkedChat != hasLinkedChat) {
            return false
        }
        if (other.hasLocation != hasLocation) {
            return false
        }
        if (other.signMessages != signMessages) {
            return false
        }
        if (other.showMessageSender != showMessageSender) {
            return false
        }
        if (other.isHiddenFromChatLists != isHiddenFromChatLists) {
            return false
        }
        if (other.joinToSendMessages != joinToSendMessages) {
            return false
        }
        if (other.joinByRequest != joinByRequest) {
            return false
        }
        if (other.isSlowModeEnabled != isSlowModeEnabled) {
            return false
        }
        if (other.isChannel != isChannel) {
            return false
        }
        if (other.isBroadcastGroup != isBroadcastGroup) {
            return false
        }
        if (other.isForum != isForum) {
            return false
        }
        if (other.isDirectMessagesGroup != isDirectMessagesGroup) {
            return false
        }
        if (other.isAdministeredDirectMessagesGroup != isAdministeredDirectMessagesGroup) {
            return false
        }
        if (other.verificationStatus != verificationStatus) {
            return false
        }
        if (other.hasDirectMessagesGroup != hasDirectMessagesGroup) {
            return false
        }
        if (other.hasForumTabs != hasForumTabs) {
            return false
        }
        if (other.hasForumSidebar != hasForumSidebar) {
            return false
        }
        if (other.restrictionInfo != restrictionInfo) {
            return false
        }
        if (other.paidMessageStarCount != paidMessageStarCount) {
            return false
        }
        return other.activeStoryState == activeStoryState
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + usernames.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        hashCode = 31 * hashCode + status.hashCode()
        hashCode = 31 * hashCode + memberCount.hashCode()
        hashCode = 31 * hashCode + boostLevel.hashCode()
        hashCode = 31 * hashCode + hasAutomaticTranslation.hashCode()
        hashCode = 31 * hashCode + hasLinkedChat.hashCode()
        hashCode = 31 * hashCode + hasLocation.hashCode()
        hashCode = 31 * hashCode + signMessages.hashCode()
        hashCode = 31 * hashCode + showMessageSender.hashCode()
        hashCode = 31 * hashCode + isHiddenFromChatLists.hashCode()
        hashCode = 31 * hashCode + joinToSendMessages.hashCode()
        hashCode = 31 * hashCode + joinByRequest.hashCode()
        hashCode = 31 * hashCode + isSlowModeEnabled.hashCode()
        hashCode = 31 * hashCode + isChannel.hashCode()
        hashCode = 31 * hashCode + isBroadcastGroup.hashCode()
        hashCode = 31 * hashCode + isForum.hashCode()
        hashCode = 31 * hashCode + isDirectMessagesGroup.hashCode()
        hashCode = 31 * hashCode + isAdministeredDirectMessagesGroup.hashCode()
        hashCode = 31 * hashCode + verificationStatus.hashCode()
        hashCode = 31 * hashCode + hasDirectMessagesGroup.hashCode()
        hashCode = 31 * hashCode + hasForumTabs.hashCode()
        hashCode = 31 * hashCode + hasForumSidebar.hashCode()
        hashCode = 31 * hashCode + restrictionInfo.hashCode()
        hashCode = 31 * hashCode + paidMessageStarCount.hashCode()
        hashCode = 31 * hashCode + activeStoryState.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Supergroup")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("usernames=")
            append(usernames)
            append(", ")
            append("date=")
            append(date)
            append(", ")
            append("status=")
            append(status)
            append(", ")
            append("memberCount=")
            append(memberCount)
            append(", ")
            append("boostLevel=")
            append(boostLevel)
            append(", ")
            append("hasAutomaticTranslation=")
            append(hasAutomaticTranslation)
            append(", ")
            append("hasLinkedChat=")
            append(hasLinkedChat)
            append(", ")
            append("hasLocation=")
            append(hasLocation)
            append(", ")
            append("signMessages=")
            append(signMessages)
            append(", ")
            append("showMessageSender=")
            append(showMessageSender)
            append(", ")
            append("isHiddenFromChatLists=")
            append(isHiddenFromChatLists)
            append(", ")
            append("joinToSendMessages=")
            append(joinToSendMessages)
            append(", ")
            append("joinByRequest=")
            append(joinByRequest)
            append(", ")
            append("isSlowModeEnabled=")
            append(isSlowModeEnabled)
            append(", ")
            append("isChannel=")
            append(isChannel)
            append(", ")
            append("isBroadcastGroup=")
            append(isBroadcastGroup)
            append(", ")
            append("isForum=")
            append(isForum)
            append(", ")
            append("isDirectMessagesGroup=")
            append(isDirectMessagesGroup)
            append(", ")
            append("isAdministeredDirectMessagesGroup=")
            append(isAdministeredDirectMessagesGroup)
            append(", ")
            append("verificationStatus=")
            append(verificationStatus)
            append(", ")
            append("hasDirectMessagesGroup=")
            append(hasDirectMessagesGroup)
            append(", ")
            append("hasForumTabs=")
            append(hasForumTabs)
            append(", ")
            append("hasForumSidebar=")
            append(hasForumSidebar)
            append(", ")
            append("restrictionInfo=")
            append(restrictionInfo)
            append(", ")
            append("paidMessageStarCount=")
            append(paidMessageStarCount)
            append(", ")
            append("activeStoryState=")
            append(activeStoryState)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        usernames: Usernames? = this.usernames,
        date: Int = this.date,
        status: ChatMemberStatus = this.status,
        memberCount: Int = this.memberCount,
        boostLevel: Int = this.boostLevel,
        hasAutomaticTranslation: Boolean = this.hasAutomaticTranslation,
        hasLinkedChat: Boolean = this.hasLinkedChat,
        hasLocation: Boolean = this.hasLocation,
        signMessages: Boolean = this.signMessages,
        showMessageSender: Boolean = this.showMessageSender,
        isHiddenFromChatLists: Boolean = this.isHiddenFromChatLists,
        joinToSendMessages: Boolean = this.joinToSendMessages,
        joinByRequest: Boolean = this.joinByRequest,
        isSlowModeEnabled: Boolean = this.isSlowModeEnabled,
        isChannel: Boolean = this.isChannel,
        isBroadcastGroup: Boolean = this.isBroadcastGroup,
        isForum: Boolean = this.isForum,
        isDirectMessagesGroup: Boolean = this.isDirectMessagesGroup,
        isAdministeredDirectMessagesGroup: Boolean = this.isAdministeredDirectMessagesGroup,
        verificationStatus: VerificationStatus? = this.verificationStatus,
        hasDirectMessagesGroup: Boolean = this.hasDirectMessagesGroup,
        hasForumTabs: Boolean = this.hasForumTabs,
        hasForumSidebar: Boolean = this.hasForumSidebar,
        restrictionInfo: RestrictionInfo? = this.restrictionInfo,
        paidMessageStarCount: Long = this.paidMessageStarCount,
        activeStoryState: ActiveStoryState? = this.activeStoryState,
    ): Supergroup {
        return Supergroup(
            id = id,
            usernames = usernames,
            date = date,
            status = status,
            memberCount = memberCount,
            boostLevel = boostLevel,
            hasAutomaticTranslation = hasAutomaticTranslation,
            hasLinkedChat = hasLinkedChat,
            hasLocation = hasLocation,
            signMessages = signMessages,
            showMessageSender = showMessageSender,
            isHiddenFromChatLists = isHiddenFromChatLists,
            joinToSendMessages = joinToSendMessages,
            joinByRequest = joinByRequest,
            isSlowModeEnabled = isSlowModeEnabled,
            isChannel = isChannel,
            isBroadcastGroup = isBroadcastGroup,
            isForum = isForum,
            isDirectMessagesGroup = isDirectMessagesGroup,
            isAdministeredDirectMessagesGroup = isAdministeredDirectMessagesGroup,
            verificationStatus = verificationStatus,
            hasDirectMessagesGroup = hasDirectMessagesGroup,
            hasForumTabs = hasForumTabs,
            hasForumSidebar = hasForumSidebar,
            restrictionInfo = restrictionInfo,
            paidMessageStarCount = paidMessageStarCount,
            activeStoryState = activeStoryState,
        )
    }
}
