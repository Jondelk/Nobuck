package com.nobuck.feature.support.domain

data class SupportItem(val id: String, val title: String)

interface SupportRepository {
    suspend fun getItems(): List<SupportItem>
}

class GetSupportItemsUseCase(private val repository: SupportRepository) {
    suspend operator fun invoke(): List<SupportItem> = repository.getItems()
}
