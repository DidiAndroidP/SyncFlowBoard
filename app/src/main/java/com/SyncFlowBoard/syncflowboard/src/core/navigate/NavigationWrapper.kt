package com.SyncFlowBoard.syncflowboard.src.core.navigate

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

@Composable
fun NavigationWrapper(
    featureNavGraphs: Set<FeatureNavGraph>
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = LoginRoute
    ) {
        featureNavGraphs.forEach { graph ->
            graph.registerGraph(this, navController)
        }
    }
}