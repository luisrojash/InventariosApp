package com.chosik.project.networking.di

import android.content.Context

import com.chosik.project.networking.remote.NetworkConnectionInterceptor
import com.chuckerteam.chucker.BuildConfig
import com.chuckerteam.chucker.api.ChuckerInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {


    @Provides
    fun provideRetrofit(
        @Named("baseUrl") baseUrl: String,
        @ApplicationContext context: Context,
    ): Retrofit {
        val okHttpClientBuilder = OkHttpClient.Builder().apply {
            connectTimeout(300, TimeUnit.SECONDS)
            readTimeout(300, TimeUnit.SECONDS)
            writeTimeout(300, TimeUnit.SECONDS)
            addInterceptor(NetworkConnectionInterceptor(context))
            addInterceptor(HttpLoggingInterceptor().setLevel(getLevelInterceptor()))
            addInterceptor(ChuckerInterceptor.Builder(context).build())
        }
        return Retrofit.Builder()
            .client(okHttpClientBuilder.build())
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Named("baseUrl")
    @Provides
    @Singleton
    fun provideBaseUrl(): String = "https://dragonball-api.com/api/"
}

fun getLevelInterceptor(): HttpLoggingInterceptor.Level {
    return when (BuildConfig.BUILD_TYPE) {
        "debug" -> {
            HttpLoggingInterceptor.Level.BODY
        }

        else -> {
            HttpLoggingInterceptor.Level.BODY
        }
    }
}
