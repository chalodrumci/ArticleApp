package com.chalodrumci.articleapp.di

import android.app.Application
import com.chalodrumci.articleapp.data.manger.LocalUserMangerImplementation
import com.chalodrumci.articleapp.domain.manger.LocalUserManger
import com.chalodrumci.articleapp.domain.useCases.AppEntryUseCases
import com.chalodrumci.articleapp.domain.useCases.ReadAppEntry
import com.chalodrumci.articleapp.domain.useCases.SaveAppEntry
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Provides
    @Singleton
    fun provideLocalUserManger(
        aplication: Application
    ) : LocalUserManger = LocalUserMangerImplementation(aplication)

    @Provides
    @Singleton
    fun provideAppEntryUseCases(
        localUserManger: LocalUserManger
    ) = AppEntryUseCases(
        readAppEntry = ReadAppEntry(localUserManger),
        saveAppEntry = SaveAppEntry(localUserManger)
    )

}