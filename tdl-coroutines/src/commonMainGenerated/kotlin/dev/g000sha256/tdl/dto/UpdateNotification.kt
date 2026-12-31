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
 * A notification was changed.
 *
 * @property notificationGroupId Unique notification group identifier.
 * @property notification Changed notification.
 */
public class UpdateNotification public constructor(
    public val notificationGroupId: Int,
    public val notification: Notification,
) : Update() {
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
        other as UpdateNotification
        if (other.notificationGroupId != notificationGroupId) {
            return false
        }
        return other.notification == notification
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + notificationGroupId.hashCode()
        hashCode = 31 * hashCode + notification.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("UpdateNotification")
            append("(")
            append("notificationGroupId=")
            append(notificationGroupId)
            append(", ")
            append("notification=")
            append(notification)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(notificationGroupId: Int = this.notificationGroupId, notification: Notification = this.notification): UpdateNotification {
        return UpdateNotification(
            notificationGroupId = notificationGroupId,
            notification = notification,
        )
    }
}
