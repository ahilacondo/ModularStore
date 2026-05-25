package com.solucionesmoviles.modularstore.model

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val rating: Double = 4.5,
    val imageGradientIndex: Int = 0
)