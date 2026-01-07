package com.example.demo.ui.viewmodel.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.demo.data.remote.RetrofitClient
import com.example.demo.data.repository.NavigationRepository
import com.example.demo.ui.viewmodel.MainViewModel

class NavigationVMFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = NavigationRepository(RetrofitClient.api)
        return MainViewModel(repo) as T
    }
}