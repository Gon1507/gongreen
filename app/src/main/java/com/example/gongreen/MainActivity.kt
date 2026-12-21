package com.example.gongreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.gongreen.ui.navigation.GonGreenBottomBar
import com.example.gongreen.ui.navigation.GonGreenNavHost
import com.example.gongreen.ui.theme.GonGreenTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GonGreenTheme {
                val navController = rememberNavController()
                Scaffold(
                    bottomBar = { GonGreenBottomBar(navController) }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        GonGreenNavHost(navController = navController)
                    }
                }
            }
        }
    }
}
