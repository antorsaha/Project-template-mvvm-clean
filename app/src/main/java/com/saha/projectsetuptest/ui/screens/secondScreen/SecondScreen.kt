package com.saha.projectsetuptest.ui.screens.secondScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.dropUnlessResumed
import com.saha.projectsetuptest.ui.navigation.LocalAppNavigator

@Composable
fun SecondScreen() {
    val navigator = LocalAppNavigator.current

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Text(text = "Second screen")
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = dropUnlessResumed {
                    navigator.pop()
                }
            ) {
                Text(text = "Back (Composable)")
            }
        }
    }
}
