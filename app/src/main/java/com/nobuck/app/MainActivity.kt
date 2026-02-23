package com.nobuck.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.nobuck.core.navigation.Routes
import com.nobuck.designsystem.NobuckTheme
import com.nobuck.feature.cart.ui.cartGraph
import com.nobuck.feature.catalog.ui.catalogGraph
import com.nobuck.feature.checkout.ui.checkoutGraph
import com.nobuck.feature.home.ui.homeGraph
import com.nobuck.feature.orderdetail.ui.orderdetailGraph
import com.nobuck.feature.orders.ui.ordersGraph
import com.nobuck.feature.productdetail.ui.productdetailGraph
import com.nobuck.feature.profile.ui.profileGraph
import com.nobuck.feature.sizing.ui.sizingGraph
import com.nobuck.feature.support.ui.supportGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppContent() }
    }
}

@Composable
fun AppContent() {
    NobuckTheme {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = Routes.HOME) {
            homeGraph(Routes.HOME)
            catalogGraph(Routes.CATALOG)
            productdetailGraph(Routes.PRODUCT_DETAIL)
            cartGraph(Routes.CART)
            checkoutGraph(Routes.CHECKOUT)
            ordersGraph(Routes.ORDERS)
            orderdetailGraph(Routes.ORDER_DETAIL)
            supportGraph(Routes.SUPPORT)
            profileGraph(Routes.PROFILE)
            sizingGraph(Routes.SIZING)
        }
    }
}
