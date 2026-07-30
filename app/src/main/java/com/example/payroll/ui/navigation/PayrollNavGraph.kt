package com.example.payroll.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.payroll.ui.create.CreatePayrollScreen
import com.example.payroll.ui.detail.PayrollDetailScreen
import com.example.payroll.ui.list.PayrollListScreen

object Routes {
    const val LIST = "list"
    const val CREATE = "create"
    const val DETAIL = "detail/{payrollId}"
    fun detail(id: String) = "detail/$id"
}

@Composable
fun PayrollNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            PayrollListScreen(
                onCreateClick = { navController.navigate(Routes.CREATE) },
                onPayrollClick = { id -> navController.navigate(Routes.detail(id)) }
            )
        }
        composable(Routes.CREATE) {
            CreatePayrollScreen(onDone = { navController.popBackStack() })
        }
        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("payrollId") { type = NavType.StringType })
        ) {
            PayrollDetailScreen(onBack = { navController.popBackStack() })
        }
    }
}
