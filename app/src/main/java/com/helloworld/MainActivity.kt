package com.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.helloworld.preferences.AppPreferences
import com.helloworld.ui.screens.NoteScreen
import com.helloworld.ui.theme.HelloWorldTheme
import com.helloworld.viewmodel.NoteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            var isDarkTheme by remember { mutableStateOf(AppPreferences.isDarkTheme(this@MainActivity)) }
            var fontFamily by remember { mutableStateOf(AppPreferences.getFontFamily(this@MainActivity)) }
            
            HelloWorldTheme(
                darkTheme = isDarkTheme,
                fontFamilyName = fontFamily
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val viewModel: NoteViewModel = viewModel()
                    NoteScreen(
                        viewModel = viewModel,
                        onThemeChange = { isDarkTheme = it },
                        onFontChange = { fontFamily = it }
                    )
                }
            }
        }
    }
}
