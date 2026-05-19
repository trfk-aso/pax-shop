package paxsport.retail.paxshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import paxsport.retail.paxshop.ui.composable.approot.AppRoot
import paxsport.retail.paxshop.ui.theme.ProductAppIUHKTheme
import paxsport.retail.paxshop.ui.theme.SportBlue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(SportBlue.toArgb()))
        setContent {
            ProductAppIUHKTheme {
                AppRoot()
            }
        }
    }
}