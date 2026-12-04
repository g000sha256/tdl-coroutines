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

package dev.g000sha256.tdl.util

import kotlin.io.encoding.Base64
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.double
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long

internal fun JsonObject.getBoolean(key: String): Boolean {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return false
    }

    return value.jsonPrimitive.boolean
}

internal fun JsonObject.getBytes(key: String): ByteArray {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return byteArrayOf()
    }

    return Base64.decode(source = value.jsonPrimitive.content)
}

internal fun JsonObject.getByteArrays(key: String): List<ByteArray> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.mapIndexed { index, jsonElement ->
        require(value = jsonElement != JsonNull) { "Required value '$key[$index]' is null" }

        return@mapIndexed Base64.decode(source = jsonElement.jsonPrimitive.content)
    }
}

internal fun JsonObject.getDouble(key: String): Double {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return 0.0
    }

    return value.jsonPrimitive.double
}

internal fun JsonObject.getInt(key: String): Int {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return 0
    }

    return value.jsonPrimitive.int
}

internal fun JsonObject.getInts(key: String): List<Int> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.mapIndexed { index, jsonElement ->
        require(value = jsonElement != JsonNull) { "Required value '$key[$index]' is null" }

        return@mapIndexed jsonElement.jsonPrimitive.int
    }
}

internal fun JsonObject.getLong(key: String): Long {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return 0L
    }

    return value.jsonPrimitive.long
}

internal fun JsonObject.getLongs(key: String): List<Long> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.mapIndexed { index, jsonElement ->
        require(value = jsonElement != JsonNull) { "Required value '$key[$index]' is null" }

        return@mapIndexed jsonElement.jsonPrimitive.long
    }
}

internal fun <T> JsonObject.getObject(key: String, transformer: Transformer<JsonObject, T>): T {
    val value = get(key = key)
    requireNotNull(value = value) { "Required value '$key' is missing" }
    require(value = value != JsonNull) { "Required value '$key' is null" }

    return transformer.transform(data = value.jsonObject)
}

internal fun <T> JsonObject.getObjectNullable(key: String, transformer: Transformer<JsonObject, T>): T? {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return null
    }

    return transformer.transform(data = value.jsonObject)
}

internal fun <T> JsonObject.getObjects(key: String, transformer: Transformer<JsonObject, T>): List<T> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.mapIndexed { index, jsonElement ->
        require(value = jsonElement != JsonNull) { "Required value '$key[$index]' is null" }

        return@mapIndexed transformer.transform(data = jsonElement.jsonObject)
    }
}

internal fun <T> JsonObject.getObjectsNullable(key: String, transformer: Transformer<JsonObject, T>): List<T?> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.map { jsonElement ->
        if (jsonElement == JsonNull) {
            return@map null
        }

        return@map transformer.transform(data = jsonElement.jsonObject)
    }
}

internal fun <T> JsonObject.getObjectLists(
    key: String,
    transformer: Transformer<JsonObject, T>,
): List<List<T>> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.mapIndexed { outerIndex, jsonElement ->
        require(value = jsonElement != JsonNull) { "Required value '$key[$outerIndex]' is null" }

        return@mapIndexed jsonElement.jsonArray.mapIndexed { innerIndex, innerJsonElement ->
            require(value = innerJsonElement != JsonNull) { "Required value '$key[$outerIndex][$innerIndex]' is null" }

            return@mapIndexed transformer.transform(data = innerJsonElement.jsonObject)
        }
    }
}

internal fun JsonObject.getString(key: String): String {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return ""
    }

    return value.jsonPrimitive.content
}

internal fun JsonObject.getStrings(key: String): List<String> {
    val value = get(key = key)
    if (value == null || value == JsonNull) {
        return emptyList()
    }

    return value.jsonArray.mapIndexed { index, jsonElement ->
        require(value = jsonElement != JsonNull) { "Required value '$key[$index]' is null" }

        return@mapIndexed jsonElement.jsonPrimitive.content
    }
}
