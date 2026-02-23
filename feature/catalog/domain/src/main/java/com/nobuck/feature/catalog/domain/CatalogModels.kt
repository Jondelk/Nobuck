package com.nobuck.feature.catalog.domain

data class CatalogItem(val id: String, val title: String)

interface CatalogRepository {
    suspend fun getItems(): List<CatalogItem>
}

class GetCatalogItemsUseCase(private val repository: CatalogRepository) {
    suspend operator fun invoke(): List<CatalogItem> = repository.getItems()
}
