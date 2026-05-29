package edu.itvo.roompersistence.presentation.stadium.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.roompersistence.domain.usecase.StadiumUseCases
import edu.itvo.roompersistence.presentation.stadium.event.StadiumListEvent
import edu.itvo.roompersistence.presentation.stadium.state.StadiumListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StadiumListViewModel @Inject constructor(
    private val stadiumUseCases: StadiumUseCases
) : ViewModel() {

    private val _state = mutableStateOf(StadiumListUiState())
    val state: State<StadiumListUiState> = _state

    init {
        getStadiums()
    }

    fun onEvent(event: StadiumListEvent) {
        when (event) {
            is StadiumListEvent.DeleteStadium -> {
                viewModelScope.launch {
                    stadiumUseCases.deleteStadium(event.stadium)
                }
            }
        }
    }

    private fun getStadiums() {
        stadiumUseCases.getStadiums()
            .onEach { stadiums ->
                _state.value = state.value.copy(
                    stadiums = stadiums
                )
            }
            .launchIn(viewModelScope)
    }
}
