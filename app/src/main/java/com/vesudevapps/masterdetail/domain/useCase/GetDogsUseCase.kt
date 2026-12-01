package com.vesudevapps.masterdetail.domain.useCase

import com.vesudevapps.masterdetail.domain.DogRepository
import com.vesudevapps.masterdetail.domain.model.DogModel
import javax.inject.Inject

class GetDogsUseCase @Inject constructor(private val repository: DogRepository) {

    suspend operator fun invoke(): List<DogModel> {

        return repository.getDogs()
    }




}