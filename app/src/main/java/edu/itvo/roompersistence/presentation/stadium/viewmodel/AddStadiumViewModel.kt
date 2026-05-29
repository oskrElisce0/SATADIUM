package edu.itvo.roompersistence.presentation.stadium.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.roompersistence.domain.model.Stadium
import edu.itvo.roompersistence.domain.usecase.StadiumUseCases
import edu.itvo.roompersistence.presentation.stadium.event.AddStadiumEvent
import edu.itvo.roompersistence.presentation.stadium.state.AddStadiumUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddStadiumViewModel @Inject constructor(
    private val stadiumUseCases: StadiumUseCases,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(AddStadiumUiState())
    val state: State<AddStadiumUiState> = _state

    private val _eventFlow = Channel<UiEvent>()
    val eventFlow = _eventFlow.receiveAsFlow()

    fun onEvent(event: AddStadiumEvent) {
        when (event) {
            is AddStadiumEvent.EnteredName -> {
                _state.value = state.value.copy(name = event.value)
            }
            is AddStadiumEvent.EnteredCity -> {
                _state.value = state.value.copy(city = event.value)
            }
            is AddStadiumEvent.EnteredCapacity -> {
                _state.value = state.value.copy(capacity = event.value)
            }
            is AddStadiumEvent.ChangedPhoto -> {
                _state.value = state.value.copy(photoUri = event.value)
            }
            is AddStadiumEvent.SaveStadium -> {
                saveStadium()
            }
        }
    }

    private fun saveStadium() {
        viewModelScope.launch {
            if (state.value.name.isBlank() || state.value.city.isBlank()) {
                _eventFlow.send(UiEvent.ShowSnackbar("Por favor completa los campos obligatorios"))
                return@launch
            }
            
            val capacityInt = state.value.capacity.toIntOrNull() ?: 0
            
            stadiumUseCases.addStadium(
                Stadium(
                    name = state.value.name,
                    city = state.value.city,
                    capacity = capacityInt,
                    photo = state.value.photoUri
                )
            )
            _eventFlow.send(UiEvent.SaveStadium)
        }
    }

    sealed class UiEvent {
        data class ShowSnackbar(val message: String) : UiEvent()
        object SaveStadium : UiEvent()
    }
}
