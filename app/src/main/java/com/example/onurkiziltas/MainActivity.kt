package com.example.onurkiziltas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.feature.home.theme.Background
import com.example.feature.home.theme.OnurKiziltasAppTheme
import com.example.onurkiziltas.navigation.NavigationComponent
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OnurKiziltasAppTheme {
                Surface(color = Background) {
                    NavigationComponent()
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    OnurKiziltasAppTheme {
        NavigationComponent()
    }
}