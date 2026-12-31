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
 * Describes autosave settings.
 *
 * @property privateChatSettings Default autosave settings for private chats.
 * @property groupSettings Default autosave settings for basic group and supergroup chats.
 * @property channelSettings Default autosave settings for channel chats.
 * @property exceptions Autosave settings for specific chats.
 */
public class AutosaveSettings public constructor(
    public val privateChatSettings: ScopeAutosaveSettings,
    public val groupSettings: ScopeAutosaveSettings,
    public val channelSettings: ScopeAutosaveSettings,
    public val exceptions: Array<AutosaveSettingsException> = emptyArray(),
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
        other as AutosaveSettings
        if (other.privateChatSettings != privateChatSettings) {
            return false
        }
        if (other.groupSettings != groupSettings) {
            return false
        }
        if (other.channelSettings != channelSettings) {
            return false
        }
        return other.exceptions.contentDeepEquals(exceptions)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + privateChatSettings.hashCode()
        hashCode = 31 * hashCode + groupSettings.hashCode()
        hashCode = 31 * hashCode + channelSettings.hashCode()
        hashCode = 31 * hashCode + exceptions.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("AutosaveSettings")
            append("(")
            append("privateChatSettings=")
            append(privateChatSettings)
            append(", ")
            append("groupSettings=")
            append(groupSettings)
            append(", ")
            append("channelSettings=")
            append(channelSettings)
            append(", ")
            append("exceptions=")
            exceptions
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        privateChatSettings: ScopeAutosaveSettings = this.privateChatSettings,
        groupSettings: ScopeAutosaveSettings = this.groupSettings,
        channelSettings: ScopeAutosaveSettings = this.channelSettings,
        exceptions: Array<AutosaveSettingsException> = this.exceptions,
    ): AutosaveSettings {
        return AutosaveSettings(
            privateChatSettings = privateChatSettings,
            groupSettings = groupSettings,
            channelSettings = channelSettings,
            exceptions = exceptions,
        )
    }
}
