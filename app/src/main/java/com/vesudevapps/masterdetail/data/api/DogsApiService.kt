package com.vesudevapps.masterdetail.data.api

import com.vesudevapps.masterdetail.data.api.response.DogDetailsResponse
import com.vesudevapps.masterdetail.data.api.response.DogsResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface DogsApiService {

    @GET("dogs.json")
    suspend fun getDogs(): List<DogsResponse>

    @GET("details/{id}.json")
    suspend fun getDogDetail(@Path("id")id:Int) : DogDetailsResponse

}

