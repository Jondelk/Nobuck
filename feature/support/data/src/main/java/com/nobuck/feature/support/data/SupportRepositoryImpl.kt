package com.nobuck.feature.support.data

import com.nobuck.feature.support.domain.SupportItem
import com.nobuck.feature.support.domain.SupportRepository

class SupportRepositoryImpl : SupportRepository {
    override suspend fun getItems(): List<SupportItem> = listOf(SupportItem("1", "Support demo"))
}
