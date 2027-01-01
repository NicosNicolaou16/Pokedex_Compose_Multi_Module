package com.nicos.compose_ui.pokemon_details_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nicos.core.data.pokemon_details_data_model.PokemonDetailsDataModel
import com.nicos.core.domain.repositories.PokemonDetailsRepository
import com.nicos.core.utilities.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonDetailsViewModel @Inject constructor(
    private val pokemonDetailsRepository: PokemonDetailsRepository
) : ViewModel() {

    private val _pokemonDetailsState =
        MutableStateFlow<PokemonDetailsState>(PokemonDetailsState(pokemonDetailsDataModelList = emptyList<PokemonDetailsDataModel>().toMutableList()))
    val pokemonDetailsState: MutableStateFlow<PokemonDetailsState> = _pokemonDetailsState

    fun requestToFetchPokemonDetails(
        url: String,
        imageUrl: String,
        name: String,
    ) = viewModelScope.launch(Dispatchers.Main) {
        pokemonDetailsRepository.fetchPokemonDetails(url, name).collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    PokemonDetailsDataModel.createPokemonDetailsDataModel(
                        resource.data,
                        imageUrl = imageUrl
                    ).collect {
                        _pokemonDetailsState.value =
                            _pokemonDetailsState.value.copy(
                                isLoading = false,
                                pokemonDetailsDataModelList = it
                            )
                    }
                }

                is Resource.Error -> {
                    _pokemonDetailsState.value =
                        _pokemonDetailsState.value.copy(
                            isLoading = false,
                            error = resource.message
                        )
                }
            }
        }
    }

    fun offline(imageUrl: String, name: String) = viewModelScope.launch(Dispatchers.Main) {
        pokemonDetailsRepository.offline(name).collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    // Nothing is cached yet, so wait for the network
                    if (resource.data == null) return@collect
                    PokemonDetailsDataModel.createPokemonDetailsDataModel(
                        resource.data,
                        imageUrl = imageUrl
                    ).collect {
                        _pokemonDetailsState.value =
                            _pokemonDetailsState.value.copy(
                                isLoading = false,
                                pokemonDetailsDataModelList = it
                            )
                    }
                }

                is Resource.Error -> {
                    _pokemonDetailsState.value =
                        _pokemonDetailsState.value.copy(
                            isLoading = false,
                            error = resource.message
                        )
                }
            }
        }
    }
}