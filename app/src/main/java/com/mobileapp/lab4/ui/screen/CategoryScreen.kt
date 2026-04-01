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
fun CategoryScreen(
    onCategoryClick: (Int) -> Unit,
    viewModel: CityViewModel,
    modifier: Modifier = Modifier
) {

    val categories = viewModel.getAllCategories()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_small))
    ) {
        items(categories) { category ->
            Item(
                icon = painterResource(id = category.iconId),
                title = stringResource(id = category.nameId),
                description = stringResource(id = category.descriptionId),
                onClick = { onCategoryClick(category.id) }
            )
        }
    }
}