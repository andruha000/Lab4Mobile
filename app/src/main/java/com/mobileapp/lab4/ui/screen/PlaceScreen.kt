package com.mobileapp.lab4.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.mobileapp.lab4.R
import com.mobileapp.lab4.ui.components.Item
import com.mobileapp.lab4.ui.CityViewModel

@Composable
fun PlaceScreen(
    categoryId: Int,
    onPlaceClick: (Int) -> Unit,
    viewModel: CityViewModel
) {

    val places = viewModel.getPlacesByCategoryId(categoryId)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_small))
    ) {
        items(places) { place ->

            Item(
                icon = painterResource(id = place.iconId),
                title = stringResource(id = place.nameId),
                description = stringResource(id = place.shortDescriptionId),
                onClick = {
                    onPlaceClick(place.id)
                }
            )
        }
    }
}