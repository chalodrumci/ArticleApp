package com.chalodrumci.articleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.chalodrumci.articleapp.presentation.navgraph.NavGraph
import com.chalodrumci.articleapp.presentation.onboarding.OnBoardingScreen
import com.chalodrumci.articleapp.presentation.onboarding.OnBoardingViewModel
import com.chalodrumci.articleapp.ui.theme.ArticleAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    val viewModel by viewModels<MainViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        splashScreen.setKeepOnScreenCondition{false}
        setContent {
            ArticleAppTheme {
                val starDestination = viewModel.starDestination
                NavGraph(starDestination)
            }
        }
    }
}

