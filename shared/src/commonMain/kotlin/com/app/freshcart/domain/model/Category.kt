package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val displayOrder: Int = 0,
    val isActive: Boolean = true
)
