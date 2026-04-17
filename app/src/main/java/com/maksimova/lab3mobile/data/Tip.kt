package com.maksimova.lab3mobile.data

import java.io.Serializable

data class Tip(
    val dayNumber: Int,
    val title: String,
    val shortDescription: String,
    val fullDescription: String,
    val imageResId: Int
) : Serializable