package com.mobileapp.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.mobileapp.lab4.ui.theme.Lab4Theme
import com.mobileapp.lab4.ui.CityApp
import com.mobileapp.lab4.ui.CityViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: CityViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                Surface(
                    color = MaterialTheme.colorScheme.background) {
                    CityApp(viewModel = viewModel)
                }
            }
        }
    }
}