package com.vesudevapps.masterdetail.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vesudevapps.masterdetail.domain.model.DogModel
import com.vesudevapps.masterdetail.domain.useCase.GetDogsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.http.Query

@HiltViewModel
class DogsViewModel @Inject constructor(private val getDogsUseCase: GetDogsUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow<DogsUiState>(DogsUiState())
    val uiState = _uiState.asStateFlow()

    private var allDogs = emptyList<DogModel>()
    init {

     loadDogs()

    }

    private fun loadDogs() {
        viewModelScope.launch {
            _uiState.update { state -> state.copy(isLoading = true) }

            try {
               allDogs = getDogsUseCase()
                _uiState.update { state -> state.copy(isLoading = false, dogs = allDogs) }

            } catch (e: Exception) {
                _uiState.update { state -> state.copy(isLoading = false, error = e.message) }
            }


        }
    }


    fun onQueryChange(query: String) {

        val filtredDogs = allDogs.filter { dog ->
            dog.name.contains(query, ignoreCase = true) ||
                    dog.breed.contains(query, ignoreCase = true)
        }

        _uiState.update { state -> state.copy(query = query, dogs = filtredDogs) }
    }


}

data class DogsUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val dogs: List<DogModel> = emptyList(),
    val query: String = ""
)