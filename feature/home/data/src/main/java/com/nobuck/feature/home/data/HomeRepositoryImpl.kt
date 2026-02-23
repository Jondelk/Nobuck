package com.nobuck.feature.home.data

import com.nobuck.feature.home.domain.HomeItem
import com.nobuck.feature.home.domain.HomeRepository

class HomeRepositoryImpl : HomeRepository {
    override suspend fun getItems(): List<HomeItem> = listOf(HomeItem("1", "Home demo"))
}
