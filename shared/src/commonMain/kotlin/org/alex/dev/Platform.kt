package org.alex.dev

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform