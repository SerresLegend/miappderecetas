package com.example.miappderecetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.miappderecetas.ui.navigation.AppNavigation
import com.example.miappderecetas.ui.theme.MiappderecetasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiappderecetasTheme {
                AppNavigation()
            }
        }
    }
}
