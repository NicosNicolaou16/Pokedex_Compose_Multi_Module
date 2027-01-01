package com.nicos.database

import com.nicos.core.data.StatsUi
import com.nicos.core.utilities.Resource
import com.nicos.database.data.repository_impl.PokemonDetailsRepositoryImpl
import com.nicos.database.data.room_database.entities.PokemonDetailsEntity
import com.nicos.database.data.room_database.entities.PokemonDetailsWithStatsEntity
import com.nicos.database.data.room_database.entities.StatsEntity
import com.nicos.database.data.room_database.entities.dao.PokemonDetailsDao
import com.nicos.database.data.room_database.entities.dao.StatsDao
import com.nicos.database.data.room_database.init_database.MyRoomDatabase
import com.nicos.network.data.dto.PokemonDetailsDto
import com.nicos.network.data.dto.StatDto
import com.nicos.network.data.dto.StatsDto
import com.nicos.network.data.remote.PokemonService
import com.nicos.network.generic_classes.HandlingError
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.coVerifyOrder
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class PokemonDetailsRepositoryImplTest {

    private val cached = PokemonDetailsWithStatsEntity(
        PokemonDetailsEntity("pikachu", 60),
        mutableListOf(StatsEntity(1, 90, "speed", "pikachu"))
    )
    private val detailsDao = mockk<PokemonDetailsDao>(relaxUnitFun = true) {
        coEvery { getPokemonDetailsWithStatsAndStatsByName(any()) } returns null
        coEvery { getPokemonDetailsWithStatsAndStatsByName("pikachu") } returns cached
    }
    private val statsDao = mockk<StatsDao>(relaxUnitFun = true)
    private val database = mockk<MyRoomDatabase> {
        every { pokemonDetailDao() } returns detailsDao
        every { statsDao() } returns statsDao
    }
    private val service = mockk<PokemonService>()
    private val handlingError = mockk<HandlingError> {
        every { handleErrorMessage(any()) } returns "error message"
    }
    private val repository = PokemonDetailsRepositoryImpl(database, service, handlingError)

    @Test
    fun fetch_replacesOldStatsAndReturnsDetails() = runTest {
        coEvery { service.getPokemonDetails("url") } returns PokemonDetailsDto(
            name = "pikachu",
            statsEntity = mutableListOf(StatsDto(90, StatDto("speed"), null)),
            weight = 60
        )

        val result = repository.fetchPokemonDetails(url = "url", name = "pikachu").single()

        assertTrue(result is Resource.Success)
        assertEquals(60, result.data!!.weight)
        assertEquals(listOf(StatsUi(90, "speed")), result.data!!.stats)
        coVerifyOrder {
            statsDao.deleteByPokemonName("pikachu")
            detailsDao.insertOrReplaceObject(PokemonDetailsEntity("pikachu", 60))
            statsDao.insertOrReplaceObject(
                StatsEntity(baseStat = 90, statName = "speed", pokemonName = "pikachu")
            )
        }
    }

    @Test
    fun fetch_ignoresStatsWithoutStat() = runTest {
        coEvery { service.getPokemonDetails("url") } returns
                PokemonDetailsDto("pikachu", mutableListOf(StatsDto(90, null, null)), 60)

        repository.fetchPokemonDetails(url = "url", name = "pikachu").single()

        coVerify(exactly = 0) { statsDao.insertOrReplaceObject(any()) }
    }

    @Test
    fun fetch_whenServiceFails_emitsErrorWithMessage() = runTest {
        coEvery { service.getPokemonDetails(any()) } throws IOException()

        val result = repository.fetchPokemonDetails(url = "url", name = "pikachu").single()

        assertTrue(result is Resource.Error)
        assertEquals("error message", result.message)
    }

    @Test
    fun offline_returnsCachedDetails() = runTest {
        assertEquals("pikachu", repository.offline("pikachu").single().data!!.name)
    }

    @Test
    fun offline_withoutCache_returnsNoData() = runTest {
        val result = repository.offline("mew").single()

        assertTrue(result is Resource.Success)
        assertNull(result.data)
    }
}