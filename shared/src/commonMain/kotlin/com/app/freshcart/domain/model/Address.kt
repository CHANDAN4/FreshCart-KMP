package com.app.freshcart.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Address(
    val id: String,
    val userId: String,
    val title: String, // e.g. "Home", "Work"
    val fullAddress: String,
    val city: String,
    val postalCode: String,
    val phoneNumber: String,
    val isDefault: Boolean = false
)
