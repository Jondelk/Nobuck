package com.nobuck.feature.sizing.domain

data class SizingItem(val id: String, val title: String)

interface SizingRepository {
    suspend fun getItems(): List<SizingItem>
}

class GetSizingItemsUseCase(private val repository: SizingRepository) {
    suspend operator fun invoke(): List<SizingItem> = repository.getItems()
}
