package com.nobuck.testing

data class Product(val id: String, val name: String, val price: Double)
data class Order(val id: String, val status: String)

object ProductMother { fun runningShoes() = Product("1", "Runner Pro", 120.0) }
object OrderMother { fun delivered() = Order("A-1", "Entregado") }
