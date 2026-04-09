package com.techguy.vaxcare.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.techguy.vaxcare.data.local.BookEntity
import com.techguy.vaxcare.databinding.ItemBookBinding

class BookAdapter(
    private val onItemClick: (BookEntity) -> Unit,
) : ListAdapter<BookEntity, BookAdapter.BookViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemBookBinding.inflate(inflater, parent, false)
        return BookViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class BookViewHolder(
        private val binding: ItemBookBinding,
        private val onItemClick: (BookEntity) -> Unit,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: BookEntity) {
            binding.title.text = book.title
            binding.author.text = book.author
            binding.status.text = book.statusDisplayText
            binding.root.setOnClickListener { onItemClick(book) }
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<BookEntity>() {
        override fun areItemsTheSame(oldItem: BookEntity, newItem: BookEntity): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: BookEntity, newItem: BookEntity): Boolean =
            oldItem == newItem
    }
}
