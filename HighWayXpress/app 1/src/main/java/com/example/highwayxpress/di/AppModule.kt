package com.example.highwayxpress.di

import android.content.Context
import androidx.room.Room
import com.example.highwayxpress.data.local.AppDatabase
import com.example.highwayxpress.data.local.SyncDao
import com.example.highwayxpress.data.local.UserDao
import com.example.highwayxpress.data.remote.ApiService
import com.example.highwayxpress.repository.AuthRepository
import com.example.highwayxpress.repository.ProductRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

private const val BASE_URL = "https://your-api-endpoint.com/"

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideDatabase(app: Context): AppDatabase =
        Room.databaseBuilder(app, AppDatabase::class.java, "highwayxpress-db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides @Singleton fun provideUserDao(db: AppDatabase) = db.userDao()
    @Provides @Singleton fun provideSyncDao(db: AppDatabase) = db.syncDao()

    @Provides @Singleton fun provideMoshi(): Moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    @Provides @Singleton fun provideRetrofit(moshi: Moshi): Retrofit {
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        val client = OkHttpClient.Builder().addInterceptor(logging).build()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    @Provides @Singleton fun provideApiService(retrofit: Retrofit): ApiService =
        retrofit.create(ApiService::class.java)

    @Provides @Singleton
    fun provideAuthRepository(
        userDao: UserDao,
        syncDao: SyncDao,
        api: ApiService,
        ctx: Context
    ) = AuthRepository(userDao, syncDao, api, ctx)

    @Provides @Singleton
    fun provideProductRepository(api: ApiService) = ProductRepository(api)
}