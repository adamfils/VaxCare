package com.techguy.vaxcare.data.remote

import retrofit2.http.GET
import retrofit2.http.Url

interface BooksApi {
    @GET
    suspend fun getBooks(@Url url: String): List<BookJson>
}
