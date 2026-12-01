package com.vesudevapps.masterdetail.data.api.response

import kotlinx.serialization.Serializable

@Serializable
data class DogsResponse(
    val id: Int,
    val name: String,
    val age: Int,
    val breed: String,
    val description: String,
    val image: String
)
