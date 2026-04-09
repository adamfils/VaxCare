package com.techguy.vaxcare.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techguy.vaxcare.data.BookRepository
import com.techguy.vaxcare.data.filterBySearchQuery
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BookListViewModel(
    private val repository: BookRepository,
) : ViewModel() {

    private val allBooks = repository
        .observeBooks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val display = combine(allBooks, _searchQuery) { books, query ->
        val filtered = books.filterBySearchQuery(query)
        val emptyKind = when {
            filtered.isNotEmpty() -> BookListDisplay.EmptyKind.None
            books.isEmpty() -> BookListDisplay.EmptyKind.NoCachedData
            else -> BookListDisplay.EmptyKind.NoSearchMatches
        }
        BookListDisplay(items = filtered, emptyKind = emptyKind)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        BookListDisplay(emptyList(), BookListDisplay.EmptyKind.NoCachedData),
    )

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _userMessages = Channel<String>(capacity = Channel.BUFFERED)
    val userMessages = _userMessages.receiveAsFlow()

    init {
        refreshFromNetwork(showRefreshingIndicator = false)
    }

    fun onSearchQueryChanged(text: String) {
        _searchQuery.value = text
    }

    fun onPullToRefresh() {
        refreshFromNetwork(showRefreshingIndicator = true)
    }

    fun onMenuRefreshClicked() {
        refreshFromNetwork(showRefreshingIndicator = true)
    }

    private fun refreshFromNetwork(showRefreshingIndicator: Boolean) {
        viewModelScope.launch {
            if (showRefreshingIndicator) {
                _isRefreshing.value = true
            }
            val result = repository.refresh()
            if (showRefreshingIndicator) {
                _isRefreshing.value = false
            }
            result.onFailure { error ->
                val text = error.message?.takeIf { it.isNotBlank() } ?: "Could not refresh books"
                _userMessages.send(text)
            }
        }
    }
}
