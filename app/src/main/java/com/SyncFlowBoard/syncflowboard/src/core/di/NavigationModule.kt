package com.SyncFlowBoard.syncflowboard.src.core.di

import com.SyncFlowBoard.syncflowboard.src.core.navigate.FeatureNavGraph
import com.SyncFlowBoard.syncflowboard.src.feature.login.navigate.LoginNavGraph
import com.SyncFlowBoard.syncflowboard.src.feature.register.navigate.RegisterNavGraph
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NavigationModule {

    @Binds
    @IntoSet
    @Singleton
    abstract fun bindLoginNavGraph(loginNavGraph: LoginNavGraph): FeatureNavGraph

    @Binds
    @IntoSet
    @Singleton
    abstract fun bindRegisterNavGraph(registerNavGraph: RegisterNavGraph): FeatureNavGraph
}