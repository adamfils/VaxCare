package com.techguy.vaxcare

import com.techguy.vaxcare.data.remote.BookJson
import com.techguy.vaxcare.data.remote.BooksApi

class FakeBooksApi(
    private val response: List<BookJson>,
) : BooksApi {
    override suspend fun getBooks(url: String): List<BookJson> = response
}
