package edu.itvo.kmp1.feature.product.data.mapper

import edu.itvo.kmp1.feature.product.data.dto.ProductDto
import edu.itvo.kmp1.feature.product.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        name = description, // Mapeamos description a name para que se vea en la lista
        price = price,
        description = description,
        category = category,
        stock = stock,
        applyTax = applyTax
    )
}

fun Product.toDto(): ProductDto {
    return ProductDto(
        id = id,
        description = name, // Al guardar, enviamos el nombre como description
        price = price,
        category = category,
        stock = stock,
        applyTax = applyTax
    )
}
