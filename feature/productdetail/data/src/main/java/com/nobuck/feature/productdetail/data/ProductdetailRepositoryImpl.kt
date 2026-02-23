package com.nobuck.feature.productdetail.data

import com.nobuck.feature.productdetail.domain.ProductdetailItem
import com.nobuck.feature.productdetail.domain.ProductdetailRepository

class ProductdetailRepositoryImpl : ProductdetailRepository {
    override suspend fun getItems(): List<ProductdetailItem> = listOf(ProductdetailItem("1", "Productdetail demo"))
}
