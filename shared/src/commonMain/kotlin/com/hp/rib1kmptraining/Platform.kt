package com.hp.rib1kmptraining

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform