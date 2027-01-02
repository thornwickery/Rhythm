package com.onlyh.rhythm.data.repository

import com.onlyh.rhythm.domain.repository.WelcomeRepository

class WelcomeRepositoryImpl : WelcomeRepository {
    override fun welcomeMessage(): String = "Welcome to Rhythm"
}
