package com.parth.focuslog

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding   //
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.parth.focuslog.ui.SessionViewModel
import com.parth.focuslog.ui.navigation.FocusNavHost

@OptIn(ExperimentalMaterial3Api::class) //
@Composable
fun MainScreen(vm: SessionViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("FocusLog") }
            )
        }
    ) { paddings ->
        FocusNavHost(
            vm = vm,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddings) //
        )
    }
}
