package com.wheelmonkeys.rotrafic

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform