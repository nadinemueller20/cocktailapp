package com.example.data.di

import com.example.data.api.TheCocktailApi
import com.example.data.repository.CocktailRepositoryImpl
import com.example.domain.repository.CocktailRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module(
    includes = [DataModule.Declarations::class]
)
@InstallIn(SingletonComponent::class)
class DataModule {

    // Configuring JSON instance of Kotlin Serialization
    @Provides
    @Singleton
    fun provideJson(): Json {
        return Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
        }
    }

    // Configuring Retrofit based on our JSON instance
    @Provides
    @Singleton
    fun provideRetrofit(json: Json): Retrofit {
        val contentType = "application/json".toMediaType()

        return Retrofit.Builder()
            .baseUrl("https://www.thecocktaildb.com/api/json/v1/1/")
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

    @Provides
    @Singleton
    fun provideCocktailApi(retrofit: Retrofit): TheCocktailApi {
        return retrofit.create(TheCocktailApi::class.java)
    }

    @Module
    @InstallIn(SingletonComponent::class)
    abstract class Declarations {
        @Binds
        abstract fun provideCocktailRepository(
            repository: CocktailRepositoryImpl
        ): CocktailRepository
    }
}