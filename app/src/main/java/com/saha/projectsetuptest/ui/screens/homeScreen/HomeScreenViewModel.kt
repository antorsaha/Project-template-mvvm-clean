package com.saha.projectsetuptest.ui.screens.homeScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.saha.projectsetuptest.domain.model.AppResult
import com.saha.projectsetuptest.domain.model.User
import com.saha.projectsetuptest.domain.usecase.GetHomeMessageUseCase
import com.saha.projectsetuptest.domain.usecase.GetUserDataUseCase
import com.saha.projectsetuptest.ui.navigation.AppNavigator
import com.saha.projectsetuptest.ui.navigation.AppRoute
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeScreenViewModel(
    private val getHomeMessageUseCase: GetHomeMessageUseCase,
    private val getUserDataUseCase: GetUserDataUseCase,
    private val navigator: AppNavigator
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeScreenUiState())
    val uiState: StateFlow<HomeScreenUiState> = _uiState.asStateFlow()

    init {
        loadMessage()
    }

    fun onOpenSecond() {
        navigator.navigate(AppRoute.Second)
    }

    private fun loadMessage() {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            val messageResult = getHomeMessageUseCase()
            val userResult = getUserDataUseCase()

            var message = ""
            var user: User? = null
            var error: String? = null

            when (messageResult) {
                is AppResult.Success -> message = messageResult.data
                is AppResult.Error -> error = mapErrorMessage(messageResult)
            }

            when (userResult) {
                is AppResult.Success -> user = userResult.data
                is AppResult.Error -> {
                    if (error == null) {
                        error = mapErrorMessage(userResult)
                    }
                }
            }

            _uiState.value = _uiState.value.copy(
                message = message,
                user = user,
                isLoading = false,
                error = error
            )
        }
    }

    private fun mapErrorMessage(error: AppResult.Error): String {
        return when (error.code) {
            400 -> "Bad request (400)"
            401 -> "Unauthorized (401)"
            403 -> "Forbidden (403)"
            404 -> "Not found (404)"
            500 -> "Server error (500)"
            else -> error.message
        }
    }
}

data class HomeScreenUiState(
    val message: String = "",
    val user: User? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)