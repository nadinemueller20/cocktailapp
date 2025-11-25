package com.example.data.model

import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonTransformingSerializer

object CocktailListSerializer : JsonTransformingSerializer<List<CocktailDto>>(
    ListSerializer(CocktailDto.serializer())
) {
    override fun transformDeserialize(element: JsonElement): JsonElement {
        // If element is a "Primitive" (ex: a String "no data found")
        // It returns an empty array
        return if (element is JsonPrimitive) {
            JsonArray(emptyList())
        } else {
            // Else, just leave it as it is
            element
        }
    }
}