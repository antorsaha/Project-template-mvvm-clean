package com.saha.projectsetuptest.ui.screens.homeScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.saha.projectsetuptest.ui.activity.Greeting
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen() {

    val viewModel: HomeScreenViewModel = koinViewModel()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {

            Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )


            Text(
                text = when {
                    uiState.value.isLoading -> "Loading..."
                    uiState.value.error != null -> uiState.value.error ?: "Error"
                    else -> uiState.value.message
                },
            )

            if (uiState.value.isLoading) {
                Spacer(modifier = Modifier.height(8.dp))
                CircularProgressIndicator()
            }

            uiState.value.user?.let { user ->
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "User Details")
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "_id: ${user.id}")
                Text(text = "Name: ${user.name}")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = dropUnlessResumed {
                    viewModel.onOpenSecond()
                }
            ) {
                Text(text = "Go to second screen (ViewModel)")
            }

        }

    }

}