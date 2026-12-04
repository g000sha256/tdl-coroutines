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

package dev.g000sha256.tdl.function

import dev.g000sha256.tdl.dto.FormattedText
import dev.g000sha256.tdl.dto.InputAudio
import dev.g000sha256.tdl.dto.InputStoryAreas
import dev.g000sha256.tdl.dto.InputStoryContent
import dev.g000sha256.tdl.dto.StoryFullId
import dev.g000sha256.tdl.dto.StoryPrivacySettings
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.collections.List

internal class PostStory internal constructor(
    internal val chatId: Long,
    internal val content: InputStoryContent,
    internal val areas: InputStoryAreas?,
    internal val caption: FormattedText?,
    internal val music: InputAudio?,
    internal val privacySettings: StoryPrivacySettings,
    internal val albumIds: List<Int>,
    internal val activePeriod: Int,
    internal val fromStoryFullId: StoryFullId?,
    internal val isPostedToChatPage: Boolean,
    internal val protectContent: Boolean,
)
