package com.example.demo.data.model

sealed class ApiState {
    object Loading : ApiState()
    data class Success(val data: ResultData) : ApiState()
    data class Error(val message: String) : ApiState()
}