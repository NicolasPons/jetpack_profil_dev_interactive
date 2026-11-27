package com.example.devoir_jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.devoir_jetpack.ui.profile.ProfileContainer
import com.example.devoir_jetpack.ui.theme.DevoirjetpackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevoirjetpackTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProfileContainer(
                        onContactClick = {
                            // Aucune action réelle : le composant signale seulement le clic.
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
