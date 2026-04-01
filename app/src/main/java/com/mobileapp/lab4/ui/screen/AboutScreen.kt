package com.mobileapp.lab4.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.mobileapp.lab4.R
import androidx.compose.ui.res.stringResource

@Composable
fun AboutScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_medium)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            AboutSection(
                title = stringResource(R.string.about_app_title),
                content = stringResource(R.string.about_app_text)
            )
        }
    }
}

@Composable
fun AboutSection(
    title: String,
    content: String
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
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