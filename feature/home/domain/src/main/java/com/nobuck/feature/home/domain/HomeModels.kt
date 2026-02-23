package com.nobuck.feature.home.domain

data class HomeItem(val id: String, val title: String)

interface HomeRepository {
    suspend fun getItems(): List<HomeItem>
}

class GetHomeItemsUseCase(private val repository: HomeRepository) {
    suspend operator fun invoke(): List<HomeItem> = repository.getItems()
}
