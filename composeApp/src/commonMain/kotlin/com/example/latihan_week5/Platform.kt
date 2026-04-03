package com.example.latihan_week5

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform