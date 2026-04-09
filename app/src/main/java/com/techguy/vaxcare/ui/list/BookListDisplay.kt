package com.techguy.vaxcare.ui.list

import com.techguy.vaxcare.data.local.BookEntity

data class BookListDisplay(
    val items: List<BookEntity>,
    val emptyKind: EmptyKind,
) {
    enum class EmptyKind {
        None,
        NoCachedData,
        NoSearchMatches,
    }
}
