package com.techguy.vaxcare.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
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

    class Factory(
        private val repository: BookRepository,
        private val bookId: Int,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(BookDetailViewModel::class.java)) {
                "Unknown ViewModel class: ${modelClass.name}"
            }
            return BookDetailViewModel(repository, bookId) as T
        }
    }
}
