package edu.itvo.kmp1.feature.customer.data.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class CustomerDto(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val purchaseHistory: JsonElement? = null
)
