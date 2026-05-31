package edu.itvo.kmp1.feature.product.domain.repository

import edu.itvo.kmp1.feature.customer.core.repository.BaseRepository
import edu.itvo.kmp1.feature.product.domain.model.Product

interface ProductRepository : BaseRepository<Product, String>
