package com.vesudevapps.masterdetail.domain

import com.vesudevapps.masterdetail.domain.model.DogDetailsModel
import com.vesudevapps.masterdetail.domain.model.DogModel

interface DogRepository {

    suspend fun getDogs():List<DogModel>

    suspend fun getDogDetail(id:Int): DogDetailsModel
}