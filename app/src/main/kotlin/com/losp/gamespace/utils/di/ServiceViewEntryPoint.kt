package com.losp.gamespace.utils.di

import com.losp.gamespace.data.AppSettings
import com.losp.gamespace.data.SystemSettings
import com.losp.gamespace.utils.GameModeUtils
import com.losp.gamespace.utils.ScreenUtils
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@EntryPoint
@InstallIn(SingletonComponent::class)
interface ServiceViewEntryPoint {
    fun appSettings(): AppSettings
    fun systemSettings(): SystemSettings
    fun screenUtils(): ScreenUtils
    fun gameModeUtils(): GameModeUtils
}
