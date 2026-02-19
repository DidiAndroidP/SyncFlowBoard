package com.SyncFlowBoard.syncflowboard.src.feature.register.navigate

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.SyncFlowBoard.syncflowboard.src.core.navigate.FeatureNavGraph
import com.SyncFlowBoard.syncflowboard.src.core.navigate.RegisterRoute
import com.SyncFlowBoard.syncflowboard.src.feature.register.presentation.screens.RegisterScreen
import javax.inject.Inject

class RegisterNavGraph @Inject constructor() : FeatureNavGraph {

    override fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController
    ) {
        navGraphBuilder.composable<RegisterRoute> {
            RegisterScreen(
                onRegisterClick = {
                },
                onLoginNavClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}