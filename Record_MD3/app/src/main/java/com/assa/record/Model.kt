package com.assa.record

data class Model(
    val name: String,
    val image: Int,
    val link: String,
    val category: String = "Curiosità"
)
