package com.zg.commoncomposablescmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform