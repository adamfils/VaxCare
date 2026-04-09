package com.techguy.vaxcare.data

import com.techguy.vaxcare.data.local.BookDao
import com.techguy.vaxcare.data.local.BookEntity
import com.techguy.vaxcare.data.remote.BooksApi
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class BookRepository(
    private val bookDao: BookDao,
    private val booksApi: BooksApi,
    private val booksJsonUrl: String = BOOKS_JSON_URL,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
) {
    fun observeBooks(): Flow<List<BookEntity>> = bookDao.observeBooks()

    fun observeBook(id: Int): Flow<BookEntity?> = bookDao.observeBook(id)

    suspend fun refresh(): Result<Unit> = withContext(ioDispatcher) {
        try {
            val remote = booksApi.getBooks(booksJsonUrl)
            bookDao.upsertAll(remote.map { it.toEntity() })
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    companion object {
        const val BOOKS_JSON_URL =
            "https://gist.githubusercontent.com/android-test-vaxcare/27bd7ab7d0381f867723225145694e93/raw/c530190f575aaac1ab8d5c416b2da9553be422fe/local-database2.json"
    }
}
