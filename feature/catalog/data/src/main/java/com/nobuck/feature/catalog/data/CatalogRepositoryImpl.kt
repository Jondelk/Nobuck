package com.nobuck.feature.catalog.data

import com.nobuck.feature.catalog.domain.CatalogItem
import com.nobuck.feature.catalog.domain.CatalogRepository

class CatalogRepositoryImpl : CatalogRepository {
    override suspend fun getItems(): List<CatalogItem> = listOf(CatalogItem("1", "Catalog demo"))
}
