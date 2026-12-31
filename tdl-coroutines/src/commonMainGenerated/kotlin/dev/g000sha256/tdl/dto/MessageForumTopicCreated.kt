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
 * A forum topic has been created.
 *
 * @property name Name of the topic.
 * @property isNameImplicit True, if the name of the topic wasn't added explicitly.
 * @property icon Icon of the topic.
 */
public class MessageForumTopicCreated public constructor(
    public val name: String,
    public val isNameImplicit: Boolean,
    public val icon: ForumTopicIcon,
) : MessageContent() {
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
        other as MessageForumTopicCreated
        if (other.name != name) {
            return false
        }
        if (other.isNameImplicit != isNameImplicit) {
            return false
        }
        return other.icon == icon
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + name.hashCode()
        hashCode = 31 * hashCode + isNameImplicit.hashCode()
        hashCode = 31 * hashCode + icon.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("MessageForumTopicCreated")
            append("(")
            append("name=")
            append(name)
            append(", ")
            append("isNameImplicit=")
            append(isNameImplicit)
            append(", ")
            append("icon=")
            append(icon)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        name: String = this.name,
        isNameImplicit: Boolean = this.isNameImplicit,
        icon: ForumTopicIcon = this.icon,
    ): MessageForumTopicCreated {
        return MessageForumTopicCreated(
            name = name,
            isNameImplicit = isNameImplicit,
            icon = icon,
        )
    }
}
