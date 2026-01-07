package com.example.demo.data.repository

import com.example.demo.data.model.NavigationResponse

class NavigationRepository(
    private val apiService: ApiService

) {
    suspend fun fetchMenu(): NavigationResponse{
        return apiService.fetchMenu()
    }
}