package com.parth.focuslog.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme()
private val DarkColors = darkColorScheme()

@Composable
fun FocuslogTheme(content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    val scheme = if (android.os.Build.VERSION.SDK_INT >= 31) {
        dynamicLightColorScheme(ctx)
    } else {
        LightColors
    }
    MaterialTheme(
        colorScheme = scheme,
        content = content
    )
}
