package com.chalodrumci.articleapp

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.chalodrumci.articleapp.domain.useCases.AppEntryUseCases
import com.chalodrumci.articleapp.presentation.navgraph.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val appEntryUseCases: AppEntryUseCases
): ViewModel() {

    var splashCondition = mutableStateOf(true)
        private set

    var starDestination by mutableStateOf(Route.AppStartNavigation.route)
        private set

    init {
        appEntryUseCases.readAppEntry().onEach {shouldStartFromHomeScreen ->
            if (shouldStartFromHomeScreen){
                starDestination = Route.NewsNavigator.route
            }else{
                starDestination = Route.AppStartNavigation.route
            }
            delay(300)
            splashCondition.value = false
        }
    }


}