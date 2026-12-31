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
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * Describes a message.
 *
 * @property id Message identifier; unique for the chat to which the message belongs.
 * @property senderId Identifier of the sender of the message.
 * @property receiverId Identifier of the user or the chat that received the ephemeral message; may be null. Always null for non-ephemeral messages.
 * @property chatId Chat identifier.
 * @property sendingState The sending state of the message; may be null if the message isn't being sent and didn't fail to be sent.
 * @property schedulingState The scheduling state of the message; may be null if the message isn't scheduled.
 * @property isOutgoing True, if the message is outgoing.
 * @property isPinned True, if the message is pinned.
 * @property isFromOffline True, if the message was sent because of a scheduled action by the message sender, for example, as an away or greeting service message.
 * @property canBeSaved True, if the content of the message can be saved locally.
 * @property hasTimestampedMedia True, if media timestamp entities refer to media in this message as opposed to media in the replied-to message.
 * @property isChannelPost True, if the message is a channel post. All messages to channels are channel posts; all other messages are not channel posts.
 * @property isPaidStarSuggestedPost True, if the message is a suggested channel post that was paid for in Telegram Stars; a warning must be shown if the message is deleted in less than getOption(&quot;suggested&#95;post&#95;lifetime&#95;min&quot;) seconds after sending.
 * @property isPaidGramSuggestedPost True, if the message is a suggested channel post that was paid for in TON Grams; a warning must be shown if the message is deleted in less than getOption(&quot;suggested&#95;post&#95;lifetime&#95;min&quot;) seconds after sending.
 * @property containsUnreadMention True, if the message contains an unread mention for the current user.
 * @property containsUnreadPollVotes True, if the message is a poll message with unread votes.
 * @property date Point in time (Unix timestamp) when the message was sent; 0 for scheduled messages.
 * @property editDate Point in time (Unix timestamp) when the message was last edited; 0 for scheduled messages. If getOption(&quot;show&#95;message&#95;edit&#95;date&#95;by&#95;default&quot;) is true, then the date must be shown along with the message instead of the date when the message was sent.
 * @property forwardInfo Information about the initial message sender; may be null if none or unknown.
 * @property importInfo Information about the initial message for messages created with importMessages; may be null if the message isn't imported.
 * @property interactionInfo Information about interactions with the message; may be null if none.
 * @property unreadReactions Information about unread reactions added to the message.
 * @property factCheck Information about the fact-check added to the message; may be null if none.
 * @property suggestedPostInfo Information about the suggested post; may be null if the message isn't a suggested post.
 * @property replyTo Information about the message or the story this message is replying to; may be null if none.
 * @property topicId Identifier of the topic within the chat to which the message belongs; may be null if none; may change when the chat is converted to a forum or back.
 * @property selfDestructType The message's self-destruct type; may be null if none.
 * @property selfDestructIn Time left before the message self-destruct timer expires, in seconds; 0 if self-destruction isn't scheduled yet.
 * @property autoDeleteIn Time left before the message will be automatically deleted by the messageAutoDeleteTime setting of the chat, in seconds; 0 if never.
 * @property viaBotUserId If non-zero, the user identifier of the inline bot through which this message was sent.
 * @property guestBotCallerId The identifier of the user or chat that used a guest bot to send the message; may be null if none.
 * @property senderBusinessBotUserId If non-zero, the user identifier of the business bot that sent this message.
 * @property senderBoostCount Number of times the sender of the message boosted the supergroup at the time the message was sent; 0 if none or unknown. For messages sent by the current user, supergroupFullInfo.myBoostCount must be used instead.
 * @property senderTag Tag of the sender of the message in the supergroup at the time the message was sent; may be empty if none or unknown. For messages sent in basic groups or by supergroup administrators, the current custom title or tag must be used instead.
 * @property paidMessageStarCount The number of Telegram Stars the sender paid to send the message.
 * @property authorSignature For channel posts and anonymous group messages, optional author signature.
 * @property mediaAlbumId Unique identifier of an album this message belongs to; 0 if none. Only audios, documents, photos and videos can be grouped together in albums.
 * @property effectId Unique identifier of the effect added to the message; 0 if none.
 * @property restrictionInfo Information about the restrictions that must be applied to the message content; may be null if none.
 * @property summaryLanguageCode IETF language tag of the message language in which it can be summarized; empty if a summary isn't available for the message.
 * @property content Content of the message.
 * @property ephemeralContent Content of the message, which is visible only to the current user and must be shown instead of the regular content; may be null if none.
 * @property replyMarkup Reply markup for the message; may be null if none.
 * @property ephemeralMessageId Unique identifier of the ephemeral message if the message is ephemeral; for bots only.
 * @property chatInstance Identifier that uniquely corresponds to the chat to which the message was sent; for bots only.
 */
public class Message public constructor(
    public val id: Long,
    public val senderId: MessageSender,
    public val receiverId: MessageSender? = null,
    public val chatId: Long,
    public val sendingState: MessageSendingState? = null,
    public val schedulingState: MessageSchedulingState? = null,
    public val isOutgoing: Boolean,
    public val isPinned: Boolean,
    public val isFromOffline: Boolean,
    public val canBeSaved: Boolean,
    public val hasTimestampedMedia: Boolean,
    public val isChannelPost: Boolean,
    public val isPaidStarSuggestedPost: Boolean,
    public val isPaidGramSuggestedPost: Boolean,
    public val containsUnreadMention: Boolean,
    public val containsUnreadPollVotes: Boolean,
    public val date: Int,
    public val editDate: Int,
    public val forwardInfo: MessageForwardInfo? = null,
    public val importInfo: MessageImportInfo? = null,
    public val interactionInfo: MessageInteractionInfo? = null,
    public val unreadReactions: Array<UnreadReaction> = emptyArray(),
    public val factCheck: FactCheck? = null,
    public val suggestedPostInfo: SuggestedPostInfo? = null,
    public val replyTo: MessageReplyTo? = null,
    public val topicId: MessageTopic? = null,
    public val selfDestructType: MessageSelfDestructType? = null,
    public val selfDestructIn: Double,
    public val autoDeleteIn: Double,
    public val viaBotUserId: Long,
    public val guestBotCallerId: MessageSender? = null,
    public val senderBusinessBotUserId: Long,
    public val senderBoostCount: Int,
    public val senderTag: String,
    public val paidMessageStarCount: Long,
    public val authorSignature: String,
    public val mediaAlbumId: Long,
    public val effectId: Long,
    public val restrictionInfo: RestrictionInfo? = null,
    public val summaryLanguageCode: String,
    public val content: MessageContent,
    public val ephemeralContent: EphemeralMessageContent? = null,
    public val replyMarkup: ReplyMarkup? = null,
    public val ephemeralMessageId: Int,
    public val chatInstance: Long,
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
        other as Message
        if (other.id != id) {
            return false
        }
        if (other.senderId != senderId) {
            return false
        }
        if (other.receiverId != receiverId) {
            return false
        }
        if (other.chatId != chatId) {
            return false
        }
        if (other.sendingState != sendingState) {
            return false
        }
        if (other.schedulingState != schedulingState) {
            return false
        }
        if (other.isOutgoing != isOutgoing) {
            return false
        }
        if (other.isPinned != isPinned) {
            return false
        }
        if (other.isFromOffline != isFromOffline) {
            return false
        }
        if (other.canBeSaved != canBeSaved) {
            return false
        }
        if (other.hasTimestampedMedia != hasTimestampedMedia) {
            return false
        }
        if (other.isChannelPost != isChannelPost) {
            return false
        }
        if (other.isPaidStarSuggestedPost != isPaidStarSuggestedPost) {
            return false
        }
        if (other.isPaidGramSuggestedPost != isPaidGramSuggestedPost) {
            return false
        }
        if (other.containsUnreadMention != containsUnreadMention) {
            return false
        }
        if (other.containsUnreadPollVotes != containsUnreadPollVotes) {
            return false
        }
        if (other.date != date) {
            return false
        }
        if (other.editDate != editDate) {
            return false
        }
        if (other.forwardInfo != forwardInfo) {
            return false
        }
        if (other.importInfo != importInfo) {
            return false
        }
        if (other.interactionInfo != interactionInfo) {
            return false
        }
        val unreadReactionsEquals = other.unreadReactions.contentDeepEquals(unreadReactions)
        if (!unreadReactionsEquals) {
            return false
        }
        if (other.factCheck != factCheck) {
            return false
        }
        if (other.suggestedPostInfo != suggestedPostInfo) {
            return false
        }
        if (other.replyTo != replyTo) {
            return false
        }
        if (other.topicId != topicId) {
            return false
        }
        if (other.selfDestructType != selfDestructType) {
            return false
        }
        val selfDestructInEquals = other.selfDestructIn.compareTo(other = selfDestructIn) == 0
        if (!selfDestructInEquals) {
            return false
        }
        val autoDeleteInEquals = other.autoDeleteIn.compareTo(other = autoDeleteIn) == 0
        if (!autoDeleteInEquals) {
            return false
        }
        if (other.viaBotUserId != viaBotUserId) {
            return false
        }
        if (other.guestBotCallerId != guestBotCallerId) {
            return false
        }
        if (other.senderBusinessBotUserId != senderBusinessBotUserId) {
            return false
        }
        if (other.senderBoostCount != senderBoostCount) {
            return false
        }
        if (other.senderTag != senderTag) {
            return false
        }
        if (other.paidMessageStarCount != paidMessageStarCount) {
            return false
        }
        if (other.authorSignature != authorSignature) {
            return false
        }
        if (other.mediaAlbumId != mediaAlbumId) {
            return false
        }
        if (other.effectId != effectId) {
            return false
        }
        if (other.restrictionInfo != restrictionInfo) {
            return false
        }
        if (other.summaryLanguageCode != summaryLanguageCode) {
            return false
        }
        if (other.content != content) {
            return false
        }
        if (other.ephemeralContent != ephemeralContent) {
            return false
        }
        if (other.replyMarkup != replyMarkup) {
            return false
        }
        if (other.ephemeralMessageId != ephemeralMessageId) {
            return false
        }
        return other.chatInstance == chatInstance
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + senderId.hashCode()
        hashCode = 31 * hashCode + receiverId.hashCode()
        hashCode = 31 * hashCode + chatId.hashCode()
        hashCode = 31 * hashCode + sendingState.hashCode()
        hashCode = 31 * hashCode + schedulingState.hashCode()
        hashCode = 31 * hashCode + isOutgoing.hashCode()
        hashCode = 31 * hashCode + isPinned.hashCode()
        hashCode = 31 * hashCode + isFromOffline.hashCode()
        hashCode = 31 * hashCode + canBeSaved.hashCode()
        hashCode = 31 * hashCode + hasTimestampedMedia.hashCode()
        hashCode = 31 * hashCode + isChannelPost.hashCode()
        hashCode = 31 * hashCode + isPaidStarSuggestedPost.hashCode()
        hashCode = 31 * hashCode + isPaidGramSuggestedPost.hashCode()
        hashCode = 31 * hashCode + containsUnreadMention.hashCode()
        hashCode = 31 * hashCode + containsUnreadPollVotes.hashCode()
        hashCode = 31 * hashCode + date.hashCode()
        hashCode = 31 * hashCode + editDate.hashCode()
        hashCode = 31 * hashCode + forwardInfo.hashCode()
        hashCode = 31 * hashCode + importInfo.hashCode()
        hashCode = 31 * hashCode + interactionInfo.hashCode()
        hashCode = 31 * hashCode + unreadReactions.contentDeepHashCode()
        hashCode = 31 * hashCode + factCheck.hashCode()
        hashCode = 31 * hashCode + suggestedPostInfo.hashCode()
        hashCode = 31 * hashCode + replyTo.hashCode()
        hashCode = 31 * hashCode + topicId.hashCode()
        hashCode = 31 * hashCode + selfDestructType.hashCode()
        hashCode = 31 * hashCode + selfDestructIn.hashCode()
        hashCode = 31 * hashCode + autoDeleteIn.hashCode()
        hashCode = 31 * hashCode + viaBotUserId.hashCode()
        hashCode = 31 * hashCode + guestBotCallerId.hashCode()
        hashCode = 31 * hashCode + senderBusinessBotUserId.hashCode()
        hashCode = 31 * hashCode + senderBoostCount.hashCode()
        hashCode = 31 * hashCode + senderTag.hashCode()
        hashCode = 31 * hashCode + paidMessageStarCount.hashCode()
        hashCode = 31 * hashCode + authorSignature.hashCode()
        hashCode = 31 * hashCode + mediaAlbumId.hashCode()
        hashCode = 31 * hashCode + effectId.hashCode()
        hashCode = 31 * hashCode + restrictionInfo.hashCode()
        hashCode = 31 * hashCode + summaryLanguageCode.hashCode()
        hashCode = 31 * hashCode + content.hashCode()
        hashCode = 31 * hashCode + ephemeralContent.hashCode()
        hashCode = 31 * hashCode + replyMarkup.hashCode()
        hashCode = 31 * hashCode + ephemeralMessageId.hashCode()
        hashCode = 31 * hashCode + chatInstance.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Message")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("senderId=")
            append(senderId)
            append(", ")
            append("receiverId=")
            append(receiverId)
            append(", ")
            append("chatId=")
            append(chatId)
            append(", ")
            append("sendingState=")
            append(sendingState)
            append(", ")
            append("schedulingState=")
            append(schedulingState)
            append(", ")
            append("isOutgoing=")
            append(isOutgoing)
            append(", ")
            append("isPinned=")
            append(isPinned)
            append(", ")
            append("isFromOffline=")
            append(isFromOffline)
            append(", ")
            append("canBeSaved=")
            append(canBeSaved)
            append(", ")
            append("hasTimestampedMedia=")
            append(hasTimestampedMedia)
            append(", ")
            append("isChannelPost=")
            append(isChannelPost)
            append(", ")
            append("isPaidStarSuggestedPost=")
            append(isPaidStarSuggestedPost)
            append(", ")
            append("isPaidGramSuggestedPost=")
            append(isPaidGramSuggestedPost)
            append(", ")
            append("containsUnreadMention=")
            append(containsUnreadMention)
            append(", ")
            append("containsUnreadPollVotes=")
            append(containsUnreadPollVotes)
            append(", ")
            append("date=")
            append(date)
            append(", ")
            append("editDate=")
            append(editDate)
            append(", ")
            append("forwardInfo=")
            append(forwardInfo)
            append(", ")
            append("importInfo=")
            append(importInfo)
            append(", ")
            append("interactionInfo=")
            append(interactionInfo)
            append(", ")
            append("unreadReactions=")
            unreadReactions
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("factCheck=")
            append(factCheck)
            append(", ")
            append("suggestedPostInfo=")
            append(suggestedPostInfo)
            append(", ")
            append("replyTo=")
            append(replyTo)
            append(", ")
            append("topicId=")
            append(topicId)
            append(", ")
            append("selfDestructType=")
            append(selfDestructType)
            append(", ")
            append("selfDestructIn=")
            append(selfDestructIn)
            append(", ")
            append("autoDeleteIn=")
            append(autoDeleteIn)
            append(", ")
            append("viaBotUserId=")
            append(viaBotUserId)
            append(", ")
            append("guestBotCallerId=")
            append(guestBotCallerId)
            append(", ")
            append("senderBusinessBotUserId=")
            append(senderBusinessBotUserId)
            append(", ")
            append("senderBoostCount=")
            append(senderBoostCount)
            append(", ")
            append("senderTag=")
            append(senderTag)
            append(", ")
            append("paidMessageStarCount=")
            append(paidMessageStarCount)
            append(", ")
            append("authorSignature=")
            append(authorSignature)
            append(", ")
            append("mediaAlbumId=")
            append(mediaAlbumId)
            append(", ")
            append("effectId=")
            append(effectId)
            append(", ")
            append("restrictionInfo=")
            append(restrictionInfo)
            append(", ")
            append("summaryLanguageCode=")
            append(summaryLanguageCode)
            append(", ")
            append("content=")
            append(content)
            append(", ")
            append("ephemeralContent=")
            append(ephemeralContent)
            append(", ")
            append("replyMarkup=")
            append(replyMarkup)
            append(", ")
            append("ephemeralMessageId=")
            append(ephemeralMessageId)
            append(", ")
            append("chatInstance=")
            append(chatInstance)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: Long = this.id,
        senderId: MessageSender = this.senderId,
        receiverId: MessageSender? = this.receiverId,
        chatId: Long = this.chatId,
        sendingState: MessageSendingState? = this.sendingState,
        schedulingState: MessageSchedulingState? = this.schedulingState,
        isOutgoing: Boolean = this.isOutgoing,
        isPinned: Boolean = this.isPinned,
        isFromOffline: Boolean = this.isFromOffline,
        canBeSaved: Boolean = this.canBeSaved,
        hasTimestampedMedia: Boolean = this.hasTimestampedMedia,
        isChannelPost: Boolean = this.isChannelPost,
        isPaidStarSuggestedPost: Boolean = this.isPaidStarSuggestedPost,
        isPaidGramSuggestedPost: Boolean = this.isPaidGramSuggestedPost,
        containsUnreadMention: Boolean = this.containsUnreadMention,
        containsUnreadPollVotes: Boolean = this.containsUnreadPollVotes,
        date: Int = this.date,
        editDate: Int = this.editDate,
        forwardInfo: MessageForwardInfo? = this.forwardInfo,
        importInfo: MessageImportInfo? = this.importInfo,
        interactionInfo: MessageInteractionInfo? = this.interactionInfo,
        unreadReactions: Array<UnreadReaction> = this.unreadReactions,
        factCheck: FactCheck? = this.factCheck,
        suggestedPostInfo: SuggestedPostInfo? = this.suggestedPostInfo,
        replyTo: MessageReplyTo? = this.replyTo,
        topicId: MessageTopic? = this.topicId,
        selfDestructType: MessageSelfDestructType? = this.selfDestructType,
        selfDestructIn: Double = this.selfDestructIn,
        autoDeleteIn: Double = this.autoDeleteIn,
        viaBotUserId: Long = this.viaBotUserId,
        guestBotCallerId: MessageSender? = this.guestBotCallerId,
        senderBusinessBotUserId: Long = this.senderBusinessBotUserId,
        senderBoostCount: Int = this.senderBoostCount,
        senderTag: String = this.senderTag,
        paidMessageStarCount: Long = this.paidMessageStarCount,
        authorSignature: String = this.authorSignature,
        mediaAlbumId: Long = this.mediaAlbumId,
        effectId: Long = this.effectId,
        restrictionInfo: RestrictionInfo? = this.restrictionInfo,
        summaryLanguageCode: String = this.summaryLanguageCode,
        content: MessageContent = this.content,
        ephemeralContent: EphemeralMessageContent? = this.ephemeralContent,
        replyMarkup: ReplyMarkup? = this.replyMarkup,
        ephemeralMessageId: Int = this.ephemeralMessageId,
        chatInstance: Long = this.chatInstance,
    ): Message {
        return Message(
            id = id,
            senderId = senderId,
            receiverId = receiverId,
            chatId = chatId,
            sendingState = sendingState,
            schedulingState = schedulingState,
            isOutgoing = isOutgoing,
            isPinned = isPinned,
            isFromOffline = isFromOffline,
            canBeSaved = canBeSaved,
            hasTimestampedMedia = hasTimestampedMedia,
            isChannelPost = isChannelPost,
            isPaidStarSuggestedPost = isPaidStarSuggestedPost,
            isPaidGramSuggestedPost = isPaidGramSuggestedPost,
            containsUnreadMention = containsUnreadMention,
            containsUnreadPollVotes = containsUnreadPollVotes,
            date = date,
            editDate = editDate,
            forwardInfo = forwardInfo,
            importInfo = importInfo,
            interactionInfo = interactionInfo,
            unreadReactions = unreadReactions,
            factCheck = factCheck,
            suggestedPostInfo = suggestedPostInfo,
            replyTo = replyTo,
            topicId = topicId,
            selfDestructType = selfDestructType,
            selfDestructIn = selfDestructIn,
            autoDeleteIn = autoDeleteIn,
            viaBotUserId = viaBotUserId,
            guestBotCallerId = guestBotCallerId,
            senderBusinessBotUserId = senderBusinessBotUserId,
            senderBoostCount = senderBoostCount,
            senderTag = senderTag,
            paidMessageStarCount = paidMessageStarCount,
            authorSignature = authorSignature,
            mediaAlbumId = mediaAlbumId,
            effectId = effectId,
            restrictionInfo = restrictionInfo,
            summaryLanguageCode = summaryLanguageCode,
            content = content,
            ephemeralContent = ephemeralContent,
            replyMarkup = replyMarkup,
            ephemeralMessageId = ephemeralMessageId,
            chatInstance = chatInstance,
        )
    }
}
