package com.example.amphibian

interface AppContainer {
    val amphibiansRepository: AmphibiansRepository
}

class DefaultAppContainer : AppContainer {
    override val amphibiansRepository: AmphibiansRepository by lazy {
        LocalAmphibiansRepository()
    }
}