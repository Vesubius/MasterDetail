package com.vesudevapps.masterdetail.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vesudevapps.masterdetail.domain.model.DogDetailsModel
import com.vesudevapps.masterdetail.domain.useCase.GetDogsDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class DogDeitailViewModel @Inject constructor(private val dogsDetailUseCase: GetDogsDetailUseCase) :
    ViewModel() {

    private val _UiState = MutableStateFlow<DogDetalUiState>(DogDetalUiState.Loading)

    val uiState: StateFlow<DogDetalUiState> = _UiState.asStateFlow()

    fun loadDog(id: Int) {

        viewModelScope.launch {
            try {
                _UiState.value   = DogDetalUiState.Loading

                val dogDetail = dogsDetailUseCase(id)

                _UiState.value   = DogDetalUiState.Succes(dogDetail)

            } catch (e: Exception) {

                _UiState.value   = DogDetalUiState.Error(e.message.orEmpty())
            }
        }

    }


}


sealed interface DogDetalUiState {
    data object Loading : DogDetalUiState
    data class Succes(val detalUiState: DogDetailsModel) : DogDetalUiState
    data class Error(val message: String) : DogDetalUiState
}