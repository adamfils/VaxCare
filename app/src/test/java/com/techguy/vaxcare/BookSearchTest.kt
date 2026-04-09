package com.techguy.vaxcare

import com.techguy.vaxcare.data.filterBySearchQuery
import com.techguy.vaxcare.data.local.BookEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BookSearchTest {

    private val sample = listOf(
        BookEntity(
            id = 1,
            title = "The C Programming Language",
            author = "Brian W Kernighan",
            fee = 2.0,
            lastEdited = "1978-02-22T20:30:00.00Z",
            statusId = 1,
            statusDisplayText = "OnShelf",
            timeCheckedIn = null,
            timeCheckedOut = null,
            dueDate = null,
        ),
        BookEntity(
            id = 2,
            title = "Design Patterns",
            author = "GoF",
            fee = 5.5,
            lastEdited = "2019-03-03T07:11:00.00Z",
            statusId = 1,
            statusDisplayText = "CheckedOut",
            timeCheckedIn = null,
            timeCheckedOut = null,
            dueDate = null,
        ),
    )

    @Test
    fun blankQueryReturnsAll() {
        assertEquals(sample, sample.filterBySearchQuery(""))
        assertEquals(sample, sample.filterBySearchQuery("   "))
    }

    @Test
    fun filtersByTitleCaseInsensitive() {
        val r = sample.filterBySearchQuery("design")
        assertEquals(1, r.size)
        assertEquals("Design Patterns", r[0].title)
    }

    @Test
    fun filtersByAuthor() {
        val r = sample.filterBySearchQuery("brian")
        assertEquals(1, r.size)
        assertTrue(r[0].title.contains("C Programming"))
    }

    @Test
    fun filtersByStatusDisplayText() {
        val r = sample.filterBySearchQuery("checkedout")
        assertEquals(1, r.size)
        assertEquals("Design Patterns", r[0].title)
    }
}
