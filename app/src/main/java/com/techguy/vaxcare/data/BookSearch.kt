package com.techguy.vaxcare.data

import com.techguy.vaxcare.data.local.BookEntity

fun List<BookEntity>.filterBySearchQuery(raw: String): List<BookEntity> {
    val q = raw.trim().lowercase()
    if (q.isEmpty()) return this
    return filter { book ->
        book.title.lowercase().contains(q) ||
            book.author.lowercase().contains(q) ||
            book.statusDisplayText.lowercase().contains(q)
    }
}
