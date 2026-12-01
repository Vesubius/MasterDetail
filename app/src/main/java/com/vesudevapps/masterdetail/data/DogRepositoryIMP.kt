package com.vesudevapps.masterdetail.data

import com.vesudevapps.masterdetail.data.api.DogsApiService
import com.vesudevapps.masterdetail.data.mapper.ToDomain
import com.vesudevapps.masterdetail.domain.DogRepository
import com.vesudevapps.masterdetail.domain.model.DogDetailsModel
import com.vesudevapps.masterdetail.domain.model.DogModel
import jakarta.inject.Inject


class DogRepositoryIMP @Inject constructor(val api: DogsApiService): DogRepository {

    override suspend fun getDogs(): List<DogModel> {

        return api.getDogs().map {dogResponse -> dogResponse.ToDomain() }

    }

    override suspend fun getDogDetail(id: Int): DogDetailsModel {
        return api.getDogDetail(id).ToDomain()
    }


}