package com.bgramma.storeorder.model

import java.io.Serializable

data class MenuModel(
    val id          : Long,
    val categoryId  : Long,
    val name        : String,
    val price       : Int,
) : Serializable