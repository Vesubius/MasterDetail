package com.vesudevapps.masterdetail.core.di

import com.vesudevapps.masterdetail.core.di.DogApiConfig.BASE_URL
import com.vesudevapps.masterdetail.data.DogRepositoryIMP
import com.vesudevapps.masterdetail.data.api.DogsApiService
import com.vesudevapps.masterdetail.domain.DogRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {


    @Provides
    @Singleton
    fun providesJson(): Json {
        return Json {
            ignoreUnknownKeys = true
        }
    }


    @Provides
    @Singleton
    fun providesRetrofit(json: Json): Retrofit {
        return Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            ).build()

    }


    @Provides
    @Singleton
    fun prividesDogsApiService(retrofit: Retrofit): DogsApiService {

        return retrofit.create(DogsApiService::class.java)

    }

    @Provides
    @Singleton
    fun provideDogRepository(api: DogsApiService): DogRepository{

        return DogRepositoryIMP(api)


    }


}