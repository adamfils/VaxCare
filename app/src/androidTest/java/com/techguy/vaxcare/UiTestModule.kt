package com.techguy.vaxcare

import androidx.room.Room
import com.techguy.vaxcare.data.BookRepository
import com.techguy.vaxcare.data.local.AppDatabase
import com.techguy.vaxcare.data.local.BookDao
import com.techguy.vaxcare.data.remote.BooksApi
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Espresso fakes: in-memory DB, [FakeBooksApi], and a [BookRepository] wired to both.
 * Loaded on top of the real [com.techguy.vaxcare.di.appModule] so Koin uses these bindings instead.
 */
val uiTestModule = module {
    single<AppDatabase> {
        Room.inMemoryDatabaseBuilder(androidContext(), AppDatabase::class.java).build()
    }
    single<BookDao> { get<AppDatabase>().bookDao() }
    single<BooksApi> { FakeBooksApi(TestBookFixtures.books) }
    single<BookRepository> {
        BookRepository(
            bookDao = get(),
            booksApi = get(),
            booksJsonUrl = "https://test.local/books.json",
        )
    }
}
