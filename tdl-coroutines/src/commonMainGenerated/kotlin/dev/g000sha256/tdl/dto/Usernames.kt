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
import kotlin.String

/**
 * Describes usernames assigned to a user, a supergroup, or a channel.
 *
 * @property activeUsernames List of active usernames; the first one must be shown as the primary username. The order of active usernames can be changed with reorderActiveUsernames, reorderBotActiveUsernames, or reorderSupergroupActiveUsernames.
 * @property disabledUsernames List of currently disabled usernames; the username can be activated with toggleUsernameIsActive, toggleBotUsernameIsActive, or toggleSupergroupUsernameIsActive.
 * @property editableUsername Active or disabled username, which may be changed with setUsername or setSupergroupUsername.
 * @property collectibleUsernames Collectible usernames that were purchased at https://fragment.com and can be passed to getCollectibleItemInfo for more details.
 * @property secondaryUsername Secondary non-collectible username. Currently, must be non-empty only for bot accounts. Can't be used in toggleBotUsernameIsActive; use addBotSecondaryUsername or deleteBotSecondaryUsername to edit it. If the username is disabled, then a Telegram Premium subscription is required to re-enable it.
 */
public class Usernames public constructor(
    public val activeUsernames: Array<String> = emptyArray(),
    public val disabledUsernames: Array<String> = emptyArray(),
    public val editableUsername: String,
    public val collectibleUsernames: Array<String> = emptyArray(),
    public val secondaryUsername: String,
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
        other as Usernames
        val activeUsernamesEquals = other.activeUsernames.contentDeepEquals(activeUsernames)
        if (!activeUsernamesEquals) {
            return false
        }
        val disabledUsernamesEquals = other.disabledUsernames.contentDeepEquals(disabledUsernames)
        if (!disabledUsernamesEquals) {
            return false
        }
        if (other.editableUsername != editableUsername) {
            return false
        }
        val collectibleUsernamesEquals = other.collectibleUsernames.contentDeepEquals(collectibleUsernames)
        if (!collectibleUsernamesEquals) {
            return false
        }
        return other.secondaryUsername == secondaryUsername
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + activeUsernames.contentDeepHashCode()
        hashCode = 31 * hashCode + disabledUsernames.contentDeepHashCode()
        hashCode = 31 * hashCode + editableUsername.hashCode()
        hashCode = 31 * hashCode + collectibleUsernames.contentDeepHashCode()
        hashCode = 31 * hashCode + secondaryUsername.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Usernames")
            append("(")
            append("activeUsernames=")
            activeUsernames
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("disabledUsernames=")
            disabledUsernames
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("editableUsername=")
            append(editableUsername)
            append(", ")
            append("collectibleUsernames=")
            collectibleUsernames
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("secondaryUsername=")
            append(secondaryUsername)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        activeUsernames: Array<String> = this.activeUsernames,
        disabledUsernames: Array<String> = this.disabledUsernames,
        editableUsername: String = this.editableUsername,
        collectibleUsernames: Array<String> = this.collectibleUsernames,
        secondaryUsername: String = this.secondaryUsername,
    ): Usernames {
        return Usernames(
            activeUsernames = activeUsernames,
            disabledUsernames = disabledUsernames,
            editableUsername = editableUsername,
            collectibleUsernames = collectibleUsernames,
            secondaryUsername = secondaryUsername,
        )
    }
}
