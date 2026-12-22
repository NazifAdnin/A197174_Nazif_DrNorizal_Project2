package com.example.a197174_nazif_drnorizal_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a197174_nazif_drnorizal_project1.navigation.AppNavigation
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel
import com.example.a197174_nazif_drnorizal_project1.ui.theme.EduSparkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            EduSparkTheme {
                val eduSparkViewModel: EduSparkViewModel = viewModel()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModel = eduSparkViewModel)
                }
            }
        }
    }
}