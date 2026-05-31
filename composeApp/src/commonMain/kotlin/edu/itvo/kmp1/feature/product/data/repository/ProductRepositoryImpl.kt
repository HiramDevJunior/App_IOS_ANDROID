package edu.itvo.kmp1.feature.product.data.repository

import edu.itvo.kmp1.feature.product.data.datasource.remote.ProductRemoteDataSource
import edu.itvo.kmp1.feature.product.data.mapper.toDomain
import edu.itvo.kmp1.feature.product.data.mapper.toDto
import edu.itvo.kmp1.feature.product.domain.model.Product
import edu.itvo.kmp1.feature.product.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ProductRepositoryImpl(
    private val remote: ProductRemoteDataSource
) : ProductRepository {

    override fun observeAll(): Flow<List<Product>> = flow {
        val products = remote.getProducts()
        emit(products.map { it.toDomain() })
    }

    override suspend fun findById(id: String): Product? {
        var result: Product? = null
        observeAll().collect { products ->
            result = products.find { it.id == id }
        }
        return result
    }

    override suspend fun save(item: Product) {
        remote.saveProduct(item.toDto())
    }

    override suspend fun deleteById(id: String) {
        remote.deleteProduct(id)
    }
}
