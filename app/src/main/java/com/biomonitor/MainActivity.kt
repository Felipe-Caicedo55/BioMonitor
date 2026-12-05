
package com.biomonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.biomonitor.navigation.BioMonitorApp
import com.biomonitor.ui.theme.BioMonitorTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            BioMonitorTheme {

                BioMonitorApp()

            }
        }
    }
}
