package com.app.freshcart

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform