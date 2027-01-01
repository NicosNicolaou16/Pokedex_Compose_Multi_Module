package com.nicos.compose_ui.pokemon_list_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nicos.core.domain.repositories.PokemonListRepository
import com.nicos.core.utilities.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val pokemonListRepository: PokemonListRepository
) : ViewModel() {

    private val _pokemonListState = MutableStateFlow<PokemonListState>(PokemonListState())
    val pokemonListState: StateFlow<PokemonListState> = _pokemonListState

    init {
        requestToFetchPokemon()
        offline()
    }

    fun requestToFetchPokemon(url: String? = null) = viewModelScope.launch(Dispatchers.Main) {
        pokemonListRepository.fetchPokemonList(url = url).collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    _pokemonListState.value =
                        _pokemonListState.value.copy(
                            isLoading = false,
                            pokemonMutableList = resource.data,
                            nextPage = resource.nextUrl
                        )
                }

                is Resource.Error -> {
                    _pokemonListState.value =
                        _pokemonListState.value.copy(
                            isLoading = false,
                            error = resource.message
                        )
                }
            }
        }
    }

    private fun offline() = viewModelScope.launch(Dispatchers.Main) {
        pokemonListRepository.offline().collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    // Nothing is cached yet, so wait for the network
                    if (resource.data.isNullOrEmpty()) return@collect
                    _pokemonListState.value =
                        _pokemonListState.value.copy(
                            isLoading = false,
                            pokemonMutableList = resource.data
                        )
                }

                is Resource.Error -> {
                    _pokemonListState.value =
                        _pokemonListState.value.copy(
                            isLoading = false,
                            error = resource.message
                        )
                }
            }
        }
    }
}