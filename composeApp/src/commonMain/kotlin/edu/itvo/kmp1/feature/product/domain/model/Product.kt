package edu.itvo.kmp1.feature.product.domain.model

data class Product(
    val id: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val description: String = "",
    val category: String = "",
    val stock: Int = 0,
    val applyTax: Boolean = false
)
