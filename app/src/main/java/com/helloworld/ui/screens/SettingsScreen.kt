package com.helloworld.ui.screens

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.helloworld.preferences.AppPreferences

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onThemeChange: (Boolean) -> Unit,
    onFontChange: (String) -> Unit
) {
    val context = LocalContext.current
    var isDarkTheme by remember { mutableStateOf(AppPreferences.isDarkTheme(context)) }
    var selectedFont by remember { mutableStateOf(AppPreferences.getFontFamily(context)) }
    var showFontMenu by remember { mutableStateOf(false) }
    
    val fontOptions = listOf("Default", "Serif", "Sans Serif")
    val fontMap = mapOf(
        "Default" to "default",
        "Serif" to "serif",
        "Sans Serif" to "sansserif"
    )
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top bar with back button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
            Text(
                text = "Settings",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        
        Divider()
        
        // Settings items
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Theme toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        isDarkTheme = !isDarkTheme
                        AppPreferences.setDarkTheme(context, isDarkTheme)
                        onThemeChange(isDarkTheme)
                    }
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Dark Mode",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isDarkTheme) "Enabled" else "Disabled",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                Switch(
                    checked = isDarkTheme,
                    onCheckedChange = {
                        isDarkTheme = it
                        AppPreferences.setDarkTheme(context, it)
                        onThemeChange(it)
                    }
                )
            }
            
            Divider()
            
            // Font selection
            Box {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showFontMenu = true }
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Font",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = fontOptions.firstOrNull { fontMap[it] == selectedFont } ?: "Serif",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                    Text(
                        text = ">",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                }
                
                DropdownMenu(
                    expanded = showFontMenu,
                    onDismissRequest = { showFontMenu = false }
                ) {
                    fontOptions.forEach { fontName ->
                        DropdownMenuItem(
                            text = { Text(fontName) },
                            onClick = {
                                val fontValue = fontMap[fontName] ?: "serif"
                                selectedFont = fontValue
                                AppPreferences.setFontFamily(context, fontValue)
                                onFontChange(fontValue)
                                showFontMenu = false
                            }
                        )
                    }
                }
            }
            
            Divider()
            
            // App version
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Version",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "1.0",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}
