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
import kotlin.String

/**
 * Contains models for on-device speech recognition.
 *
 * @property models The list of models for speech recognition.
 * @property languageDetectionModel The file with the model for speech language detection; may be null if none.
 * @property voiceActivityDetectionModel The file with the model for voice activity detection; may be null if none.
 * @property paragraphSplittingModel The file with the model for splitting of recognized text into paragraphs; may be null if none.
 */
public class SpeechRecognitionModels public constructor(
    public val models: Array<SpeechRecognitionModel> = emptyArray(),
    public val languageDetectionModel: Document? = null,
    public val voiceActivityDetectionModel: Document? = null,
    public val paragraphSplittingModel: Document? = null,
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
        other as SpeechRecognitionModels
        val modelsEquals = other.models.contentDeepEquals(models)
        if (!modelsEquals) {
            return false
        }
        if (other.languageDetectionModel != languageDetectionModel) {
            return false
        }
        if (other.voiceActivityDetectionModel != voiceActivityDetectionModel) {
            return false
        }
        return other.paragraphSplittingModel == paragraphSplittingModel
    }

    override fun hashCode(): Int {
        var hashCode = this::class.hashCode()
        hashCode = 31 * hashCode + models.contentDeepHashCode()
        hashCode = 31 * hashCode + languageDetectionModel.hashCode()
        hashCode = 31 * hashCode + voiceActivityDetectionModel.hashCode()
        hashCode = 31 * hashCode + paragraphSplittingModel.hashCode()
        return hashCode
    }

    override fun toString(): String {
        return buildString {
            append("SpeechRecognitionModels")
            append("(")
            append("models=")
            models
                .contentDeepToString()
                .also { append(it) }
            append(", ")
            append("languageDetectionModel=")
            append(languageDetectionModel)
            append(", ")
            append("voiceActivityDetectionModel=")
            append(voiceActivityDetectionModel)
            append(", ")
            append("paragraphSplittingModel=")
            append(paragraphSplittingModel)
            append(")")
        }
    }

    /**
     * Returns a shallow copy with the specified properties replaced.
     */
    public fun copy(
        models: Array<SpeechRecognitionModel> = this.models,
        languageDetectionModel: Document? = this.languageDetectionModel,
        voiceActivityDetectionModel: Document? = this.voiceActivityDetectionModel,
        paragraphSplittingModel: Document? = this.paragraphSplittingModel,
    ): SpeechRecognitionModels {
        return SpeechRecognitionModels(
            models = models,
            languageDetectionModel = languageDetectionModel,
            voiceActivityDetectionModel = voiceActivityDetectionModel,
            paragraphSplittingModel = paragraphSplittingModel,
        )
    }
}
