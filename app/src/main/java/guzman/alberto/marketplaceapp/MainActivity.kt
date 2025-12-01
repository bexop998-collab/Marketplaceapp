package guzman.alberto.marketplaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val customColorScheme = lightColorScheme(
                primary = Color(0xFF00796B),
                secondary = Color(0xFFFF5722),
                background = Color.White,
                surface = Color.White
            )

            MaterialTheme(
                colorScheme = customColorScheme
            ) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    MarketplaceApp()
                }
            }
        }
    }
}