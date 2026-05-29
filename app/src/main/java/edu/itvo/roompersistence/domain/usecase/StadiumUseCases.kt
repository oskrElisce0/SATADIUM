package edu.itvo.roompersistence.domain.usecase

import edu.itvo.roompersistence.domain.model.Stadium
import edu.itvo.roompersistence.domain.repository.StadiumRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class StadiumUseCases(
    val addStadium: AddStadiumUseCase,
    val getStadiums: GetStadiumsUseCase,
    val deleteStadium: DeleteStadiumUseCase
)

class AddStadiumUseCase @Inject constructor(
    private val repository: StadiumRepository
) {
    suspend operator fun invoke(stadium: Stadium) {
        repository.insertStadium(stadium)
    }
}

class GetStadiumsUseCase @Inject constructor(
    private val repository: StadiumRepository
) {
    operator fun invoke(): Flow<List<Stadium>> {
        return repository.getStadiums()
    }
}

class DeleteStadiumUseCase @Inject constructor(
    private val repository: StadiumRepository
) {
    suspend operator fun invoke(stadium: Stadium) {
        repository.deleteStadium(stadium)
    }
}
