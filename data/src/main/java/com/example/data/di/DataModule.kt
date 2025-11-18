package com.example.data.di

import com.example.data.repository.CocktailRepositoryImpl
import com.example.domain.repository.CocktailRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module(
    includes = [DataModule.Declarations::class]
)
@InstallIn(SingletonComponent::class)
class DataModule {

    @Module
    @InstallIn(SingletonComponent::class)
    abstract class Declarations {

        @Binds
        abstract fun provideCocktailRepository(
            repository: CocktailRepositoryImpl
        ): CocktailRepository

    }

}