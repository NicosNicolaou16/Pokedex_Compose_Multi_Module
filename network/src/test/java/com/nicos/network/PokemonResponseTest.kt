package com.nicos.network

import com.nicos.network.data.dto.PokemonDetailsDto
import com.nicos.network.data.pokemon_response_model.PokemonResponse
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import org.junit.Assert.assertEquals
import org.junit.Test

/** Looks the serializers up at runtime, the same way Retrofit does. */
class PokemonResponseTest {

    private val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

    @Test
    fun pokemonList_isParsed() {
        val response = parse(
            PokemonResponse::class.java,
            """{"count":2,"next":"page2","previous":null,
            "results":[{"name":"bulbasaur","url":"https://pokeapi.co/api/v2/pokemon/1/"}]}"""
        ) as PokemonResponse

        assertEquals("page2", response.nextUrl)
        assertEquals("bulbasaur", response.results.single().name)
    }

    @Test
    fun pokemonDetails_areParsed() {
        val details = parse(
            PokemonDetailsDto::class.java,
            """{"id":25,"name":"pikachu","weight":60,
            "stats":[{"base_stat":90,"effort":2,"stat":{"name":"speed","url":"x"}}]}"""
        ) as PokemonDetailsDto

        assertEquals(60, details.weight)
        assertEquals(90, details.statsEntity?.single()?.baseStat)
        assertEquals("speed", details.statsEntity?.single()?.stat?.name)
    }

    private fun parse(type: Class<*>, text: String): Any =
        json.decodeFromString(json.serializersModule.serializer(type), text)
}