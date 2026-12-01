package com.vesudevapps.masterdetail.data.mapper

import com.vesudevapps.masterdetail.core.di.DogApiConfig.BASE_URL
import com.vesudevapps.masterdetail.data.api.response.DogDetailsResponse
import com.vesudevapps.masterdetail.data.api.response.DogsResponse
import com.vesudevapps.masterdetail.domain.model.DogDetailsModel
import com.vesudevapps.masterdetail.domain.model.DogModel


fun DogsResponse.ToDomain(): DogModel {

    return DogModel(
        id = id,
        name = name,
        age = age,
        breed = breed,
        description = description,
        image = BASE_URL + image
    )
}


fun DogDetailsResponse.ToDomain(): DogDetailsModel {
    return DogDetailsModel(

        id = id,
        name = name,
        breed = breed,
        age = age,
        description = description,
        image = BASE_URL + image,
        weight = weight,
        origin = origin,
        temperament = temperament,
    )
}