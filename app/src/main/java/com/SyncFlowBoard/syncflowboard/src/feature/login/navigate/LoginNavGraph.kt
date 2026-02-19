package com.SyncFlowBoard.syncflowboard.src.feature.login.navigate

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.SyncFlowBoard.syncflowboard.src.core.navigate.FeatureNavGraph
import com.SyncFlowBoard.syncflowboard.src.core.navigate.LoginRoute
import com.SyncFlowBoard.syncflowboard.src.core.navigate.RegisterRoute
import com.SyncFlowBoard.syncflowboard.src.feature.login.presentation.screens.LoginScreen
import javax.inject.Inject

class LoginNavGraph @Inject constructor() : FeatureNavGraph {

    override fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController
    ) {
        navGraphBuilder.composable<LoginRoute> {
            LoginScreen(
                onLoginClick = {
                },
                onRegisterClick = {
                    navController.navigate(RegisterRoute)
                }
            )
        }
    }
}