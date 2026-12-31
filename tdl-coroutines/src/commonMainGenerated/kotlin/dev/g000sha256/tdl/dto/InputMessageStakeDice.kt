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
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String

/**
 * A stake dice message.
 *
 * @property stateHash Hash of the stake dice state. The state hash can be used only if it was received recently enough. Otherwise, a new state must be requested using getStakeDiceState.
 * @property stakeGramAmount The TON Gram amount that will be staked, in the smallest units of the currency. Must be in the range getOption(&quot;stake&#95;dice&#95;stake&#95;amount&#95;min&quot;)-getOption(&quot;stake&#95;dice&#95;stake&#95;amount&#95;max&quot;).
 * @property clearDraft Pass true to delete the message draft in the chat.
 */
public class InputMessageStakeDice public constructor(
    public val stateHash: String,
    public val stakeGramAmount: Long,
    public val clearDraft: Boolean,
) : InputMessageContent() {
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
        other as InputMessageStakeDice
        if (other.stateHash != stateHash) {
            return false
        }
        if (other.stakeGramAmount != stakeGramAmount) {
            return false
        }
        return other.clearDraft == clearDraft
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + stateHash.hashCode()
        hashCode = 31 * hashCode + stakeGramAmount.hashCode()
        hashCode = 31 * hashCode + clearDraft.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("InputMessageStakeDice")
            append("(")
            append("stateHash=")
            append(stateHash)
            append(", ")
            append("stakeGramAmount=")
            append(stakeGramAmount)
            append(", ")
            append("clearDraft=")
            append(clearDraft)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        stateHash: String = this.stateHash,
        stakeGramAmount: Long = this.stakeGramAmount,
        clearDraft: Boolean = this.clearDraft,
    ): InputMessageStakeDice {
        return InputMessageStakeDice(
            stateHash = stateHash,
            stakeGramAmount = stakeGramAmount,
            clearDraft = clearDraft,
        )
    }
}
