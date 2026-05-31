package edu.itvo.kmp1.feature.customer.data.mapper


import edu.itvo.kmp1.feature.customer.data.dto.CustomerDto
import edu.itvo.kmp1.feature.customer.domain.model.Customer
import kotlinx.serialization.json.JsonPrimitive

fun CustomerDto.toDomain(): Customer {
    return Customer(
        id = id,
        name = name,
        email = email,
        purchaseHistory = if (purchaseHistory is JsonPrimitive) purchaseHistory.content else ""
    )
}

fun Customer.toDto(): CustomerDto {
    return CustomerDto(
        id = id,
        name = name,
        email = email,
        purchaseHistory = JsonPrimitive(purchaseHistory)
    )
}
