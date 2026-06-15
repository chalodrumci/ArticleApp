package com.chalodrumci.articleapp.domain.useCases

import com.chalodrumci.articleapp.domain.manger.LocalUserManger
import kotlinx.coroutines.flow.Flow

class ReadAppEntry(
    private val localUserManger: LocalUserManger
) {
    operator fun invoke(): Flow<Boolean>{
        return localUserManger.readAppEntry()
    }

}