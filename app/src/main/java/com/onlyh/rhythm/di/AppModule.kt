package com.onlyh.rhythm.di

import com.onlyh.rhythm.data.repository.WelcomeRepositoryImpl
import com.onlyh.rhythm.domain.repository.WelcomeRepository
import com.onlyh.rhythm.feature.home.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    singleOf(::WelcomeRepositoryImpl) bind WelcomeRepository::class
    viewModelOf(::HomeViewModel)
}
