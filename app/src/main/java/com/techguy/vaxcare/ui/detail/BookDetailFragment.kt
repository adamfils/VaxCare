package com.techguy.vaxcare.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.techguy.vaxcare.R
import com.techguy.vaxcare.VaxCareApplication
import com.techguy.vaxcare.data.local.BookEntity
import com.techguy.vaxcare.databinding.FragmentBookDetailBinding
import com.techguy.vaxcare.ui.list.BookListFragment
import kotlinx.coroutines.launch

class BookDetailFragment : Fragment() {

    private var _binding: FragmentBookDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: BookDetailViewModel by viewModels {
        val app = requireActivity().application as VaxCareApplication
        val bookId = requireArguments().getInt(BookListFragment.ARG_BOOK_ID)
        BookDetailViewModel.Factory(app.bookRepository, bookId)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentBookDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.book.collect { book ->
                    if (book == null) {
                        showMissingState()
                    } else {
                        showBookState(book)
                    }
                }
            }
        }
    }

    private fun showMissingState() {
        binding.detailTitle.setText(R.string.book_detail_missing)
        binding.detailAuthor.isVisible = false
        binding.detailStatus.isVisible = false
        binding.detailFee.isVisible = false
        binding.detailLastEdited.isVisible = false
        binding.detailTimes.isVisible = false
    }

    private fun showBookState(book: BookEntity) {
        binding.detailAuthor.isVisible = true
        binding.detailStatus.isVisible = true
        binding.detailFee.isVisible = true
        binding.detailLastEdited.isVisible = true

        binding.detailTitle.text = book.title
        binding.detailAuthor.text = getString(R.string.detail_author_label, book.author)
        binding.detailStatus.text = getString(R.string.detail_status_label, book.statusDisplayText)
        binding.detailFee.text = getString(R.string.detail_fee_label, book.fee)
        binding.detailLastEdited.text = getString(R.string.detail_last_edited_label, book.lastEdited)

        val times = buildStatusDetails(book)
        binding.detailTimes.text = times
        binding.detailTimes.isVisible = times.isNotBlank()
    }

    private fun buildStatusDetails(book: BookEntity): String = buildString {
        book.timeCheckedIn?.let { append(getString(R.string.detail_checked_in, it)) }
        book.timeCheckedOut?.let {
            if (isNotEmpty()) append("\n")
            append(getString(R.string.detail_checked_out, it))
        }
        book.dueDate?.let {
            if (isNotEmpty()) append("\n")
            append(getString(R.string.detail_due_date, it))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
