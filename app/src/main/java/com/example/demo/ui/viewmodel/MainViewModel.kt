package com.example.demo.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.data.model.ApiState
import com.example.demo.data.model.MenuItem
import com.example.demo.data.repository.NavigationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: NavigationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ApiState>(ApiState.Loading)
    val uiState: StateFlow<ApiState> = _uiState

    init {
        loadMenu()
    }

    private fun loadMenu() {
        viewModelScope.launch {
            try {
                _uiState.value = ApiState.Loading
                val response = repository.fetchMenu()
                _uiState.value = ApiState.Success(response.result)
            } catch (e: Exception) {
                _uiState.value = ApiState.Error(e.message ?: "Something went wrong")
            }
        }
    }
}
