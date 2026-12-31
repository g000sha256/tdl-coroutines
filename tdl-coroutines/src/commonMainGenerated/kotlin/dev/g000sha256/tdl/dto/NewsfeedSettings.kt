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
import kotlin.Array
import kotlin.Boolean
import kotlin.Int
import kotlin.IntArray
import kotlin.String

/**
 * Contains settings of the newsfeed.
 *
 * @property excludeArchivedChats True, if messages from archived channels aren't included in the newsfeed returned by getNewsfeed.
 * @property chatFolderIds Identifiers of chat folders, messages from channels of which are included in the newsfeed returned by getNewsfeed; if empty, then messages from all joined channels are included. Messages from channels hidden from chat lists are always included.
 * @property isRecommendedNewsfeedSelected True, if the recommended newsfeed was selected by the user last time; otherwise, the newsfeed returned by getNewsfeed was selected.
 * @property useExpandedView True, if messages in the newsfeed must be shown in an expanded view with larger media.
 * @property recommendedNewsfeedTranslationLanguageCode Language code of the language to which messages in the recommended newsfeed must be automatically translated; empty if the messages must not be translated automatically.
 * @property recommendedNewsfeedDoNotTranslateLanguageCodes Language codes of languages, messages in which must not be translated automatically in the recommended newsfeed.
 */
public class NewsfeedSettings public constructor(
    public val excludeArchivedChats: Boolean,
    public val chatFolderIds: IntArray = intArrayOf(),
    public val isRecommendedNewsfeedSelected: Boolean,
    public val useExpandedView: Boolean,
    public val recommendedNewsfeedTranslationLanguageCode: String,
    public val recommendedNewsfeedDoNotTranslateLanguageCodes: Array<String> = emptyArray(),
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
        other as NewsfeedSettings
        if (other.excludeArchivedChats != excludeArchivedChats) {
            return false
        }
        val chatFolderIdsEquals = other.chatFolderIds.contentEquals(chatFolderIds)
        if (!chatFolderIdsEquals) {
            return false
        }
        if (other.isRecommendedNewsfeedSelected != isRecommendedNewsfeedSelected) {
            return false
        }
        if (other.useExpandedView != useExpandedView) {
            return false
        }
        if (other.recommendedNewsfeedTranslationLanguageCode != recommendedNewsfeedTranslationLanguageCode) {
            return false
        }
        return other.recommendedNewsfeedDoNotTranslateLanguageCodes.contentDeepEquals(recommendedNewsfeedDoNotTranslateLanguageCodes)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + excludeArchivedChats.hashCode()
        hashCode = 31 * hashCode + chatFolderIds.contentHashCode()
        hashCode = 31 * hashCode + isRecommendedNewsfeedSelected.hashCode()
        hashCode = 31 * hashCode + useExpandedView.hashCode()
        hashCode = 31 * hashCode + recommendedNewsfeedTranslationLanguageCode.hashCode()
        hashCode = 31 * hashCode + recommendedNewsfeedDoNotTranslateLanguageCodes.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("NewsfeedSettings")
            append("(")
            append("excludeArchivedChats=")
            append(excludeArchivedChats)
            append(", ")
            append("chatFolderIds=")
            chatFolderIds
                .contentToString()
                .also { append(it) }
            append(", ")
            append("isRecommendedNewsfeedSelected=")
            append(isRecommendedNewsfeedSelected)
            append(", ")
            append("useExpandedView=")
            append(useExpandedView)
            append(", ")
            append("recommendedNewsfeedTranslationLanguageCode=")
            append(recommendedNewsfeedTranslationLanguageCode)
            append(", ")
            append("recommendedNewsfeedDoNotTranslateLanguageCodes=")
            recommendedNewsfeedDoNotTranslateLanguageCodes
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        excludeArchivedChats: Boolean = this.excludeArchivedChats,
        chatFolderIds: IntArray = this.chatFolderIds,
        isRecommendedNewsfeedSelected: Boolean = this.isRecommendedNewsfeedSelected,
        useExpandedView: Boolean = this.useExpandedView,
        recommendedNewsfeedTranslationLanguageCode: String = this.recommendedNewsfeedTranslationLanguageCode,
        recommendedNewsfeedDoNotTranslateLanguageCodes: Array<String> = this.recommendedNewsfeedDoNotTranslateLanguageCodes,
    ): NewsfeedSettings {
        return NewsfeedSettings(
            excludeArchivedChats = excludeArchivedChats,
            chatFolderIds = chatFolderIds,
            isRecommendedNewsfeedSelected = isRecommendedNewsfeedSelected,
            useExpandedView = useExpandedView,
            recommendedNewsfeedTranslationLanguageCode = recommendedNewsfeedTranslationLanguageCode,
            recommendedNewsfeedDoNotTranslateLanguageCodes = recommendedNewsfeedDoNotTranslateLanguageCodes,
        )
    }
}
