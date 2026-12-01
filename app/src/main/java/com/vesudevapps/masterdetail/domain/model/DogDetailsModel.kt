package com.vesudevapps.masterdetail.domain.model

data class DogDetailsModel (
    val id:Int,
    val name: String,
    val breed: String,
    val age:Int,
    val description:String,
    val image: String,
    val weight:String,
    val origin: String,
    val temperament: String
)