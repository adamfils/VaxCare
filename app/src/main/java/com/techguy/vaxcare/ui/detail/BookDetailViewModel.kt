package com.techguy.vaxcare.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techguy.vaxcare.data.BookRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class BookDetailViewModel(
    repository: BookRepository,
    bookId: Int,
) : ViewModel() {

    val book = repository
        .observeBook(bookId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
