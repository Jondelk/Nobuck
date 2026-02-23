package com.nobuck.feature.productdetail.domain

data class ProductdetailItem(val id: String, val title: String)

interface ProductdetailRepository {
    suspend fun getItems(): List<ProductdetailItem>
}

class GetProductdetailItemsUseCase(private val repository: ProductdetailRepository) {
    suspend operator fun invoke(): List<ProductdetailItem> = repository.getItems()
}
