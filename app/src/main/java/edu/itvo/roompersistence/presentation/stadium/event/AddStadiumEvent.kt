package edu.itvo.roompersistence.presentation.stadium.event

sealed interface AddStadiumEvent {
    data class EnteredName(val value: String) : AddStadiumEvent
    data class EnteredCity(val value: String) : AddStadiumEvent
    data class EnteredCapacity(val value: String) : AddStadiumEvent
    data class ChangedPhoto(val value: String?) : AddStadiumEvent
    object SaveStadium : AddStadiumEvent
}
