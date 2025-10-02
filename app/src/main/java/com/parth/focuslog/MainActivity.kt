package com.parth.focuslog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.parth.focuslog.ui.SessionViewModel
import com.parth.focuslog.ui.navigation.FocusNavHost
import com.parth.focuslog.ui.theme.FocuslogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FocuslogTheme {
                // Provide one shared VM to the NavHost (list + edit screens use this)
                val vm: SessionViewModel = viewModel()
                FocusNavHost(vm)
            }
        }
    }
}
