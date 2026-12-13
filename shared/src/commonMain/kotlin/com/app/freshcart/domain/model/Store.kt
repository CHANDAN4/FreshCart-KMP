package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Store(
    val id: String,
    val name: String,
    val description: String,
    val address: String,
    val imageUrl: String,
    val contactPhone: String,
    val operatingHours: String,
    val isOpen: Boolean = true
)
