package com.example.nova

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nova.ui.NovaApp
import com.example.nova.ui.theme.NovaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.parseColor("#0B141A")),
            navigationBarStyle = SystemBarStyle.dark(Color.parseColor("#111B21"))
        )
        setContent {
            NovaTheme {
                NovaApp()
            }
        }
    }
}
