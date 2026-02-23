package com.nobuck.feature.sizing.data

import com.nobuck.feature.sizing.domain.SizingItem
import com.nobuck.feature.sizing.domain.SizingRepository

class SizingRepositoryImpl : SizingRepository {
    override suspend fun getItems(): List<SizingItem> = listOf(SizingItem("1", "Sizing demo"))
}
