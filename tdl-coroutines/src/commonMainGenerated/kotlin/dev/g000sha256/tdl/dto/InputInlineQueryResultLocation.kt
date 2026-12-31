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
 * Represents a point on the map.
 *
 * @property id Unique identifier of the query result.
 * @property location Location result.
 * @property livePeriod Amount of time relative to the message sent time until the location can be updated, in seconds.
 * @property title Title of the result.
 * @property thumbnailUrl URL of the result thumbnail, if it exists.
 * @property thumbnailWidth Thumbnail width, if known.
 * @property thumbnailHeight Thumbnail height, if known.
 * @property replyMarkup The message reply markup; pass null if none. Must be of the type replyMarkupInlineKeyboard or null.
 * @property inputMessageContent The content of the message to be sent. Must be one of the following types: inputMessageText, inputMessageRichMessage, inputMessageInvoice, inputMessageLiveLocation, inputMessageLocation, inputMessageVenue, inputMessageWidget, inputMessageSharedWidget, or inputMessageContact.
 */
public class InputInlineQueryResultLocation public constructor(
    public val id: String,
    public val location: Location,
    public val livePeriod: Int,
    public val title: String,
    public val thumbnailUrl: String,
    public val thumbnailWidth: Int,
    public val thumbnailHeight: Int,
    public val replyMarkup: ReplyMarkup? = null,
    public val inputMessageContent: InputMessageContent,
) : InputInlineQueryResult() {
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
        other as InputInlineQueryResultLocation
        if (other.id != id) {
            return false
        }
        if (other.location != location) {
            return false
        }
        if (other.livePeriod != livePeriod) {
            return false
        }
        if (other.title != title) {
            return false
        }
        if (other.thumbnailUrl != thumbnailUrl) {
            return false
        }
        if (other.thumbnailWidth != thumbnailWidth) {
            return false
        }
        if (other.thumbnailHeight != thumbnailHeight) {
            return false
        }
        if (other.replyMarkup != replyMarkup) {
            return false
        }
        return other.inputMessageContent == inputMessageContent
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + id.hashCode()
        hashCode = 31 * hashCode + location.hashCode()
        hashCode = 31 * hashCode + livePeriod.hashCode()
        hashCode = 31 * hashCode + title.hashCode()
        hashCode = 31 * hashCode + thumbnailUrl.hashCode()
        hashCode = 31 * hashCode + thumbnailWidth.hashCode()
        hashCode = 31 * hashCode + thumbnailHeight.hashCode()
        hashCode = 31 * hashCode + replyMarkup.hashCode()
        hashCode = 31 * hashCode + inputMessageContent.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputInlineQueryResultLocation")
            append("(")
            append("id=")
            append(id)
            append(", ")
            append("location=")
            append(location)
            append(", ")
            append("livePeriod=")
            append(livePeriod)
            append(", ")
            append("title=")
            append(title)
            append(", ")
            append("thumbnailUrl=")
            append(thumbnailUrl)
            append(", ")
            append("thumbnailWidth=")
            append(thumbnailWidth)
            append(", ")
            append("thumbnailHeight=")
            append(thumbnailHeight)
            append(", ")
            append("replyMarkup=")
            append(replyMarkup)
            append(", ")
            append("inputMessageContent=")
            append(inputMessageContent)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        id: String = this.id,
        location: Location = this.location,
        livePeriod: Int = this.livePeriod,
        title: String = this.title,
        thumbnailUrl: String = this.thumbnailUrl,
        thumbnailWidth: Int = this.thumbnailWidth,
        thumbnailHeight: Int = this.thumbnailHeight,
        replyMarkup: ReplyMarkup? = this.replyMarkup,
        inputMessageContent: InputMessageContent = this.inputMessageContent,
    ): InputInlineQueryResultLocation {
        return InputInlineQueryResultLocation(
            id = id,
            location = location,
            livePeriod = livePeriod,
            title = title,
            thumbnailUrl = thumbnailUrl,
            thumbnailWidth = thumbnailWidth,
            thumbnailHeight = thumbnailHeight,
            replyMarkup = replyMarkup,
            inputMessageContent = inputMessageContent,
        )
    }
}
