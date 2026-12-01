package com.vesudevapps.masterdetail.domain.useCase

import com.vesudevapps.masterdetail.core.navigation.DogDetails
import com.vesudevapps.masterdetail.domain.DogRepository
import com.vesudevapps.masterdetail.domain.model.DogDetailsModel
import javax.inject.Inject


class GetDogsDetailUseCase @Inject constructor(val repository: DogRepository){

    suspend operator fun  invoke(id:Int): DogDetailsModel {

        return repository.getDogDetail(id)
    }
}