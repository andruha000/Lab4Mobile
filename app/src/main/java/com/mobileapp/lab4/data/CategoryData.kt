package com.mobileapp.lab4.data

import com.mobileapp.lab4.R
import com.mobileapp.lab4.model.Category

object CategoryData {
    val categories = listOf(
        Category(
            id = 1,
            nameId = R.string.category1_name,
            iconId = R.drawable.ic_architecture,
            descriptionId = R.string.category1_text
        ),
        Category(
            id = 2,
            nameId = R.string.category2_name,
            iconId = R.drawable.ic_parks,
            descriptionId = R.string.category2_text
        ),
        Category(
            id = 3,
            nameId = R.string.category3_name,
            iconId = R.drawable.ic_coffee,
            descriptionId = R.string.category3_text
        ),
        Category(
            id = 4,
            nameId = R.string.category4_name,
            iconId = R.drawable.ic_restaurants,
            descriptionId = R.string.category4_text
        )
    )
}