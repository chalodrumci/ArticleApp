package com.chalodrumci.articleapp.domain.useCases

import com.chalodrumci.articleapp.domain.manger.LocalUserManger

class SaveAppEntry(
    private val localUserManger: LocalUserManger
) {
    suspend operator fun invoke(){
        localUserManger.saveAppEntry()
    }

}