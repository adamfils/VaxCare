package com.techguy.vaxcare.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.techguy.vaxcare.data.BookRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted

class BookListViewModel(
    private val repository: BookRepository,
) : ViewModel() {

    val books = repository
        .observeBooks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _userMessages = Channel<String>(capacity = Channel.BUFFERED)
    val userMessages = _userMessages.receiveAsFlow()

    init {
        refreshFromNetwork(showRefreshingIndicator = false)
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

    class Factory(
        private val repository: BookRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(BookListViewModel::class.java)) {
                "Unknown ViewModel class: ${modelClass.name}"
            }
            return BookListViewModel(repository) as T
        }
    }
}
