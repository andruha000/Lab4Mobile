package com.mobileapp.lab4.ui

import androidx.lifecycle.ViewModel
import com.mobileapp.lab4.data.CategoryData
import com.mobileapp.lab4.data.PlaceData
import com.mobileapp.lab4.model.Category
import com.mobileapp.lab4.model.Place

class CityViewModel : ViewModel() {
    private val placesByCategory: Map<Int, List<Place>> =
        CategoryData.categories.associate { category -> category.id to PlaceData.getPlacesByCategory(category.id) }
    fun getPlacesByCategoryId(categoryId: Int): List<Place> = placesByCategory[categoryId] ?: emptyList()
    fun getPlaceById(placeId: Int): Place? = PlaceData.getPlaceById(placeId)
    fun getAllCategories(): List<Category> = CategoryData.categories
}
