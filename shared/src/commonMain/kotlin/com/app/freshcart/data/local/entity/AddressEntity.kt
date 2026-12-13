package com.app.freshcart.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "addresses")
data class AddressEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val title: String,
    val fullAddress: String,
    val city: String,
    val postalCode: String,
    val phoneNumber: String,
    val isDefault: Boolean
)
