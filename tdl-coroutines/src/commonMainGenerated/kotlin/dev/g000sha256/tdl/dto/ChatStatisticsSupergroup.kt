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
 * Detailed statistics about a supergroup chat.
 *
 * @property period A period to which the statistics apply.
 * @property memberCount Number of members in the chat.
 * @property messageCount Number of messages sent to the chat.
 * @property viewerCount Number of users who viewed messages in the chat.
 * @property senderCount Number of users who sent messages to the chat.
 * @property memberCountGraph A graph containing the number of members in the chat.
 * @property joinGraph A graph containing the number of members who joined and left the chat.
 * @property joinBySourceGraph A graph containing the number of new member joins per source.
 * @property languageGraph A graph containing the distribution of active users per language.
 * @property messageContentGraph A graph containing the distribution of sent messages by content type.
 * @property actionGraph A graph containing the number of different actions in the chat.
 * @property dayGraph A graph containing the distribution of message views per hour.
 * @property weekGraph A graph containing the distribution of message views per day of the week.
 * @property topSenders List of users who sent the most messages in the last week.
 * @property topAdministrators List of the most active administrators in the last week.
 * @property topInviters List of the most active inviters of new members in the last week.
 */
public class ChatStatisticsSupergroup public constructor(
    public val period: DateRange,
    public val memberCount: StatisticalValue,
    public val messageCount: StatisticalValue,
    public val viewerCount: StatisticalValue,
    public val senderCount: StatisticalValue,
    public val memberCountGraph: StatisticalGraph,
    public val joinGraph: StatisticalGraph,
    public val joinBySourceGraph: StatisticalGraph,
    public val languageGraph: StatisticalGraph,
    public val messageContentGraph: StatisticalGraph,
    public val actionGraph: StatisticalGraph,
    public val dayGraph: StatisticalGraph,
    public val weekGraph: StatisticalGraph,
    public val topSenders: Array<ChatStatisticsMessageSenderInfo> = emptyArray(),
    public val topAdministrators: Array<ChatStatisticsAdministratorActionsInfo> = emptyArray(),
    public val topInviters: Array<ChatStatisticsInviterInfo> = emptyArray(),
) : ChatStatistics() {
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
        other as ChatStatisticsSupergroup
        if (other.period != period) {
            return false
        }
        if (other.memberCount != memberCount) {
            return false
        }
        if (other.messageCount != messageCount) {
            return false
        }
        if (other.viewerCount != viewerCount) {
            return false
        }
        if (other.senderCount != senderCount) {
            return false
        }
        if (other.memberCountGraph != memberCountGraph) {
            return false
        }
        if (other.joinGraph != joinGraph) {
            return false
        }
        if (other.joinBySourceGraph != joinBySourceGraph) {
            return false
        }
        if (other.languageGraph != languageGraph) {
            return false
        }
        if (other.messageContentGraph != messageContentGraph) {
            return false
        }
        if (other.actionGraph != actionGraph) {
            return false
        }
        if (other.dayGraph != dayGraph) {
            return false
        }
        if (other.weekGraph != weekGraph) {
            return false
        }
        val topSendersEquals = other.topSenders.contentDeepEquals(topSenders)
        if (!topSendersEquals) {
            return false
        }
        val topAdministratorsEquals = other.topAdministrators.contentDeepEquals(topAdministrators)
        if (!topAdministratorsEquals) {
            return false
        }
        return other.topInviters.contentDeepEquals(topInviters)
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + period.hashCode()
        hashCode = 31 * hashCode + memberCount.hashCode()
        hashCode = 31 * hashCode + messageCount.hashCode()
        hashCode = 31 * hashCode + viewerCount.hashCode()
        hashCode = 31 * hashCode + senderCount.hashCode()
        hashCode = 31 * hashCode + memberCountGraph.hashCode()
        hashCode = 31 * hashCode + joinGraph.hashCode()
        hashCode = 31 * hashCode + joinBySourceGraph.hashCode()
        hashCode = 31 * hashCode + languageGraph.hashCode()
        hashCode = 31 * hashCode + messageContentGraph.hashCode()
        hashCode = 31 * hashCode + actionGraph.hashCode()
        hashCode = 31 * hashCode + dayGraph.hashCode()
        hashCode = 31 * hashCode + weekGraph.hashCode()
        hashCode = 31 * hashCode + topSenders.contentDeepHashCode()
        hashCode = 31 * hashCode + topAdministrators.contentDeepHashCode()
        hashCode = 31 * hashCode + topInviters.contentDeepHashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("ChatStatisticsSupergroup")
            append("(")
            append("period=")
            append(period)
            append(", ")
            append("memberCount=")
            append(memberCount)
            append(", ")
            append("messageCount=")
            append(messageCount)
            append(", ")
            append("viewerCount=")
            append(viewerCount)
            append(", ")
            append("senderCount=")
            append(senderCount)
            append(", ")
            append("memberCountGraph=")
            append(memberCountGraph)
            append(", ")
            append("joinGraph=")
            append(joinGraph)
            append(", ")
            append("joinBySourceGraph=")
            append(joinBySourceGraph)
            append(", ")
            append("languageGraph=")
            append(languageGraph)
            append(", ")
            append("messageContentGraph=")
            append(messageContentGraph)
            append(", ")
            append("actionGraph=")
            append(actionGraph)
            append(", ")
            append("dayGraph=")
            append(dayGraph)
            append(", ")
            append("weekGraph=")
            append(weekGraph)
            append(", ")
            append("topSenders=")
            topSenders
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("topAdministrators=")
            topAdministrators
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("topInviters=")
            topInviters
                .contentDeepToString()
                .also { append(it) }
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        period: DateRange = this.period,
        memberCount: StatisticalValue = this.memberCount,
        messageCount: StatisticalValue = this.messageCount,
        viewerCount: StatisticalValue = this.viewerCount,
        senderCount: StatisticalValue = this.senderCount,
        memberCountGraph: StatisticalGraph = this.memberCountGraph,
        joinGraph: StatisticalGraph = this.joinGraph,
        joinBySourceGraph: StatisticalGraph = this.joinBySourceGraph,
        languageGraph: StatisticalGraph = this.languageGraph,
        messageContentGraph: StatisticalGraph = this.messageContentGraph,
        actionGraph: StatisticalGraph = this.actionGraph,
        dayGraph: StatisticalGraph = this.dayGraph,
        weekGraph: StatisticalGraph = this.weekGraph,
        topSenders: Array<ChatStatisticsMessageSenderInfo> = this.topSenders,
        topAdministrators: Array<ChatStatisticsAdministratorActionsInfo> = this.topAdministrators,
        topInviters: Array<ChatStatisticsInviterInfo> = this.topInviters,
    ): ChatStatisticsSupergroup {
        return ChatStatisticsSupergroup(
            period = period,
            memberCount = memberCount,
            messageCount = messageCount,
            viewerCount = viewerCount,
            senderCount = senderCount,
            memberCountGraph = memberCountGraph,
            joinGraph = joinGraph,
            joinBySourceGraph = joinBySourceGraph,
            languageGraph = languageGraph,
            messageContentGraph = messageContentGraph,
            actionGraph = actionGraph,
            dayGraph = dayGraph,
            weekGraph = weekGraph,
            topSenders = topSenders,
            topAdministrators = topAdministrators,
            topInviters = topInviters,
        )
    }
}
