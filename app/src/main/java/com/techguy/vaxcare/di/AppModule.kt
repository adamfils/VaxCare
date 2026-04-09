package com.techguy.vaxcare.di

import androidx.room.Room
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import com.techguy.vaxcare.BuildConfig
import com.techguy.vaxcare.data.BookRepository
import com.techguy.vaxcare.data.local.AppDatabase
import com.techguy.vaxcare.data.local.BookDao
import com.techguy.vaxcare.data.remote.BooksApi
import com.techguy.vaxcare.ui.detail.BookDetailViewModel
import com.techguy.vaxcare.ui.list.BookListViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {
    single {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }
    single {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .addInterceptor(logging)
            .build()
    }
    single {
        Retrofit.Builder()
            .baseUrl("https://gist.githubusercontent.com/")
            .client(get())
            .addConverterFactory(MoshiConverterFactory.create(get()))
            .build()
    }
    single<BooksApi> { get<Retrofit>().create(BooksApi::class.java) }
    single<AppDatabase> {
        Room.databaseBuilder(androidContext(), AppDatabase::class.java, "vaxcare.db")
            .build()
    }
    single<BookDao> { get<AppDatabase>().bookDao() }
    single<BookRepository> {
        BookRepository(
            bookDao = get(),
            booksApi = get(),
            booksJsonUrl = BookRepository.BOOKS_JSON_URL,
        )
    }
    viewModel { BookListViewModel(get()) }
    viewModel { params ->
        BookDetailViewModel(get(), params.get<Int>())
    }
}
