package com.app.freshcart.data.mapper

import com.app.freshcart.data.local.entity.UserEntity
import com.app.freshcart.domain.model.User
import com.app.freshcart.domain.model.UserRole

fun UserEntity.toDomain(): User = User(
    id = id,
    fullName = fullName,
    email = email,
    phone = phone,
    role = try { UserRole.valueOf(role) } catch (e: Exception) { UserRole.CUSTOMER },
    profileImageUrl = profileImageUrl,
    isActive = isActive,
    createdAt = createdAt
)

fun User.toEntity(): UserEntity = UserEntity(
    id = id,
    fullName = fullName,
    email = email,
    phone = phone,
    role = role.name,
    profileImageUrl = profileImageUrl,
    isActive = isActive,
    createdAt = createdAt
)
