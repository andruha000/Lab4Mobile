package com.mobileapp.lab4.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme
import com.mobileapp.lab4.R
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.mobileapp.lab4.ui.CityViewModel

@Composable
fun PlaceDetailScreen(
    placeId: Int,
    viewModel: CityViewModel
) {

    val place = viewModel.getPlaceById(placeId)

    if (place == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.location_not_found_text))
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_medium))
    ) {

        item {
            Text (
                text = stringResource(id = place.nameId),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }


        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.image_height))
            ) {
                Image(
                    painter = painterResource(id = place.imageId),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(dimensionResource(R.dimen.clip_medium))),
                    contentScale = ContentScale.Crop
                )
            }
        }

        item {
            DetailInfoCard(
                icon = Icons.Default.LocationOn,
                title = stringResource(R.string.adress_title),
                content = stringResource(id = place.addressId)
            )
        }

        item {
            DetailInfoCard(
                icon = Icons.Default.Info,
                title = stringResource(R.string.description_title),
                content = stringResource(id = place.fullDescriptionId)
            )
        }

        item {
            DetailInfoCard(
                icon = Icons.Default.HourglassEmpty,
                title = stringResource(R.string.open_hours_title),
                content = stringResource(id = place.openingHoursId)
            )
        }

        item {
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_height)))
        }
    }
}

@Composable
fun DetailInfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    content: String
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(dimensionResource(R.dimen.icon_size_small)),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacer_height)))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_height)))

                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}