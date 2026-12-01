package com.vesudevapps.masterdetail.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object DogScreen: NavKey

@Serializable
data class DogDetails(val id:Int): NavKey