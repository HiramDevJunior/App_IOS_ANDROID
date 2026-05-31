package edu.itvo.kmp1.feature.product.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    @SerialName("code") val id: String = "",
    @SerialName("description") val description: String = "",
    val category: String = "",
    val price: Double = 0.0,
    val stock: Int = 0,
    @SerialName("taxable") val applyTax: Boolean = false
)
