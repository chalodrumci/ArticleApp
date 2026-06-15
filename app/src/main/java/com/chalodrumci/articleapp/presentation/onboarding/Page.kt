package com.chalodrumci.articleapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.chalodrumci.articleapp.R

data class Page(
    val title: String,
    val description: String,
    @DrawableRes val image: Int,
)

val pages = listOf(
    Page(

        title = "hola esto es una prubea 1",
        description = "se vende a puro chimuelo conchatumare",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "hola esto es una prubea 2",
        description = "se vende a puro chimuelo conchatumare",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "hola esto es una prubea 3",
        description = "se vende a puro chimuelo conchatumare",
        image = R.drawable.onboarding3
    )
)