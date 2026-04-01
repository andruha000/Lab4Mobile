package com.mobileapp.lab4.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mobileapp.lab4.R
import com.mobileapp.lab4.manager.ThemeMode

@Composable
fun SettingsScreen(
    onThemeModeChanged: (ThemeMode) -> Unit,
    currentThemeMode: ThemeMode
) {
    var showThemeDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_medium))
    ) {
        item {
            SettingsClickableItem(
                icon = Icons.Default.DarkMode,
                title = stringResource(R.string.theme_title),
                value = when (currentThemeMode) {
                    ThemeMode.SYSTEM -> stringResource(R.string.system_theme_text)
                    ThemeMode.LIGHT -> stringResource(R.string.light_theme_text)
                    ThemeMode.DARK -> stringResource(R.string.dark_theme_text)
                },
                onClick = { showThemeDialog = true }
            )
        }
    }

    if (showThemeDialog) {
        ThemeSelectionDialog(
            currentThemeMode = currentThemeMode,
            onThemeSelected = { mode ->
                onThemeModeChanged(mode)
                showThemeDialog = false
            },
            onDismiss = { showThemeDialog = false }
        )
    }
}

@Composable
fun ThemeSelectionDialog(
    currentThemeMode: ThemeMode,
    onThemeSelected: (ThemeMode) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.chose_theme_text)) },
        text = {
            Column {
                ThemeOption(
                    name = stringResource(R.string.system_theme_text),
                    mode = ThemeMode.SYSTEM,
                    currentMode = currentThemeMode,
                    onSelect = { onThemeSelected(ThemeMode.SYSTEM) }
                )
                ThemeOption(
                    name = stringResource(R.string.light_theme_text),
                    mode = ThemeMode.LIGHT,
                    currentMode = currentThemeMode,
                    onSelect = { onThemeSelected(ThemeMode.LIGHT) }
                )
                ThemeOption(
                    name = stringResource(R.string.dark_theme_text),
                    mode = ThemeMode.DARK,
                    currentMode = currentThemeMode,
                    onSelect = { onThemeSelected(ThemeMode.DARK) }
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel_text))
            }
        }
    )
}

@Composable
fun SettingsClickableItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacer_width)))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun ThemeOption(
    name: String,
    mode: ThemeMode,
    currentMode: ThemeMode,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            modifier = Modifier.weight(1f)
        )
        if (currentMode == mode) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}