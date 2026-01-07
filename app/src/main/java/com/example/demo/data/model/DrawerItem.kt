package com.example.demo.data.model

import androidx.annotation.Keep

@Keep
data class NavigationResponse(
    val result: ResultData,
    val session_id: String
)

@Keep
data class ResultData(
    val title: String,
    val user_photo: String,
    val cover_photo: String,
    val wallet_amount: String,
    val wallet_url: String,
    val menus: List<MenuItem>,
    val notification_count: Int,
    val friend_req_count: Int,
    val message_count: Int,
    val loggedin_user_id: Int
)

@Keep
data class MenuItem(
    val type: Int,
    val module: String? = null,
    val label: String,
    val icon: String?,
    val url: String?,
    val `class`: String
)


