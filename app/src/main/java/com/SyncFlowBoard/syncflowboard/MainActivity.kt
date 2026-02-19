package com.SyncFlowBoard.syncflowboard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.SyncFlowBoard.syncflowboard.src.core.navigate.FeatureNavGraph
import com.SyncFlowBoard.syncflowboard.src.core.navigate.NavigationWrapper
import com.SyncFlowBoard.syncflowboard.src.core.ui.theme.SyncFlowBoardTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var navGraphs: Set<@JvmSuppressWildcards FeatureNavGraph>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SyncFlowBoardTheme {
                NavigationWrapper(featureNavGraphs = navGraphs)
            }
        }
    }
}