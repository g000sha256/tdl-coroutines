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
import kotlin.collections.List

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
    public val activeUsernames: List<String>,
    public val disabledUsernames: List<String>,
    public val editableUsername: String,
    public val collectibleUsernames: List<String>,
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
        if (other.activeUsernames != activeUsernames) {
            return false
        }
        if (other.disabledUsernames != disabledUsernames) {
            return false
        }
        if (other.editableUsername != editableUsername) {
            return false
        }
        if (other.collectibleUsernames != collectibleUsernames) {
            return false
        }
        return other.secondaryUsername == secondaryUsername
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + activeUsernames.hashCode()
        hashCode = 31 * hashCode + disabledUsernames.hashCode()
        hashCode = 31 * hashCode + editableUsername.hashCode()
        hashCode = 31 * hashCode + collectibleUsernames.hashCode()
        hashCode = 31 * hashCode + secondaryUsername.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("Usernames")
            append("(")
            append("activeUsernames=")
            append(activeUsernames)
            append(", ")
            append("disabledUsernames=")
            append(disabledUsernames)
            append(", ")
            append("editableUsername=")
            append(editableUsername)
            append(", ")
            append("collectibleUsernames=")
            append(collectibleUsernames)
            append(", ")
            append("secondaryUsername=")
            append(secondaryUsername)
            append(")")
        }
    }
}
